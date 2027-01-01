package net.aepherastudios.industreon.menu.client;

import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.systems.RenderSystem;
import net.aepherastudios.industreon.Industreon;
import net.aepherastudios.industreon.menu.custom.FluidTankControllerMenu;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;
import net.neoforged.neoforge.client.extensions.common.IClientFluidTypeExtensions;
import net.neoforged.neoforge.fluids.FluidStack;

import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

public class FluidTankControllerScreen extends AbstractContainerScreen<FluidTankControllerMenu> {
    private static final ResourceLocation TEXTURE =
            ResourceLocation.fromNamespaceAndPath(Industreon.MOD_ID, "textures/gui/container/fluid_tank_controller.png");

    private static final int METER_X = 64;
    private static final int METER_Y = 13;
    private static final int METER_WIDTH = 50;
    private static final int METER_HEIGHT = 60;

    public FluidTankControllerScreen(FluidTankControllerMenu pMenu, Inventory pPlayerInventory, Component pTitle) {
        super(pMenu, pPlayerInventory, pTitle);
    }

    @Override
    protected void init() {
        super.init();
    }

    @Override
    protected void renderBg(GuiGraphics guiGraphics, float pPartialTick, int pMouseX, int pMouseY) {
        RenderSystem.setShader(GameRenderer::getPositionTexShader);
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        RenderSystem.setShaderTexture(0, TEXTURE);
        int x = (width - imageWidth) / 2;
        int y = (height - imageHeight) / 2;

        guiGraphics.blit(TEXTURE, x, y, 0, 0, imageWidth, imageHeight);

        renderFluidMeter(guiGraphics, x, y);
    }

    private void renderFluidMeter(GuiGraphics guiGraphics, int x, int y) {
        FluidStack fluidStack = menu.blockEntity.getFluidStack();
        if (fluidStack.isEmpty()) return;

        int capacity = menu.blockEntity.getTankCapacity();
        int amount = fluidStack.getAmount();

        int fillHeight = (int) ((float) amount / capacity * METER_HEIGHT);
        if (fillHeight <= 0) return;

        IClientFluidTypeExtensions fluidExtensions = IClientFluidTypeExtensions.of(fluidStack.getFluid());
        ResourceLocation stillTexture = fluidExtensions.getStillTexture();
        int tintColor = fluidExtensions.getTintColor(fluidStack);

        float a = ((tintColor >> 24) & 0xFF) / 255f;
        float r = ((tintColor >> 16) & 0xFF) / 255f;
        float g = ((tintColor >> 8) & 0xFF) / 255f;
        float b = (tintColor & 0xFF) / 255f;
        if (a == 0f) a = 1f;

        RenderSystem.setShaderTexture(0, TextureAtlas.LOCATION_BLOCKS);
        RenderSystem.setShaderColor(r, g, b, a);

        TextureAtlasSprite sprite = Minecraft.getInstance()
                .getTextureAtlas(TextureAtlas.LOCATION_BLOCKS)
                .apply(stillTexture);

        int meterLeft = x + METER_X;
        int meterBottom = y + METER_Y + METER_HEIGHT;
        int meterTop = meterBottom - fillHeight;

        int renderY = meterTop;
        while (renderY < meterBottom) {
            int renderX = meterLeft;
            int rowHeight = Math.min(16, meterBottom - renderY);
            while (renderX < meterLeft + METER_WIDTH) {
                int colWidth = Math.min(16, meterLeft + METER_WIDTH - renderX);
                guiGraphics.blit(renderX, renderY, 0, colWidth, rowHeight, sprite);
                renderX += colWidth;
            }
            renderY += rowHeight;
        }

        RenderSystem.setShaderColor(1f, 1f, 1f, 1f);
        RenderSystem.setShaderTexture(0, TEXTURE);
    }

    @Override
    public void render(GuiGraphics pGuiGraphics, int mouseX, int mouseY, float delta) {
        super.render(pGuiGraphics, mouseX, mouseY, delta);
        renderTooltip(pGuiGraphics, mouseX, mouseY);
    }

    @Override
    protected void renderTooltip(GuiGraphics guiGraphics, int mouseX, int mouseY) {
        super.renderTooltip(guiGraphics, mouseX, mouseY);

        int x = (width - imageWidth) / 2;
        int y = (height - imageHeight) / 2;

        if (mouseX >= x + METER_X && mouseX <= x + METER_X + METER_WIDTH
                && mouseY >= y + METER_Y && mouseY <= y + METER_Y + METER_HEIGHT) {

            FluidStack fluidStack = menu.blockEntity.getFluidStack();
            if (!fluidStack.isEmpty()) {
                int amount = fluidStack.getAmount();
                int capacity = menu.blockEntity.getTankCapacity();
                NumberFormat format = NumberFormat.getNumberInstance(Locale.US);
                String formattedCapacity = format.format(capacity);
                String formattedAmount = format.format(amount);
                String formattedBucketCapacity = format.format(capacity / 1000);
                String formattedBucketAmount = format.format(amount / 1000);
                List<Component> tooltip = List.of(
                        fluidStack.getHoverName(),
                        Component.literal(formattedAmount + " / " + formattedCapacity + " mB")
                                .withStyle(ChatFormatting.GRAY),
                        Component.literal(formattedBucketAmount + " / " + formattedBucketCapacity + " Buckets")
                                .withStyle(ChatFormatting.BLUE)
                );

                guiGraphics.renderComponentTooltip(font, tooltip, mouseX, mouseY);
            } else {
                guiGraphics.renderTooltip(font,
                        Component.translatable("tooltip.industreon.empty").withStyle(ChatFormatting.GRAY),
                        mouseX, mouseY);
            }
        }
    }

}
