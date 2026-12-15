package net.aepherastudios.industreon.compat.jei.category;

import mezz.jei.api.constants.VanillaTypes;
import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeIngredientRole;
import mezz.jei.api.recipe.RecipeType;
import mezz.jei.api.recipe.category.IRecipeCategory;
import net.aepherastudios.industreon.Industreon;
import net.aepherastudios.industreon.block.IndustreonBlocks;
import net.aepherastudios.industreon.compat.jei.util.JEITextures;
import net.aepherastudios.industreon.recipe.type.BilletForgingRecipe;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;

public class BilletForgingCategory implements IRecipeCategory<RecipeHolder<BilletForgingRecipe>> {
    public static final RecipeType<RecipeHolder<BilletForgingRecipe>> RECIPE_TYPE =
            RecipeType.create(Industreon.MOD_ID, "billet_forging", castClass(RecipeHolder.class));

    private final IDrawable background;
    private final IDrawable icon;
    private final IGuiHelper guiHelper;

    public BilletForgingCategory(IGuiHelper guiHelper) {
        this.background = guiHelper.createBlankDrawable(170, 60);
        this.icon = guiHelper.createDrawableIngredient(VanillaTypes.ITEM_STACK, new ItemStack(IndustreonBlocks.BILLET_FORGE.get()));
        this.guiHelper = guiHelper;
    }

    @SuppressWarnings("unchecked")
    private static <T> Class<T> castClass(Class<?> cls) {
        return (Class<T>) cls;
    }

    @Override
    public RecipeType<RecipeHolder<BilletForgingRecipe>> getRecipeType() {
        return RECIPE_TYPE;
    }

    @Override
    public Component getTitle() {
        return Component.translatable("recipe.industreon.billet_forging");
    }

    @SuppressWarnings("removal")
    @Override
    public IDrawable getBackground() {
        return background;
    }

    @Override
    public IDrawable getIcon() {
        return icon;
    }

    @Override
    public void setRecipe(IRecipeLayoutBuilder builder, RecipeHolder<BilletForgingRecipe> holder, IFocusGroup focuses) {
        BilletForgingRecipe recipe = holder.value();
        ItemStack input = recipe.getIngredient().getIngredient().getItems()[0].copy();
        input.setCount(recipe.getIngredient().getCount());

        builder.addSlot(RecipeIngredientRole.INPUT, 26, 22)
                .addItemStack(input)
                .setBackground(JEITextures.SLOT.getDrawable(guiHelper), -4, -4);

        builder.addSlot(RecipeIngredientRole.OUTPUT, 116, 22)
                .addItemStack(recipe.getResult())
                .setBackground(JEITextures.SLOT.getDrawable(guiHelper), -4, -4);
    }

    @Override
    public void draw(RecipeHolder<BilletForgingRecipe> holder, IRecipeSlotsView recipeSlotsView, GuiGraphics graphics, double mouseX, double mouseY) {
        BilletForgingRecipe.BilletSize size = holder.value().getBilletSize();
        int selectorY = 80;

        JEITextures.PROCESSING_ARROW.render(graphics, 59, 22);
        JEITextures.SMALL_BILLET.render(graphics, 140, 2);
        JEITextures.MEDIUM_BILLET.render(graphics, 140, 21);
        JEITextures.LARGE_BILLET.render(graphics, 140, 40);

        switch (size) {
            case SMALL -> selectorY = 1;
            case MEDIUM -> selectorY = 20;
            case LARGE -> selectorY = 39;
        }

        JEITextures.BILLET_SELECTOR.render(graphics, 139, selectorY);
    }

}
