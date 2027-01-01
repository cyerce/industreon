package net.aepherastudios.industreon.block.entity;

import net.aepherastudios.industreon.block.IndustreonBlockEntities;
import net.aepherastudios.industreon.block.custom.LargeFluidTankControllerBlock;
import net.aepherastudios.industreon.menu.custom.LargeFluidTankControllerMenu;
import net.aepherastudios.industreon.multiblock.IHaveMultiblock;
import net.aepherastudios.industreon.multiblock.IHaveTank;
import net.aepherastudios.industreon.multiblock.MultiblockValidator;
import net.aepherastudios.industreon.util.NamedFluidTank;
import net.aepherastudios.industreon.util.NamedFluidTankHolder;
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
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.neoforged.neoforge.fluids.FluidStack;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;

public class LargeFluidTankControllerBlockEntity extends BlockEntity implements MenuProvider, IHaveTank, IHaveMultiblock {

    private boolean assembled;
    public Direction assembledDirection;

    private final NamedFluidTank tank = new NamedFluidTank(1024000, "tank") {
        @Override
        protected void onContentsChanged() {
            if (level != null && !level.isClientSide) {
                level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), 3);
            }
            setChanged();
        }
    };

    private final NamedFluidTankHolder fluidTankHolder = new NamedFluidTankHolder(new ArrayList<>());

    public LargeFluidTankControllerBlockEntity(BlockPos pos, BlockState blockState) {
        super(IndustreonBlockEntities.LARGE_FLUID_TANK_CONTROLLER_BE.get(), pos, blockState);
        fluidTankHolder.getNamedFluidTanks().add(tank);
    }

    @Override
    public Packet<ClientGamePacketListener> getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    @Override
    public CompoundTag getUpdateTag(HolderLookup.Provider registries) {
        CompoundTag tag = new CompoundTag();
        tag.put("tank", tank.writeToNBT(registries, new CompoundTag()));
        return tag;
    }

    @Override
    public void handleUpdateTag(CompoundTag tag, HolderLookup.Provider registries) {
        tank.readFromNBT(registries, tag.getCompound("tank"));
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        tag.putBoolean("assembled", assembled);
        tag.put("tank", tank.writeToNBT(registries, new CompoundTag()));
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        assembled = tag.getBoolean("assembled");
        tank.readFromNBT(registries, tag.getCompound("tank"));
        setChanged();
    }

    @Override
    public Component getDisplayName() {
        return Component.translatable("multiblock.industreon.large_fluid_tank");
    }

    @Override
    public @Nullable AbstractContainerMenu createMenu(int i, Inventory inventory, Player player) {
        return new LargeFluidTankControllerMenu(i, inventory, this, null);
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
        boolean valid = MultiblockValidator.validate(faceClicked, level, pos, "large_fluid_tank");
        if (valid) {
            setAssembled(true);
            assembledDirection = MultiblockValidator.getFinalFace(faceClicked);
            MultiblockValidator.setPorts(assembledDirection, level, pos, "large_fluid_tank");
            return true;
        } else {
            setAssembled(false);
            return false;
        }
    }

    @Override
    public NamedFluidTank getFluidTank(String tankName) {
        return tank;
    }

    public void tick(Level level, BlockPos pos, BlockState state, LargeFluidTankControllerBlockEntity largeFluidTankControllerBlockEntity) {
        if (assembledDirection == null) {
            if (level.getBlockState(pos).getBlock() instanceof LargeFluidTankControllerBlock) {
                assembledDirection = level.getBlockState(pos).getValue(BlockStateProperties.FACING);
            }
        }

        if (!assembled) {
            if (level.getGameTime() % 20 == 0) {
                attemptValidate(assembledDirection, level, pos);
            }
            return;
        }

        if (!level.isClientSide() && level.getGameTime() % 20 == 0) {
            boolean stillAssembled = MultiblockValidator.validate(assembledDirection, level, pos, "large_fluid_tank");
            if (!stillAssembled) {
                MultiblockValidator.invalidatePorts(assembledDirection, level, pos, "large_fluid_tank");
                setAssembled(false);
                level.playSound(null, pos, SoundEvents.ITEM_BREAK, SoundSource.BLOCKS, 1.0f, 0.75f);
            }
        }
    }

    public FluidStack getFluidStack(){
        return tank.getFluid();
    }

    public int getTankCapacity(){
        return tank.getCapacity();
    }

}
