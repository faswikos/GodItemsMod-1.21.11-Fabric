package com.faswikos.goditems.client.screen;

import com.faswikos.goditems.menu.ObsidianCraftingMenu;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

public final class ObsidianCraftingScreen extends AbstractContainerScreen<ObsidianCraftingMenu> {
    public ObsidianCraftingScreen(ObsidianCraftingMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title);
        this.imageWidth = 176;
        this.imageHeight = 166;
        this.titleLabelX = (this.imageWidth - this.font.width(this.title)) / 2;
    }

    @Override
    protected void renderBg(GuiGraphics graphics, float partialTick, int mouseX, int mouseY) {
        int x = this.leftPos;
        int y = this.topPos;
        graphics.fill(x, y, x + imageWidth, y + imageHeight, 0xFF100D18);
        graphics.fill(x, y, x + imageWidth, y + 2, 0xFF8A42B5);
        graphics.fill(x, y + imageHeight - 2, x + imageWidth, y + imageHeight, 0xFF5B2B7D);
        graphics.fill(x, y, x + 2, y + imageHeight, 0xFF5B2B7D);
        graphics.fill(x + imageWidth - 2, y, x + imageWidth, y + imageHeight, 0xFF5B2B7D);
        graphics.fill(x + 24, y + 11, x + 86, y + 73, 0xFF24182F);
        graphics.fill(x + 116, y + 20, x + 152, y + 56, 0xFF24182F);
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                int sx = x + 29 + col * 18;
                int sy = y + 16 + row * 18;
                graphics.fill(sx, sy, sx + 18, sy + 18, 0xFF09070D);
                graphics.fill(sx + 1, sy + 1, sx + 17, sy + 17, 0xFF30213D);
            }
        }
        graphics.fill(x + 121, y + 25, x + 147, y + 51, 0xFF09070D);
        graphics.fill(x + 122, y + 26, x + 146, y + 50, 0xFF30213D);
        graphics.fill(x + 7, y + 81, x + 169, y + 158, 0xFF191321);
        graphics.fill(x + 7, y + 81, x + 169, y + 82, 0xFF58316F);
    }
}
