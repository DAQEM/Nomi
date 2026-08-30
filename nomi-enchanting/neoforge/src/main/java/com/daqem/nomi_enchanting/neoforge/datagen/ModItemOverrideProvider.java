package com.daqem.nomi_enchanting.neoforge.datagen;

import com.daqem.knot.api.client.render.item.ItemOverride;
import com.daqem.knot.api.client.render.item.condition.StoredEnchantmentCondition;
import com.daqem.nomi_enchanting.NomiEnchanting;
import com.daqem.nomi_enchanting.registry.ModItems;
import com.mojang.serialization.JsonOps;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.CachedOutput;
import net.minecraft.data.DataProvider;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;
import org.jspecify.annotations.NonNull;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.atomic.AtomicInteger;

public class ModItemOverrideProvider implements DataProvider {
    private final PackOutput output;
    private final CompletableFuture<HolderLookup.Provider> lookupProvider;

    public ModItemOverrideProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        this.output = output;
        this.lookupProvider = lookupProvider;
    }

    @Override
    public @NonNull CompletableFuture<?> run(@NonNull CachedOutput cache) {
        return this.lookupProvider.thenCompose(provider -> {
            List<CompletableFuture<?>> futures = new ArrayList<>();
            var enchantmentRegistry = provider.lookupOrThrow(Registries.ENCHANTMENT);
            var itemRegistry = provider.lookupOrThrow(Registries.ITEM);

            var templateItemHolder = itemRegistry.getOrThrow(ModItems.ENCHANTMENT_TEMPLATE.getKey());

            enchantmentRegistry.listElements().forEach(enchHolder -> {
                Identifier enchId = enchHolder.key().identifier();
                int minLevel = enchHolder.value().getMinLevel();
                int maxLevel = enchHolder.value().getMaxLevel();

                for (int level = minLevel; level <= maxLevel; level++) {
                    String fileName = enchId.getNamespace() + "_" + enchId.getPath() + "_" + level;
                    AtomicInteger atomicLevel = new AtomicInteger(level);

                    // Resolves to assets/nomi_enchanting/items/templates/<fileName>.json
                    Identifier modelId = Identifier.fromNamespaceAndPath(
                            NomiEnchanting.MOD_ID, "templates/" + fileName);

                    // Exact match on the specific level
                    ItemOverride override = new ItemOverride(
                            List.of(templateItemHolder),
                            modelId,
                            List.of(new StoredEnchantmentCondition(enchHolder.key(), level, level)),
                            level // Higher levels get higher priority
                    );

                    var jsonResult = ItemOverride.CODEC.encodeStart(provider.createSerializationContext(JsonOps.INSTANCE), override);
                    jsonResult.ifSuccess(json -> {
                        var path = this.output.getOutputFolder(PackOutput.Target.RESOURCE_PACK)
                                .resolve(NomiEnchanting.MOD_ID)
                                .resolve("knot/item_overrides")
                                .resolve(fileName + ".json");
                        futures.add(DataProvider.saveStable(cache, json, path));
                    }).ifError(error -> {
                        NomiEnchanting.API.error("Failed to generate item override for " + enchId + " level " + atomicLevel + ": " + error.message());
                    });
                }
            });

            return CompletableFuture.allOf(futures.toArray(CompletableFuture[]::new));
        });
    }

    @Override
    public @NonNull String getName() {
        return "Nomi Enchanting Knot Item Overrides";
    }
}