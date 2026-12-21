package com.euphony.bundle_panel.config;

import com.euphony.bundle_panel.BundlePanel;
import com.euphony.bundle_panel.service.BundlePanelSession;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonParseException;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public final class Config {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static Path activePath;

    public boolean expanded = true;
    public BundlePanelSession.View view = BundlePanelSession.View.MERGED;

    public static Config init(Path file) {
        activePath = file;
        return load(file);
    }

    public static Config fromJson(String json) {
        if (json == null || json.isBlank()) return new Config();
        try {
            Config parsed = GSON.fromJson(json, Config.class);
            if (parsed == null) return new Config();
            parsed.normalize();
            return parsed;
        } catch (JsonParseException e) {
            BundlePanel.LOGGER.warn("Invalid bundle_panel config JSON; using defaults", e);
            return new Config();
        }
    }

    public static Config load(Path file) {
        if (Files.notExists(file)) {
            Config defaults = new Config();
            save(file, defaults);
            return defaults;
        }
        try {
            return fromJson(Files.readString(file, StandardCharsets.UTF_8));
        } catch (IOException e) {
            BundlePanel.LOGGER.error("Failed to read config file {}", file, e);
            return new Config();
        }
    }

    public static void save(Path file, Config config) {
        config.normalize();
        try {
            Path parent = file.getParent();
            if (parent != null) Files.createDirectories(parent);
            Files.writeString(file, GSON.toJson(config) + "\n", StandardCharsets.UTF_8);
        } catch (IOException e) {
            BundlePanel.LOGGER.error("Failed to write config file {}", file, e);
        }
    }

    public static void save() {
        if (activePath != null) {
            save(activePath, BundlePanel.config);
        }
    }

    public void normalize() {
        if (view == null) view = BundlePanelSession.View.MERGED;
    }
}
