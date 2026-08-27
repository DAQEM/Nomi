package com.daqem.nomi_enchanting.registry;

import com.daqem.knot.Knot;
import com.daqem.knot.registry.Registry;
import com.daqem.knot.registry.RegistryEntry;
import com.daqem.nomi_enchanting.NomiEnchanting;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

public interface ModCreativeTab {

    Registry<CreativeModeTab> TABS = NomiEnchanting.API.createRegistry(BuiltInRegistries.CREATIVE_MODE_TAB);
    RegistryEntry<CreativeModeTab> TAB = TABS.register("tab", () ->
            Knot.CREATIVE_TABS_REGISTRY.build(
                    Component.translatable("itemGroup.nomi_enchanting"),
                    () -> new ItemStack(ModItems.ENCHANTMENT_TEMPLATE.get())
            )
    );
}
