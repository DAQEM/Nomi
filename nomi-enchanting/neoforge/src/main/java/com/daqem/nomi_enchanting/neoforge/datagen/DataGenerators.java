package com.daqem.nomi_enchanting.neoforge.datagen;

import com.daqem.nomi_enchanting.NomiEnchanting;
import net.minecraft.core.RegistrySetBuilder;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;

@EventBusSubscriber(modid = NomiEnchanting.MOD_ID)
public class DataGenerators {

    @SubscribeEvent
    public static void gatherData(GatherDataEvent.Client event) {
        event.createDatapackRegistryObjects(new RegistrySetBuilder());
        event.createProvider(ModRecipeProvider.Runner::new);
    }
}