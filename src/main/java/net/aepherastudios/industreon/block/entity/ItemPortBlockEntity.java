package net.aepherastudios.industreon.block.entity;

import net.aepherastudios.industreon.block.IndustreonBlockEntities;
import net.aepherastudios.industreon.multiblock.IHaveController;
import net.aepherastudios.industreon.multiblock.IHaveInventory;
import net.aepherastudios.industreon.util.IndustreonItemHandler;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class ItemPortBlockEntity extends BlockEntity implements IHaveController {

    private BlockPos controllerPos;

    public ItemPortBlockEntity(BlockPos pos, BlockState blockState) {
        super(IndustreonBlockEntities.ITEM_PORT_BE.get(), pos, blockState);
    }

    @Override
    public void setController(BlockPos controllerPos) {
        this.controllerPos = controllerPos;
    }

    @Override
    public void invalidateController() {
        this.controllerPos = null;
        invalidateCapabilities();
    }

    @Override
    public BlockPos getControllerPos() {
        return controllerPos;
    }

    public IndustreonItemHandler getInventory() {
        if (controllerPos == null || level == null) {
            return null;
        } else {
            BlockEntity be = level.getBlockEntity(controllerPos);
            if (be == null) {
                return null;
            } else if (be instanceof IHaveInventory iHaveInventory) {
                return iHaveInventory.getInventory();
            } else {
                return null;
            }
        }
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);

        if (controllerPos != null) {
            tag.putLong("controllerPos", controllerPos.asLong());
        }
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);

        if (tag.contains("controllerPos")) {
            controllerPos = BlockPos.of(tag.getLong("controllerPos"));
        } else {
            controllerPos = null;
        }
    }
}
