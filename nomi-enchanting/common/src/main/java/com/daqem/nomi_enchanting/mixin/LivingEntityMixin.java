package com.daqem.nomi_enchanting.mixin;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin {

    // Forces the entity to yield 0 experience upon death.
    @Inject(method = "getExperienceReward", at = @At("HEAD"), cancellable = true)
    private void removeEntityExperienceDrop(ServerLevel level, Entity killer, CallbackInfoReturnable<Integer> cir) {
        cir.setReturnValue(0);
    }
}