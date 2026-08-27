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

    RegistryEntry<Item> ENCHANTMENT_TEMPLATE = item("enchantment_template", EnchantmentTemplateItem::new);

    static <T extends Item> RegistryEntry<T> item(String id, Function<Item.Properties, T> constructor) {
        return ITEMS.register(id, (key) -> constructor.apply(((ItemPropertiesExtension) new Item.Properties().setId(key)).knot$tab(ModCreativeTab.TAB.getKey())));
    }
}
