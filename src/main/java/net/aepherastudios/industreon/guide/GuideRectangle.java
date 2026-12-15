package net.aepherastudios.industreon.guide;

import net.minecraft.client.gui.GuiGraphics;

public class GuideRectangle {
    private int x;
    private int y;
    private int width;
    private int height;
    private GuideTextures guideTexture;

    public GuideRectangle(int x, int y, GuideTextures guideTexture) {
        this.x = x;
        this.y = y;
        this.width = guideTexture.getWidth();
        this.height = guideTexture.getHeight();
        this.guideTexture = guideTexture;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public GuideTextures getGuideTexture() {
        return guideTexture;
    }

    public void setX(int x) {
        this.x = x;
    }

    public void setY(int y) {
        this.y = y;
    }

    public void setWidth(int width) {
        this.width = width;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public void setGuideTexture(GuideTextures guideTexture) {
        this.guideTexture = guideTexture;
    }

    public void renderIcon(int leftPos, int topPos, GuiGraphics guiGraphics) {
        guideTexture.render(guiGraphics, leftPos + x, topPos + y);
    }

    public boolean contains(int leftPos, int topPos, double mouseX, double mouseY) {
        double relativeMouseX = mouseX - leftPos;
        double relativeMouseY = mouseY - topPos;
        return (relativeMouseX >= x && relativeMouseX < width + x && relativeMouseY >= y && relativeMouseY < height + y);
    }
}
