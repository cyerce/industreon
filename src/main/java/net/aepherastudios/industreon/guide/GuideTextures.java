package net.aepherastudios.industreon.guide;

import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.helpers.IGuiHelper;
import net.aepherastudios.industreon.Industreon;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;

public enum GuideTextures {

    LOGO("logo", 251, 32),
    FORWARD_ARROW("forward_arrow", 10, 10),
    BACK_ARROW("back_arrow", 10, 10),
    UP_ARROW("up_arrow", 10, 10),
    DOWN_ARROW("down_arrow", 10, 10),
    HEAT_IMAGE("heat_image", 20, 20),
    MULTIBLOCK_IMAGE("multiblock_image", 20, 20),
    ELECTRICITY_IMAGE("electricity_image", 20, 20),
    MACHINERY_IMAGE("machinery_image", 20, 20),
    GETTING_STARTED_IMAGE("getting_started_image", 20, 20),
    RESOURCES_IMAGE("ores_image", 20, 20),

    DISCORD_IMAGE("discord_image", 20, 20),
    WEBSITE_IMAGE("website_image", 20, 20),
    GITHUB_IMAGE("github_image", 20, 20),

    TEXT_BOX("text_box", 140, 20),
    INTRODUCTION_TEXT_BOX("introduction_text_box", 140, 20),
    MACHINERY_TEXT_BOX("machinery_text_box", 140, 20),
    RESOURCES_TEXT_BOX("resources_text_box", 140, 20),
    MULTIBLOCK_TEXT_BOX("multiblock_text_box", 140, 20),
    HEAT_TEXT_BOX("heat_text_box", 140, 20),
    ELECTRICITY_TEXT_BOX("electricity_text_box", 140, 20),
    ;

    public final ResourceLocation location;
    private final int width;
    private final int height;
    private final int startX;
    private final int startY;

    GuideTextures(String location, int width, int height) {
        this(Industreon.MOD_ID, "guide/icons/" + location, 0, 0, width, height);
    }

    GuideTextures(String namespace, String location, int startX, int startY, int width, int height) {
        this.location = ResourceLocation.fromNamespaceAndPath(namespace, "textures/gui/" + location + ".png");
        this.width = width;
        this.height = height;
        this.startX = startX;
        this.startY = startY;
    }

    @OnlyIn(Dist.CLIENT)
    public void render(GuiGraphics graphics, int x, int y) {
        graphics.blit(location, x, y, startX, startY, width, height, width, height);
    }

    public int getStartX() {
        return startX;
    }
    public int getStartY() {
        return startY;
    }
    public int getWidth() {
        return width;
    }
    public int getHeight() {
        return height;
    }


    @OnlyIn(Dist.CLIENT)
    public IDrawable getDrawable(IGuiHelper guiHelper) {
        return new IDrawable() {
            @Override
            public void draw(GuiGraphics graphics, int x, int y) {
                GuideTextures.this.render(graphics, x, y);
            }

            @Override
            public int getWidth() {
                return width;
            }

            @Override
            public int getHeight() {
                return height;
            }
        };
    }
}
