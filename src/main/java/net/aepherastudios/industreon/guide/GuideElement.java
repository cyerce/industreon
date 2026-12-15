package net.aepherastudios.industreon.guide;

public class GuideElement extends GuideRectangle {

    private GuidePage guidePage;

    public GuideElement(int x, int y, GuideTextures guideTexture, GuidePage guidePage) {
        super(x, y, guideTexture);
        this.guidePage = guidePage;
    }

    public GuidePage getGuidePage() {
        return guidePage;
    }

    public void setGuidePage(GuidePage guidePage) {
        this.guidePage = guidePage;
    }
}
