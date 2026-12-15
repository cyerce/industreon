package net.aepherastudios.industreon.guide.guide_page;

import net.aepherastudios.industreon.guide.*;
import net.minecraft.client.gui.GuiGraphics;

import java.util.ArrayList;
import java.util.List;

public class IntroductionGuidePage extends GuidePage {

    private static final GuideRectangle BACK_BUTTON = new GuideRectangle(8, 8, GuideTextures.BACK_ARROW);

    private final List<GuideRectangle> icons = new ArrayList<>(List.of(
            BACK_BUTTON
    ));
    private final List<GuideRectangle> elements = new ArrayList<>(List.of(
            BACK_BUTTON
    ));

    @Override
    public void render(GuideScreen guideScreen, GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {

        int leftPos = (guideScreen.width - 176) / 2;
        int topPos = (guideScreen.height - 166) / 2;

        for (GuideRectangle guideRectangle : icons) {
            guideRectangle.renderIcon(leftPos, topPos, guiGraphics);
        }
    }

    @Override
    public boolean mouseClicked(GuideScreen guideScreen, double mouseX, double mouseY, int button) {

        int leftPos = (guideScreen.width - 176) / 2;
        int topPos = (guideScreen.height - 166) / 2;

        if (button == 0) {
            if (BACK_BUTTON.contains(leftPos, topPos, mouseX, mouseY)) {
                guideScreen.setCurrentPage(GuidePages.MAIN);
                return true;
            }
        }
        return false;
    }

    @Override
    public void renderTooltip(GuideScreen guideScreen, GuiGraphics guiGraphics, int mouseX, int mouseY) {

        int leftPos = (guideScreen.width - 176) / 2;
        int topPos = (guideScreen.height - 166) / 2;

        super.renderTooltip(guideScreen, guiGraphics, mouseX, mouseY);
    }
}
