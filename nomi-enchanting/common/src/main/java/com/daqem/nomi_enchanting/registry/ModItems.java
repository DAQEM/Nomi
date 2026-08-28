package com.daqem.nomi_enchanting.registry;

import com.daqem.knot.registry.Registry;
import com.daqem.knot.registry.RegistryEntry;
import com.daqem.knot.registry.creativetab.ItemPropertiesExtension;
import com.daqem.nomi_enchanting.NomiEnchanting;
import com.daqem.nomi_enchanting.item.EnchantmentTemplateItem;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.Item;

import java.util.function.Function;

public interface ModItems {

    Registry<Item> ITEMS = NomiEnchanting.API.createRegistry(BuiltInRegistries.ITEM);

    RegistryEntry<Item> ENCHANTMENT_TEMPLATE = hiddenItem("enchantment_template", EnchantmentTemplateItem::new);

    RegistryEntry<Item> AEGIS_CORE = item("aegis_core", Item::new);
    RegistryEntry<Item> BLADED_CORE = item("bladed_core", Item::new);
    RegistryEntry<Item> ENDURING_CORE = item("enduring_core", Item::new);
    RegistryEntry<Item> KINETIC_CORE = item("kinetic_core", Item::new);

    static <T extends Item> RegistryEntry<T> hiddenItem(String id, Function<Item.Properties, T> constructor) {
        return ITEMS.register(id, (key) -> constructor.apply((new Item.Properties().setId(key))));
    }

    static <T extends Item> RegistryEntry<T> item(String id, Function<Item.Properties, T> constructor) {
        return ITEMS.register(id, (key) -> constructor.apply(((ItemPropertiesExtension) new Item.Properties().setId(key)).knot$tab(ModCreativeTab.TAB.getKey())));
    }
}
