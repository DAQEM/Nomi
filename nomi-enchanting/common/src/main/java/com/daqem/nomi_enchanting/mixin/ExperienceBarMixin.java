package com.daqem.nomi_enchanting.mixin;

import net.minecraft.client.DeltaTracker;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.contextualbar.ExperienceBar;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ExperienceBar.class)
public abstract class ExperienceBarMixin {

    // Cancels the rendering of the empty experience bar background
    @Inject(method = "extractBackground", at = @At("HEAD"), cancellable = true)
    private void hideExperienceBarBackground(GuiGraphicsExtractor graphics, DeltaTracker deltaTracker, CallbackInfo ci) {
        ci.cancel();
    }

    // Cancels the rendering of the green experience progress fill
    @Inject(method = "extractRenderState", at = @At("HEAD"), cancellable = true)
    private void hideExperienceBarRenderState(GuiGraphicsExtractor graphics, DeltaTracker deltaTracker, CallbackInfo ci) {
        ci.cancel();
    }
}