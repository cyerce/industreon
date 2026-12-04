package net.aepherastudios.industreon.recipe.util;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeInput;

public record TripleInput(ItemStack first, ItemStack second, ItemStack third) implements RecipeInput {

    @Override
    public ItemStack getItem(int i) {
        return switch (i) {
            case 0 -> first;
            case 1 -> second;
            case 2 -> third;
            default -> throw new IndexOutOfBoundsException("Invalid slot: " + i);
        };
    }

    @Override
    public int size() {
        return 3;
    }
}
