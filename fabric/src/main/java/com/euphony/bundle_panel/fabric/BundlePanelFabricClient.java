package com.euphony.bundle_panel.fabric;

import com.euphony.bundle_panel.BundlePanel;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.loader.api.FabricLoader;

public final class BundlePanelFabricClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        BundlePanel.init(FabricLoader.getInstance().getConfigDir());
    }
}
