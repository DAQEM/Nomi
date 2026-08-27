package com.daqem.nomi_enchanting.neoforge.datagen;

import com.daqem.nomi_enchanting.NomiEnchanting;
import net.minecraft.core.RegistrySetBuilder;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import org.slf4j.LoggerFactory;

@EventBusSubscriber(modid = NomiEnchanting.MOD_ID)
public class DataGenerators {

    @SubscribeEvent
    public static void gatherData(GatherDataEvent.Server event) {
        LoggerFactory.getLogger(DataGenerators.class).info("Generating data for NomiEnchanting NeoForge");
        event.createDatapackRegistryObjects(new RegistrySetBuilder());
        event.createProvider(ModRecipeProvider.Runner::new);
    }
}