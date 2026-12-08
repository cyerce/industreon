package net.aepherastudios.industreon.block.entity;

import net.aepherastudios.industreon.block.IndustreonBlockEntities;
import net.aepherastudios.industreon.block.custom.AlloyerBlock;
import net.aepherastudios.industreon.item.custom.TongsItem;
import net.aepherastudios.industreon.menu.custom.BilletForgeMenu;
import net.aepherastudios.industreon.recipe.IndustreonRecipeTypes;
import net.aepherastudios.industreon.recipe.type.BilletForgingRecipe;
import net.aepherastudios.industreon.util.IndustreonItemHandler;
import net.aepherastudios.industreon.util.TongsInteractable;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.*;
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

public class BilletForgeBlockEntity extends BlockEntity implements MenuProvider, TongsInteractable {

    private static final int INPUT_SLOT = 0;
    private static final int OUTPUT_SLOT = 1;
    private static final int FUEL_SLOT = 2;
    private static int maxProgress = 1;

    private BilletForgingRecipe.BilletSize billetSize;
    private int litTime;
    private int litDuration;
    protected final ContainerData data;
    private int progress = 0;

    @Nullable
    private BilletForgingRecipe currentRecipe = null;

    public final ItemStackHandler itemHandler = new ItemStackHandler(3) {
        @Override
        protected void onContentsChanged(int slot) {
            if (level != null && !level.isClientSide) {
                level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), 3);
            }
            setChanged();
            if (slot == INPUT_SLOT) {
                currentRecipe = null;
                progress = 0;
            }
        }

        @Override
        public boolean isItemValid(int slot, ItemStack stack) {
            if (slot == OUTPUT_SLOT) return false;
            if (slot == FUEL_SLOT) return stack.getBurnTime(null) > 0;
            return slot == INPUT_SLOT;
        }

    };

    public final IndustreonItemHandler automationHandler = new IndustreonItemHandler(itemHandler, Set.of(INPUT_SLOT), Set.of(OUTPUT_SLOT));

    public BilletForgeBlockEntity(BlockPos pos, BlockState blockState) {
        super(IndustreonBlockEntities.BILLET_FORGE_BE.get(), pos, blockState);
        this.billetSize = BilletForgingRecipe.BilletSize.SMALL;
        this.data = new ContainerData() {
            @Override
            public int get(int i) {
                return switch (i) {
                    case 0 -> BilletForgeBlockEntity.this.progress;
                    case 1 -> maxProgress;
                    case 2 -> litTime;
                    case 3 -> litDuration;
                    case 4 -> billetSize.ordinal();
                    default -> 0;
                };
            }

            @Override
            public void set(int i, int value) {
                switch (i) {
                    case 0 -> BilletForgeBlockEntity.this.progress = value;
                    case 1 -> BilletForgeBlockEntity.this.maxProgress = value;
                    case 2 -> BilletForgeBlockEntity.this.litTime = value;
                    case 3 -> BilletForgeBlockEntity.this.litDuration = value;
                    case 4 -> billetSize = BilletForgingRecipe.BilletSize.values()[value];
                }
            }

            @Override
            public int getCount() {
                return 5;
            }
        };
    }

    @Override
    public Packet<ClientGamePacketListener> getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    @Override
    public Component getDisplayName() {
        return Component.translatable("block.industreon.billet_forge");
    }

    @Override
    public @Nullable AbstractContainerMenu createMenu(int i, Inventory inventory, Player player) {
        return new BilletForgeMenu(i, inventory, this, this.data);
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
    private BilletForgingRecipe findRecipe() {
        if (level == null) return null;

        ItemStack input = itemHandler.getStackInSlot(INPUT_SLOT);
        if (input.isEmpty()) return null;

        return level.getRecipeManager()
                .getAllRecipesFor(IndustreonRecipeTypes.BILLET_FORGING_TYPE.get())
                .stream()
                .map(RecipeHolder::value)
                .filter(recipe -> recipe.getBilletSize() == billetSize)
                .filter(recipe -> recipe.getIngredient().matches(input))
                .findFirst()
                .orElse(null);
    }

    private boolean canOutput(BilletForgingRecipe recipe) {
        ItemStack outputSlot = itemHandler.getStackInSlot(OUTPUT_SLOT);
        ItemStack recipeResult = recipe.getResult().copy();

        if (outputSlot.isEmpty()) return true;
        if (!ItemStack.isSameItemSameComponents(outputSlot, recipeResult)) return false;
        return outputSlot.getCount() + recipeResult.getCount() <= outputSlot.getMaxStackSize();
    }

    public IndustreonItemHandler getInventory() {
        return automationHandler;
    }

    private void setLit(Level level, BlockPos pos, BlockState state, boolean lit) {
        if (state.getValue(AlloyerBlock.LIT) != lit) {
            level.setBlockAndUpdate(pos, state.setValue(AlloyerBlock.LIT, lit));
        }
    }

    public BilletForgingRecipe.BilletSize getBilletSize() {
        return BilletForgingRecipe.BilletSize.values()[data.get(4)];
    }

    public void setBilletSize(BilletForgingRecipe.BilletSize billetSize) {
        if (this.billetSize == billetSize) return;

        currentRecipe = null;
        progress = 0;
        this.billetSize = billetSize;
        setChanged();
    }

    public void serverTick(Level level, BlockPos pos, BlockState state, BilletForgeBlockEntity be) {
        boolean wasLit = litTime > 0;
        boolean litChanged = false;

        if (litTime > 0) {
            litTime--;
        }

        if (billetSize == null) {
            billetSize = BilletForgingRecipe.BilletSize.SMALL;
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

        if (litTime <= 0 && canOutput(currentRecipe)) {
            ItemStack fuel = itemHandler.getStackInSlot(FUEL_SLOT);
            int burnTime = fuel.getBurnTime(null);

            if (!fuel.isEmpty() && burnTime > 0) {
                litTime = burnTime;
                litDuration = burnTime;
                fuel.shrink(1);
                setChanged();
            } else {
                litDuration = 0;
            }
        }

        boolean isLit = litTime > 0;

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

    private void process(BilletForgingRecipe recipe) {
        itemHandler.extractItem(INPUT_SLOT, recipe.getIngredient().getCount(),  false);

        ItemStack outputSlot = itemHandler.getStackInSlot(OUTPUT_SLOT);
        if (outputSlot.isEmpty()) {
            itemHandler.setStackInSlot(OUTPUT_SLOT, recipe.getResult().copy());
        } else {
            outputSlot.grow(recipe.getResult().copy().getCount());
        }

        level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), 3);

        setChanged();
    }

    @Override
    public InteractionResult interactWithTongs(TongsItem.TongsState tongsState, ItemStack tongsItem) {
        if (tongsState != null) {
            return InteractionResult.PASS;
        } else {
            if (itemHandler.getStackInSlot(OUTPUT_SLOT).isEmpty()) {
                return InteractionResult.PASS;
            } else {
                if (level.isClientSide()) return InteractionResult.SUCCESS;
                TongsItem.setHeldItem(tongsItem, itemHandler.getStackInSlot(OUTPUT_SLOT).copyWithCount(1));
                itemHandler.getStackInSlot(OUTPUT_SLOT).shrink(1);
                return InteractionResult.SUCCESS;
            }
        }
    }
}
