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

package com.devvsid.speeddownloader.ui.customview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.google.android.material.color.MaterialColors;
import com.devvsid.speeddownloader.core.model.data.StatusCode;
import com.devvsid.speeddownloader.core.model.data.entity.DownloadInfo;
import com.devvsid.speeddownloader.core.model.data.entity.DownloadPiece;

import java.util.ArrayList;
import java.util.List;

/**
 * Renders every selected download part as an individual segment box (torrent-style).
 */
public class PieceProgressView extends View
{
    private static final int GRID_COLUMNS = 16;

    private static final class BoxState
    {
        float fraction;
        boolean active;
        boolean complete;
    }

    private final List<BoxState> boxes = new ArrayList<>();
    private final Paint emptyPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint fillPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint pausedFillPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint activeStrokePaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final RectF cellRect = new RectF();
    private final Path clipPath = new Path();

    private float boxHeightPx;
    private float boxGapPx;
    private float cornerRadiusPx;
    private boolean gridMode = false;
    private int lastRowCount = -1;

    public PieceProgressView(Context context)
    {
        super(context);
        init(context);
    }

    public PieceProgressView(Context context, @Nullable AttributeSet attrs)
    {
        super(context, attrs);
        init(context);
    }

    public PieceProgressView(Context context, @Nullable AttributeSet attrs, int defStyleAttr)
    {
        super(context, attrs, defStyleAttr);
        init(context);
    }

    private void init(Context context)
    {
        float density = context.getResources().getDisplayMetrics().density;
        boxHeightPx = 11f * density;
        boxGapPx = 3f * density;
        cornerRadiusPx = 3f * density;

        int colorPrimary = MaterialColors.getColor(context, com.google.android.material.R.attr.colorPrimary, 0xFF67D4E8);
        int colorSecondary = MaterialColors.getColor(context, com.google.android.material.R.attr.colorSecondary, 0xFFB2CBD0);
        int colorSurfaceVariant = MaterialColors.getColor(context, com.google.android.material.R.attr.colorSurfaceVariant, 0xFF3F484A);

        emptyPaint.setStyle(Paint.Style.FILL);
        emptyPaint.setColor(colorSurfaceVariant);

        fillPaint.setStyle(Paint.Style.FILL);
        fillPaint.setColor(colorPrimary);

        pausedFillPaint.setStyle(Paint.Style.FILL);
        pausedFillPaint.setColor(colorSecondary);

        activeStrokePaint.setStyle(Paint.Style.STROKE);
        activeStrokePaint.setStrokeWidth(1.2f * density);
        activeStrokePaint.setColor(colorPrimary);
    }

    public void setGridMode(boolean gridMode)
    {
        if (this.gridMode != gridMode) {
            this.gridMode = gridMode;
            float density = getResources().getDisplayMetrics().density;
            boxHeightPx = (gridMode ? 16f : 11f) * density;
            lastRowCount = -1;
            requestLayout();
            invalidate();
        }
    }

    public void setPieces(@Nullable DownloadInfo info, @Nullable List<DownloadPiece> pieces)
    {
        if (info == null || pieces == null || pieces.isEmpty()) {
            boolean changed = !boxes.isEmpty();
            boxes.clear();
            if (changed) {
                lastRowCount = -1;
                requestLayout();
            }
            invalidate();
            return;
        }

        int count = pieces.size();
        while (boxes.size() < count) {
            boxes.add(new BoxState());
        }
        while (boxes.size() > count) {
            boxes.remove(boxes.size() - 1);
        }

        for (int i = 0; i < count; i++) {
            DownloadPiece p = pieces.get(i);
            BoxState state = boxes.get(i);
            state.fraction = computePieceFraction(info, p);
            state.active = (p.statusCode == StatusCode.STATUS_RUNNING);
            state.complete = (state.fraction >= 1f);
        }

        int newRows = getRowCount();
        if (newRows != lastRowCount) {
            lastRowCount = newRows;
            requestLayout();
        }
        invalidate();
    }

    private float computePieceFraction(@NonNull DownloadInfo info, @NonNull DownloadPiece piece)
    {
        if (StatusCode.isStatusSuccess(piece.statusCode)) {
            return 1f;
        }
        if (piece.size <= 0) {
            return 0f;
        }
        long downloaded = Math.max(0L, info.getDownloadedBytes(piece));
        return Math.min(1f, (float) downloaded / (float) piece.size);
    }

    private int getColumnCount()
    {
        int n = boxes.size();
        if (n <= 0) {
            return 1;
        }
        return Math.min(n, GRID_COLUMNS);
    }

    private int getRowCount()
    {
        int n = boxes.size();
        if (n <= 0) {
            return 1;
        }
        int cols = getColumnCount();
        return (n + cols - 1) / cols;
    }

    @Override
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec)
    {
        int rows = getRowCount();
        int desiredHeight = Math.round(getPaddingTop() + getPaddingBottom()
                + rows * boxHeightPx + Math.max(0, rows - 1) * boxGapPx);
        int width = resolveSize(getSuggestedMinimumWidth(), widthMeasureSpec);
        int height = resolveSize(desiredHeight, heightMeasureSpec);
        setMeasuredDimension(width, height);
    }

    @Override
    protected void onDraw(@NonNull Canvas canvas)
    {
        super.onDraw(canvas);
        if (boxes.isEmpty()) {
            return;
        }

        int cols = getColumnCount();
        float availW = getWidth() - getPaddingLeft() - getPaddingRight();
        if (availW <= 0) {
            return;
        }

        float cellW = (availW - (cols - 1) * boxGapPx) / cols;
        if (cellW <= 0) {
            return;
        }

        for (int i = 0; i < boxes.size(); i++) {
            int row = i / cols;
            int col = i % cols;
            float left = getPaddingLeft() + col * (cellW + boxGapPx);
            float top = getPaddingTop() + row * (boxHeightPx + boxGapPx);
            float right = left + cellW;
            float bottom = top + boxHeightPx;

            cellRect.set(left, top, right, bottom);
            canvas.drawRoundRect(cellRect, cornerRadiusPx, cornerRadiusPx, emptyPaint);

            BoxState box = boxes.get(i);
            if (box.fraction > 0f) {
                clipPath.reset();
                clipPath.addRoundRect(cellRect, cornerRadiusPx, cornerRadiusPx, Path.Direction.CW);
                canvas.save();
                canvas.clipPath(clipPath);
                float fillRight = left + cellW * box.fraction;
                Paint p = (box.active || box.complete) ? fillPaint : pausedFillPaint;
                canvas.drawRect(left, top, fillRight, bottom, p);
                canvas.restore();
            }

            if (box.active && !box.complete) {
                canvas.drawRoundRect(cellRect, cornerRadiusPx, cornerRadiusPx, activeStrokePaint);
            }
        }
    }
}
