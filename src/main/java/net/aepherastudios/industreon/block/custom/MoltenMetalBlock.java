package net.aepherastudios.industreon.block.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FlowingFluid;

public class MoltenMetalBlock extends LiquidBlock {
    public MoltenMetalBlock(FlowingFluid fluid, Properties properties) {
        super(fluid, properties);
    }

    @Override
    public void entityInside(BlockState state, Level level, BlockPos pos, Entity entity) {
        if (!level.isClientSide) {
            entity.setRemainingFireTicks(100);
            entity.hurt(level.damageSources().lava(), 4.0F);
        }
        super.entityInside(state, level, pos, entity);
    }
}
