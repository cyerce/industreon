package net.aepherastudios.industreon.multiblock;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.Level;

public interface IHaveMultiblock {
    void setAssembled(boolean assembled);
    boolean isAssembled();
    boolean attemptValidate(Direction faceClicked, Level level, BlockPos pos);
}
