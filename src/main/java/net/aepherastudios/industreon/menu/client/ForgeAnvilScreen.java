package net.aepherastudios.industreon.menu.client;

import net.aepherastudios.industreon.Industreon;
import net.aepherastudios.industreon.menu.custom.ForgeAnvilMenu;
import net.aepherastudios.industreon.recipe.type.ForgingRecipe;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;

import java.util.List;

public class ForgeAnvilScreen extends AbstractContainerScreen<ForgeAnvilMenu> {

    private static final ResourceLocation BG_LOCATION =
            ResourceLocation.fromNamespaceAndPath(Industreon.MOD_ID, "textures/gui/container/forge_anvil.png");

    private static final int SCROLLER_WIDTH = 12;
    private static final int SCROLLER_HEIGHT = 15;

    private static final int RECIPES_COLUMNS = 4;
    private static final int RECIPES_ROWS = 3;

    private static final int RECIPES_IMAGE_SIZE_WIDTH = 16;
    private static final int RECIPES_IMAGE_SIZE_HEIGHT = 18;

    private static final int SCROLLER_FULL_HEIGHT = 54;

    private static final int RECIPES_X = 52;
    private static final int RECIPES_Y = 14;

    private float scrollOffs;
    private boolean scrolling;
    private int startIndex;

    public ForgeAnvilScreen(ForgeAnvilMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
    }

    private void blitElement(GuiGraphics guiGraphics, int x, int y, int u, int v, int width, int height) {
        guiGraphics.blit(BG_LOCATION, x, y, u, v, width, height, 256, 256);
    }

