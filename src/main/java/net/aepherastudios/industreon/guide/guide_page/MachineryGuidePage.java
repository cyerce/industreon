package net.aepherastudios.industreon.guide.guide_page;

import net.aepherastudios.industreon.guide.*;
import net.minecraft.client.gui.GuiGraphics;

import java.util.ArrayList;
import java.util.List;

public class MachineryGuidePage extends GuidePage {

    private static final GuideRectangle BACK_BUTTON = new GuideRectangle(8, 8, GuideTextures.BACK_ARROW);

    private static final GuideRectangle MULTIBLOCK_ICON = new GuideRectangle(8, 20, GuideTextures.MULTIBLOCK_IMAGE);
    private static final GuideRectangle HEAT_ICON = new GuideRectangle(8, 40, GuideTextures.HEAT_IMAGE);
    private static final GuideRectangle ELECTRICITY_IMAGE = new GuideRectangle(8, 60, GuideTextures.ELECTRICITY_IMAGE);

    private static final GuideRectangle MULTIBLOCK_TEXT = new GuideElement(28, 20, GuideTextures.MULTIBLOCK_TEXT_BOX, GuidePages.MULTIBLOCK);
    private static final GuideRectangle HEAT_TEXT = new GuideElement(28, 40, GuideTextures.HEAT_TEXT_BOX, GuidePages.HEAT);
    private static final GuideRectangle ELECTRICITY_TEXT = new GuideElement(28, 60, GuideTextures.ELECTRICITY_TEXT_BOX, GuidePages.ELECTRICITY);

    private final List<GuideRectangle> icons = new ArrayList<>(List.of(
            BACK_BUTTON, MULTIBLOCK_ICON, HEAT_ICON, ELECTRICITY_IMAGE, MULTIBLOCK_TEXT, HEAT_TEXT, ELECTRICITY_TEXT
    ));
    private final List<GuideRectangle> elements = new ArrayList<>(List.of(
            MULTIBLOCK_TEXT, HEAT_TEXT, ELECTRICITY_TEXT
    ));

    public MachineryGuidePage() {
        super();
    }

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
            } else {
                for (GuideRectangle guideRectangle : elements) {
                    if (guideRectangle instanceof GuideElement guideElement) {
                        if (guideElement.contains(leftPos, topPos, mouseX, mouseY)) {
                            guideScreen.setCurrentPage(guideElement.getGuidePage());
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override
    public void renderTooltip(GuideScreen guideScreen, GuiGraphics guiGraphics, int mouseX, int mouseY) {
        int leftPos = (guideScreen.width - 176) / 2;
        int topPos = (guideScreen.height - 166) / 2;
    }
}
