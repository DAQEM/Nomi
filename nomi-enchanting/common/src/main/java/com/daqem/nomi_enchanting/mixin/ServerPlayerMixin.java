package com.daqem.nomi_enchanting.mixin;

import net.minecraft.server.level.ServerPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(ServerPlayer.class)
public abstract class ServerPlayerMixin {

    @ModifyVariable(method = "setExperiencePoints", at = @At("HEAD"), argsOnly = true)
    private int removeSetExperiencePoints(int amount) {
        return 0;
    }

    @ModifyVariable(method = "setExperienceLevels", at = @At("HEAD"), argsOnly = true)
    private int removeSetExperienceLevels(int amount) {
        return 0;
    }

    @ModifyVariable(method = "giveExperienceLevels", at = @At("HEAD"), argsOnly = true)
    private int removeGiveExperienceLevels(int amount) {
        return 0;
    }

    @ModifyVariable(method = "giveExperiencePoints", at = @At("HEAD"), argsOnly = true)
    private int removeGiveExperiencePoints(int i) {
        return 0;
    }
}