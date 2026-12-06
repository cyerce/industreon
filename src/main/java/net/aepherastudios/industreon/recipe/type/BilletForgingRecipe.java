package net.aepherastudios.industreon.recipe.type;

import net.aepherastudios.industreon.Industreon;
import net.aepherastudios.industreon.recipe.IndustreonRecipeTypes;
import net.aepherastudios.industreon.recipe.util.CountedIngredient;
import net.minecraft.core.HolderLookup;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.crafting.SingleRecipeInput;
import net.minecraft.world.level.Level;

public class BilletForgingRecipe implements Recipe<SingleRecipeInput> {
    private final CountedIngredient ingredient;
    private final ItemStack result;
    private final int cookTime;
    private final BilletSize billetSize;

    public BilletForgingRecipe(CountedIngredient ingredient, ItemStack result, int cookTime, String billetSize) {
        this.ingredient = ingredient;
        this.result = result;
        this.cookTime = cookTime;
        this.billetSize = BilletSize.fromString(billetSize);
    }

    @Override
    public boolean matches(SingleRecipeInput singleRecipeInput, Level level) {
        return ingredient.getIngredient().test(singleRecipeInput.item()) && singleRecipeInput.item().getCount() >= ingredient.getCount();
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
        return IndustreonRecipeTypes.BILLET_FORGING_SERIALIZER.get();
    }

    @Override
    public RecipeType<?> getType() {
        return IndustreonRecipeTypes.BILLET_FORGING_TYPE.get();
    }

    public ItemStack getResult() {
        return result.copy();
    }

    public int getCookTime() {
        return cookTime;
    }

    public CountedIngredient getIngredient() {
        return ingredient;
    }

    public BilletSize getBilletSize() {
        return billetSize;
    }

    public String getBilletSizeString() {
        return billetSize.toString();
    }

    public enum BilletSize {
        SMALL("small"),
        MEDIUM("medium"),
        LARGE("large");

        private final String serializedName;

        BilletSize(String serializedName) {
            this.serializedName = serializedName;
        }

        public String toString() {
            return serializedName;
        }

        public static BilletSize fromString(String serializedName) {
            try {
                return BilletSize.valueOf(serializedName.toUpperCase());
            } catch (IllegalArgumentException e) {
                Industreon.LOGGER.error("Unexpected Billet Size: {}", serializedName);
                return null;
            }
        }
    }
}
