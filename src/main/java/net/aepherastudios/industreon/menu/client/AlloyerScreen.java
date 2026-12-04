package net.aepherastudios.industreon.menu.client;

import com.mojang.blaze3d.systems.RenderSystem;
import net.aepherastudios.industreon.Industreon;
import net.aepherastudios.industreon.menu.custom.AlloyerMenu;
import net.aepherastudios.industreon.menu.custom.BurnerMenu;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Inventory;

public class AlloyerScreen extends AbstractContainerScreen<AlloyerMenu> {

    private static final ResourceLocation TEXTURE =
            ResourceLocation.fromNamespaceAndPath(Industreon.MOD_ID, "textures/gui/container/alloyer.png");

    private static final int FLAME_X = 39;
    private static final int FLAME_Y = 36;
    private static final int FLAME_WIDTH = 14;
    private static final int FLAME_HEIGHT = 14;
    private static final int FLAME_U = 176;
    private static final int FLAME_V = 0;

    public AlloyerScreen(AlloyerMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
    }

    @Override
    protected void init() {
        super.init();
    }

    @Override
    protected void renderBg(GuiGraphics guiGraphics, float partialTick, int mouseX, int mouseY) {
        int x = leftPos;
        int y = topPos;

        RenderSystem.setShader(GameRenderer::getPositionTexShader);
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        RenderSystem.setShaderTexture(0, TEXTURE);

        guiGraphics.blit(TEXTURE, x, y, 0, 0, imageWidth, imageHeight);

        renderProgressArrow(guiGraphics, x, y);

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

    private void renderProgressArrow(GuiGraphics guiGraphics, int x, int y) {
        if (menu.isCrafting()) {
            guiGraphics.blit(TEXTURE, x + 79, y + 35, 176, 14, menu.getScaledProgress(), 16);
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
