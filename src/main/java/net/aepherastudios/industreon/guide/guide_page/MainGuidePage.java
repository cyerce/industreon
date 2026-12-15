package net.aepherastudios.industreon.guide.guide_page;

import net.aepherastudios.industreon.guide.*;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.ConfirmLinkScreen;
import net.minecraft.network.chat.Component;

import java.util.ArrayList;
import java.util.List;

public class MainGuidePage extends GuidePage {

    private static final GuideRectangle DISCORD_ICON = new GuideRectangle(50, 8, GuideTextures.DISCORD_IMAGE);
    private static final GuideRectangle WEBSITE_ICON = new GuideRectangle(74, 8, GuideTextures.WEBSITE_IMAGE);
    private static final GuideRectangle GITHUB_ICON = new GuideRectangle(98, 8, GuideTextures.GITHUB_IMAGE);

    private static final GuideRectangle INTRO_ICON = new GuideRectangle(8, 30, GuideTextures.GETTING_STARTED_IMAGE);
    private static final GuideRectangle MACHINERY_ICON = new GuideRectangle(8, 50, GuideTextures.MACHINERY_IMAGE);
    private static final GuideRectangle RESOURCES_ICON = new GuideRectangle(8, 70, GuideTextures.RESOURCES_IMAGE);

    private static final GuideRectangle INTRODUCTION_TEXT = new GuideElement(28, 30, GuideTextures.INTRODUCTION_TEXT_BOX, GuidePages.INTRODUCTION);
    private static final GuideRectangle MACHINERY_TEXT = new GuideElement(28, 50, GuideTextures.MACHINERY_TEXT_BOX, GuidePages.MACHINERY);
    private static final GuideRectangle RESOURCES_TEXT = new GuideElement(28, 70, GuideTextures.RESOURCES_TEXT_BOX, GuidePages.RESOURCES);

    private final List<GuideRectangle> icons = new ArrayList<>(List.of(
            DISCORD_ICON, WEBSITE_ICON, GITHUB_ICON, INTRO_ICON, MACHINERY_ICON, RESOURCES_ICON, INTRODUCTION_TEXT, MACHINERY_TEXT, RESOURCES_TEXT
    ));
    private final List<GuideRectangle> elements = new ArrayList<>(List.of(
            INTRO_ICON, MACHINERY_ICON, RESOURCES_ICON, INTRODUCTION_TEXT, MACHINERY_TEXT, RESOURCES_TEXT
    ));

    public MainGuidePage() {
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

        if (button == 0 ) {
            if (DISCORD_ICON.contains(leftPos, topPos, mouseX, mouseY)) {
                ConfirmLinkScreen.confirmLinkNow(guideScreen, "https://discord.gg/a4XMj7ynxr");
                return true;
            } else if (WEBSITE_ICON.contains(leftPos, topPos, mouseX, mouseY)) {
                ConfirmLinkScreen.confirmLinkNow(guideScreen, "https://sites.google.com/view/aepherastudios");
                return true;
            } else if (GITHUB_ICON.contains(leftPos, topPos, mouseX, mouseY)) {
                ConfirmLinkScreen.confirmLinkNow(guideScreen, "https://github.com/cyerce/industreon/issues");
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

        if (DISCORD_ICON.contains(leftPos, topPos, mouseX, mouseY)) {
            guiGraphics.renderTooltip(Minecraft.getInstance().font, Component.literal("Join Discord Server"), mouseX, mouseY);
        } else if (WEBSITE_ICON.contains(leftPos, topPos, mouseX, mouseY)) {
            guiGraphics.renderTooltip(Minecraft.getInstance().font, Component.literal("Aephera Studios Official Website"), mouseX, mouseY);
        } else if (GITHUB_ICON.contains(leftPos, topPos, mouseX, mouseY)) {
            guiGraphics.renderTooltip(Minecraft.getInstance().font, Component.literal("Industreon Issue Tracker"), mouseX, mouseY);
        }
    }
}
