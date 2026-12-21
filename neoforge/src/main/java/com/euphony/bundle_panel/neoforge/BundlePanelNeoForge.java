package com.euphony.bundle_panel.neoforge;

import com.euphony.bundle_panel.BundlePanel;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.loading.FMLPaths;

@Mod(value = BundlePanel.MOD_ID, dist = Dist.CLIENT)
public final class BundlePanelNeoForge {
    public BundlePanelNeoForge() {
        BundlePanel.init(FMLPaths.CONFIGDIR.get());
    }
}
