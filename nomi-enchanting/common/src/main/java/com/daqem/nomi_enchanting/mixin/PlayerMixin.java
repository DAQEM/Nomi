package com.daqem.nomi_enchanting.mixin;

import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Player.class)
public abstract class PlayerMixin {

    @Shadow public int experienceLevel;
    @Shadow public int totalExperience;
    @Shadow public float experienceProgress;

    // Forces any experience points given to the player to be 0
    @ModifyVariable(method = "giveExperiencePoints", at = @At("HEAD"), argsOnly = true)
    private int removeExperiencePointsGain(int amount) {
        return 0;
    }

    // Forces any experience levels given to the player to be 0
    @ModifyVariable(method = "giveExperienceLevels", at = @At("HEAD"), argsOnly = true)
    private int removeExperienceLevelsGain(int amount) {
        return 0;
    }

    // Aggressively enforces 0 XP every tick in case another mod modifies the fields directly
    @Inject(method = "tick", at = @At("HEAD"))
    private void enforceZeroExperience(CallbackInfo ci) {
        this.experienceLevel = 0;
        this.totalExperience = 0;
        this.experienceProgress = 0.0F;
    }
}