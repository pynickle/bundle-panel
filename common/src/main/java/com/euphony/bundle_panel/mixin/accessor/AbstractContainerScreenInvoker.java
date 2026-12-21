package com.euphony.bundle_panel.mixin.accessor;

import net.minecraft.client.gui.components.inventory.SlotWidget;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.world.inventory.ContainerInput;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(AbstractContainerScreen.class)
public interface AbstractContainerScreenInvoker {
    @Invoker("slotClicked")
    void bundle_panel$slotClicked(
            @Nullable SlotWidget slotWidget, int slotId, int buttonNum, ContainerInput containerInput);
}
