package com.daqem.nomi_enchanting.mixin;

import net.minecraft.world.entity.ExperienceOrb;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(ExperienceOrb.class)
public abstract class ExperienceOrbMixin {

    // Intercepts the amount of XP requested to spawn and forces it to 0.
    // The vanilla method uses a `while (amount > 0)` loop, so passing 0 safely does nothing.
    @ModifyVariable(method = "awardWithDirection", at = @At("HEAD"), argsOnly = true, ordinal = 0)
    private static int preventOrbSpawning(int amount) {
        return 0;
    }
}