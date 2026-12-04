package net.aepherastudios.industreon.block.entity;

import net.aepherastudios.industreon.block.IndustreonBlockEntities;
import net.aepherastudios.industreon.block.custom.BlastFurnaceControllerBlock;
import net.aepherastudios.industreon.menu.custom.BlastFurnaceControllerMenu;
import net.aepherastudios.industreon.multiblock.MultiblockValidator;
import net.aepherastudios.industreon.recipe.IndustreonRecipeTypes;
import net.aepherastudios.industreon.recipe.type.SteelmakingRecipe;
import net.aepherastudios.industreon.recipe.util.CountedIngredient;
import net.aepherastudios.industreon.recipe.util.TripleInput;
import net.aepherastudios.industreon.util.*;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.Vec3i;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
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
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.capability.IFluidHandler;
import net.neoforged.neoforge.fluids.capability.templates.FluidTank;
import net.neoforged.neoforge.items.ItemStackHandler;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.Set;

public class BlastFurnaceControllerBlockEntity extends BlockEntity implements MenuProvider, IHaveInventory, IHaveTank, IHaveMultiblock, IHaveChimney {

    public static final int INPUT_SLOT_1 = 0;
    public static final int INPUT_SLOT_2 = 1;
    public static final int INPUT_SLOT_3 = 2;
    public static final int OUTPUT_SLOT = 3;

    private boolean active;

    protected final ContainerData data;
    private int progress = 0;
    private int cookTime = 1;
    private boolean assembled;

    public Direction assembledDirection;

