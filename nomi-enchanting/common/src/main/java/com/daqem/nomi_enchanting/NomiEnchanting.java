package com.daqem.nomi_enchanting;

import com.daqem.knot.Knot;
import com.daqem.nomi_enchanting.registry.ModTabPopulator;
import com.daqem.nomi_enchanting.registry.ModCreativeTab;
import com.daqem.nomi_enchanting.registry.ModEnchantmentComponents;
import com.daqem.nomi_enchanting.registry.ModItems;

public class NomiEnchanting {
    public static final String MOD_ID = "nomi_enchanting";
    public static final Knot API = new Knot(MOD_ID);

    public static void init() {
        ModCreativeTab.TABS.register();
        ModItems.ITEMS.register();
        ModEnchantmentComponents.COMPONENTS.register();
        ModTabPopulator.populate();
    }
}
