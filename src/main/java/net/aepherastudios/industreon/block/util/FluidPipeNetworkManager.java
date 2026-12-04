package net.aepherastudios.industreon.block.util;

import net.aepherastudios.industreon.Industreon;
import net.aepherastudios.industreon.block.custom.FluidPipeBlock;
import net.aepherastudios.industreon.block.entity.FluidPortBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.NbtUtils;
import net.minecraft.nbt.Tag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.saveddata.SavedData;

import java.util.*;

public class FluidPipeNetworkManager extends SavedData {

    private final Map<UUID, FluidPipeNetwork> networks = new HashMap<>();
    private final Map<BlockPos, UUID> pipeNetworks = new HashMap<>();

    public static final SavedData.Factory<FluidPipeNetworkManager> FACTORY =
            new SavedData.Factory<>(FluidPipeNetworkManager::new, FluidPipeNetworkManager::load, null);

    public FluidPipeNetworkManager() {
    }

    public static FluidPipeNetworkManager get(ServerLevel level) {
        return level.getDataStorage().computeIfAbsent(FACTORY, "industreon_fluid_pipe_networks");
    }

    public FluidPipeNetwork createNetwork() {
        UUID id = UUID.randomUUID();
        FluidPipeNetwork network = new FluidPipeNetwork(id);

        networks.put(id, network);
        setDirty();

        Industreon.LOGGER.info("Created fluid pipe network {}", id);
        return network;
    }

    public FluidPipeNetwork getNetwork(UUID id) {
        return networks.get(id);
    }

    public FluidPipeNetwork getNetworkAt(BlockPos pos) {
        UUID id = pipeNetworks.get(pos);
        return  id == null ? null : networks.get(id);
    }

    public Collection<FluidPipeNetwork> getNetworks() {
        return networks.values();
    }

    public void addPipe(BlockPos pos, FluidPipeNetwork network) {
        network.addPipe(pos);
        pipeNetworks.put(pos, network.getId());

        Industreon.LOGGER.info("Added pipe at {} to network {}", pos, network.getId());
        setDirty();
    }

    public void removePipe(BlockPos pos) {
        UUID id = pipeNetworks.remove(pos);

        if (id == null) {
            return;
        }

        FluidPipeNetwork network = networks.get(id);

        if (network != null) {
            network.removePipe(pos);
        }

        setDirty();
    }

    public void addEndpoint(BlockPos pos, FluidPipeNetwork network) {
        Industreon.LOGGER.info("Added fluid endpoint at {} from network {}", pos, network.getId());
        network.addEndpoint(pos);
        setDirty();
    }

    public void removeEndpoint(BlockPos pos) {
        for (FluidPipeNetwork network : networks.values()) {
            if (network.getEndPoints().contains(pos)) {
                network.removeEndpoint(pos);

                Industreon.LOGGER.info("Removed fluid endpoint at {} from network {}", pos, network.getId());

                setDirty();
                return;
            }
        }
    }

    public void removeEndpoint(BlockPos pos, FluidPipeNetwork network) {
        network.removeEndpoint(pos);
        setDirty();
    }

    public void mergeNetworks(FluidPipeNetwork target, FluidPipeNetwork source) {
        for (BlockPos pos : source.getPipes()) {
            target.addPipe(pos);
            pipeNetworks.put(pos, target.getId());
        }

        for (BlockPos pos : source.getEndPoints()) {
            target.addEndpoint(pos);
        }

        Industreon.LOGGER.info("Merging fluid pipe network {} into {}", source.getId(), target.getId());

        networks.remove(source.getId());
        setDirty();
    }

