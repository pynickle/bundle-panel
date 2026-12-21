package com.euphony.bundle_panel.config;

import com.euphony.bundle_panel.service.BundlePanelSession;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class ConfigTest {
    @Test
    void defaultsStartExpandedInMergedView() {
        Config config = new Config();
        assertTrue(config.expanded);
        assertEquals(BundlePanelSession.View.MERGED, config.view);
    }

    @Test
    void fromJsonNormalizesNullViewAndHandlesCorruptInput() {
        Config nullView = Config.fromJson("""
                {
                  "expanded": false,
                  "view": null
                }
                """);
        assertFalse(nullView.expanded);
        assertEquals(BundlePanelSession.View.MERGED, nullView.view);

        Config corrupt = Config.fromJson("{not valid json");
        assertTrue(corrupt.expanded);
        assertEquals(BundlePanelSession.View.MERGED, corrupt.view);

        Config blank = Config.fromJson("   ");
        assertTrue(blank.expanded);
        assertEquals(BundlePanelSession.View.MERGED, blank.view);
    }

    @Test
    void loadCreatesMissingFileAndRoundTripsSavedPreferences(@TempDir Path tempDir) {
        Path configFile = tempDir.resolve("nested").resolve("bundle_panel.json");
        assertFalse(Files.exists(configFile));

        Config initial = Config.load(configFile);
        assertTrue(Files.exists(configFile));
        assertTrue(initial.expanded);
        assertEquals(BundlePanelSession.View.MERGED, initial.view);

        initial.expanded = false;
        initial.view = BundlePanelSession.View.GROUPED;
        Config.save(configFile, initial);

        Config reloaded = Config.load(configFile);
        assertFalse(reloaded.expanded);
        assertEquals(BundlePanelSession.View.GROUPED, reloaded.view);
    }
}
