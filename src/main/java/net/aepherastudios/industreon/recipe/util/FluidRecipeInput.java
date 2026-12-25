package net.aepherastudios.industreon.recipe.util;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeInput;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.neoforge.fluids.FluidStack;

public class FluidRecipeInput implements RecipeInput {

    private final FluidStack fluid;

    public FluidRecipeInput(FluidStack fluid) {
        this.fluid = fluid.copy();
    }

    public Fluid getFluid() {
        return fluid.getFluid();
    }

    public int getAmount() {
        return fluid.getAmount();
    }

    public boolean isEmpty() {
        return fluid.isEmpty();
    }

    @Override
    public ItemStack getItem(int i) {
        return ItemStack.EMPTY;
    }

    @Override
    public int size() {
        return 0;
    }

    public FluidStack getFluidStack() {
        return fluid;
    }
}
