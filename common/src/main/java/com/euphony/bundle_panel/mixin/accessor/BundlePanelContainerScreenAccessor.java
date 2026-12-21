package com.euphony.bundle_panel.mixin.accessor;

import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(AbstractContainerScreen.class)
public interface BundlePanelContainerScreenAccessor {
    @Accessor("leftPos") int bundle_panel$leftPos();
    @Accessor("leftPos") void bundle_panel$leftPos(int value);
    @Accessor("topPos") int bundle_panel$topPos();
    @Accessor("imageWidth") int bundle_panel$imageWidth();
}
