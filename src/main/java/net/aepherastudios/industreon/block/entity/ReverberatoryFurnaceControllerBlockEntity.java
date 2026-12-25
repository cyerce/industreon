package net.aepherastudios.industreon.block.entity;

import net.aepherastudios.industreon.Industreon;
import net.aepherastudios.industreon.block.IndustreonBlockEntities;
import net.aepherastudios.industreon.block.custom.ReverberatoryFurnaceControllerBlock;
import net.aepherastudios.industreon.item.custom.TongsItem;
import net.aepherastudios.industreon.menu.custom.BilletForgeMenu;
import net.aepherastudios.industreon.menu.custom.ReverberatoryFurnaceControllerMenu;
import net.aepherastudios.industreon.multiblock.*;
import net.aepherastudios.industreon.recipe.IndustreonRecipeTypes;
import net.aepherastudios.industreon.recipe.type.PuddlingRecipe;
import net.aepherastudios.industreon.recipe.util.FluidRecipeInput;
import net.aepherastudios.industreon.util.IndustreonItemHandler;
import net.aepherastudios.industreon.util.NamedFluidTank;
import net.aepherastudios.industreon.util.NamedFluidTankHolder;
import net.aepherastudios.industreon.util.TongsInteractable;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.*;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.capability.IFluidHandler;
import net.neoforged.neoforge.items.ItemStackHandler;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.Set;

public class ReverberatoryFurnaceControllerBlockEntity extends BlockEntity implements MenuProvider, IHaveMultiblock, IHaveTank, IHaveInventory, IHaveChimney, TongsInteractable {

    public static final int OUTPUT_SLOT = 0;
    public static final int TOTAL_STIRS = 10;

    protected final ContainerData data;
    private int progress = 0;
    private boolean assembled;
    private boolean active;
    public Direction assembledDirection;

    @Nullable
    private PuddlingRecipe currentRecipe = null;