    @Nullable
    private SteelmakingRecipe currentRecipe = null;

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
            if (slot == OUTPUT_SLOT) {
                return false;
            } else {
                return true;
            }
        }
    };

    public final IndustreonItemHandler automationHandler = new IndustreonItemHandler(itemHandler, Set.of(INPUT_SLOT_1, INPUT_SLOT_2, INPUT_SLOT_3), Set.of(OUTPUT_SLOT));

    private final NamedFluidTank moltenPigIronTank = new NamedFluidTank(8000, "molten_pig_iron") {
        @Override
        protected void onContentsChanged() {
            if (level != null && !level.isClientSide) {
                level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), 3);
            }
            setChanged();
        }
    };

    private final NamedFluidTank moltenSlagTank = new NamedFluidTank(8000, "molten_slag") {
        @Override
        protected void onContentsChanged() {
            if (level != null && !level.isClientSide) {
                level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), 3);
            }
            setChanged();
        }
    };

    private final NamedFluidTankHolder fluidTankHolder = new NamedFluidTankHolder(new ArrayList<>());

    public BlastFurnaceControllerBlockEntity(BlockPos pos, BlockState blockState) {
        super(IndustreonBlockEntities.BLAST_FURNACE_CONTROLLER_BE.get(), pos, blockState);
        this.assembled = false;
        this.data = new ContainerData() {
            @Override
            public int get(int i) {
                return switch (i) {
                    case 0 -> BlastFurnaceControllerBlockEntity.this.progress;
                    case 1 -> cookTime;
                    default -> 0;
                };
            }

            @Override
            public void set(int i, int value) {
                if (i == 0) BlastFurnaceControllerBlockEntity.this.progress = value;
            }

            @Override
            public int getCount() {
                return 2;
            }
        };

        fluidTankHolder.getNamedFluidTanks().add(moltenPigIronTank);
        fluidTankHolder.getNamedFluidTanks().add(moltenSlagTank);
    }

    @Override
    public Packet<ClientGamePacketListener> getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    @Override
    public CompoundTag getUpdateTag(HolderLookup.Provider registries) {
        CompoundTag tag = new CompoundTag();
        tag.put("molten_pig_iron_tank", moltenPigIronTank.writeToNBT(registries, new CompoundTag()));
        tag.put("molten_slag_tank", moltenSlagTank.writeToNBT(registries, new CompoundTag()));
        tag.put("inventory", itemHandler.serializeNBT(registries));
        return tag;
    }

    @Override
    public void handleUpdateTag(CompoundTag tag, HolderLookup.Provider registries) {
        moltenPigIronTank.readFromNBT(registries, tag.getCompound("molten_pig_iron_tank"));
        moltenSlagTank.readFromNBT(registries, tag.getCompound("molten_slag_tank"));
        itemHandler.deserializeNBT(registries, tag.getCompound("inventory"));
    }

    private void setLit(Level level, BlockPos pos, BlockState state, boolean lit) {
        if (state.getValue(BlastFurnaceControllerBlock.LIT) != lit) {
            level.setBlockAndUpdate(pos, state.setValue(BlastFurnaceControllerBlock.LIT, lit));
        }

        active = lit;
    }

    public void tick(Level level, BlockPos pos, BlockState state, BlastFurnaceControllerBlockEntity blastFurnaceControllerBlockEntity) {
        HeatLevel heatLevel = HeatLevel.UNHEATED;

        if (assembledDirection == null) {
            if (level.getBlockState(pos).getBlock() instanceof  BlastFurnaceControllerBlock) {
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
            boolean stillAssembled = MultiblockValidator.validate(assembledDirection, level, pos, "blast_furnace");
            if (!stillAssembled) {
                MultiblockValidator.invalidatePorts(assembledDirection, level, pos, "blast_furnace");
                setAssembled(false);
                level.playSound(null, pos, SoundEvents.ITEM_BREAK, SoundSource.BLOCKS, 1.0f, 0.75f);
            }
        }

        Vec3i offset1 = new Vec3i(-2, 0, 1);
        Vec3i offset2 = new Vec3i(2, 0, 1);
        BlockPos targetPos1 = MultiblockValidator.getWorldPosition(pos, offset1, assembledDirection);
        BlockPos targetPos2 = MultiblockValidator.getWorldPosition(pos, offset2, assembledDirection);

        if (level.getBlockEntity(targetPos1) instanceof HeatDuctBlockEntity heatDuctBlockEntity1 && level.getBlockEntity(targetPos2) instanceof HeatDuctBlockEntity heatDuctBlockEntity2){
            HeatLevel heatLevel1 = heatDuctBlockEntity1.getHeatLevel();
            HeatLevel heatLevel2 = heatDuctBlockEntity2.getHeatLevel();

            if (heatLevel1.isAtLeast(HeatLevel.HIGH) || heatLevel2.isAtLeast(HeatLevel.HIGH)) {
                heatLevel = HeatLevel.HIGH;
            } else if (heatLevel1.isAtLeast(HeatLevel.MEDIUM) || heatLevel2.isAtLeast(HeatLevel.MEDIUM)) {
                heatLevel = HeatLevel.MEDIUM;
            } else if (heatLevel1.isAtLeast(HeatLevel.LOW) || heatLevel2.isAtLeast(HeatLevel.LOW)) {
                heatLevel = HeatLevel.LOW;
            } else {
                heatLevel = HeatLevel.UNHEATED;
            }
        }

        if (currentRecipe == null) {
            currentRecipe = findRecipe();
        }

        if (currentRecipe == null) {
            setLit(level, pos, state, false);
            progress = 0;
            cookTime = 1;
            return;
        }

        if (!canFillFluid(currentRecipe)) {
            setLit(level, pos, state, false);
            return;
        }

        setLit(level, pos, state, true);
        cookTime = currentRecipe.getCookTime();

        int progressAdd = 1 + heatLevel.ordinal();
        progress += progressAdd;

        if (progress >= cookTime) {
            process(currentRecipe);
            progress = 0;
            currentRecipe = null;
        }

        setChanged();
    }

    private void process(SteelmakingRecipe recipe) {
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

        moltenPigIronTank.fill(recipe.getResults().getFirst(), IFluidHandler.FluidAction.EXECUTE);
        moltenSlagTank.fill(recipe.getResults().getLast(), IFluidHandler.FluidAction.EXECUTE);

        level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), 3);
        setChanged();
    }

    public boolean isLit() {
        return getBlockState().getValue(BlastFurnaceControllerBlock.LIT);
    }

    public FluidStack getFluidStack(String tankName) {
        return fluidTankHolder.getTankByName(tankName).getFluid();
    }
    public int getTankCapacity(String tankName) {
        return fluidTankHolder.getTankByName(tankName).getCapacity();
    }

    public boolean isAssembled() {
        return assembled;
    }

    public void drops() {
        SimpleContainer inventory = new SimpleContainer(itemHandler.getSlots());
        for (int i = 0; i < itemHandler.getSlots(); i++) {
            inventory.setItem(i, itemHandler.getStackInSlot(i));
        }
        Containers.dropContents(this.level, this.worldPosition, inventory);
    }

    public boolean attemptValidate(Direction faceClicked, Level level, BlockPos pos){
        boolean valid = MultiblockValidator.validate(faceClicked, level, pos, "blast_furnace");
        if (valid) {
            setAssembled(true);
            assembledDirection = MultiblockValidator.getFinalFace(faceClicked);
            MultiblockValidator.setPorts(assembledDirection, level, pos, "blast_furnace");
            return true;
        } else {
            setAssembled(false);
            return false;
        }
    }

    @Override
    public Component getDisplayName() {
        return Component.translatable("multiblock.industreon.blast_furnace");
    }

    @Override
    public @Nullable AbstractContainerMenu createMenu(int i, Inventory inventory, Player player) {
        return new BlastFurnaceControllerMenu(i, inventory, this, this.data);
    }

    @Nullable
    private SteelmakingRecipe findRecipe() {
        if (level == null) return null;
        TripleInput recipeInput = new TripleInput(itemHandler.getStackInSlot(0), itemHandler.getStackInSlot(1), itemHandler.getStackInSlot(2));

        return level.getRecipeManager()
                .getRecipeFor(IndustreonRecipeTypes.STEELMAKING_TYPE.get(), recipeInput, level)
                .map(RecipeHolder::value)
                .orElse(null);
    }

    private boolean canFillFluid(SteelmakingRecipe recipe) {
        FluidStack fluidResultPigIron = recipe.getResults().getFirst();
        FluidStack fluidResultSlag = recipe.getResults().getLast();
        boolean canfillPigIron = moltenPigIronTank.fill(fluidResultPigIron, IFluidHandler.FluidAction.SIMULATE) == fluidResultPigIron.getAmount();
        boolean canfillSlag = moltenSlagTank.fill(fluidResultSlag, IFluidHandler.FluidAction.SIMULATE) == fluidResultSlag.getAmount();
        return canfillPigIron && canfillSlag;
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        tag.putBoolean("assembled", assembled);
        tag.put("inventory", itemHandler.serializeNBT(registries));
        tag.put("molten_pig_iron_tank", moltenPigIronTank.writeToNBT(registries, new CompoundTag()));
        tag.put("molten_slag_tank", moltenSlagTank.writeToNBT(registries, new CompoundTag()));
        tag.putInt("progress", progress);
        tag.putInt("cook_time", cookTime);
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        assembled = tag.getBoolean("assembled");
        itemHandler.deserializeNBT(registries, tag.getCompound("inventory"));
        moltenPigIronTank.readFromNBT(registries, tag.getCompound("molten_pig_iron_tank"));
        moltenSlagTank.readFromNBT(registries, tag.getCompound("molten_slag_tank"));
        progress = tag.getInt("progress");
        cookTime = tag.getInt("cook_time");
        setChanged();
    }

    public void setAssembled(boolean assembled) {
        this.assembled = assembled;
    }

    @Override
    public IndustreonItemHandler getInventory() {
        return automationHandler;
    }

    @Override
    public NamedFluidTank getFluidTank(String name) {
        for (NamedFluidTank fluidTank : fluidTankHolder.getNamedFluidTanks()) {
            if (fluidTank.getName().equals(name)) {
                return fluidTank;
            }
        }
        return null;
    }

    @Override
    public boolean isActive() {
        return active;
    }
}