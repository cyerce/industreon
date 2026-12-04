package net.aepherastudios.industreon.block.entity;

import net.aepherastudios.industreon.block.IndustreonBlockEntities;
import net.aepherastudios.industreon.block.custom.CokingOvenControllerBlock;
import net.aepherastudios.industreon.menu.custom.CokingOvenControllerMenu;
import net.aepherastudios.industreon.multiblock.MultiblockValidator;
import net.aepherastudios.industreon.recipe.IndustreonRecipeTypes;
import net.aepherastudios.industreon.recipe.type.CokingRecipe;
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
import net.minecraft.world.item.crafting.SingleRecipeInput;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.capability.IFluidHandler;
import net.neoforged.neoforge.fluids.capability.templates.FluidTank;
import net.neoforged.neoforge.items.IItemHandler;
import org.jetbrains.annotations.Nullable;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Set;

public class CokingOvenControllerBlockEntity extends BlockEntity implements MenuProvider, IHaveInventory, IHaveTank, IHaveMultiblock, IHaveChimney {

    public static final int INPUT_SLOT = 0;
    public static final int OUTPUT_SLOT = 1;

    protected final ContainerData data;
    private int progress = 0;
    private int cookTime = 1;
    private boolean assembled;
    private boolean active;

    public Direction assembledDirection;

    @Nullable
    private CokingRecipe currentRecipe = null;

