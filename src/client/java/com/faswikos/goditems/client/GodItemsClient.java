package com.faswikos.goditems.client;

import com.faswikos.goditems.client.screen.ObsidianCraftingScreen;
import com.faswikos.goditems.registry.ModMenuTypes;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.gui.screens.MenuScreens;

public final class GodItemsClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        MenuScreens.register(ModMenuTypes.OBSIDIAN_CRAFTING, ObsidianCraftingScreen::new);
    }
}
