/*
 * Copyright (C) 2026 devvsid
 *
 * This file is part of Speed Downloader.
 *
 * Speed Downloader is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * Speed Downloader is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with Speed Downloader.  If not, see <http://www.gnu.org/licenses/>.
 */

package com.devvsid.speeddownloader.ui.details;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.text.format.Formatter;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.devvsid.speeddownloader.R;
import com.devvsid.speeddownloader.core.RepositoryHelper;
import com.devvsid.speeddownloader.core.model.data.StatusCode;
import com.devvsid.speeddownloader.core.model.data.entity.DownloadInfo;
import com.devvsid.speeddownloader.core.model.data.entity.DownloadPiece;
import com.devvsid.speeddownloader.core.model.data.entity.InfoAndPieces;
import com.devvsid.speeddownloader.core.storage.DataRepository;
import com.devvsid.speeddownloader.core.utils.DateUtils;
import com.devvsid.speeddownloader.core.utils.Utils;
import com.devvsid.speeddownloader.ui.customview.PieceProgressView;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;

public class FullscreenPiecesActivity extends AppCompatActivity
{
    private static final String TAG = FullscreenPiecesActivity.class.getSimpleName();
    public static final String EXTRA_DOWNLOAD_ID = "download_id";

    private DataRepository repo;
    private UUID downloadId;
    private final CompositeDisposable disposables = new CompositeDisposable();

    private TextView filenameView;
    private TextView overallStatsView;
    private TextView partsSummaryView;
    private PieceProgressView pieceProgressGrid;
    private PartsAdapter adapter;

