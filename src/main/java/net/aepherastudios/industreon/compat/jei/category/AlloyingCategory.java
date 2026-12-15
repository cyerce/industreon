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
import net.aepherastudios.industreon.recipe.type.AlloyingRecipe;
import net.aepherastudios.industreon.recipe.util.CountedIngredient;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;
import org.jetbrains.annotations.Nullable;

import java.util.Arrays;
import java.util.List;

@SuppressWarnings("removal")
public class AlloyingCategory implements IRecipeCategory<RecipeHolder<AlloyingRecipe>> {

    public static final RecipeType<RecipeHolder<AlloyingRecipe>> RECIPE_TYPE =
            RecipeType.create(Industreon.MOD_ID, "alloying", castClass(RecipeHolder.class));

    private final IDrawable background;
    private final IDrawable icon;
    private final IGuiHelper guiHelper;

    public AlloyingCategory(IGuiHelper guiHelper) {
        this.background = guiHelper.createBlankDrawable(170, 60);
        this.icon = guiHelper.createDrawableIngredient(VanillaTypes.ITEM_STACK, new ItemStack(IndustreonBlocks.ALLOYER.get()));
        this.guiHelper = guiHelper;
    }

    @SuppressWarnings("unchecked")
    private static <T> Class<T> castClass(Class<?> cls) {
        return (Class<T>) cls;
    }

    @Override
    public RecipeType<RecipeHolder<AlloyingRecipe>> getRecipeType() {
        return RECIPE_TYPE;
    }

    @Override
    public Component getTitle() {
        return Component.translatable("recipe.industreon.alloying");
    }

    @Override
    public IDrawable getIcon() {
        return icon;
    }

    @Override
    public void setRecipe(IRecipeLayoutBuilder builder, RecipeHolder<AlloyingRecipe> holder, IFocusGroup focuses) {
        AlloyingRecipe recipe = holder.value();
        CountedIngredient counted1 = recipe.getCountedIngredients().get(0);
        CountedIngredient counted2 = recipe.getCountedIngredients().get(1);
        CountedIngredient counted3 = recipe.getCountedIngredients().get(2);

        List<ItemStack> stacks1 = Arrays.stream(counted1.getIngredient().getItems())
                .map(stack -> stack.copyWithCount(counted1.getCount()))
                .toList();
        List<ItemStack> stacks2 = Arrays.stream(counted2.getIngredient().getItems())
                .map(stack -> stack.copyWithCount(counted2.getCount()))
                .toList();
        List<ItemStack> stacks3 = Arrays.stream(counted3.getIngredient().getItems())
                .map(stack -> stack.copyWithCount(counted3.getCount()))
                .toList();


        builder.addSlot(RecipeIngredientRole.INPUT, 23, 11)
                .addItemStacks(stacks1)
                .setBackground(JEITextures.SLOT.getDrawable(guiHelper), -4, -4);
        builder.addSlot(RecipeIngredientRole.INPUT, 47, 11)
                .addItemStacks(stacks2)
                .setBackground(JEITextures.SLOT.getDrawable(guiHelper), -4, -4);
        builder.addSlot(RecipeIngredientRole.INPUT, 38, 35)
                .addItemStacks(stacks3)
                .setBackground(JEITextures.SLOT.getDrawable(guiHelper), -4, -4);

        builder.addSlot(RecipeIngredientRole.OUTPUT, 126, 11)
                .setFluidRenderer(1000, false, 16, 16)
                .setBackground(JEITextures.SLOT.getDrawable(guiHelper), -4, -4)
                .addItemStack(recipe.getResults().copy());
    }

    @Override
    public void draw(RecipeHolder<AlloyingRecipe> holder, IRecipeSlotsView recipeSlotsView, GuiGraphics graphics, double mouseX, double mouseY) {
        JEITextures.PROCESSING_ARROW.render(graphics, 75, 22);

        List<CountedIngredient> ingredients = holder.value().getCountedIngredients();
    }

    @Override
    @Nullable
    public IDrawable getBackground() {
        return background;
    }
}
