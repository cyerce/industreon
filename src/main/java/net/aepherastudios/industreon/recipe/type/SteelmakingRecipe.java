package net.aepherastudios.industreon.recipe.type;

import net.aepherastudios.industreon.recipe.IndustreonRecipeTypes;
import net.aepherastudios.industreon.recipe.util.CountedIngredient;
import net.aepherastudios.industreon.recipe.util.TripleInput;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.fluids.FluidStack;

import java.util.Arrays;
import java.util.List;

public class SteelmakingRecipe implements Recipe<TripleInput> {
    private final List<CountedIngredient> ingredients;
    private final List<FluidStack> results;
    private int cookTime;

    public SteelmakingRecipe(List<CountedIngredient> ingredients, List<FluidStack> results, int cookTime) {
        this.ingredients = ingredients;
        this.results = results;
        this.cookTime = cookTime;
    }

    @Override
    public boolean matches(TripleInput input, Level level) {
        return getIngredientSlotAssignments(input) != null;
    }

    @Override
    public ItemStack assemble(TripleInput tripleInput, HolderLookup.Provider provider) {
        return ItemStack.EMPTY;
    }

    @Override
    public boolean canCraftInDimensions(int i, int i1) {
        return true;
    }

    @Override
    public ItemStack getResultItem(HolderLookup.Provider provider) {
        return ItemStack.EMPTY;
    }

    public List<FluidStack> getResults() {
        return List.copyOf(results);
    }

    @Override
    public NonNullList<Ingredient> getIngredients() {
        NonNullList<Ingredient> ingredients = NonNullList.create();

        for (CountedIngredient counted : this.ingredients) {
            ingredients.add(counted.getIngredient());
        }

        return ingredients;
    }

    public List<CountedIngredient> getCountedIngredients() {
        return ingredients;
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return IndustreonRecipeTypes.STEELMAKING_SERIALIZER.get();
    }

    @Override
    public RecipeType<?> getType() {
        return IndustreonRecipeTypes.STEELMAKING_TYPE.get();
    }

    public int getCookTime() {
        return cookTime;
    }

    public int[] getIngredientSlotAssignments(TripleInput input) {
        if (ingredients.isEmpty()) {
            return null;
        }

        int[] assignments = new int[ingredients.size()];
        Arrays.fill(assignments, -1);

        boolean[] usedSlots = new boolean[input.size()];

        if (matchesIngredients(input, usedSlots, assignments, 0)) {
            return assignments;
        }

        return null;
    }

    private boolean matchesIngredients(TripleInput input, boolean[] usedSlots,
                                       int[] assignments, int ingredientIndex) {
        if (ingredientIndex == ingredients.size()) {
            for (int i = 0; i < input.size(); i++) {
                if (!input.getItem(i).isEmpty() && !usedSlots[i]) {
                    return false;
                }
            }

            return true;
        }

        CountedIngredient required = ingredients.get(ingredientIndex);

        for (int slot = 0; slot < input.size(); slot++) {
            ItemStack stack = input.getItem(slot);

            if (usedSlots[slot] || stack.isEmpty()) {
                continue;
            }

            if (!required.getIngredient().test(stack)) {
                continue;
            }

            if (stack.getCount() < required.getCount()) {
                continue;
            }

            usedSlots[slot] = true;
            assignments[ingredientIndex] = slot;

            if (matchesIngredients(input, usedSlots, assignments, ingredientIndex + 1)) {
                return true;
            }

            usedSlots[slot] = false;
            assignments[ingredientIndex] = -1;
        }

        return false;
    }

}