    public static Intent createIntent(@NonNull Context context, @NonNull UUID downloadId)
    {
        Intent i = new Intent(context, FullscreenPiecesActivity.class);
        i.putExtra(EXTRA_DOWNLOAD_ID, downloadId);
        return i;
    }

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState)
    {
        setTheme(Utils.getAppTheme(getApplicationContext()));
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_fullscreen_pieces);
        enableFullscreenMode();

        Toolbar toolbar = findViewById(R.id.toolbar);
        toolbar.setTitle(R.string.fullscreen_parts);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        downloadId = (UUID) getIntent().getSerializableExtra(EXTRA_DOWNLOAD_ID);
        if (downloadId == null) {
            finish();
            return;
        }

        repo = RepositoryHelper.getDataRepository(getApplicationContext());
        filenameView = findViewById(R.id.filename);
        overallStatsView = findViewById(R.id.overall_stats);
        partsSummaryView = findViewById(R.id.parts_summary);
        pieceProgressGrid = findViewById(R.id.piece_progress_grid);
        pieceProgressGrid.setGridMode(true);

        RecyclerView partsList = findViewById(R.id.parts_list);
        partsList.setLayoutManager(new LinearLayoutManager(this));
        partsList.setItemAnimator(null);
        adapter = new PartsAdapter();
        partsList.setAdapter(adapter);
    }

    @SuppressWarnings("deprecation")
    private void enableFullscreenMode()
    {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            getWindow().setDecorFitsSystemWindows(false);
            WindowInsetsController controller = getWindow().getInsetsController();
            if (controller != null) {
                controller.hide(WindowInsets.Type.statusBars());
                controller.setSystemBarsBehavior(
                        WindowInsetsController.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE);
            }
        } else {
            getWindow().getDecorView().setSystemUiVisibility(
                    View.SYSTEM_UI_FLAG_FULLSCREEN
                            | View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY);
        }
    }

    @Override
    protected void onStart()
    {
        super.onStart();
        if (repo == null || downloadId == null) {
            return;
        }
        disposables.add(repo.observeInfoAndPiecesById(downloadId)
                .throttleLatest(250, TimeUnit.MILLISECONDS, true)
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe(this::render,
                        (Throwable t) -> Log.e(TAG, "Error observing pieces", t)));
    }

    @Override
    protected void onStop()
    {
        super.onStop();
        disposables.clear();
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item)
    {
        if (item.getItemId() == android.R.id.home) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private void render(InfoAndPieces data)
    {
        if (data == null || data.info == null) {
            finish();
            return;
        }

        DownloadInfo info = data.info;
        List<DownloadPiece> pieces = new ArrayList<>(data.pieces);
        Collections.sort(pieces, (a, b) -> Integer.compare(a.index, b.index));

        filenameView.setText(info.fileName);

        long downloadedBytes = 0;
        long speed = 0;
        int completedCount = 0;
        for (DownloadPiece piece : pieces) {
            downloadedBytes += info.getDownloadedBytes(piece);
            if (piece.statusCode == StatusCode.STATUS_RUNNING) {
                speed += piece.speed;
            }
            if (StatusCode.isStatusSuccess(piece.statusCode)
                    || (piece.size > 0 && info.getDownloadedBytes(piece) >= piece.size)) {
                completedCount++;
            }
        }

        long eta = Utils.calcETA(info.totalBytes, downloadedBytes, speed);
        String totalStr = info.totalBytes == -1
                ? getString(R.string.not_available)
                : Formatter.formatFileSize(this, info.totalBytes);
        String dlStr = Formatter.formatFileSize(this, downloadedBytes);

        if (info.statusCode == StatusCode.STATUS_RUNNING) {
            overallStatsView.setText(getString(
                    R.string.download_queued_progress_template,
                    dlStr,
                    totalStr,
                    eta == -1 ? Utils.INFINITY_SYMBOL : DateUtils.formatElapsedTime(this, eta),
                    Formatter.formatFileSize(this, speed)));
        } else {
            overallStatsView.setText(dlStr + " / " + totalStr);
        }

        partsSummaryView.setText(getString(R.string.parts_summary_format, completedCount, pieces.size()));
        pieceProgressGrid.setPieces(info, pieces);
        adapter.update(info, pieces);
    }

    private static class PartsAdapter extends RecyclerView.Adapter<PartsAdapter.PartHolder>
    {
        private DownloadInfo info;
        private List<DownloadPiece> pieces = Collections.emptyList();

        void update(DownloadInfo info, List<DownloadPiece> pieces)
        {
            this.info = info;
            this.pieces = pieces;
            notifyDataSetChanged();
        }

        @NonNull
        @Override
        public PartHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType)
        {
            View v = LayoutInflater.from(parent.getContext())
                    .inflate(R.layout.item_piece_detail, parent, false);
            return new PartHolder(v);
        }

        @Override
        public void onBindViewHolder(@NonNull PartHolder holder, int position)
        {
            holder.bind(info, pieces.get(position));
        }

        @Override
        public int getItemCount()
        {
            return pieces.size();
        }

        static class PartHolder extends RecyclerView.ViewHolder
        {
            private final TextView title;
            private final TextView status;
            private final PieceProgressView bar;
            private final TextView details;

            PartHolder(@NonNull View itemView)
            {
                super(itemView);
                title = itemView.findViewById(R.id.part_title);
                status = itemView.findViewById(R.id.part_status);
                bar = itemView.findViewById(R.id.part_bar);
                details = itemView.findViewById(R.id.part_details);
            }

            void bind(DownloadInfo info, DownloadPiece piece)
            {
                Context ctx = itemView.getContext();
                title.setText(ctx.getString(R.string.part_number_format, piece.index + 1));

                long dl = Math.max(0L, info.getDownloadedBytes(piece));
                String dlStr = Formatter.formatFileSize(ctx, dl);
                String sizeStr = piece.size <= 0
                        ? ctx.getString(R.string.not_available)
                        : Formatter.formatFileSize(ctx, piece.size);

                int pct = piece.size > 0 ? (int) Math.min(100L, (dl * 100L) / piece.size) : 0;

                if (StatusCode.isStatusSuccess(piece.statusCode) || (piece.size > 0 && dl >= piece.size)) {
                    status.setText("100% · " + ctx.getString(R.string.finished));
                } else if (piece.statusCode == StatusCode.STATUS_RUNNING) {
                    status.setText(pct + "% · " + Formatter.formatFileSize(ctx, piece.speed) + "/s");
                } else if (piece.statusCode == StatusCode.STATUS_PAUSED) {
                    status.setText(pct + "% · " + ctx.getString(R.string.pause));
                } else if (StatusCode.isStatusError(piece.statusCode)) {
                    status.setText(pct + "% · " + ctx.getString(R.string.error));
                } else {
                    status.setText(pct + "% · " + ctx.getString(R.string.pending));
                }

                long start = info.pieceStartPos(piece);
                long end = info.pieceEndPos(piece);
                String range = end >= start
                        ? Formatter.formatFileSize(ctx, start) + " – " + Formatter.formatFileSize(ctx, end)
                        : Formatter.formatFileSize(ctx, start);

                details.setText(dlStr + " / " + sizeStr + "  (" + range + ")");
                bar.setPieces(info, Collections.singletonList(piece));
            }
        }
    }
}
