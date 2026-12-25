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
import net.aepherastudios.industreon.recipe.type.ForgingRecipe;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;
import org.jline.utils.Colors;

public class ForgingCategory implements IRecipeCategory<RecipeHolder<ForgingRecipe>> {

    public static final RecipeType<RecipeHolder<ForgingRecipe>> RECIPE_TYPE =
            RecipeType.create(Industreon.MOD_ID, "forging", castClass(RecipeHolder.class));

    private final IDrawable background;
    private final IDrawable icon;
    private final IGuiHelper guiHelper;

    public ForgingCategory(IGuiHelper guiHelper) {
        this.background = guiHelper.createBlankDrawable(170, 60);
        this.icon = guiHelper.createDrawableIngredient(VanillaTypes.ITEM_STACK, new ItemStack(IndustreonBlocks.FORGE_ANVIL.get()));
        this.guiHelper = guiHelper;
    }

    @SuppressWarnings("unchecked")
    private static <T> Class<T> castClass(Class<?> cls) {
        return (Class<T>) cls;
    }

    @Override
    public RecipeType<RecipeHolder<ForgingRecipe>> getRecipeType() {
        return RECIPE_TYPE;
    }

    @Override
    public Component getTitle() {
        return Component.translatable("recipe.industreon.forging");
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

    public void setRecipe(IRecipeLayoutBuilder builder, RecipeHolder<ForgingRecipe> holder, IFocusGroup focuses) {
        ForgingRecipe recipe = holder.value();

        builder.addSlot(RecipeIngredientRole.INPUT, 45, 22)
                .addIngredients(recipe.getIngredient())
                .setBackground(JEITextures.SLOT.getDrawable(guiHelper), -4, -4);

        builder.addSlot(RecipeIngredientRole.OUTPUT, 118, 22)
                .addItemStack(recipe.getResult())
                .setBackground(JEITextures.SLOT.getDrawable(guiHelper), -4, -4);

        if (!recipe.getByproduct().isEmpty()) {
            builder.addSlot(RecipeIngredientRole.OUTPUT, 142, 22)
                    .addItemStack(recipe.getByproduct().get())
                    .setBackground(JEITextures.SLOT.getDrawable(guiHelper), -4, -4);
        }
    }

    @Override
    public void draw(RecipeHolder<ForgingRecipe> holder, IRecipeSlotsView recipeSlotsView, GuiGraphics graphics, double mouseX, double mouseY) {
        JEITextures.PROCESSING_ARROW.render(graphics, 73, 22);
        JEITextures.FORGING.render(graphics, 5, 22);

        int count = holder.value().getBonks();
        String string = "x" + count;

        graphics.drawString(Minecraft.getInstance().font, Component.literal(string), 10, 10, 0xFFFFFFFF, true);
        renderTooltip(mouseX, mouseY, graphics);
    }

    public void renderTooltip(double mouseX, double mouseY, GuiGraphics guiGraphics) {
        if (mouseX >= 5 && mouseX <= 37 && mouseY >= 10 && mouseY <= 54) {
            Component string = Component.literal("After recipe is selected, hammer the Forge Anvil with a hammer");

            guiGraphics.renderTooltip(Minecraft.getInstance().font, string, (int) mouseX, (int) mouseY);
        }
    }
}
