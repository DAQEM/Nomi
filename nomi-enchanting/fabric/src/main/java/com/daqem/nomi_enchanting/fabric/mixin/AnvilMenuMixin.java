package com.daqem.nomi_enchanting.fabric.mixin;

import com.daqem.nomi_enchanting.NomiEnchanting;
import com.daqem.nomi_enchanting.mixin.ItemCombinerMenuAccessor;
import com.daqem.nomi_enchanting.registry.ModEnchantmentComponents;
import net.minecraft.core.Holder;
import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AnvilMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import net.minecraft.world.item.enchantment.LevelBasedValue;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(AnvilMenu.class)
public abstract class AnvilMenuMixin {

    /**
     * Intercepts the divisor '4' used to calculate how much durability a single repair item restores.
     */
    @ModifyConstant(method = "createResult", constant = @Constant(intValue = 4))
    private int modifyAnvilRepairMaterialRequirement(int originalDivisor) {

        // 1. Use our Accessor to get the inputSlots from the superclass
        Container inputSlots = ((ItemCombinerMenuAccessor) this).getInputSlots();
        ItemStack inputItem = inputSlots.getItem(0);

        if (!inputItem.isEmpty()) {
            ItemEnchantments enchantments = inputItem.getEnchantments();
            float currentDivisor = originalDivisor; // Starts at 4.0

            // 2. Loop through all enchantments on the item
            for (var entry : enchantments.entrySet()) {
                Holder<Enchantment> enchantment = entry.getKey();
                int level = entry.getIntValue();

                // 3. Check if this enchantment has our custom effect component
                LevelBasedValue modifier = enchantment.value().effects().get(ModEnchantmentComponents.ANVIL_REPAIR_DIVISOR.get());

                if (modifier != null) {
                    // Calculate the new divisor based on the enchantment's level!
                    currentDivisor = modifier.calculate(level);
                }
            }

            // Return the modified divisor (Math.max prevents division by zero crashes)
            return Math.max(1, Math.round(currentDivisor));
        }

        return originalDivisor;
    }

    /**
     * Intercepts the final XP cost being set in the Anvil.
     * By changing the argument to 0, all Anvil operations become free.
     * Because the cost is 0, this also bypasses the "Too Expensive!" (>= 40) check!
     */
    @ModifyArg(
            method = "createResult",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/inventory/DataSlot;set(I)V"
            ),
            index = 0
    )
    private int makeAnvilXpCostFree(int originalCost) {
        return 0; // The XP cost will always be 0
    }

    /**
     * Vanilla blocks you from taking the item if the cost is 0 (because it thinks the recipe is invalid).
     * Since we forced the cost to 0 above, we must override the pickup check to always allow it!
     */
    @Inject(method = "mayPickup", at = @At("HEAD"), cancellable = true)
    private void allowFreePickup(Player player, boolean hasItem, CallbackInfoReturnable<Boolean> cir) {
        // As long as there is a valid item in the result slot (which vanilla handles),
        // this allows the player to click and extract it for free.
        cir.setReturnValue(true);
    }
}