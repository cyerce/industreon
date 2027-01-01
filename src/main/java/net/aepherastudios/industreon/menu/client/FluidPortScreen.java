package net.aepherastudios.industreon.menu.client;

import ca.weblite.objc.mappers.ScalarMapping;
import com.mojang.blaze3d.systems.RenderSystem;
import net.aepherastudios.industreon.Industreon;
import net.aepherastudios.industreon.block.entity.FluidPortBlockEntity;
import net.aepherastudios.industreon.menu.custom.FluidPortMenu;
import net.aepherastudios.industreon.menu.custom.FluidTankControllerMenu;
import net.aepherastudios.industreon.util.NamedFluidTank;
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
import net.minecraft.world.level.material.Fluid;
import net.neoforged.neoforge.client.extensions.common.IClientFluidTypeExtensions;
import net.neoforged.neoforge.fluids.FluidStack;

import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

public class FluidPortScreen extends AbstractContainerScreen<FluidPortMenu> {
    private static final ResourceLocation TEXTURE =
            ResourceLocation.fromNamespaceAndPath(Industreon.MOD_ID, "textures/gui/container/fluid_port.png");

    private static final int METER_X = 114;
    private static final int METER_Y = 14;
    private static final int METER_WIDTH = 50;
    private static final int METER_HEIGHT = 58;

    public FluidPortScreen(FluidPortMenu pMenu, Inventory pPlayerInventory, Component pTitle) {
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
        renderText(guiGraphics, x, y);
    }

    public void renderText(GuiGraphics guiGraphics, int x, int y) {
        NamedFluidTank tank = menu.blockEntity.getTank();

        if (tank != null) {

            NumberFormat format = NumberFormat.getNumberInstance(Locale.US);
            String formattedCapacity = format.format(tank.getCapacity());
            String formattedAmount = format.format(tank.getFluidAmount());

            guiGraphics.drawString(this.font, ("State: " + menu.blockEntity.getFluidPortState().getState().toUpperCase()), x + 6, y + 19, 0x5555FF);
            guiGraphics.drawString(this.font, ("Tank: " + tank.getName()), x + 6, y + 39, 0x5555FF);
            guiGraphics.drawString(this.font, (formattedAmount + "mB / " + formattedCapacity + "mB"), x + 6, y + 59, 0x5555FF);

        } else {
            guiGraphics.drawString(this.font, "State: NONE", x + 6, y + 19, 0xFF5555);
            guiGraphics.drawString(this.font, "Tank: No Tank Attached", x + 6, y + 39, 0xFF5555);
            guiGraphics.drawString(this.font, "0mB / 0mB", x + 6, y + 59, 0xFF5555);
        }
    }

    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float delta) {
        super.render(guiGraphics, mouseX, mouseY, delta);

        if (menu.blockEntity.getFluidPortState() != FluidPortBlockEntity.FluidPortState.NONE) {
            renderTooltip(guiGraphics, mouseX, mouseY);
        }
    }

    @Override
    protected void renderTooltip(GuiGraphics guiGraphics, int mouseX, int mouseY) {
        super.renderTooltip(guiGraphics, mouseX, mouseY);

        int x = (width - imageWidth) / 2;
        int y = (height - imageHeight) / 2;

        if (mouseX >= x + METER_X && mouseX <= x + METER_X + METER_WIDTH
                && mouseY >= y + METER_Y && mouseY <= y + METER_Y + METER_HEIGHT) {

            FluidStack fluidStack = menu.blockEntity.getTank().getFluid();
            if (!fluidStack.isEmpty()) {
                int amount = fluidStack.getAmount();
                int capacity = menu.blockEntity.getTank().getCapacity();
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