    public void splitNetwork(ServerLevel level, BlockPos removedPos) {
        FluidPipeNetwork network = getNetworkAt(removedPos);

        if (network == null) {
            return;
        }

        Industreon.LOGGER.info("Attempting to split network {} after pipe removal at {}", network.getId(), removedPos);

        removePipe(removedPos);

        Set<BlockPos> remaining = new HashSet<>(network.getPipes());
        List<Set<BlockPos>> components = new ArrayList<>();

        while (!remaining.isEmpty()) {
            Set<BlockPos> component = new HashSet<>();
            Queue<BlockPos> queue = new ArrayDeque<>();

            BlockPos start = remaining.iterator().next();
            remaining.remove(start);
            queue.add(start);

            while (!queue.isEmpty()) {
                BlockPos current = queue.poll();
                component.add(current);

                for (Direction direction : Direction.values()) {
                    BlockPos neighbor = current.relative(direction);

                    if (remaining.contains(neighbor)
                            && FluidPipeBlock.isConnected(level, current, direction)) {
                        remaining.remove(neighbor);
                        queue.add(neighbor);
                    }
                }
            }

            components.add(component);
        }

        Industreon.LOGGER.info("BFS completed: {} components found, {} pipes remaining", components.size(), remaining.size());

        if (components.isEmpty()) {
            Industreon.LOGGER.info("Network {} has no remaining pipes", network.getId());
            networks.remove(network.getId());
            setDirty();


            return;
        }

        if (components.size() == 1) {
            Industreon.LOGGER.info("Network {} remains connected", network.getId());
            setDirty();
            return;
        }

        Set<BlockPos> endpoints = network.getEndPoints();

        for (BlockPos pipe : network.getPipes()) {
            network.removePipe(pipe);
            pipeNetworks.remove(pipe);
        }

        for (int i = 0; i < components.size(); i++) {
            FluidPipeNetwork componentNetwork = i == 0 ? network : createNetwork();

            for (BlockPos pipe : components.get(i)) {
                addPipe(pipe, componentNetwork);
            }
        }

        for (BlockPos endpoint : endpoints) {
            network.removeEndpoint(endpoint);
        }

        for (BlockPos endpoint : endpoints) {
            BlockEntity blockEntity = level.getBlockEntity(endpoint);

            if (blockEntity instanceof FluidPortBlockEntity fluidPort) {
                fluidPort.refreshNetworkMembership();
            }
        }

        Industreon.LOGGER.info("Network {} split into {} connected components", network.getId(), components.size());
        for (int i = 0; i < components.size(); i++) {
            Industreon.LOGGER.info("Component {} contains {} pipes", i, components.get(i).size());
        }
    }

    @Override
    public CompoundTag save(CompoundTag tag, HolderLookup.Provider registries) {
        ListTag networkList = new ListTag();

        for (FluidPipeNetwork network : networks.values()) {
            CompoundTag networkTag = new CompoundTag();
            ListTag pipes = new ListTag();
            ListTag endPoints = new ListTag();

            networkTag.putUUID("id", network.getId());

            for (BlockPos pos : network.getPipes()) {
                CompoundTag pipeTag = new CompoundTag();
                pipeTag.put("pos", NbtUtils.writeBlockPos(pos));
                pipes.add(pipeTag);
            }
            networkTag.put("pipes", pipes);

            for (BlockPos pos : network.getEndPoints()) {
                CompoundTag endpointTag = new CompoundTag();
                endpointTag.put("pos", NbtUtils.writeBlockPos(pos));
                endPoints.add(endpointTag);
            }
            networkTag.put("endpoints", endPoints);
            networkList.add(networkTag);
        }
        tag.put("networks", networkList);

        return tag;
    }

    public static FluidPipeNetworkManager load(CompoundTag tag, HolderLookup.Provider registries) {
        FluidPipeNetworkManager manager = new FluidPipeNetworkManager();

        ListTag networkList = tag.getList("networks", ListTag.TAG_COMPOUND);

        for (int i = 0; i < networkList.size(); i++) {
            CompoundTag networkTag = networkList.getCompound(i);

            UUID id = networkTag.getUUID("id");
            FluidPipeNetwork network = new FluidPipeNetwork(id);

            ListTag pipes = networkTag.getList("pipes", ListTag.TAG_COMPOUND);

            for (int j = 0; j < pipes.size(); j++) {
                BlockPos pos = NbtUtils.readBlockPos(pipes.getCompound(j), "pos").orElseThrow();
                network.addPipe(pos);
                manager.pipeNetworks.put(pos, id);
            }

            ListTag endpoints = networkTag.getList("endpoints", Tag.TAG_COMPOUND);

            for (int j = 0; j < endpoints.size(); j++) {
                BlockPos pos = NbtUtils.readBlockPos(endpoints.getCompound(j), "pos").orElseThrow();
                network.addEndpoint(pos);
            }

            manager.networks.put(id, network);
        }

        return manager;
    }

}
