package net.aepherastudios.industreon.recipe.type;

import net.aepherastudios.industreon.recipe.IndustreonRecipeTypes;
import net.minecraft.core.HolderLookup;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.Level;

import java.util.Optional;

public class ForgingRecipe implements Recipe<SingleRecipeInput> {

    private final Ingredient ingredient;
    private final ItemStack result;
    private final int bonks;
    private final float pitch;
    private final Optional<Integer> experience;
    private final Optional<ItemStack> byproduct;

    public ForgingRecipe(Ingredient ingredient, ItemStack result, int bonks, float pitch, Optional<Integer> experience, Optional<ItemStack> byproduct) {
        this.ingredient = ingredient;
        this.result = result;
        this.bonks = bonks;
        this.pitch = pitch;
        this.experience = experience;
        this.byproduct = byproduct;
    }

    public Ingredient getIngredient() {
        return ingredient;
    }

    public ItemStack getResult() {
        return result.copy();
    }

    public int getBonks() {
        return bonks;
    }

    public float getPitch() {
        return pitch;
    }

    public Optional<ItemStack> getByproduct() {
        return byproduct;
    }

    public Optional<Integer> getExperience() {
        return experience;
    }

    @Override
    public boolean matches(SingleRecipeInput singleRecipeInput, Level level) {
        return ingredient.test(singleRecipeInput.item());
    }

    @Override
    public ItemStack assemble(SingleRecipeInput singleRecipeInput, HolderLookup.Provider provider) {
        return result.copy();
    }

    @Override
    public boolean canCraftInDimensions(int i, int i1) {
        return true;
    }

    @Override
    public ItemStack getResultItem(HolderLookup.Provider provider) {
        return result.copy();
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return IndustreonRecipeTypes.FORGING_SERIALIZER.get();
    }

    @Override
    public RecipeType<?> getType() {
        return IndustreonRecipeTypes.FORGING_TYPE.get();
    }
}
