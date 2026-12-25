/*
 * Copyright (C) 2019-2021 Tachibana General Laboratories, LLC
 * Copyright (C) 2019-2021 Yaroslav Pronin <proninyaroslav@mail.ru>
 *
 * This file is part of Download Navi.
 *
 * Download Navi is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * Download Navi is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with Download Navi.  If not, see <http://www.gnu.org/licenses/>.
 */

package com.devvsid.speeddownloader;

import android.util.Log;

import androidx.multidex.MultiDexApplication;

import com.google.android.material.color.DynamicColors;
import com.google.android.material.color.DynamicColorsOptions;
import com.devvsid.speeddownloader.core.DownloadNotifier;
import com.devvsid.speeddownloader.core.RepositoryHelper;
import com.devvsid.speeddownloader.core.settings.SettingsRepository;


public class MainApplication extends MultiDexApplication
{
    public static final String TAG = MainApplication.class.getSimpleName();

    @Override
    public void onCreate()
    {
        super.onCreate();

        System.setProperty("http.keepAlive", "true");
        System.setProperty("http.maxConnections", "32");

        if (DynamicColors.isDynamicColorAvailable()) {
            DynamicColors.applyToActivitiesIfAvailable(this,
                    new DynamicColorsOptions.Builder()
                            .setPrecondition((activity, theme) -> {
                                SettingsRepository pref = RepositoryHelper
                                        .getSettingsRepository(activity.getApplicationContext());
                                int blackTheme = Integer.parseInt(
                                        activity.getString(R.string.pref_theme_black_value));
                                return pref.dynamicColors() && pref.theme() != blackTheme;
                            })
                            .build());
        }

        if (Thread.getDefaultUncaughtExceptionHandler() == null) {
            Thread.setDefaultUncaughtExceptionHandler((t, e) ->
                    Log.e(TAG, "Uncaught exception in " + t + ": " + Log.getStackTraceString(e))
            );
        }

        DownloadNotifier downloadNotifier = DownloadNotifier.getInstance(this);
        downloadNotifier.makeNotifyChans();
        downloadNotifier.startUpdate();
    }
}
