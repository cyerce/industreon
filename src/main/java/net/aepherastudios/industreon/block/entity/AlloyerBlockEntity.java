package net.aepherastudios.industreon.block.entity;

import net.aepherastudios.industreon.block.IndustreonBlockEntities;
import net.aepherastudios.industreon.block.custom.AlloyerBlock;
import net.aepherastudios.industreon.menu.custom.AlloyerMenu;
import net.aepherastudios.industreon.recipe.IndustreonRecipeTypes;
import net.aepherastudios.industreon.recipe.type.AlloyingRecipe;
import net.aepherastudios.industreon.recipe.util.TripleInput;
import net.aepherastudios.industreon.recipe.util.CountedIngredient;
import net.aepherastudios.industreon.util.IndustreonItemHandler;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.Containers;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.items.ItemStackHandler;
import org.jetbrains.annotations.Nullable;

import java.util.Set;

public class AlloyerBlockEntity extends BlockEntity implements MenuProvider {

    public static final int INPUT_SLOT_1 = 0;
    public static final int INPUT_SLOT_2 = 1;
    public static final int INPUT_SLOT_3 = 2;
    public static final int FUEL_SLOT = 3;
    public static final int OUTPUT_SLOT = 4;
    private static int maxProgress = 1;

    private int litTime;
    private int litDuration;

    protected final ContainerData data;
    private int progress = 0;

    @Nullable
    private AlloyingRecipe currentRecipe = null;

