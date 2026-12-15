package net.aepherastudios.industreon.guide;

import net.minecraft.client.gui.GuiGraphics;

public class GuidePage {

    public GuidePage() {
    }

    public void render(GuideScreen guideScreen, GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {}
    public boolean mouseClicked(GuideScreen guideScreen, double mouseX, double mouseY, int button) {return false;}
    public void renderTooltip(GuideScreen guideScreen, GuiGraphics guiGraphics, int mouseX, int mouseY) {}
    public void init(GuideScreen guideScreen){};
}
