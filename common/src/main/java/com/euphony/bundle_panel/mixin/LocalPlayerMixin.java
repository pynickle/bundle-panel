package com.euphony.bundle_panel.mixin;

import com.euphony.bundle_panel.service.QuietClicks;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.sounds.SoundEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LocalPlayer.class)
public abstract class LocalPlayerMixin {
    // BundleItem calls this override, which uses playLocalSound and bypasses playSeededSound.
    // Cancel before NeoForge's sound event and before either loader allocates a sound channel.
    @Inject(method = "playSound(Lnet/minecraft/sounds/SoundEvent;FF)V", at = @At("HEAD"), cancellable = true)
    private void bundle_panel$silenceSyntheticClicks(SoundEvent sound, float volume, float pitch, CallbackInfo ci) {
        if (QuietClicks.active()) {
            ci.cancel();
        }
    }
}
