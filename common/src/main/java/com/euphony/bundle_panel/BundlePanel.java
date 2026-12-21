package com.euphony.bundle_panel;

import com.euphony.bundle_panel.config.Config;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.nio.file.Path;

public final class BundlePanel {
    public static final String MOD_ID = "bundle_panel";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static Config config = new Config();

    private BundlePanel() {}

    public static void init(Path configDir) {
        config = Config.init(configDir.resolve(MOD_ID + ".json"));
    }
}
