package com.daqem.nomi_enchanting.neoforge.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Hud;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

@Mixin(Hud.class)
public abstract class HudMixin {

    @Shadow
    @Final
    private Minecraft minecraft;

    /**
     * NeoForge initializes `leftHeight` and `rightHeight` to 39 in `extractRenderState`.
     * By changing this to 33, we automatically shift Health, Food, Armor, Air,
     * and Vehicle Health bars down by 6 pixels all at once.
     */
    @ModifyConstant(method = "extractRenderState", constant = @Constant(intValue = 39))
    private int shiftBaseHeightsDown(int originalHeight) {
        if (this.nomi$isContextualBarEmpty()) {
            return 33; // 39 - 6 = 33
        }
        return originalHeight;
    }

    /**
     * Shifts the Selected Item Name text down by 6 pixels so it stays glued to the health bar.
     * Vanilla offset is 59. We change it to 53.
     * (Mixin will automatically target the overloaded method containing the constant 59).
     */
    @ModifyConstant(method = "extractSelectedItemName(Lnet/minecraft/client/gui/GuiGraphicsExtractor;I)V", constant = @Constant(intValue = 59))
    private int shiftSelectedItemNameDown(int originalYOffset) {
        if (this.nomi$hasHealthBar() && this.nomi$isContextualBarEmpty()) {
            return 53; // 59 - 6 = 53
        }
        return originalYOffset;
    }

    /**
     * Shifts the Action/Overlay messages (e.g., "You can only sleep at night") down by 6 pixels.
     * Vanilla offset is 68. We change it to 62.
     */
    @ModifyConstant(method = "extractOverlayMessage", constant = @Constant(intValue = 68))
    private int shiftOverlayMessageDown(int originalYOffset) {
        if (this.nomi$hasHealthBar() && this.nomi$isContextualBarEmpty()) {
            return 62; // 68 - 6 = 62
        }
        return originalYOffset;
    }

    /**
     * Helper method to determine if the space normally occupied by the XP bar is completely empty.
     */
    @Unique
    private boolean nomi$isContextualBarEmpty() {
        if (this.minecraft.player != null && this.minecraft.player.connection != null) {
            boolean hasJumpBar = this.minecraft.player.jumpableVehicle() != null;
            boolean hasLocator = this.minecraft.player.connection.getWaypointManager().hasWaypoints();

            // If neither the jump bar nor the locator bar is active, the space is empty.
            return !hasJumpBar && !hasLocator;
        }
        return false;
    }

    /**
     * Helper method to check if the health bar is currently rendering.
     */
    @Unique
    private boolean nomi$hasHealthBar() {
        return this.minecraft.gameMode != null && this.minecraft.gameMode.canHurtPlayer();
    }
}