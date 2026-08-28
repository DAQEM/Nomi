package com.daqem.nomi_enchanting.registry;

import com.daqem.knot.registry.Registry;
import com.daqem.knot.registry.RegistryEntry;
import com.daqem.nomi_enchanting.NomiEnchanting;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.enchantment.LevelBasedValue;

public interface ModEnchantmentComponents {

    Registry<DataComponentType<?>> COMPONENTS = NomiEnchanting.API.createRegistry(BuiltInRegistries.ENCHANTMENT_EFFECT_COMPONENT_TYPE);

    RegistryEntry<DataComponentType<LevelBasedValue>> ANVIL_REPAIR_DIVISOR =
            COMPONENTS.register("anvil_repair_divisor", () ->
                    DataComponentType.<LevelBasedValue>builder()
                            .persistent(LevelBasedValue.CODEC)
                            .build()
            );
}