    @Override
    protected void renderBg(GuiGraphics guiGraphics, float partialTick, int mouseX, int mouseY) {
        int x = this.leftPos;
        int y = this.topPos;

        guiGraphics.blit(BG_LOCATION, x, y, 0, 0, this.imageWidth, this.imageHeight);

        int scrollY = (int)(41.0F * this.scrollOffs);

        if (this.isScrollBarActive()) {
            blitElement(guiGraphics, x + 119, y + 15 + scrollY, 176, 18, 12, 15);
        } else {
            blitElement(guiGraphics, x + 119, y + 15 + scrollY, 188, 18, 12, 15);
        }

        int recipeX = this.leftPos + RECIPES_X;
        int recipeY = this.topPos + RECIPES_Y;
        int lastVisibleIndex = this.startIndex + 12;

        this.renderButtons(guiGraphics, mouseX, mouseY, recipeX, recipeY, lastVisibleIndex);
        this.renderRecipes(guiGraphics, recipeX, recipeY, lastVisibleIndex);
    }

    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        super.render(guiGraphics, mouseX, mouseY, partialTick);
        this.renderTooltip(guiGraphics, mouseX, mouseY);
    }

    private void renderButtons(GuiGraphics guiGraphics, int mouseX, int mouseY,
                               int x, int y, int lastVisibleElementIndex) {

        for (int i = this.startIndex;
             i < lastVisibleElementIndex && i < this.menu.getNumRecipes();
             ++i) {

            int index = i - this.startIndex;
            int buttonX = x + index % 4 * 16;
            int buttonY = y + index / 4 * 18 + 2;

            if (i == this.menu.getSelectedRecipeIndex()) {
                blitElement(guiGraphics, buttonX, buttonY - 1, 208, 0, 16, 18);
            } else if (mouseX >= buttonX && mouseY >= buttonY
                    && mouseX < buttonX + 16 && mouseY < buttonY + 18) {
                blitElement(guiGraphics, buttonX, buttonY - 1, 192, 0, 16, 18);
            } else {
                blitElement(guiGraphics, buttonX, buttonY - 1, 176, 0, 16, 18);
            }
        }
    }

    private void renderRecipes(GuiGraphics guiGraphics, int x, int y, int lastVisibleElementIndex) {
        List<RecipeHolder<ForgingRecipe>> recipes = this.menu.getRecipes();

        for (int i = this.startIndex;
             i < lastVisibleElementIndex && i < recipes.size();
             ++i) {

            int index = i - this.startIndex;
            int itemX = x + index % 4 * 16;
            int itemY = y + index / 4 * 18;

            guiGraphics.renderItem(recipes.get(i).value().getResult(), itemX, itemY);
        }
    }

    @Override
    protected void renderTooltip(GuiGraphics guiGraphics, int mouseX, int mouseY) {
        if (this.menu.hasInputItem()) {
            int recipeIndex = this.getRecipeIndexAtPosition(mouseX, mouseY);

            if (recipeIndex >= 0 && recipeIndex < this.menu.getNumRecipes()) {
                ItemStack result = this.menu.getRecipes()
                        .get(recipeIndex).value().getResult();

                guiGraphics.renderTooltip(this.font, result, mouseX, mouseY);
            }
        }

        super.renderTooltip(guiGraphics, mouseX, mouseY);
    }

    private int getRecipeIndexAtPosition(int mouseX, int mouseY) {
        int relativeX = mouseX - (this.leftPos + RECIPES_X);
        int relativeY = mouseY - (this.topPos + RECIPES_Y);

        if (relativeX < 0 || relativeX >= 64 ||
                relativeY < 0 || relativeY >= 54) {
            return -1;
        }

        int column = relativeX / 16;
        int row = relativeY / 18;

        return this.startIndex + column + row * 4;
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (this.menu.hasInputItem()) {
            int recipeIndex = this.getRecipeIndexAtPosition((int) mouseX, (int) mouseY);

            if (recipeIndex >= 0 && recipeIndex < this.menu.getNumRecipes()) {
                this.menu.clickMenuButton(this.minecraft.player, recipeIndex);
                this.minecraft.gameMode.handleInventoryButtonClick(
                        this.menu.containerId, recipeIndex
                );
                return true;
            }
        }

        if (this.isScrollBarActive()
                && mouseX >= this.leftPos + 119
                && mouseX < this.leftPos + 131
                && mouseY >= this.topPos + 15
                && mouseY < this.topPos + 69) {
            this.scrolling = true;
            return true;
        }

        return super.mouseClicked(mouseX, mouseY, button);
    }

    private boolean isScrollBarActive() {
        return this.menu.getNumRecipes() > 12;
    }

    @Override
    public boolean mouseDragged(double mouseX, double mouseY, int button,
                                double dragX, double dragY) {
        if (this.scrolling && this.isScrollBarActive()) {
            int trackY = this.topPos + 15;
            float relativeY = (float) (mouseY - trackY);

            this.scrollOffs = Mth.clamp(relativeY / 54.0F, 0.0F, 1.0F);
            this.updateRecipeList();
            return true;
        }

        return super.mouseDragged(mouseX, mouseY, button, dragX, dragY);
    }

    private void updateRecipeList() {
        int maxStartIndex = Math.max(0, this.menu.getNumRecipes() - 12);
        this.startIndex = (int) (this.scrollOffs * maxStartIndex);
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double scrollX, double scrollY) {
        if (this.isScrollBarActive()) {
            int maxStartIndex = Math.max(0, this.menu.getNumRecipes() - 12);

            this.startIndex = Mth.clamp(
                    this.startIndex - (int) Math.signum(scrollY) * 4,
                    0,
                    maxStartIndex
            );

            this.scrollOffs = maxStartIndex == 0
                    ? 0.0F
                    : (float) this.startIndex / maxStartIndex;

            return true;
        }

        return super.mouseScrolled(mouseX, mouseY, scrollX, scrollY);
    }

    @Override
    public boolean mouseReleased(double mouseX, double mouseY, int button) {
        this.scrolling = false;
        return super.mouseReleased(mouseX, mouseY, button);
    }

    private void containerChanged() {
        this.scrollOffs = 0.0F;
        this.startIndex = 0;
        this.updateRecipeList();
    }

    @Override
    protected void containerTick() {
        super.containerTick();
        menu.refreshRecipes();
    }
}
