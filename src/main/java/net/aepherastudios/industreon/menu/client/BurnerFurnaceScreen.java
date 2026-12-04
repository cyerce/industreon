package net.aepherastudios.industreon.menu.client;

import net.aepherastudios.industreon.Industreon;
import net.aepherastudios.industreon.menu.custom.BurnerFurnaceMenu;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Inventory;

public class BurnerFurnaceScreen extends AbstractContainerScreen<BurnerFurnaceMenu> {

    private static final ResourceLocation TEXTURE =
            ResourceLocation.fromNamespaceAndPath(Industreon.MOD_ID, "textures/gui/container/burner_furnace.png");

    private static final int ARROW_X = 79;
    private static final int ARROW_Y = 35;
    private static final int ARROW_WIDTH = 24;
    private static final int ARROW_HEIGHT = 17;
    private static final int ARROW_U = 176;
    private static final int ARROW_V = 0;

    public BurnerFurnaceScreen(BurnerFurnaceMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
        this.imageWidth = 176;
        this.imageHeight = 166;
    }

    @Override
    protected void renderBg(GuiGraphics guiGraphics, float partialTick, int mouseX, int mouseY) {
        int x = leftPos;
        int y = topPos;

        guiGraphics.blit(TEXTURE, x, y, 0, 0, imageWidth, imageHeight);

        int arrowPixels = getArrowPixels();
        if (arrowPixels > 0) {
            guiGraphics.blit(TEXTURE, x + ARROW_X, y + ARROW_Y, ARROW_U, ARROW_V, arrowPixels, ARROW_HEIGHT);
        }
    }

    private int getArrowPixels() {
        int totalTime = menu.getCookingTotalTime();
        if (totalTime <= 0) {
            return 0;
        }
        return Mth.clamp(menu.getCookingProgress() * ARROW_WIDTH / totalTime, 0, ARROW_WIDTH);
    }

    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        super.render(guiGraphics, mouseX, mouseY, partialTick);
        renderTooltip(guiGraphics, mouseX, mouseY);
    }
}
