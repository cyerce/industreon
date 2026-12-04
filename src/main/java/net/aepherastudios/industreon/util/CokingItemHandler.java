package net.aepherastudios.industreon.util;

import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.items.ItemStackHandler;

public class CokingItemHandler extends ItemStackHandler {

    public CokingItemHandler(int slots){
        super(slots);
    }

    public void consumeIngredient(int count) {
        ItemStack stack = getStackInSlot(0);

        if (!stack.isEmpty()) {
            stack.shrink(count);
            onContentsChanged(0);
        }
    }

}
