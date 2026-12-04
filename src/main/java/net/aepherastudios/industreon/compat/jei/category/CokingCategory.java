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
import net.aepherastudios.industreon.compat.jei.util.GUITextures;
import net.aepherastudios.industreon.recipe.type.CokingRecipe;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;

public class CokingCategory implements IRecipeCategory<RecipeHolder<CokingRecipe>> {
    public static final RecipeType<RecipeHolder<CokingRecipe>> RECIPE_TYPE =
            RecipeType.create(Industreon.MOD_ID, "coking", castClass(RecipeHolder.class));

    private final IDrawable background;
    private final IDrawable icon;
    private final IGuiHelper guiHelper;

    public CokingCategory(IGuiHelper guiHelper) {
        this.background = guiHelper.createBlankDrawable(170, 60);
        this.icon = guiHelper.createDrawableIngredient(VanillaTypes.ITEM_STACK, new ItemStack(IndustreonBlocks.COKING_OVEN_CONTROLLER.get()));
        this.guiHelper = guiHelper;
    }

    @SuppressWarnings("unchecked")
    private static <T> Class<T> castClass(Class<?> cls) {
        return (Class<T>) cls;
    }

    @Override
    public RecipeType<RecipeHolder<CokingRecipe>> getRecipeType() {
        return RECIPE_TYPE;
    }

    @Override
    public Component getTitle() {
        return Component.translatable("recipe.industreon.coking");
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
    public void setRecipe(IRecipeLayoutBuilder builder, RecipeHolder<CokingRecipe> holder, IFocusGroup focuses) {
        CokingRecipe recipe = holder.value();


        builder.addSlot(RecipeIngredientRole.INPUT, 26, 22)
                .addIngredients(recipe.getIngredient())
                .setBackground(GUITextures.SLOT.getDrawable(guiHelper), -4, -4);

        builder.addSlot(RecipeIngredientRole.OUTPUT, 126, 10)
                .addItemStack(recipe.getResult())
                .setBackground(GUITextures.SLOT.getDrawable(guiHelper), -4, -4);

        builder.addSlot(RecipeIngredientRole.OUTPUT, 126, 34)
                .setFluidRenderer(1000, false, 16, 16)
                .setBackground(GUITextures.SLOT.getDrawable(guiHelper), -4, -4)
                .addFluidStack(recipe.getFluidResult().getFluid(), recipe.getFluidResult().getAmount());
    }

    @Override
    public void draw(RecipeHolder<CokingRecipe> holder, IRecipeSlotsView recipeSlotsView,
                     GuiGraphics graphics, double mouseX, double mouseY) {
        GUITextures.PROCESSING_ARROW.render(graphics, 69, 22);
    }

}
