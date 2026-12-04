package net.aepherastudios.industreon.menu.client;

import net.aepherastudios.industreon.Industreon;
import net.aepherastudios.industreon.menu.custom.FireBoxMenu;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.level.block.Blocks;

public class FireBoxScreen extends AbstractContainerScreen<FireBoxMenu> {

    private static final ResourceLocation TEXTURE =
            ResourceLocation.fromNamespaceAndPath(Industreon.MOD_ID, "textures/gui/container/fire_box.png");

    private static final int FLAME_X = 81;
    private static final int FLAME_Y = 29;
    private static final int FLAME_WIDTH = 14;
    private static final int FLAME_HEIGHT = 14;
    private static final int FLAME_U = 176;
    private static final int FLAME_V = 0;

    public FireBoxScreen(FireBoxMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
        this.imageWidth = 176;
        this.imageHeight = 166;
    }

    @Override
    protected void renderBg(GuiGraphics guiGraphics, float partialTick, int mouseX, int mouseY) {
        int x = leftPos;
        int y = topPos;

        guiGraphics.blit(TEXTURE, x, y, 0, 0, imageWidth, imageHeight);

        if (menu.isLit()) {
            int flamePixels = getFlamePixels();
            guiGraphics.blit(
                    TEXTURE,
                    x + FLAME_X, y + FLAME_Y + (FLAME_HEIGHT - flamePixels),
                    FLAME_U, FLAME_V + (FLAME_HEIGHT - flamePixels),
                    FLAME_WIDTH, flamePixels
            );
        }
    }

    private int getFlamePixels() {
        int litDuration = menu.getLitDuration();
        if (litDuration <= 0) {
            return 0;
        }
        return Math.max(1, Mth.ceil((float) menu.getLitTime() / litDuration * FLAME_HEIGHT));
    }

    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        super.render(guiGraphics, mouseX, mouseY, partialTick);
        renderTooltip(guiGraphics, mouseX, mouseY);
    }
}
