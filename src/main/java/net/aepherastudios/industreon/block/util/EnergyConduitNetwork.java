package net.aepherastudios.industreon.block.util;

import net.minecraft.core.BlockPos;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

public class EnergyConduitNetwork {

    private final UUID id;
    private final Set<BlockPos> conduits = new HashSet<>();
    private final Set<BlockPos> endPoints = new HashSet<>();
    private int voltage;
    private int currentLoad;
    private int currentCapacity;

    public EnergyConduitNetwork(UUID id) {
        this.id = id;
        this.voltage = 0;
        this.currentLoad = 0;
        this.currentCapacity = 0;
    }

    public UUID getId() {
        return id;
    }

    public Set<BlockPos> getConduits() {
        return Set.copyOf(conduits);
    }

    public Set<BlockPos> getEndPoints() {
        return Set.copyOf(endPoints);
    }

    public void addConduit(BlockPos pos) {
        conduits.add(pos);
    }

    public void removeConduit(BlockPos pos) {
        conduits.remove(pos);
    }

    public void addEndpoint(BlockPos pos) {
        endPoints.add(pos);
    }

    public void removeEndpoint(BlockPos pos) {
        endPoints.remove(pos);
    }

    public int getVoltage() {
        return voltage;
    }

    public int getCurrentLoad() {
        return currentLoad;
    }

    public int getCurrentCapacity() {
        return currentCapacity;
    }

    public void setVoltage(int voltage) {
        this.voltage = voltage;
    }

    public void setCurrentLoad(int currentLoad) {
        this.currentLoad = currentLoad;
    }

    public void setCurrentCapacity(int currentCapacity) {
        this.currentCapacity = currentCapacity;
    }
}