    public final CokingItemHandler itemHandler = new CokingItemHandler(2) {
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
            return level != null && level.getRecipeManager()
                    .getAllRecipesFor(IndustreonRecipeTypes.COKING_TYPE.get())
                    .stream()
                    .anyMatch(recipe -> recipe.value().getIngredient().test(stack));
        }
    };

    public final IndustreonItemHandler automationHandler = new IndustreonItemHandler(itemHandler, Set.of(INPUT_SLOT), Set.of(OUTPUT_SLOT));

    private final NamedFluidTank creosoteOilTank = new NamedFluidTank(8000, "creosote_oil") {
        @Override
        protected void onContentsChanged() {
            if (level != null && !level.isClientSide) {
                level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), 3);
            }
            setChanged();
        }
    };

    private final NamedFluidTankHolder fluidTankHolder = new NamedFluidTankHolder(new ArrayList<>());

    public CokingOvenControllerBlockEntity(BlockPos pos, BlockState blockState) {
        super(IndustreonBlockEntities.COKING_OVEN_CONTROLLER_BE.get(), pos, blockState);
        this.assembled = false;
        this.data = new ContainerData() {
            @Override
            public int get(int i) {
                return switch (i) {
                    case 0 -> CokingOvenControllerBlockEntity.this.progress;
                    case 1 -> cookTime;
                    default -> 0;
                };
            }

            @Override
            public void set(int i, int value) {
                if (i == 0) CokingOvenControllerBlockEntity.this.progress = value;
            }

            @Override
            public int getCount() {
                return 2;
            }
        };

        fluidTankHolder.getNamedFluidTanks().add(creosoteOilTank);
    }

    @Override
    public Packet<ClientGamePacketListener> getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    @Override
    public CompoundTag getUpdateTag(HolderLookup.Provider registries) {
        CompoundTag tag = new CompoundTag();
        tag.put("tank", creosoteOilTank.writeToNBT(registries, new CompoundTag()));
        tag.put("inventory", itemHandler.serializeNBT(registries));
        return tag;
    }

    @Override
    public void handleUpdateTag(CompoundTag tag, HolderLookup.Provider registries) {
        creosoteOilTank.readFromNBT(registries, tag.getCompound("tank"));
        itemHandler.deserializeNBT(registries, tag.getCompound("inventory"));
    }

    private void setLit(Level level, BlockPos pos, BlockState state, boolean lit) {
        if (state.getValue(CokingOvenControllerBlock.LIT) != lit) {
            level.setBlockAndUpdate(pos, state.setValue(CokingOvenControllerBlock.LIT, lit));
        }
        this.active = lit;
    }

    public void tick(Level level, BlockPos pos, BlockState state, CokingOvenControllerBlockEntity cokingOvenControllerBlockEntity){
        HeatLevel heatLevel = HeatLevel.UNHEATED;

        if (assembledDirection == null) {
            if (level.getBlockState(pos).getBlock() instanceof  CokingOvenControllerBlock) {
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
            boolean stillAssembled = MultiblockValidator.validate(assembledDirection, level, pos, "coking_oven");
            if (!stillAssembled) {
                MultiblockValidator.invalidatePorts(assembledDirection, level, pos, "coking_oven");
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

        if (!canOutput(currentRecipe) || !canFillFluid(currentRecipe)) {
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

    private void process(CokingRecipe recipe) {
        itemHandler.consumeIngredient(1);

        ItemStack outputSlot = itemHandler.getStackInSlot(OUTPUT_SLOT);
        if (outputSlot.isEmpty()) {
            itemHandler.setStackInSlot(OUTPUT_SLOT, recipe.getResult());
        } else {
            outputSlot.grow(recipe.getResult().getCount());
        }

        creosoteOilTank.fill(recipe.getFluidResult(), IFluidHandler.FluidAction.EXECUTE);
        level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), 3);

        setChanged();
    }

    public boolean isLit() {
        return getBlockState().getValue(CokingOvenControllerBlock.LIT);
    }
    public IFluidHandler getFluidHandler(Direction side) {
        return creosoteOilTank;
    }
    public IItemHandler getItemHandler(Direction side) {
        return itemHandler;
    }
    public FluidStack getFluidStack() {
        return creosoteOilTank.getFluid();
    }
    public int getTankCapacity() {
        return creosoteOilTank.getCapacity();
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

    @Override
    public boolean attemptValidate(Direction faceClicked, Level level, BlockPos pos){
        boolean valid = MultiblockValidator.validate(faceClicked, level, pos, "coking_oven");
        if (valid) {
            setAssembled(true);
            assembledDirection = MultiblockValidator.getFinalFace(faceClicked);
            MultiblockValidator.setPorts(assembledDirection, level, pos, "coking_oven");
            return true;
        } else {
            setAssembled(false);
            return false;
        }
    }

    @Override
    public Component getDisplayName() {
        return Component.translatable("multiblock.industreon.coking_oven");
    }

    @Override
    public @Nullable AbstractContainerMenu createMenu(int i, Inventory inventory, Player player) {
        return new CokingOvenControllerMenu(i, inventory, this, this.data);
    }

    @Nullable
    private CokingRecipe findRecipe() {
        if (level == null) return null;
        ItemStack input = itemHandler.getStackInSlot(INPUT_SLOT);
        if (input.isEmpty()) return null;
        SingleRecipeInput recipeInput = new SingleRecipeInput(input);
        return level.getRecipeManager()
                .getRecipeFor(IndustreonRecipeTypes.COKING_TYPE.get(), recipeInput, level)
                .map(RecipeHolder::value)
                .orElse(null);
    }

    private boolean canOutput(CokingRecipe recipe) {
        ItemStack outputSlot = itemHandler.getStackInSlot(OUTPUT_SLOT);
        ItemStack recipeResult = recipe.getResult();

        if (outputSlot.isEmpty()) return true;
        if (!ItemStack.isSameItemSameComponents(outputSlot, recipeResult)) return false;
        return outputSlot.getCount() + recipeResult.getCount() <= outputSlot.getMaxStackSize();
    }

    private boolean canFillFluid(CokingRecipe recipe) {
        FluidStack fluidResult = recipe.getFluidResult();
        return creosoteOilTank.fill(fluidResult, IFluidHandler.FluidAction.SIMULATE) == fluidResult.getAmount();
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        tag.putBoolean("assembled", assembled);
        tag.putBoolean("active", active);
        tag.put("inventory", itemHandler.serializeNBT(registries));
        tag.put("tank", creosoteOilTank.writeToNBT(registries, new CompoundTag()));
        tag.putInt("progress", progress);
        tag.putInt("cook_time", cookTime);
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        assembled = tag.getBoolean("assembled");
        active = tag.getBoolean("active");
        itemHandler.deserializeNBT(registries, tag.getCompound("inventory"));
        creosoteOilTank.readFromNBT(registries, tag.getCompound("tank"));
        progress = tag.getInt("progress");
        cookTime = tag.getInt("cook_time");
        setChanged();
    }

    @Override
    public void setAssembled(boolean assembled) {
        this.assembled = assembled;
    }

    @Override
    public IndustreonItemHandler getInventory() {
        return automationHandler;
    }

    @Override
    public NamedFluidTank getFluidTank(String name) {
        return creosoteOilTank;
    }

    @Override
    public boolean isActive() {
        return active;
    }
}
