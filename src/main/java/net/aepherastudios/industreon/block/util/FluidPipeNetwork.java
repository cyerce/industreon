package net.aepherastudios.industreon.block.util;

import net.minecraft.core.BlockPos;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

public class FluidPipeNetwork {

    private final UUID id;
    private final Set<BlockPos> pipes = new HashSet<>();
    private final Set<BlockPos> endPoints = new HashSet<>();

    public FluidPipeNetwork(UUID id) {
        this.id = id;
    }

    public UUID getId() {
        return id;
    }

    public Set<BlockPos> getPipes() {
        return Set.copyOf(pipes);
    }

    public Set<BlockPos> getEndPoints() {
        return Set.copyOf(endPoints);
    }

    public void addPipe(BlockPos pos) {
        pipes.add(pos);
    }

    public void removePipe(BlockPos pos) {
        pipes.remove(pos);
    }

    public void addEndpoint(BlockPos pos) {
        endPoints.add(pos);
    }

    public void removeEndpoint(BlockPos pos) {
        endPoints.remove(pos);
    }
}