    public final ItemStackHandler itemHandler = new ItemStackHandler(1) {
        @Override
        protected void onContentsChanged(int slot) {
            if (level != null && !level.isClientSide) {
                level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), 3);
            }
            setChanged();
        }

        @Override
        public boolean isItemValid(int slot, ItemStack stack) {
            return false;
        }

        @Override
        public ItemStack extractItem(int slot, int amount, boolean simulate) {
            if (slot == 0) {
                return ItemStack.EMPTY;
            }

            return super.extractItem(slot, amount, simulate);
        }
    };

    public final IndustreonItemHandler automationHandler = new IndustreonItemHandler(itemHandler, Set.of(), Set.of(OUTPUT_SLOT));

    private final NamedFluidTank moltenPigIronTank = new NamedFluidTank(8000, "molten_pig_iron") {
        @Override
        protected void onContentsChanged() {
            if (level != null && !level.isClientSide) {
                level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), 3);
            }
            setChanged();
        }
    };

    private final NamedFluidTankHolder fluidTankHolder = new NamedFluidTankHolder(new ArrayList<>());

    public ReverberatoryFurnaceControllerBlockEntity(BlockPos pos, BlockState blockState) {
        super(IndustreonBlockEntities.REVERBERATORY_FURNACE_CONTROLLER_BE.get(), pos, blockState);
        this.assembled = false;
        this.data = new ContainerData() {
            @Override
            public int get(int i) {
                if (i == 0) {
                    return ReverberatoryFurnaceControllerBlockEntity.this.progress;
                } else {
                    return TOTAL_STIRS;
                }
            }

            @Override
            public void set(int i, int value) {
                if (i == 0) ReverberatoryFurnaceControllerBlockEntity.this.progress = value;
            }

            @Override
            public int getCount() {
                return 2;
            }
        };

        fluidTankHolder.getNamedFluidTanks().add(moltenPigIronTank);
    }

    @Override
    public Component getDisplayName() {
        return Component.translatable("multiblock.industreon.reverberatory_furnace");
    }

    @Override
    public @Nullable AbstractContainerMenu createMenu(int i, Inventory inventory, Player player) {
        return new ReverberatoryFurnaceControllerMenu(i, inventory, this, this.data);
    }

    @Override
    public boolean isActive() {
        return active;
    }

    @Override
    public IndustreonItemHandler getInventory() {
        return automationHandler;
    }

    @Override
    public void setAssembled(boolean assembled) {
        this.assembled = assembled;
    }

    @Override
    public boolean isAssembled() {
        return assembled;
    }

    @Override
    public boolean attemptValidate(Direction faceClicked, Level level, BlockPos pos) {
        boolean valid = MultiblockValidator.validate(faceClicked, level, pos, "reverberatory_furnace");
        if (valid) {
            setAssembled(true);
            assembledDirection = MultiblockValidator.getFinalFace(faceClicked);
            MultiblockValidator.setPorts(assembledDirection, level, pos, "reverberatory_furnace");
            return true;
        } else {
            setAssembled(false);
            return false;
        }
    }

    @Override
    public NamedFluidTank getFluidTank(String tankName) {
        return moltenPigIronTank;
    }

    @Override
    public Packet<ClientGamePacketListener> getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    @Override
    public CompoundTag getUpdateTag(HolderLookup.Provider registries) {
        CompoundTag tag = new CompoundTag();
        tag.put("tank", moltenPigIronTank.writeToNBT(registries, new CompoundTag()));
        tag.put("inventory", itemHandler.serializeNBT(registries));
        return tag;
    }

    @Override
    public void handleUpdateTag(CompoundTag tag, HolderLookup.Provider registries) {
        moltenPigIronTank.readFromNBT(registries, tag.getCompound("tank"));
        itemHandler.deserializeNBT(registries, tag.getCompound("inventory"));
    }

    private void setLit(Level level, BlockPos pos, BlockState state, boolean lit) {
        if (state.getValue(ReverberatoryFurnaceControllerBlock.LIT) != lit) {
            level.setBlockAndUpdate(pos, state.setValue(ReverberatoryFurnaceControllerBlock.LIT, lit));
        }
        this.active = lit;
    }

    public void drops() {
        SimpleContainer inventory = new SimpleContainer(itemHandler.getSlots());
        for (int i = 0; i < itemHandler.getSlots(); i++) {
            inventory.setItem(i, itemHandler.getStackInSlot(i));
        }
        Containers.dropContents(this.level, this.worldPosition, inventory);
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        tag.putBoolean("assembled", assembled);
        tag.putBoolean("active", active);
        tag.put("inventory", itemHandler.serializeNBT(registries));
        tag.put("tank", moltenPigIronTank.writeToNBT(registries, new CompoundTag()));
        tag.putInt("progress", progress);
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        assembled = tag.getBoolean("assembled");
        active = tag.getBoolean("active");
        itemHandler.deserializeNBT(registries, tag.getCompound("inventory"));
        moltenPigIronTank.readFromNBT(registries, tag.getCompound("tank"));
        progress = tag.getInt("progress");
        setChanged();
    }

    public void tick(Level level, BlockPos pos, BlockState state, ReverberatoryFurnaceControllerBlockEntity reverberatoryFurnaceControllerBlockEntity) {
        if (assembledDirection == null) {
            if (level.getBlockState(pos).getBlock() instanceof  ReverberatoryFurnaceControllerBlock) {
                assembledDirection = level.getBlockState(pos).getValue(BlockStateProperties.FACING);
            }
        }

        if (!assembled) {
            setLit(level, pos, state, false);
            if (level.getGameTime() % 20 == 0) {
                attemptValidate(assembledDirection, level, pos);
            }
            return;
        }

        if (!level.isClientSide() && level.getGameTime() % 20 == 0) {
            boolean stillAssembled = MultiblockValidator.validate(assembledDirection, level, pos, "reverberatory_furnace");
            if (!stillAssembled) {
                MultiblockValidator.invalidatePorts(assembledDirection, level, pos, "reverberatory_furnace");
                setAssembled(false);
                level.playSound(null, pos, SoundEvents.ITEM_BREAK, SoundSource.BLOCKS, 1.0f, 0.75f);
            }
        }

        if (currentRecipe == null) {
            currentRecipe = findRecipe();
        }

        if (currentRecipe == null) {
            setLit(level, pos, state, false);
            progress = 0;
            return;
        }

        if (!canOutput(currentRecipe)) {
            setLit(level, pos, state, false);
            return;
        }

        setLit(level, pos, state, true);

        if (progress >= TOTAL_STIRS) {
            process(currentRecipe);
            progress = 0;
            currentRecipe = null;
        }

        setChanged();
    }

    public InteractionResult stir(int amount) {
        if (level.isClientSide) {
            return InteractionResult.SUCCESS;
        }

        if (currentRecipe == null) {
            Industreon.LOGGER.info("Current Recipe Null");
            return InteractionResult.PASS;
        }

        progress += amount;
        setChanged();

        level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), 3);
        level.playSound(null, getBlockPos(), SoundEvents.LAVA_POP, SoundSource.BLOCKS);
        return InteractionResult.SUCCESS;
    }

    public void process(PuddlingRecipe recipe) {
        ItemStack outputSlot = itemHandler.getStackInSlot(OUTPUT_SLOT);
        if (outputSlot.isEmpty()) {
            itemHandler.setStackInSlot(OUTPUT_SLOT, recipe.getResult());
        } else {
            outputSlot.grow(recipe.getResult().getCount());
        }

        moltenPigIronTank.drain(recipe.getFluidIngredient().amount(), IFluidHandler.FluidAction.EXECUTE);
        level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), 3);
        level.playSound(null, getBlockPos(), SoundEvents.BREWING_STAND_BREW, SoundSource.BLOCKS);

        setChanged();

    }

    @Nullable
    private PuddlingRecipe findRecipe() {
        if (level == null) return null;

        FluidStack input = moltenPigIronTank.getFluid();
        if (input.isEmpty()) return null;

        FluidRecipeInput recipeInput = new FluidRecipeInput(input);

        return level.getRecipeManager()
                .getRecipeFor(IndustreonRecipeTypes.PUDDLING_TYPE.get(), recipeInput, level)
                .map(RecipeHolder::value)
                .orElse(null);
    }

    private boolean canOutput(PuddlingRecipe recipe) {
        ItemStack outputSlot = itemHandler.getStackInSlot(OUTPUT_SLOT);
        ItemStack recipeResult = recipe.getResult();

        if (outputSlot.isEmpty()) return true;
        if (!ItemStack.isSameItemSameComponents(outputSlot, recipeResult)) return false;
        return outputSlot.getCount() + recipeResult.getCount() <= outputSlot.getMaxStackSize();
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