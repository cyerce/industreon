package net.aepherastudios.industreon.util;

import net.minecraft.core.BlockPos;

public interface IHaveController {

    void setController(BlockPos controllerPos);
    void invalidateController();
    BlockPos getControllerPos();
}
