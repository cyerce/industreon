package net.aepherastudios.industreon.block.entity;

import net.aepherastudios.industreon.Industreon;
import net.aepherastudios.industreon.block.IndustreonBlockEntities;
import net.aepherastudios.industreon.block.custom.ChimneyBlock;
import net.aepherastudios.industreon.particle.IndustreonParticles;
import net.aepherastudios.industreon.util.IHaveChimney;
import net.aepherastudios.industreon.util.IHaveController;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class ChimneyBlockEntity extends BlockEntity implements IHaveController {

    private BlockPos controllerPos;
    private boolean isActive;

    public ChimneyBlockEntity(BlockPos pos, BlockState blockState) {
        super(IndustreonBlockEntities.CHIMNEY_BE.get(), pos, blockState);
    }


    @Override
    public void setController(BlockPos controllerPos) {
        this.controllerPos = controllerPos;
    }

    @Override
    public void invalidateController() {
        this.controllerPos = null;
    }

    @Override
    public BlockPos getControllerPos() {
        return controllerPos;
    }

    public void serverTick(Level level, BlockPos pos, BlockState state, ChimneyBlockEntity be) {
        boolean airAbove = (level.getBlockState(pos.above()).isAir());
        if (controllerPos != null && (level.getBlockEntity(controllerPos) instanceof IHaveChimney iHaveChimney)) {
            if (iHaveChimney.isActive()) {
                setActive(true);
                if (airAbove) {
                    if (level instanceof ServerLevel serverLevel) {
                        produceSmoke(serverLevel, pos);
                    }
                }
            } else {
                setActive(false);
            }
        } else {
            if (level.getBlockEntity(pos.below()) instanceof ChimneyBlockEntity chimneyBlockEntity) {
                if (chimneyBlockEntity.isActive()) {
                    setActive(true);
                    if (airAbove) {
                        if (level instanceof ServerLevel serverLevel) {
                            produceSmoke(serverLevel, pos);
                        }
                    }
                } else {
                    setActive(false);
                }
            } else {
                setActive(false);
            }
        }
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        isActive = active;
    }

    public static void produceSmoke(ServerLevel level, BlockPos pos) {
        RandomSource random = level.random;

        if (random.nextFloat() < 0.07F) {
            for (int i = 0; i < random.nextInt(2) + 2; ++i) {
                level.sendParticles(
                        IndustreonParticles.CHIMNEY_SMOKE.get(),
                        pos.getX() + 0.5,
                        pos.getY() + 1,
                        pos.getZ() + 0.5,
                        1,
                        0,
                        0,
                        0,
                        0
                );
            }
        }
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        tag.putBoolean("active", isActive);

        if (controllerPos != null) {
            tag.putLong("controllerPos", controllerPos.asLong());
        }
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        isActive = tag.getBoolean("active");

        if (tag.contains("controllerPos")) {
            controllerPos = BlockPos.of(tag.getLong("controllerPos"));
        } else {
            controllerPos = null;
        }
    }
}