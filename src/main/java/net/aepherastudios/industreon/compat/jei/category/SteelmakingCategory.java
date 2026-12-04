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
import net.aepherastudios.industreon.recipe.type.SteelmakingRecipe;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;

public class SteelmakingCategory implements IRecipeCategory<RecipeHolder<SteelmakingRecipe>> {
    public static final RecipeType<RecipeHolder<SteelmakingRecipe>> RECIPE_TYPE =
            RecipeType.create(Industreon.MOD_ID, "steelmaking", castClass(RecipeHolder.class));

    private final IDrawable background;
    private final IDrawable icon;
    private final IGuiHelper guiHelper;

    public SteelmakingCategory(IGuiHelper guiHelper) {
        this.background = guiHelper.createBlankDrawable(170, 60);
        this.icon = guiHelper.createDrawableIngredient(VanillaTypes.ITEM_STACK, new ItemStack(IndustreonBlocks.BLAST_FURNACE_CONTROLLER.get()));
        this.guiHelper = guiHelper;
    }

    @SuppressWarnings("unchecked")
    private static <T> Class<T> castClass(Class<?> cls) {
        return (Class<T>) cls;
    }

    @Override
    public RecipeType<RecipeHolder<SteelmakingRecipe>> getRecipeType() {
        return RECIPE_TYPE;
    }

    @Override
    public Component getTitle() {
        return Component.translatable("recipe.industreon.steelmaking");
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
    public void setRecipe(IRecipeLayoutBuilder builder, RecipeHolder<SteelmakingRecipe> holder, IFocusGroup focuses) {
        SteelmakingRecipe recipe = holder.value();


        builder.addSlot(RecipeIngredientRole.INPUT, 23, 14)
                .addIngredients(recipe.getIngredients().get(0))
                .setBackground(GUITextures.SLOT.getDrawable(guiHelper), -4, -4);
        builder.addSlot(RecipeIngredientRole.INPUT, 47, 14)
                .addIngredients(recipe.getIngredients().get(1))
                .setBackground(GUITextures.SLOT.getDrawable(guiHelper), -4, -4);
        builder.addSlot(RecipeIngredientRole.INPUT, 38, 38)
                .addIngredients(recipe.getIngredients().get(2))
                .setBackground(GUITextures.SLOT.getDrawable(guiHelper), -4, -4);

        builder.addSlot(RecipeIngredientRole.OUTPUT, 126, 14)
                .setFluidRenderer(1000, false, 16, 16)
                .setBackground(GUITextures.SLOT.getDrawable(guiHelper), -4, -4)
                .addFluidStack(recipe.getResults().getFirst().getFluid(), recipe.getResults().getLast().getAmount());
        builder.addSlot(RecipeIngredientRole.OUTPUT, 126, 38)
                .setFluidRenderer(1000, false, 16, 16)
                .setBackground(GUITextures.SLOT.getDrawable(guiHelper), -4, -4)
                .addFluidStack(recipe.getResults().getFirst().getFluid(), recipe.getResults().getFirst().getAmount());
    }

    @Override
    public void draw(RecipeHolder<SteelmakingRecipe> holder, IRecipeSlotsView recipeSlotsView, GuiGraphics graphics, double mouseX, double mouseY) {
        GUITextures.PROCESSING_ARROW.render(graphics, 75, 22);
    }
}
