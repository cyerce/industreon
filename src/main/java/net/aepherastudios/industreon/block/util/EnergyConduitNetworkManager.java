package net.aepherastudios.industreon.block.util;

import net.aepherastudios.industreon.Industreon;
import net.aepherastudios.industreon.block.custom.EnergyConduitBlock;
import net.aepherastudios.industreon.block.entity.EnergyPortBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.NbtUtils;
import net.minecraft.nbt.Tag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.saveddata.SavedData;

import java.util.*;

public class EnergyConduitNetworkManager extends SavedData {

    private final Map<UUID, EnergyConduitNetwork> networks = new HashMap<>();
    private final Map<BlockPos, UUID> conduitNetworks = new HashMap<>();

    public static final SavedData.Factory<EnergyConduitNetworkManager> FACTORY =
            new SavedData.Factory<>(EnergyConduitNetworkManager::new, EnergyConduitNetworkManager::load, null);

    public EnergyConduitNetworkManager() {}

    public static EnergyConduitNetworkManager get(ServerLevel level) {
        return level.getDataStorage().computeIfAbsent(FACTORY, "industreon_energy_conduit_networks");
    }

    public EnergyConduitNetwork createNetwork() {
        UUID id = UUID.randomUUID();
        EnergyConduitNetwork network = new EnergyConduitNetwork(id);

        networks.put(id, network);
        setDirty();

        Industreon.LOGGER.info("Created energy conduit network {}", id);
        return network;
    }

    public EnergyConduitNetwork getNetwork(UUID id) {
        return networks.get(id);
    }

    public EnergyConduitNetwork getNetworkAt(BlockPos pos) {
        UUID id = conduitNetworks.get(pos);
        return  id == null ? null : networks.get(id);
    }

    public Collection<EnergyConduitNetwork> getNetworks() {
        return networks.values();
    }

    public void addConduit(BlockPos pos, EnergyConduitNetwork network) {
        network.addConduit(pos);
        conduitNetworks.put(pos, network.getId());

        Industreon.LOGGER.info("Added conduit at {} to network {}", pos, network.getId());
        setDirty();
    }

    public void removeConduit(BlockPos pos) {
        UUID id = conduitNetworks.remove(pos);

        if (id == null) {
            return;
        }

        EnergyConduitNetwork network = networks.get(id);

        if (network != null) {
            network.removeConduit(pos);
        }

        setDirty();
    }

    public void addEndpoint(BlockPos pos, EnergyConduitNetwork network) {
        Industreon.LOGGER.info("Added energy endpoint at {} from network {}", pos, network.getId());
        network.addEndpoint(pos);
        setDirty();
    }

    public void removeEndpoint(BlockPos pos) {
        for (EnergyConduitNetwork network : networks.values()) {
            if (network.getEndPoints().contains(pos)) {
                network.removeEndpoint(pos);

                Industreon.LOGGER.info("Removed energy endpoint at {} from network {}", pos, network.getId());

                setDirty();
                return;
            }
        }
    }

    public void removeEndpoint(BlockPos pos, EnergyConduitNetwork network) {
        network.removeEndpoint(pos);
        setDirty();
    }

    public void mergeNetworks(EnergyConduitNetwork target, EnergyConduitNetwork source) {
        for (BlockPos pos : source.getConduits()) {
            target.addConduit(pos);
            conduitNetworks.put(pos, target.getId());
        }

        for (BlockPos pos : source.getEndPoints()) {
            target.addEndpoint(pos);
        }

        Industreon.LOGGER.info("Merging energy conduit network {} into {}", source.getId(), target.getId());

        networks.remove(source.getId());
        setDirty();
    }

    public void splitNetwork(ServerLevel level, BlockPos removedPos) {
        EnergyConduitNetwork network = getNetworkAt(removedPos);

        if (network == null) {
            return;
        }

        Industreon.LOGGER.info("Attempting to split network {} after conduit removal at {}", network.getId(), removedPos);

        removeConduit(removedPos);

        Set<BlockPos> remaining = new HashSet<>(network.getConduits());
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
                            && EnergyConduitBlock.isConnected(level, current, direction)) {
                        remaining.remove(neighbor);
                        queue.add(neighbor);
                    }
                }
            }

            components.add(component);
        }

        Industreon.LOGGER.info("BFS completed: {} components found, {} conduits remaining", components.size(), remaining.size());

        if (components.isEmpty()) {
            Industreon.LOGGER.info("Network {} has no remaining conduits", network.getId());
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

        for (BlockPos conduit : network.getConduits()) {
            network.removeConduit(conduit);
            conduitNetworks.remove(conduit);
        }

        for (int i = 0; i < components.size(); i++) {
            EnergyConduitNetwork componentNetwork = i == 0 ? network : createNetwork();

            for (BlockPos conduit : components.get(i)) {
                addConduit(conduit, componentNetwork);
            }
        }

        for (BlockPos endpoint : endpoints) {
            network.removeEndpoint(endpoint);
        }

        for (BlockPos endpoint : endpoints) {
            BlockEntity blockEntity = level.getBlockEntity(endpoint);

            if (blockEntity instanceof EnergyPortBlockEntity energyPort) {
//                energyPort.refreshNetworkMembership();
            }
        }

        Industreon.LOGGER.info("Network {} split into {} connected components", network.getId(), components.size());
        for (int i = 0; i < components.size(); i++) {
            Industreon.LOGGER.info("Component {} contains {} conduits", i, components.get(i).size());
        }
    }

    @Override
    public CompoundTag save(CompoundTag tag, HolderLookup.Provider registries) {
        ListTag networkList = new ListTag();

        for (EnergyConduitNetwork network : networks.values()) {
            CompoundTag networkTag = new CompoundTag();
            ListTag conduits = new ListTag();
            ListTag endPoints = new ListTag();

            networkTag.putUUID("id", network.getId());

            for (BlockPos pos : network.getConduits()) {
                CompoundTag conduitTag = new CompoundTag();
                conduitTag.put("pos", NbtUtils.writeBlockPos(pos));
                conduits.add(conduitTag);
            }
            networkTag.put("conduits", conduits);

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

    public static EnergyConduitNetworkManager load(CompoundTag tag, HolderLookup.Provider registries) {
        EnergyConduitNetworkManager manager = new EnergyConduitNetworkManager();

        ListTag networkList = tag.getList("networks", ListTag.TAG_COMPOUND);

        for (int i = 0; i < networkList.size(); i++) {
            CompoundTag networkTag = networkList.getCompound(i);

            UUID id = networkTag.getUUID("id");
            EnergyConduitNetwork network = new EnergyConduitNetwork(id);

            ListTag conduits = networkTag.getList("conduits", ListTag.TAG_COMPOUND);

            for (int j = 0; j < conduits.size(); j++) {
                BlockPos pos = NbtUtils.readBlockPos(conduits.getCompound(j), "pos").orElseThrow();
                network.addConduit(pos);
                manager.conduitNetworks.put(pos, id);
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
