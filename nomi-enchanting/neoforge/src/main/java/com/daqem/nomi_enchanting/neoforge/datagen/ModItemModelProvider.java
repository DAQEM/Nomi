package com.daqem.nomi_enchanting.neoforge.datagen;

import com.daqem.nomi_enchanting.NomiEnchanting;
import com.daqem.nomi_enchanting.registry.ModItems;
import com.google.gson.JsonObject;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.CachedOutput;
import net.minecraft.data.DataProvider;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import org.jspecify.annotations.NonNull;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;

public class ModItemModelProvider implements DataProvider {
    private final PackOutput output;
    private final CompletableFuture<HolderLookup.Provider> lookupProvider;

    public ModItemModelProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        this.output = output;
        this.lookupProvider = lookupProvider;
    }

    @Override
    public @NonNull CompletableFuture<?> run(@NonNull CachedOutput cache) {
        return this.lookupProvider.thenCompose(provider -> {
            List<CompletableFuture<?>> futures = new ArrayList<>();

            // 1. Generate base item definitions & models for mod items
            futures.addAll(generateItemWithModel(cache, ModItems.ENCHANTMENT_TEMPLATE.getKey()));
            futures.addAll(generateItemWithModel(cache, ModItems.AEGIS_CORE.getKey()));
            futures.addAll(generateItemWithModel(cache, ModItems.BLADED_CORE.getKey()));
            futures.addAll(generateItemWithModel(cache, ModItems.ENDURING_CORE.getKey()));
            futures.addAll(generateItemWithModel(cache, ModItems.KINETIC_CORE.getKey()));

            // 2. Dynamically generate item definitions & models for all enchantments per level
            var enchantmentRegistry = provider.lookupOrThrow(Registries.ENCHANTMENT);

            enchantmentRegistry.listElements().forEach(enchHolder -> {
                Identifier enchId = enchHolder.key().identifier();
                int minLevel = enchHolder.value().getMinLevel();
                int maxLevel = enchHolder.value().getMaxLevel();

                for (int level = minLevel; level <= maxLevel; level++) {
                    String fileName = enchId.getNamespace() + "_" + enchId.getPath() + "_" + level;

                    // A. Generate Item Definition: assets/nomi_enchanting/items/templates/<fileName>.json
                    JsonObject itemDefJson = new JsonObject();
                    JsonObject modelObj = new JsonObject();
                    modelObj.addProperty("type", "minecraft:model");
                    modelObj.addProperty("model", NomiEnchanting.MOD_ID + ":item/templates/" + fileName);
                    itemDefJson.add("model", modelObj);

                    var itemDefPath = this.output.getOutputFolder(PackOutput.Target.RESOURCE_PACK)
                            .resolve(NomiEnchanting.MOD_ID)
                            .resolve("items/templates")
                            .resolve(fileName + ".json");
                    futures.add(DataProvider.saveStable(cache, itemDefJson, itemDefPath));

                    // B. Generate Model File: assets/nomi_enchanting/models/item/templates/<fileName>.json
                    JsonObject modelJson = new JsonObject();
                    modelJson.addProperty("parent", "minecraft:item/generated");
                    JsonObject textures = new JsonObject();
                    // Texture path: assets/nomi_enchanting/textures/item/templates/<fileName>.png
                    textures.addProperty("layer0", NomiEnchanting.MOD_ID + ":item/templates/" + fileName);
                    modelJson.add("textures", textures);

                    var modelPath = this.output.getOutputFolder(PackOutput.Target.RESOURCE_PACK)
                            .resolve(NomiEnchanting.MOD_ID)
                            .resolve("models/item/templates")
                            .resolve(fileName + ".json");
                    futures.add(DataProvider.saveStable(cache, modelJson, modelPath));
                }
            });

            return CompletableFuture.allOf(futures.toArray(CompletableFuture[]::new));
        });
    }

    private List<CompletableFuture<?>> generateItemWithModel(CachedOutput cache, ResourceKey<?> itemKey) {
        Identifier id = itemKey.identifier();

        // 1. Item Definition (assets/<namespace>/items/<path>.json)
        JsonObject itemDefJson = new JsonObject();
        JsonObject modelObj = new JsonObject();
        modelObj.addProperty("type", "minecraft:model");
        modelObj.addProperty("model", id.getNamespace() + ":item/" + id.getPath());
        itemDefJson.add("model", modelObj);

        var itemDefPath = this.output.getOutputFolder(PackOutput.Target.RESOURCE_PACK)
                .resolve(id.getNamespace())
                .resolve("items")
                .resolve(id.getPath() + ".json");

        // 2. Model File (assets/<namespace>/models/item/<path>.json)
        JsonObject modelJson = new JsonObject();
        modelJson.addProperty("parent", "minecraft:item/generated");
        JsonObject textures = new JsonObject();
        textures.addProperty("layer0", id.getNamespace() + ":item/" + id.getPath());
        modelJson.add("textures", textures);

        var modelPath = this.output.getOutputFolder(PackOutput.Target.RESOURCE_PACK)
                .resolve(id.getNamespace())
                .resolve("models/item")
                .resolve(id.getPath() + ".json");

        return List.of(
                DataProvider.saveStable(cache, itemDefJson, itemDefPath),
                DataProvider.saveStable(cache, modelJson, modelPath)
        );
    }

    @Override
    public @NonNull String getName() {
        return "Nomi Enchanting Item Definitions & Models";
    }
}