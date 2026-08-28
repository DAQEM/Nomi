package com.daqem.nomi_enchanting;

import com.daqem.knot.Knot;
import com.daqem.knot.events.EventsService;
import com.daqem.nomi_enchanting.registry.ModCreativeTab;
import com.daqem.nomi_enchanting.registry.ModEnchantmentComponents;
import com.daqem.nomi_enchanting.registry.ModItems;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentHelper;

public class NomiEnchanting {
    public static final String MOD_ID = "nomi_enchanting";
    public static final Knot API = new Knot(MOD_ID);

    public static void init() {
        ModCreativeTab.TABS.register();
        ModItems.ITEMS.register();
        ModEnchantmentComponents.COMPONENTS.register();
    }
}
