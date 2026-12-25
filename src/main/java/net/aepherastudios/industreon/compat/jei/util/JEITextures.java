package net.aepherastudios.industreon.compat.jei.util;

import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.helpers.IGuiHelper;
import net.aepherastudios.industreon.Industreon;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;

public enum JEITextures {

    PROCESSING_ARROW("processing_arrow", 32, 16),
    SLOT("slot", 24, 24),
    UP("up", 15, 11),
    DOWN("down", 15, 11),
    ICON_SMALL("icon_small", 15, 11),
    ICON_MEDIUM("icon_medium", 24, 12),
    SLOTS_BACKGROUND("slots_background", 152, 32),
    SMALL_BILLET("small_billet", 18, 18),
    MEDIUM_BILLET("medium_billet", 18, 18),
    LARGE_BILLET("large_billet", 18, 18),
    BILLET_SELECTOR("billet_selector", 20, 20),
    FORGING("forging", 32, 32),

    ;

    public final ResourceLocation location;
    private final int width;
    private final int height;
    private final int startX;
    private final int startY;


    JEITextures(String location, int startX, int startY, int width, int height) {
        this(Industreon.MOD_ID, location, startX, startY, width, height);
    }

    JEITextures(String location, int width, int height) {
        this(Industreon.MOD_ID, "jei/" + location, 0, 0, width, height);
    }

    JEITextures(String namespace, String location, int startX, int startY, int width, int height) {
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
                JEITextures.this.render(graphics, x, y);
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
