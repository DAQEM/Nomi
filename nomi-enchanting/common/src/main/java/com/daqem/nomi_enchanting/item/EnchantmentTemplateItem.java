package com.daqem.nomi_enchanting.item;

import com.daqem.nomi_enchanting.NomiEnchanting;
import com.daqem.nomi_enchanting.util.EnchantingHelper;
import net.minecraft.ChatFormatting;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Util;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import org.jspecify.annotations.NonNull;

import java.util.function.Consumer;

public class EnchantmentTemplateItem extends Item {
    private static final ChatFormatting TITLE_FORMAT = ChatFormatting.GRAY;
    private static final ChatFormatting DESCRIPTION_FORMAT = ChatFormatting.BLUE;

    private static final Component INGREDIENTS_TITLE = Component.translatable(
            Util.makeDescriptionId("item", Identifier.withDefaultNamespace("smithing_template.ingredients"))
    ).withStyle(TITLE_FORMAT);

    private static final Component APPLIES_TO_TITLE = Component.translatable(
            Util.makeDescriptionId("item", Identifier.withDefaultNamespace("smithing_template.applies_to"))
    ).withStyle(TITLE_FORMAT);

    private static final Component ENCHANTMENT_TEMPLATE_SUFFIX = Component.translatable(
            Util.makeDescriptionId("item", NomiEnchanting.API.getId("enchantment_template"))
    ).withStyle(TITLE_FORMAT);

    public EnchantmentTemplateItem(Properties properties) {
        super(properties);
    }

    @Override
    public @NonNull Component getName(ItemStack stack) {
        ItemEnchantments enchantments = stack.getOrDefault(DataComponents.STORED_ENCHANTMENTS, ItemEnchantments.EMPTY);

        if (!enchantments.isEmpty()) {
            var entry = enchantments.entrySet().iterator().next();
            Holder<Enchantment> enchantment = entry.getKey();
            int level = entry.getIntValue();

            ChatFormatting color = EnchantingHelper.getRarityColor(enchantment, level);
            return super.getName(stack).copy().withStyle(color);
        }

        return super.getName(stack);
    }

    @SuppressWarnings("deprecation")
    @Override
    public void appendHoverText(ItemStack itemStack, Item.@NonNull TooltipContext context, @NonNull TooltipDisplay display, Consumer<Component> builder, @NonNull TooltipFlag tooltipFlag) {
        // Title
        builder.accept(ENCHANTMENT_TEMPLATE_SUFFIX);
        builder.accept(CommonComponents.EMPTY);

        // Applies To Section
        builder.accept(APPLIES_TO_TITLE);
        ItemEnchantments enchantments = itemStack.getOrDefault(DataComponents.STORED_ENCHANTMENTS, ItemEnchantments.EMPTY);

        if (!enchantments.isEmpty()) {
            Holder<Enchantment> enchantment = enchantments.keySet().iterator().next();
            Component appliesToGeneric = NomiEnchanting.API.translatable("enchantment_template.applies_to.generic").withStyle(DESCRIPTION_FORMAT);

            try {
                var supportedItems = enchantment.value().definition().supportedItems();

                supportedItems.unwrap().ifLeft(tagKey -> {
                    String path = tagKey.location().getPath().replace('/', '_');
                    Component tagComponent = NomiEnchanting.API.translatable("enchantment_template.applies_to." + path).withStyle(DESCRIPTION_FORMAT);
                    builder.accept(CommonComponents.space().append(tagComponent));
                }).ifRight(list -> {
                    if (list.size() == 1) {
                        builder.accept(CommonComponents.space().append(list.getFirst().value().getDefaultInstance().getDisplayName().copy().withStyle(DESCRIPTION_FORMAT)));
                    } else {
                        builder.accept(CommonComponents.space().append(appliesToGeneric));
                    }
                });
            } catch (Exception e) {
                builder.accept(CommonComponents.space().append(appliesToGeneric));
            }

            builder.accept(INGREDIENTS_TITLE);
            int level = enchantments.getLevel(enchantment);
            int lapisCost = EnchantingHelper.getLapisCost(enchantment, level);

            Component lapis = Component.translatable(Util.makeDescriptionId("item", Identifier.withDefaultNamespace("lapis_lazuli"))).withStyle(DESCRIPTION_FORMAT);
            Component costText = Component.literal(lapisCost + "x ").append(lapis).withStyle(DESCRIPTION_FORMAT);

            builder.accept(CommonComponents.space().append(costText));

        } else {
            builder.accept(CommonComponents.space().append(Component.literal("None").withStyle(DESCRIPTION_FORMAT)));

            builder.accept(INGREDIENTS_TITLE);
            Component lapis = Component.translatable(Util.makeDescriptionId("item", Identifier.withDefaultNamespace("lapis_lazuli"))).withStyle(DESCRIPTION_FORMAT);
            builder.accept(CommonComponents.space().append(lapis));
        }
    }
}