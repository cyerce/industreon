package net.aepherastudios.industreon.util;

import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.items.IItemHandler;

import java.util.Set;

public class IndustreonItemHandler implements IItemHandler {

    private final IItemHandler inventory;
    private final Set<Integer> inputSlots;
    private final Set<Integer> outputSlots;

    public IndustreonItemHandler(IItemHandler inventory, Set<Integer> inputSlots, Set<Integer> outputSlots) {
        this.inventory = inventory;
        this.inputSlots = inputSlots;
        this.outputSlots = outputSlots;
    }

    @Override
    public ItemStack insertItem(int slot, ItemStack stack, boolean simulate) {
        if (!inputSlots.contains(slot)) {
            return stack;
        }

        return inventory.insertItem(slot, stack, simulate);
    }

    @Override
    public ItemStack extractItem(int slot, int amount, boolean simulate) {
        if (!outputSlots.contains(slot)) {
            return ItemStack.EMPTY;
        }

        return inventory.extractItem(slot, amount, simulate);
    }

    @Override
    public int getSlots() {
        return inventory.getSlots();
    }

    @Override
    public ItemStack getStackInSlot(int slot) {
        return inventory.getStackInSlot(slot);
    }

    @Override
    public int getSlotLimit(int slot) {
        return inventory.getSlotLimit(slot);
    }

    @Override
    public boolean isItemValid(int slot, ItemStack stack) {
        return inputSlots.contains(slot) && inventory.isItemValid(slot, stack);
    }

    public Set<Integer> getInputSlots() {
        return inputSlots;
    }

    public Set<Integer> getOutputSlots() {
        return outputSlots;
    }
}
