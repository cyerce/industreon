package net.aepherastudios.industreon.multiblock;

import net.minecraft.world.level.block.state.BlockState;

public record MultiblockRenderBlock(BlockState state, int x, int y, int z) {
}
