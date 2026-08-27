package com.daqem.nomi_enchanting.neoforge.datagen;

import com.daqem.knot.neoforge.registry.recipe.NeoForgeKnotComponentsIngredient;
import com.daqem.nomi_enchanting.registry.ModItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponentPatch;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import org.jspecify.annotations.NonNull;

import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends RecipeProvider {

    protected ModRecipeProvider(HolderLookup.Provider registries, RecipeOutput output) {
        super(registries, output);
    }

    @Override
    protected void buildRecipes() {
        var itemLookup = registries.lookupOrThrow(Registries.ITEM);

        buildCoreRecipes(itemLookup);
        buildEfficiencyRecipes(itemLookup);
        buildMendingRecipes(itemLookup);
        buildProtectionRecipes(itemLookup);
        buildSharpnessRecipes(itemLookup);
        buildUnbreakingRecipes(itemLookup);
    }

    private void buildCoreRecipes(HolderLookup.RegistryLookup<Item> itemLookup) {
        ShapedRecipeBuilder.shaped(itemLookup, RecipeCategory.MISC, ModItems.AEGIS_CORE.get())
                .pattern(" L ")
                .pattern("LIL")
                .pattern(" L ")
                .define('L', Items.LEATHER)
                .define('I', Items.IRON_BLOCK)
                .unlockedBy("has_iron_block", has(Items.IRON_BLOCK))
                .save(output, "nomi_enchanting:cores/aegis_core");

        ShapedRecipeBuilder.shaped(itemLookup, RecipeCategory.MISC, ModItems.BLADED_CORE.get())
                .pattern(" I ")
                .pattern("IQI")
                .pattern(" I ")
                .define('I', Items.IRON_INGOT)
                .define('Q', Items.QUARTZ)
                .unlockedBy("has_quartz", has(Items.QUARTZ))
                .save(output, "nomi_enchanting:cores/bladed_core");

        ShapedRecipeBuilder.shaped(itemLookup, RecipeCategory.MISC, ModItems.ENDURING_CORE.get())
                .pattern(" O ")
                .pattern("ODO")
                .pattern(" O ")
                .define('O', Items.OBSIDIAN)
                .define('D', Items.DIAMOND)
                .unlockedBy("has_diamond", has(Items.DIAMOND))
                .save(output, "nomi_enchanting:cores/enduring_core");

        ShapedRecipeBuilder.shaped(itemLookup, RecipeCategory.MISC, ModItems.KINETIC_CORE.get())
                .pattern(" R ")
                .pattern("RGR")
                .pattern(" R ")
                .define('R', Items.REDSTONE)
                .define('G', Items.GOLD_INGOT)
                .unlockedBy("has_gold", has(Items.GOLD_INGOT))
                .save(output, "nomi_enchanting:cores/kinetic_core");
    }

    private void buildEfficiencyRecipes(HolderLookup.RegistryLookup<Item> itemLookup) {
        ShapedRecipeBuilder.shaped(itemLookup, RecipeCategory.MISC, getTemplateWithEnchantment(Enchantments.EFFICIENCY, 1))
                .pattern(" R ")
                .pattern("RCR")
                .pattern(" R ")
                .define('R', Items.REDSTONE_BLOCK)
                .define('C', ModItems.KINETIC_CORE.get())
                .unlockedBy("has_kinetic_core", has(ModItems.KINETIC_CORE.get()))
                .save(output, "nomi_enchanting:templates/efficiency_1");

        ShapedRecipeBuilder.shaped(itemLookup, RecipeCategory.MISC, getTemplateWithEnchantment(Enchantments.EFFICIENCY, 2))
                .pattern(" S ")
                .pattern("GPG")
                .pattern(" S ")
                .define('S', Items.SLIME_BALL)
                .define('G', Items.GOLD_INGOT)
                .define('P', getTemplateIngredient(Enchantments.EFFICIENCY, 1))
                .unlockedBy("has_efficiency_1", has(ModItems.ENCHANTMENT_TEMPLATE.get()))
                .save(output, "nomi_enchanting:templates/efficiency_2");

        ShapedRecipeBuilder.shaped(itemLookup, RecipeCategory.MISC, getTemplateWithEnchantment(Enchantments.EFFICIENCY, 3))
                .pattern(" A ")
                .pattern("LPL")
                .pattern(" A ")
                .define('A', Items.AMETHYST_SHARD)
                .define('L', Items.LAPIS_LAZULI)
                .define('P', getTemplateIngredient(Enchantments.EFFICIENCY, 2))
                .unlockedBy("has_efficiency_2", has(ModItems.ENCHANTMENT_TEMPLATE.get()))
                .save(output, "nomi_enchanting:templates/efficiency_3");

        ShapedRecipeBuilder.shaped(itemLookup, RecipeCategory.MISC, getTemplateWithEnchantment(Enchantments.EFFICIENCY, 4))
                .pattern(" D ")
                .pattern("HPH")
                .pattern(" D ")
                .define('D', Items.DIAMOND)
                .define('H', Items.HONEYCOMB)
                .define('P', getTemplateIngredient(Enchantments.EFFICIENCY, 3))
                .unlockedBy("has_efficiency_3", has(ModItems.ENCHANTMENT_TEMPLATE.get()))
                .save(output, "nomi_enchanting:templates/efficiency_4");

        ShapedRecipeBuilder.shaped(itemLookup, RecipeCategory.MISC, getTemplateWithEnchantment(Enchantments.EFFICIENCY, 5))
                .pattern(" E ")
                .pattern("NPN")
                .pattern(" E ")
                .define('E', Items.ECHO_SHARD)
                .define('N', Items.NETHERITE_SCRAP)
                .define('P', getTemplateIngredient(Enchantments.EFFICIENCY, 4))
                .unlockedBy("has_efficiency_4", has(ModItems.ENCHANTMENT_TEMPLATE.get()))
                .save(output, "nomi_enchanting:templates/efficiency_5");
    }

    private void buildMendingRecipes(HolderLookup.RegistryLookup<Item> itemLookup) {
        ShapedRecipeBuilder.shaped(itemLookup, RecipeCategory.MISC, getTemplateWithEnchantment(Enchantments.MENDING, 1))
                .pattern(" N ")
                .pattern("ECE")
                .pattern(" N ")
                .define('N', Items.NETHER_STAR)
                .define('E', Items.ECHO_SHARD)
                .define('C', ModItems.ENDURING_CORE.get())
                .unlockedBy("has_enduring_core", has(ModItems.ENDURING_CORE.get()))
                .save(output, "nomi_enchanting:templates/mending");
    }

    private void buildProtectionRecipes(HolderLookup.RegistryLookup<Item> itemLookup) {
        ShapedRecipeBuilder.shaped(itemLookup, RecipeCategory.MISC, getTemplateWithEnchantment(Enchantments.PROTECTION, 1))
                .pattern(" L ")
                .pattern("LCL")
                .pattern(" L ")
                .define('L', Items.LEATHER)
                .define('C', ModItems.AEGIS_CORE.get())
                .unlockedBy("has_aegis_core", has(ModItems.AEGIS_CORE.get()))
                .save(output, "nomi_enchanting:templates/protection_1");

        ShapedRecipeBuilder.shaped(itemLookup, RecipeCategory.MISC, getTemplateWithEnchantment(Enchantments.PROTECTION, 2))
                .pattern(" B ")
                .pattern("IPI")
                .pattern(" B ")
                .define('B', Items.BRICK)
                .define('I', Items.IRON_INGOT)
                .define('P', getTemplateIngredient(Enchantments.PROTECTION, 1))
                .unlockedBy("has_protection_1", has(ModItems.ENCHANTMENT_TEMPLATE.get()))
                .save(output, "nomi_enchanting:templates/protection_2");

        ShapedRecipeBuilder.shaped(itemLookup, RecipeCategory.MISC, getTemplateWithEnchantment(Enchantments.PROTECTION, 3))
                .pattern(" O ")
                .pattern("SPS")
                .pattern(" O ")
                .define('O', Items.OBSIDIAN)
                .define('S', Items.TURTLE_SCUTE)
                .define('P', getTemplateIngredient(Enchantments.PROTECTION, 2))
                .unlockedBy("has_protection_2", has(ModItems.ENCHANTMENT_TEMPLATE.get()))
                .save(output, "nomi_enchanting:templates/protection_3");

        ShapedRecipeBuilder.shaped(itemLookup, RecipeCategory.MISC, getTemplateWithEnchantment(Enchantments.PROTECTION, 4))
                .pattern(" M ")
                .pattern("DPD")
                .pattern(" M ")
                .define('M', Items.PHANTOM_MEMBRANE)
                .define('D', Items.DIAMOND)
                .define('P', getTemplateIngredient(Enchantments.PROTECTION, 3))
                .unlockedBy("has_protection_3", has(ModItems.ENCHANTMENT_TEMPLATE.get()))
                .save(output, "nomi_enchanting:templates/protection_4");

        ShapedRecipeBuilder.shaped(itemLookup, RecipeCategory.MISC, getTemplateWithEnchantment(Enchantments.PROTECTION, 5))
                .pattern(" S ")
                .pattern("NPN")
                .pattern(" S ")
                .define('S', Items.SHULKER_SHELL)
                .define('N', Items.NETHERITE_SCRAP)
                .define('P', getTemplateIngredient(Enchantments.PROTECTION, 4))
                .unlockedBy("has_protection_4", has(ModItems.ENCHANTMENT_TEMPLATE.get()))
                .save(output, "nomi_enchanting:templates/protection_5");
    }

    private void buildSharpnessRecipes(HolderLookup.RegistryLookup<Item> itemLookup) {
        ShapedRecipeBuilder.shaped(itemLookup, RecipeCategory.MISC, getTemplateWithEnchantment(Enchantments.SHARPNESS, 1))
                .pattern(" F ")
                .pattern("FCF")
                .pattern(" F ")
                .define('F', Items.FLINT)
                .define('C', ModItems.BLADED_CORE.get())
                .unlockedBy("has_bladed_core", has(ModItems.BLADED_CORE.get()))
                .save(output, "nomi_enchanting:templates/sharpness_1");

        ShapedRecipeBuilder.shaped(itemLookup, RecipeCategory.MISC, getTemplateWithEnchantment(Enchantments.SHARPNESS, 2))
                .pattern(" B ")
                .pattern("IPI")
                .pattern(" B ")
                .define('B', Items.BLAZE_POWDER)
                .define('I', Items.IRON_INGOT)
                .define('P', getTemplateIngredient(Enchantments.SHARPNESS, 1))
                .unlockedBy("has_sharpness_1", has(ModItems.ENCHANTMENT_TEMPLATE.get()))
                .save(output, "nomi_enchanting:templates/sharpness_2");

        ShapedRecipeBuilder.shaped(itemLookup, RecipeCategory.MISC, getTemplateWithEnchantment(Enchantments.SHARPNESS, 3))
                .pattern(" M ")
                .pattern("QPQ")
                .pattern(" M ")
                .define('M', Items.MAGMA_CREAM)
                .define('Q', Items.QUARTZ_BLOCK)
                .define('P', getTemplateIngredient(Enchantments.SHARPNESS, 2))
                .unlockedBy("has_sharpness_2", has(ModItems.ENCHANTMENT_TEMPLATE.get()))
                .save(output, "nomi_enchanting:templates/sharpness_3");

        ShapedRecipeBuilder.shaped(itemLookup, RecipeCategory.MISC, getTemplateWithEnchantment(Enchantments.SHARPNESS, 4))
                .pattern(" O ")
                .pattern("DPD")
                .pattern(" O ")
                .define('O', Items.OBSIDIAN)
                .define('D', Items.DIAMOND)
                .define('P', getTemplateIngredient(Enchantments.SHARPNESS, 3))
                .unlockedBy("has_sharpness_3", has(ModItems.ENCHANTMENT_TEMPLATE.get()))
                .save(output, "nomi_enchanting:templates/sharpness_4");

        ShapedRecipeBuilder.shaped(itemLookup, RecipeCategory.MISC, getTemplateWithEnchantment(Enchantments.SHARPNESS, 5))
                .pattern(" W ")
                .pattern("NPN")
                .pattern(" W ")
                .define('W', Items.WITHER_ROSE)
                .define('N', Items.NETHERITE_SCRAP)
                .define('P', getTemplateIngredient(Enchantments.SHARPNESS, 4))
                .unlockedBy("has_sharpness_4", has(ModItems.ENCHANTMENT_TEMPLATE.get()))
                .save(output, "nomi_enchanting:templates/sharpness_5");
    }

    private void buildUnbreakingRecipes(HolderLookup.RegistryLookup<Item> itemLookup) {
        ShapedRecipeBuilder.shaped(itemLookup, RecipeCategory.MISC, getTemplateWithEnchantment(Enchantments.UNBREAKING, 1))
                .pattern(" S ")
                .pattern("ICI")
                .pattern(" S ")
                .define('S', Items.SLIME_BALL)
                .define('I', Items.IRON_INGOT)
                .define('C', ModItems.ENDURING_CORE.get())
                .unlockedBy("has_enduring_core", has(ModItems.ENDURING_CORE.get()))
                .save(output, "nomi_enchanting:templates/unbreaking_1");

        ShapedRecipeBuilder.shaped(itemLookup, RecipeCategory.MISC, getTemplateWithEnchantment(Enchantments.UNBREAKING, 2))
                .pattern(" G ")
                .pattern("OPO")
                .pattern(" G ")
                .define('G', Items.GOLD_BLOCK)
                .define('O', Items.OBSIDIAN)
                .define('P', getTemplateIngredient(Enchantments.UNBREAKING, 1))
                .unlockedBy("has_unbreaking_1", has(ModItems.ENCHANTMENT_TEMPLATE.get()))
                .save(output, "nomi_enchanting:templates/unbreaking_2");

        ShapedRecipeBuilder.shaped(itemLookup, RecipeCategory.MISC, getTemplateWithEnchantment(Enchantments.UNBREAKING, 3))
                .pattern(" C ")
                .pattern("DPD")
                .pattern(" C ")
                .define('C', Items.CRYING_OBSIDIAN)
                .define('D', Items.DIAMOND_BLOCK)
                .define('P', getTemplateIngredient(Enchantments.UNBREAKING, 2))
                .unlockedBy("has_unbreaking_2", has(ModItems.ENCHANTMENT_TEMPLATE.get()))
                .save(output, "nomi_enchanting:templates/unbreaking_3");
    }

    private ItemStackTemplate getTemplateWithEnchantment(ResourceKey<Enchantment> enchantmentKey, int level) {
        var enchantmentsLookup = registries.lookupOrThrow(Registries.ENCHANTMENT);
        var enchantmentHolder = enchantmentsLookup.getOrThrow(enchantmentKey);
        ItemEnchantments.Mutable enchantments = new ItemEnchantments.Mutable(ItemEnchantments.EMPTY);
        enchantments.set(enchantmentHolder, level);

        return new ItemStackTemplate(ModItems.ENCHANTMENT_TEMPLATE.get(), 1, DataComponentPatch.builder().set(DataComponents.STORED_ENCHANTMENTS, enchantments.toImmutable()).build());
    }

    private Ingredient getTemplateIngredient(ResourceKey<Enchantment> enchantmentKey, int level) {
        var enchantmentsLookup = registries.lookupOrThrow(Registries.ENCHANTMENT);
        var enchantmentHolder = enchantmentsLookup.getOrThrow(enchantmentKey);
        ItemEnchantments.Mutable enchantments = new ItemEnchantments.Mutable(ItemEnchantments.EMPTY);
        enchantments.set(enchantmentHolder, level);

        DataComponentPatch patch = DataComponentPatch.builder()
                .set(DataComponents.STORED_ENCHANTMENTS, enchantments.toImmutable())
                .build();

        return NeoForgeKnotComponentsIngredient.of(ModItems.ENCHANTMENT_TEMPLATE.get(), patch);
    }

    public static class Runner extends RecipeProvider.Runner {

        public Runner(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
            super(output, lookupProvider);
        }

        @Override
        protected @NonNull RecipeProvider createRecipeProvider(HolderLookup.@NonNull Provider provider, @NonNull RecipeOutput output) {
            return new ModRecipeProvider(provider, output);
        }

        @Override
        public @NonNull String getName() {
            return "Nomi Enchanting Recipes";
        }
    }
}