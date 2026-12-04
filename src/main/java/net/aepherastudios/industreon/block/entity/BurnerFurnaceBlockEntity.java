package net.aepherastudios.industreon.block.entity;

import net.aepherastudios.industreon.block.IndustreonBlockEntities;
import net.aepherastudios.industreon.menu.custom.BurnerFurnaceMenu;
import net.aepherastudios.industreon.util.IHeatEmitter;
import net.aepherastudios.industreon.util.HeatLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.RegistryAccess;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Mth;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.items.ItemStackHandler;
import org.jetbrains.annotations.Nullable;

import java.util.Optional;

public class BurnerFurnaceBlockEntity extends BlockEntity implements MenuProvider {

    private static final int SLOT_INPUT = 0;
    private static final int SLOT_OUTPUT = 1;
    private static final int UNCOOK_RATE = 2;

    private final ItemStackHandler itemHandler = new ItemStackHandler(2) {
        @Override
        protected void onContentsChanged(int slot) {
            setChanged();
        }

        @Override
        public boolean isItemValid(int slot, ItemStack stack) {
            return slot == SLOT_INPUT;
        }
    };

    private int cookingProgress;
    private int cookingTotalTime;

    private final ContainerData containerData = new ContainerData() {
        @Override
        public int get(int index) {
            return switch (index) {
                case 0 -> cookingProgress;
                case 1 -> cookingTotalTime;
                default -> 0;
            };
        }

        @Override
        public void set(int index, int value) {
            switch (index) {
                case 0 -> cookingProgress = value;
                case 1 -> cookingTotalTime = value;
            }
        }

        @Override
        public int getCount() {
            return 2;
        }
    };

    public ContainerData getContainerData() {
        return containerData;
    }

    public BurnerFurnaceBlockEntity(BlockPos pos, BlockState blockState) {
        super(IndustreonBlockEntities.BURNER_FURNACE_BE.get(), pos, blockState);
    }

    public static void serverTick(Level level, BlockPos pos, BlockState state, BurnerFurnaceBlockEntity be) {
        HeatLevel heat = getHeatLevelBelow(level, pos);
        ItemStack input = be.itemHandler.getStackInSlot(SLOT_INPUT);

        if (heat == HeatLevel.UNHEATED || input.isEmpty()) {
            be.coolDown();
            return;
        }

        RecipeManager recipeManager = level.getRecipeManager();
        SingleRecipeInput recipeInput = new SingleRecipeInput(input);
        Optional<RecipeHolder<SmeltingRecipe>> recipe =
                recipeManager.getRecipeFor(RecipeType.SMELTING, recipeInput, level);

        if (recipe.isEmpty() || !be.canSmelt(recipe.get(), recipeInput, level.registryAccess())) {
            be.coolDown();
            return;
        }

        be.cookingTotalTime = recipe.get().value().getCookingTime();
        be.cookingProgress += getProgressPerTick(heat);

        if (be.cookingProgress >= be.cookingTotalTime) {
            be.cookingProgress = 0;
            be.craftItem(recipe.get(), recipeInput, level.registryAccess());
        }

        be.setChanged();
    }

    private static int getProgressPerTick(HeatLevel heat) {
        return switch (heat) {
            case LOW -> 1;
            case MEDIUM -> 2;
            case HIGH -> 3;
            case UNHEATED -> 0;
        };
    }

    private static HeatLevel getHeatLevelBelow(Level level, BlockPos pos) {
        BlockEntity below = level.getBlockEntity(pos.below());
        if (below instanceof IHeatEmitter heatEmitter) {
            return heatEmitter.getHeatLevel();
        }
        return HeatLevel.UNHEATED;
    }

    private void coolDown() {
        if (cookingProgress > 0) {
            cookingProgress = Mth.clamp(cookingProgress - UNCOOK_RATE, 0, cookingTotalTime);
            setChanged();
        }
    }

    private boolean canSmelt(RecipeHolder<SmeltingRecipe> recipe, SingleRecipeInput input, RegistryAccess registryAccess) {
        ItemStack result = recipe.value().assemble(input, registryAccess);
        if (result.isEmpty()) {
            return false;
        }

        ItemStack output = itemHandler.getStackInSlot(SLOT_OUTPUT);
        if (output.isEmpty()) {
            return true;
        }
        if (!ItemStack.isSameItemSameComponents(output, result)) {
            return false;
        }

        int newCount = output.getCount() + result.getCount();
        return newCount <= itemHandler.getSlotLimit(SLOT_OUTPUT) && newCount <= output.getMaxStackSize();
    }

    private void craftItem(RecipeHolder<SmeltingRecipe> recipe, SingleRecipeInput input, RegistryAccess registryAccess) {
        ItemStack inputStack = itemHandler.getStackInSlot(SLOT_INPUT);
        ItemStack result = recipe.value().assemble(input, registryAccess);

        ItemStack output = itemHandler.getStackInSlot(SLOT_OUTPUT);
        if (output.isEmpty()) {
            itemHandler.setStackInSlot(SLOT_OUTPUT, result.copy());
        } else {
            output.grow(result.getCount());
        }

        inputStack.shrink(1);
    }

    public ItemStackHandler getItemHandler() {
        return itemHandler;
    }

    public int getCookingProgress() {
        return cookingProgress;
    }

    public int getCookingTotalTime() {
        return cookingTotalTime;
    }

    @Override
    public Component getDisplayName() {
        return Component.translatable("block.industreon.burner_furnace");
    }

    @Override
    public @Nullable AbstractContainerMenu createMenu(int containerId, Inventory inventory, Player player) {
        return new BurnerFurnaceMenu(containerId, inventory, this);
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        tag.put("Inventory", itemHandler.serializeNBT(registries));
        tag.putInt("CookingProgress", cookingProgress);
        tag.putInt("CookingTotalTime", cookingTotalTime);
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        itemHandler.deserializeNBT(registries, tag.getCompound("Inventory"));
        cookingProgress = tag.getInt("CookingProgress");
        cookingTotalTime = tag.getInt("CookingTotalTime");
    }
}