package com.daqem.nomi_enchanting.util;

import net.minecraft.ChatFormatting;
import net.minecraft.core.Holder;
import net.minecraft.world.item.enchantment.Enchantment;

public class EnchantingHelper {

    /**
     * Calculates the average between the minimum and maximum cost of an enchantment at a specific level.
     */
    public static int getAverageCost(Holder<Enchantment> enchantment, int level) {
        int minCost = enchantment.value().getMinCost(level);
        int maxCost = enchantment.value().getMaxCost(level);
        return (minCost + maxCost) / 2;
    }

    /**
     * Determines the display color of the Template based on the enchantment's average cost at the given level.
     * This naturally scales up as the enchantment level increases.
     */
    public static ChatFormatting getRarityColor(Holder<Enchantment> enchantment, int level) {
        int averageCost = getAverageCost(enchantment, level);

        if (averageCost >= 50) {
            return ChatFormatting.LIGHT_PURPLE;
        } else if (averageCost >= 35) {
            return ChatFormatting.AQUA;
        } else if (averageCost >= 20) {
            return ChatFormatting.YELLOW;
        } else {
            return ChatFormatting.WHITE;
        }
    }

    /**
     * Calculates the total Lapis Lazuli cost to apply an enchantment based on its vanilla average cost.
     * We divide by 5 to keep the lapis cost reasonable,
     * while ensuring every enchantment costs at least 1 Lapis.
     */
    public static int getLapisCost(Holder<Enchantment> enchantment, int level) {
        int averageCost = getAverageCost(enchantment, level);

        // You can adjust this divisor to make enchanting more/less expensive globally.
        return Math.max(1, (int) Math.ceil(averageCost / 5.0));
    }
}