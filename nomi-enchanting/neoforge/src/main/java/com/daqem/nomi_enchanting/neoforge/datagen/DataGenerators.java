package com.daqem.nomi_enchanting.neoforge.datagen;

import com.daqem.nomi_enchanting.NomiEnchanting;
import net.minecraft.core.RegistrySetBuilder;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;

@EventBusSubscriber(modid = NomiEnchanting.MOD_ID)
public class DataGenerators {

    @SubscribeEvent
    public static void gatherServerData(GatherDataEvent.Server event) {
        event.createDatapackRegistryObjects(new RegistrySetBuilder());
        event.createProvider(ModRecipeProvider.Runner::new);
    }

    @SubscribeEvent
    public static void gatherClientData(GatherDataEvent.Client event) {
        var packOutput = event.getGenerator().getPackOutput();
        var lookupProvider = event.getLookupProvider();

        event.addProvider(new ModItemModelProvider(packOutput, lookupProvider));
        event.addProvider(new ModItemOverrideProvider(packOutput, lookupProvider));
    }
}