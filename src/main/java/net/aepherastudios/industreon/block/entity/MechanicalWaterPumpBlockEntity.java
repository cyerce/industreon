package net.aepherastudios.industreon.block.entity;

import net.aepherastudios.industreon.block.IndustreonBlockEntities;
import net.aepherastudios.industreon.block.util.IFluidPipeInteractable;
import net.aepherastudios.industreon.util.NamedFluidTank;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluids;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.capability.IFluidHandler;

public class MechanicalWaterPumpBlockEntity extends BlockEntity implements IFluidPipeInteractable {

    private final NamedFluidTank waterTank = new NamedFluidTank(1000, "water_tank") {
        @Override
        protected void onContentsChanged() {
            if (level != null && !level.isClientSide) {
                level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), 3);
            }
            setChanged();
        }
    };

    public MechanicalWaterPumpBlockEntity(BlockPos pos, BlockState blockState) {
        super(IndustreonBlockEntities.MECHANICAL_WATER_PUMP_BE.get(), pos, blockState);
    }

    @Override
    public FluidPortBlockEntity.FluidPortState getFluidPortState() {
        return FluidPortBlockEntity.FluidPortState.PROVIDER;
    }

    @Override
    public NamedFluidTank getFluidTank() {
        return waterTank;
    }

    public void tick(Level level, BlockPos pos, BlockState state, MechanicalWaterPumpBlockEntity mechanicalWaterPumpBlockEntity) {
        if (level.isWaterAt(pos.below())
                || level.isWaterAt(pos.north())
                || level.isWaterAt(pos.east())
                || level.isWaterAt(pos.south())
                || level.isWaterAt(pos.west())) {
            waterTank.fill(new FluidStack(Fluids.WATER, 1), IFluidHandler.FluidAction.EXECUTE);
        }
    }
}