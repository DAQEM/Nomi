package com.daqem.nomi_enchanting.registry;

import com.daqem.knot.Knot;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.EnchantmentTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.ItemEnchantments;

public interface ModTabPopulator {

    static void populate() {
        Knot.CREATIVE_TABS_REGISTRY.modify(ModCreativeTab.TAB.getKey(), populator ->
                populator.getLookup().lookup(Registries.ENCHANTMENT).ifPresent(lookup ->
                        lookup.listElements().forEach(enchantment -> {
                            if (!enchantment.is(EnchantmentTags.CURSE)) {
                                for (int i = enchantment.value().getMinLevel(); i <= enchantment.value().getMaxLevel(); i++) {
                                    ItemStack stack = new ItemStack(ModItems.ENCHANTMENT_TEMPLATE.get());
                                    ItemEnchantments.Mutable enchantments = new ItemEnchantments.Mutable(ItemEnchantments.EMPTY);

                                    enchantments.set(enchantment, i);
                                    stack.set(DataComponents.STORED_ENCHANTMENTS, enchantments.toImmutable());

                                    populator.add(stack);
                                }
                            }
                        })));
    }
}
