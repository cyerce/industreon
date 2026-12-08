package net.aepherastudios.industreon.menu.client;

import com.mojang.blaze3d.systems.RenderSystem;
import net.aepherastudios.industreon.Industreon;
import net.aepherastudios.industreon.menu.custom.BilletForgeMenu;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Inventory;

public class BilletForgeScreen extends AbstractContainerScreen<BilletForgeMenu> {

    private static final ResourceLocation TEXTURE =
            ResourceLocation.fromNamespaceAndPath(Industreon.MOD_ID, "textures/gui/container/billet_forge.png");

    private static final int FLAME_X = 56;
    private static final int FLAME_Y = 36;
    private static final int FLAME_WIDTH = 14;
    private static final int FLAME_HEIGHT = 14;
    private static final int FLAME_U = 176;
    private static final int FLAME_V = 0;

    private static final int SIZE_BORDER_U = 176;
    private static final int SIZE_BORDER_V = 30;
    private static final int SIZE_BORDER_WIDTH = 20;
    private static final int SIZE_BORDER_HEIGHT = 20;

    private static final int SIZE_BUTTON_X = 147;
    private static final int SIZE_BUTTON_Y_SMALL = 16;
    private static final int SIZE_BUTTON_Y_MEDIUM = 35;
    private static final int SIZE_BUTTON_Y_LARGE = 54;
    private static final int SIZE_BUTTON_WIDTH = 16;
    private static final int SIZE_BUTTON_HEIGHT = 16;

    public BilletForgeScreen(BilletForgeMenu pMenu, Inventory pPlayerInventory, Component pTitle) {
        super(pMenu, pPlayerInventory, pTitle);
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
        renderSelectedSize(guiGraphics, x, y);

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

    private void renderSelectedSize(GuiGraphics guiGraphics, int x, int y) {
        int buttonX;
        int buttonY;

        switch (menu.getBilletSize()) {
            case SMALL -> {
                buttonX = SIZE_BUTTON_X - 2;
                buttonY = SIZE_BUTTON_Y_SMALL - 2;
            }
            case MEDIUM -> {
                buttonX = SIZE_BUTTON_X - 2;
                buttonY = SIZE_BUTTON_Y_MEDIUM - 2;
            }
            case LARGE -> {
                buttonX = SIZE_BUTTON_X - 2;
                buttonY = SIZE_BUTTON_Y_LARGE - 2;
            }
            default -> {
                return;
            }
        }

        guiGraphics.blit(
                TEXTURE,
                x + buttonX, y + buttonY,
                SIZE_BORDER_U, SIZE_BORDER_V,
                SIZE_BORDER_WIDTH, SIZE_BORDER_HEIGHT
        );
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (button == 0) {
            int x = (int) mouseX - leftPos;
            int y = (int) mouseY - topPos;

            if (x >= SIZE_BUTTON_X && x < SIZE_BUTTON_X + SIZE_BUTTON_WIDTH) {
                int buttonId = -1;

                if (y >= SIZE_BUTTON_Y_SMALL && y < SIZE_BUTTON_Y_SMALL + SIZE_BUTTON_HEIGHT) {
                    buttonId = 0;
                } else if (y >= SIZE_BUTTON_Y_MEDIUM && y < SIZE_BUTTON_Y_MEDIUM + SIZE_BUTTON_HEIGHT) {
                    buttonId = 1;
                } else if (y >= SIZE_BUTTON_Y_LARGE && y < SIZE_BUTTON_Y_LARGE + SIZE_BUTTON_HEIGHT) {
                    buttonId = 2;
                }

                if (buttonId != -1) {
                    minecraft.gameMode.handleInventoryButtonClick(menu.containerId, buttonId);
                    return true;
                }
            }
        }

        return super.mouseClicked(mouseX, mouseY, button);
    }
}
