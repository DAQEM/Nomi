package com.daqem.nomi_enchanting.fabric;

import com.daqem.nomi_enchanting.NomiEnchanting;
import net.fabricmc.api.ModInitializer;

public class NomiEnchantingFabric implements ModInitializer {

    @Override
    public void onInitialize() {
        NomiEnchanting.init();
    }
}
