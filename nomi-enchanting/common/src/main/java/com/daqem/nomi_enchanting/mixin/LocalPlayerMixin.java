package com.daqem.nomi_enchanting.mixin;

import net.minecraft.client.player.LocalPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LocalPlayer.class)
public abstract class LocalPlayerMixin {

    // Cancels the client-side syncing of experience values entirely
    @Inject(method = "setExperienceValues", at = @At("HEAD"), cancellable = true)
    private void removeSetExperienceValues(float experienceProgress, int totalExp, int experienceLevel, CallbackInfo ci) {
        ci.cancel();
    }
}