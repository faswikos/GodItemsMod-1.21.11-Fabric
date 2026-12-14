package com.faswikos.goditems.registry;

import com.faswikos.goditems.GodItemsMod;
import com.faswikos.goditems.menu.ObsidianCraftingMenu;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.flag.FeatureFlagSet;
import net.minecraft.world.inventory.MenuType;

public final class ModMenuTypes {
    private ModMenuTypes() {}

    public static final MenuType<ObsidianCraftingMenu> OBSIDIAN_CRAFTING = Registry.register(
            BuiltInRegistries.MENU,
            Identifier.fromNamespaceAndPath(GodItemsMod.MOD_ID, "obsidian_crafting"),
            new MenuType<>(ObsidianCraftingMenu::new, FeatureFlagSet.of())
    );

    public static void initialize() {}
}
