package net.aepherastudios.industreon.block.entity;

import net.aepherastudios.industreon.block.IndustreonBlockEntities;
import net.aepherastudios.industreon.util.IHeatEmitter;
import net.aepherastudios.industreon.util.HeatLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class HeatDuctBlockEntity extends BlockEntity implements IHeatEmitter {

    private HeatLevel heatLevel = HeatLevel.UNHEATED;

    public HeatDuctBlockEntity(BlockPos pos, BlockState blockState) {
        super(IndustreonBlockEntities.HEAT_DUCT_BLOCK_ENTITY_BE.get(), pos, blockState);
    }

    public void tick(Level level, BlockPos pos, BlockState state, HeatDuctBlockEntity be){
        if (level.getGameTime() % 20 == 0) {
            setHeatLevel(getHeatBelow(level, pos));
        }
    }

    private static HeatLevel getHeatBelow(Level level, BlockPos pos){
        if (level.getBlockEntity(pos.below()) instanceof IHeatEmitter heatEmitter){
            return heatEmitter.getHeatLevel();
        } else {
            return HeatLevel.UNHEATED;
        }
    }

    public void setHeatLevel(HeatLevel heatLevel) {
        this.heatLevel = heatLevel;
    }

    @Override
    public HeatLevel getHeatLevel() {
        return heatLevel;
    }
}