    public final ItemStackHandler itemHandler = new ItemStackHandler(5) {
        @Override
        protected void onContentsChanged(int slot) {
            if (level != null && !level.isClientSide) {
                level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), 3);
            }
            setChanged();
            if (slot == INPUT_SLOT_1 || slot == INPUT_SLOT_2 || slot == INPUT_SLOT_3) {
                currentRecipe = null;
            }
        }

        @Override
        public boolean isItemValid(int slot, ItemStack stack) {
            if (slot == OUTPUT_SLOT) return false;
            if (slot == INPUT_SLOT_1 || slot == INPUT_SLOT_2 || slot == INPUT_SLOT_3) return true;
            return slot == FUEL_SLOT && stack.getBurnTime(null) > 0;
        }
    };

    public final IndustreonItemHandler automationHandler = new IndustreonItemHandler(itemHandler, Set.of(INPUT_SLOT_1, INPUT_SLOT_2, INPUT_SLOT_3), Set.of(OUTPUT_SLOT));

    public AlloyerBlockEntity(BlockPos pos, BlockState blockState) {
        super(IndustreonBlockEntities.ALLOYER_BE.get(), pos, blockState);
        this.data = new ContainerData() {
            @Override
            public int get(int i) {
                return switch (i) {
                    case 0 -> AlloyerBlockEntity.this.progress;
                    case 1 -> maxProgress;
                    case 2 -> litTime;
                    case 3 -> litDuration;
                    default -> 0;
                };
            }

            @Override
            public void set(int i, int value) {
                switch (i) {
                    case 0 -> AlloyerBlockEntity.this.progress = value;
                    case 1 -> AlloyerBlockEntity.this.maxProgress = value;
                    case 2 -> AlloyerBlockEntity.this.litTime = value;
                    case 3 -> AlloyerBlockEntity.this.litDuration = value;
                }
            }
            @Override
            public int getCount() {
                return 4;
            }
        };
    }

    @Override
    public Packet<ClientGamePacketListener> getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    public void serverTick(Level level, BlockPos pos, BlockState state, AlloyerBlockEntity be) {
        boolean wasLit = be.litTime > 0;
        boolean litChanged = false;

        if (be.litTime > 0) {
            be.litTime--;
        }

        if (currentRecipe == null) {
            currentRecipe = findRecipe();
        }

        if (currentRecipe == null) {
            setLit(level, pos, state, false);
            progress = 0;
            maxProgress = 1;
            return;
        }

        if (be.litTime <= 0 && canOutput(currentRecipe)) {
            ItemStack fuel = be.itemHandler.getStackInSlot(FUEL_SLOT);
            int burnTime = fuel.getBurnTime(null);

            if (!fuel.isEmpty() && burnTime > 0) {
                be.litTime = burnTime;
                be.litDuration = burnTime;
                fuel.shrink(1);
                be.setChanged();
            } else {
                be.litDuration = 0;
            }
        }

        boolean isLit = be.litTime > 0;

        if (isLit != wasLit) {
            litChanged = true;
        }

        if (litChanged) {
            setLit(level, pos, state, isLit);
        }

        if (litTime <= 0) {
            return;
        }

        if (!canOutput(currentRecipe)) {
            return;
        }

        maxProgress = currentRecipe.getCookTime();
        progress++;

        if (progress >= maxProgress) {
            process(currentRecipe);
            progress = 0;
            currentRecipe = null;
        }

        setChanged();
    }

    private void process(AlloyingRecipe recipe) {
        TripleInput input = new TripleInput(
                itemHandler.getStackInSlot(0),
                itemHandler.getStackInSlot(1),
                itemHandler.getStackInSlot(2)
        );

        int[] assignments = recipe.getIngredientSlotAssignments(input);

        if (assignments == null) {
            return;
        }

        for (int i = 0; i < assignments.length; i++) {
            CountedIngredient ingredient = recipe.getCountedIngredients().get(i);

            itemHandler.extractItem(
                    assignments[i],
                    ingredient.getCount(),
                    false
            );
        }

        ItemStack result = recipe.getResults();
        ItemStack outputSlot = itemHandler.getStackInSlot(OUTPUT_SLOT);

        if (outputSlot.isEmpty()) {
            itemHandler.setStackInSlot(OUTPUT_SLOT, result);
        } else {
            outputSlot.grow(result.getCount());
        }

        level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), 3);
        setChanged();
    }

    private void setLit(Level level, BlockPos pos, BlockState state, boolean lit) {
        if (state.getValue(AlloyerBlock.LIT) != lit) {
            level.setBlockAndUpdate(pos, state.setValue(AlloyerBlock.LIT, lit));
        }
    }

    // Cyerce was here. Cyerce was there. Cyerce was everywhere. Cyerce wrote the mod so that kinda makes sense

        @Override
    public Component getDisplayName() {
        return Component.translatable("block.industreon.alloyer");
    }

    @Override
    public @Nullable AbstractContainerMenu createMenu(int i, Inventory inventory, Player player) {
        return new AlloyerMenu(i, inventory, this, this.data);
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        tag.put("inventory", itemHandler.serializeNBT(registries));
        tag.putInt("progress", progress);
        tag.putInt("lit_time", litTime);
        tag.putInt("lit_duration", litDuration);
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        itemHandler.deserializeNBT(registries, tag.getCompound("inventory"));
        progress = tag.getInt("progress");
        litTime = tag.getInt("lit_time");
        litDuration = tag.getInt("lit_duration");
    }

    public void drops() {
        SimpleContainer inventory = new SimpleContainer(itemHandler.getSlots());
        for (int i = 0; i < itemHandler.getSlots(); i++) {
            inventory.setItem(i, itemHandler.getStackInSlot(i));
        }
        Containers.dropContents(this.level, this.worldPosition, inventory);
    }

    @Nullable
    private AlloyingRecipe findRecipe() {
        if (level == null) return null;
        TripleInput recipeInput = new TripleInput(itemHandler.getStackInSlot(0), itemHandler.getStackInSlot(1), itemHandler.getStackInSlot(2));

        return level.getRecipeManager()
                .getRecipeFor(IndustreonRecipeTypes.ALLOYING_TYPE.get(), recipeInput, level)
                .map(RecipeHolder::value)
                .orElse(null);
    }

    private boolean canOutput(AlloyingRecipe recipe) {
        ItemStack outputSlot = itemHandler.getStackInSlot(OUTPUT_SLOT);
        ItemStack recipeResult = recipe.getResults();

        if (outputSlot.isEmpty()) return true;
        if (!ItemStack.isSameItemSameComponents(outputSlot, recipeResult)) return false;
        return outputSlot.getCount() + recipeResult.getCount() <= outputSlot.getMaxStackSize();
    }

    public IndustreonItemHandler getInventory() {
        return automationHandler;
    }
}
