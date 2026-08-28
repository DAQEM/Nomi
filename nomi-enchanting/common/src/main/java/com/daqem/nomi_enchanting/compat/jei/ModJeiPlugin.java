package com.daqem.nomi_enchanting.compat.jei;

import com.daqem.nomi_enchanting.NomiEnchanting;
import com.daqem.nomi_enchanting.registry.ModItems;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.registration.ISubtypeRegistration;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.Identifier;
import org.jspecify.annotations.NonNull;

@JeiPlugin
public class ModJeiPlugin implements IModPlugin {

    @Override
    public @NonNull Identifier getPluginUid() {
        return NomiEnchanting.API.getId("jei_plugin");
    }

    @Override
    public void registerItemSubtypes(ISubtypeRegistration registration) {
        registration.registerFromDataComponentTypes(
                ModItems.ENCHANTMENT_TEMPLATE.get(),
                DataComponents.STORED_ENCHANTMENTS
        );
    }
}