package com.devvsid.speeddownloader.ui;

import android.content.Intent;

import androidx.work.Configuration;
import androidx.work.WorkManager;

import com.devvsid.speeddownloader.R;
import com.devvsid.speeddownloader.core.RepositoryHelper;
import com.devvsid.speeddownloader.core.settings.SettingsRepository;
import com.devvsid.speeddownloader.ui.adddownload.AddDownloadActivity;
import com.devvsid.speeddownloader.ui.browser.BrowserActivity;
import com.devvsid.speeddownloader.ui.details.FullscreenPiecesActivity;
import com.devvsid.speeddownloader.ui.main.MainActivity;
import com.devvsid.speeddownloader.ui.settings.SettingsActivity;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.Robolectric;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.RuntimeEnvironment;
import org.robolectric.annotation.Config;

import static org.junit.Assert.assertNotNull;

@RunWith(RobolectricTestRunner.class)
@Config(sdk = 31)
public class StartupActivityTest {

    @Before
    public void initWorkManager() {
        try {
            WorkManager.getInstance(RuntimeEnvironment.getApplication());
        } catch (IllegalStateException e) {
            WorkManager.initialize(
                    RuntimeEnvironment.getApplication(),
                    new Configuration.Builder().build());
        }
    }

    @Test
    public void testMainActivityLaunchesDarkTheme() {
        SettingsRepository pref = RepositoryHelper.getSettingsRepository(
                RuntimeEnvironment.getApplication());
        pref.theme(Integer.parseInt(
                RuntimeEnvironment.getApplication().getString(R.string.pref_theme_dark_value)));

        MainActivity activity = Robolectric.buildActivity(MainActivity.class)
                .create()
                .start()
                .resume()
                .get();
        assertNotNull(activity);
    }

    @Test
    public void testMainActivityLaunchesBlackTheme() {
        SettingsRepository pref = RepositoryHelper.getSettingsRepository(
                RuntimeEnvironment.getApplication());
        pref.theme(Integer.parseInt(
                RuntimeEnvironment.getApplication().getString(R.string.pref_theme_black_value)));

        MainActivity activity = Robolectric.buildActivity(MainActivity.class)
                .create()
                .start()
                .resume()
                .get();
        assertNotNull(activity);
    }

    @Test
    public void testMainActivityLaunchesLightTheme() {
        SettingsRepository pref = RepositoryHelper.getSettingsRepository(
                RuntimeEnvironment.getApplication());
        pref.theme(Integer.parseInt(
                RuntimeEnvironment.getApplication().getString(R.string.pref_theme_light_value)));

        MainActivity activity = Robolectric.buildActivity(MainActivity.class)
                .create()
                .start()
                .resume()
                .get();
        assertNotNull(activity);
    }

    @Test
    public void testAddDownloadActivityLaunches() {
        AddDownloadActivity activity = Robolectric.buildActivity(AddDownloadActivity.class)
                .create()
                .start()
                .resume()
                .get();
        assertNotNull(activity);
    }

    @Test
    public void testSettingsActivityLaunches() {
        SettingsActivity activity = Robolectric.buildActivity(SettingsActivity.class)
                .create()
                .start()
                .resume()
                .get();
        assertNotNull(activity);
    }

    @Test
    public void testFullscreenPiecesActivityLaunches() {
        Intent intent = new Intent(RuntimeEnvironment.getApplication(), FullscreenPiecesActivity.class);
        FullscreenPiecesActivity activity = Robolectric.buildActivity(FullscreenPiecesActivity.class, intent)
                .create()
                .start()
                .resume()
                .get();
        assertNotNull(activity);
    }

    @Test
    public void testBrowserActivityLaunches() {
        BrowserActivity activity = Robolectric.buildActivity(BrowserActivity.class)
                .create()
                .start()
                .resume()
                .get();
        assertNotNull(activity);
    }
}
