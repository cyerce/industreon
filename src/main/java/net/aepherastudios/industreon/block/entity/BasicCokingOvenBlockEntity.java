package net.aepherastudios.industreon.block.entity;

import net.aepherastudios.industreon.block.IndustreonBlockEntities;
import net.aepherastudios.industreon.block.custom.BasicCokingOvenBlock;
import net.aepherastudios.industreon.menu.custom.BasicCokingOvenMenu;
import net.aepherastudios.industreon.recipe.IndustreonRecipeTypes;
import net.aepherastudios.industreon.recipe.type.BasicCokingRecipe;
import net.aepherastudios.industreon.util.IHeatEmitter;
import net.aepherastudios.industreon.util.HeatLevel;
import net.aepherastudios.industreon.util.IndustreonItemHandler;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.Containers;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.SingleRecipeInput;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.items.ItemStackHandler;
import org.jetbrains.annotations.Nullable;

import java.util.Set;

public class BasicCokingOvenBlockEntity extends BlockEntity implements MenuProvider {

    public static final int INPUT_SLOT = 0;
    public static final int OUTPUT_SLOT = 1;
    private static int maxProgress = 1;

    protected final ContainerData data;
    private int progress = 0;

    @Nullable
    private BasicCokingRecipe currentRecipe = null;

    public final ItemStackHandler itemHandler = new ItemStackHandler(2) {
        @Override
        protected void onContentsChanged(int slot) {
            if (level != null && !level.isClientSide) {
                level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), 3);
            }
            setChanged();
            if (slot == 0) {
                currentRecipe = null;
            }
        }

        @Override
        public boolean isItemValid(int slot, ItemStack stack) {
            if (slot == 1) return false;
            return slot == 0;
        }
    };

    public final IndustreonItemHandler automationHandler = new IndustreonItemHandler(itemHandler, Set.of(INPUT_SLOT), Set.of(OUTPUT_SLOT));

    public BasicCokingOvenBlockEntity(BlockPos pos, BlockState blockState) {
        super(IndustreonBlockEntities.BASIC_COKING_OVEN_BE.get(), pos, blockState);
        this.data = new ContainerData() {
            @Override
            public int get(int i) {
                return switch (i) {
                    case 0 -> BasicCokingOvenBlockEntity.this.progress;
                    case 1 -> maxProgress;
                    default -> 0;
                };
            }

            @Override
            public void set(int i, int value) {
                if (i == 0) BasicCokingOvenBlockEntity.this.progress = value;
            }

            @Override
            public int getCount() {
                return 2;
            }
        };
    }

    public void serverTick(Level level, BlockPos pos, BlockState state, BasicCokingOvenBlockEntity be){
        HeatLevel heat = getHeatLevelBelow(level, pos);
        int progressAdd = 1;


        if (currentRecipe == null) {
            currentRecipe = findRecipe();
        }

        if (currentRecipe == null) {
            setLit(level, pos, state, false);
            progress = 0;
            maxProgress = 1;
            return;
        }

        if (!canOutput(currentRecipe)) {
            setLit(level, pos, state, false);
            return;
        }

        setLit(level, pos, state, true);
        maxProgress = currentRecipe.getCookTime();

        switch (heat) {
            case null -> progressAdd = 1;
            case UNHEATED -> progressAdd = 1;
            case LOW -> progressAdd = 2;
            case MEDIUM -> progressAdd = 3;
            case HIGH -> progressAdd = 4;
        }

        progress += progressAdd;

        if (progress >= maxProgress) {
            process(currentRecipe);
            progress = 0;
            currentRecipe = null;
        }

        setChanged();
    }

    private void process(BasicCokingRecipe recipe) {
        itemHandler.extractItem(INPUT_SLOT, 1,  false);

        ItemStack outputSlot = itemHandler.getStackInSlot(OUTPUT_SLOT);
        if (outputSlot.isEmpty()) {
            itemHandler.setStackInSlot(OUTPUT_SLOT, recipe.getResult());
        } else {
            outputSlot.grow(recipe.getResult().getCount());
        }

        level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), 3);

        setChanged();
    }

    private void setLit(Level level, BlockPos pos, BlockState state, boolean lit) {
        if (state.getValue(BasicCokingOvenBlock.LIT) != lit) {
            level.setBlockAndUpdate(pos, state.setValue(BasicCokingOvenBlock.LIT, lit));
        }
    }

    private static HeatLevel getHeatLevelBelow(Level level, BlockPos pos) {
        BlockEntity below = level.getBlockEntity(pos.below());
        if (below instanceof IHeatEmitter heatEmitter) {
            return heatEmitter.getHeatLevel();
        }
        return HeatLevel.UNHEATED;
    }

    @Override
    public Component getDisplayName() {
        return Component.translatable("block.industreon.coking_oven");
    }

    @Override
    public @Nullable AbstractContainerMenu createMenu(int pContainerId, Inventory pPlayerInventory, Player pPlayer) {
        return new BasicCokingOvenMenu(pContainerId, pPlayerInventory, this, this.data);
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        tag.put("inventory", itemHandler.serializeNBT(registries));
        tag.putInt("progress", progress);
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        itemHandler.deserializeNBT(registries, tag.getCompound("inventory"));
        progress = tag.getInt("progress");
    }

    public void drops() {
        SimpleContainer inventory = new SimpleContainer(itemHandler.getSlots());
        for (int i = 0; i < itemHandler.getSlots(); i++) {
            inventory.setItem(i, itemHandler.getStackInSlot(i));
        }
        Containers.dropContents(this.level, this.worldPosition, inventory);
    }

    @Nullable
    private BasicCokingRecipe findRecipe() {
        if (level == null) return null;
        ItemStack input = itemHandler.getStackInSlot(INPUT_SLOT);
        if (input.isEmpty()) return null;
        SingleRecipeInput recipeInput = new SingleRecipeInput(input);
        return level.getRecipeManager()
                .getRecipeFor(IndustreonRecipeTypes.BASIC_COKING_TYPE.get(), recipeInput, level)
                .map(RecipeHolder::value)
                .orElse(null);
    }

    private boolean canOutput(BasicCokingRecipe recipe) {
        ItemStack outputSlot = itemHandler.getStackInSlot(OUTPUT_SLOT);
        ItemStack recipeResult = recipe.getResult();

        if (outputSlot.isEmpty()) return true;
        if (!ItemStack.isSameItemSameComponents(outputSlot, recipeResult)) return false;
        return outputSlot.getCount() + recipeResult.getCount() <= outputSlot.getMaxStackSize();
    }

    public IndustreonItemHandler getInventory() {
        return automationHandler;
    }
}
