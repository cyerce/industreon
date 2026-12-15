package net.aepherastudios.industreon.guide;

import com.mojang.blaze3d.systems.RenderSystem;
import net.aepherastudios.industreon.Industreon;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;

public class GuideScreen extends Screen {

    private GuidePage currentPage;

    private static final ResourceLocation TEXTURE =
            ResourceLocation.fromNamespaceAndPath(Industreon.MOD_ID, "textures/gui/guide/guide_background.png");

    public GuideScreen(GuidePage guidePage) {
        super(Component.literal("Industreon Guide"));
        this.currentPage = guidePage;
    }

    @Override
    public void renderBackground(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {

        int leftPos = (this.width - 176) / 2;
        int topPos = (this.height - 166) / 2;

        RenderSystem.setShader(GameRenderer::getPositionTexShader);
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        RenderSystem.setShaderTexture(0, TEXTURE);

        renderTransparentBackground(guiGraphics);
        guiGraphics.blit(TEXTURE, leftPos, topPos, 0, 0, 176, 166);
        GuideTextures.LOGO.render(guiGraphics, leftPos - 37, topPos - 35);
    }

    @Override
    protected void init() {
        super.init();
    }

    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        super.render(guiGraphics, mouseX, mouseY, partialTick);
        currentPage.render(this, guiGraphics, mouseX, mouseY, partialTick);
        currentPage.renderTooltip(this, guiGraphics, mouseX, mouseY);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (currentPage.mouseClicked(this, mouseX, mouseY, button)) {
            return true;
        }

        return super.mouseClicked(mouseX, mouseY, button);
    }

    public GuidePage getCurrentPage() {
        return currentPage;
    }

    public void setCurrentPage(GuidePage currentPage) {
        this.currentPage = currentPage;
    }
}
