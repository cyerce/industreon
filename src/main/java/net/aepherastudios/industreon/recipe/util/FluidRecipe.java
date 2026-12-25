package net.aepherastudios.industreon.recipe.util;

import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.fluids.crafting.FluidIngredient;
import net.neoforged.neoforge.fluids.crafting.SizedFluidIngredient;

public abstract class FluidRecipe implements Recipe<FluidRecipeInput> {

    private final SizedFluidIngredient input;

    public FluidRecipe(SizedFluidIngredient input) {
        this.input = input;
    }

    public SizedFluidIngredient getFluidIngredient() {
        return input;
    }

    public int getRequiredAmount() {
        return input.amount();
    }

    @Override
    public boolean matches(FluidRecipeInput input, Level level) {
        return !input.isEmpty()
                && this.input.test(input.getFluidStack());
    }
}
