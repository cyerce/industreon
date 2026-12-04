package net.aepherastudios.industreon.block.util;


import net.aepherastudios.industreon.Industreon;
import net.aepherastudios.industreon.block.entity.FluidPortBlockEntity;
import net.aepherastudios.industreon.util.NamedFluidTank;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.capability.IFluidHandler;

import java.util.ArrayList;
import java.util.List;

@SuppressWarnings("deprecated")
public class FluidPipeNetworkTransfer {
    private static List<FluidEndpoint> getEndpoint(ServerLevel level, FluidPipeNetwork network, FluidPortBlockEntity.FluidPortState state) {
        List<FluidEndpoint> endpoints = new ArrayList<>();

        for (BlockPos pos : network.getEndPoints()) {
            if (!level.hasChunkAt(pos)) {
                continue;
            }

            BlockEntity blockEntity = level.getBlockEntity(pos);

            if (!(blockEntity instanceof FluidPipeInteractable interactable)) {
                continue;
            }

            if (interactable.getFluidPortState() != state) {
                continue;
            }

            NamedFluidTank tank = interactable.getFluidTank();

            if (tank == null) {
                continue;
            }

            endpoints.add(new FluidEndpoint(pos, tank));
        }

        return endpoints;
    }

    public static void tick(ServerLevel level, FluidPipeNetworkManager manager) {
        for (FluidPipeNetwork network : List.copyOf(manager.getNetworks())) {
            List <FluidEndpoint> providers = getEndpoint(level, network, FluidPortBlockEntity.FluidPortState.PROVIDER);
            List <FluidEndpoint> acceptors = getEndpoint(level, network, FluidPortBlockEntity.FluidPortState.ACCEPTOR);

            if (providers.isEmpty() || acceptors.isEmpty()) {
                continue;
            }

            if (hasMultipleFluidTypes(providers)) {
                continue;
            }

            List<FluidAllocation> allocations = calculateAllocation(providers, acceptors);
            executeAllocation(providers, allocations);
        }
    }

    public static int transferFluid(FluidEndpoint provider, FluidEndpoint accepter, int requestedAmount) {
        FluidStack available = provider.tank().getFluid();

        if (available.isEmpty()) {
            return 0;
        }

        int transferAmount = Math.min(requestedAmount, available.getAmount());
        FluidStack offeredFluid = available.copyWithAmount(transferAmount);
        int acceptedAmount = accepter.tank().fill(offeredFluid, IFluidHandler.FluidAction.SIMULATE);

        if (acceptedAmount <= 0) {
            return 0;
        }

        int drainedAmount = provider.tank().drain(offeredFluid.copyWithAmount(acceptedAmount), IFluidHandler.FluidAction.SIMULATE).getAmount();
        int amount = Math.min(acceptedAmount, drainedAmount);

        if (amount <= 0) {
            return 0;
        }

        FluidStack transfer = offeredFluid.copyWithAmount(amount);
        int actuallyDrained = provider.tank().drain(transfer, IFluidHandler.FluidAction.EXECUTE).getAmount();

        if (actuallyDrained <= 0) {
            return 0;
        }

        int actuallyAccepted = accepter.tank().fill(transfer.copyWithAmount(actuallyDrained), IFluidHandler.FluidAction.EXECUTE);

        if (actuallyAccepted < actuallyDrained) {
            provider.tank().fill(transfer.copyWithAmount(actuallyDrained - actuallyAccepted), IFluidHandler.FluidAction.EXECUTE);
        }

        return actuallyAccepted;
    }

    public static boolean hasMultipleFluidTypes(List<FluidEndpoint> providers) {
        FluidStack firstFluid = null;

        for (FluidEndpoint provider : providers) {
            FluidStack fluid = provider.tank().getFluid();

            if (fluid.isEmpty()) {
                continue;
            }

            if (firstFluid == null) {
                firstFluid = fluid;
                continue;
            }

            if (!FluidStack.isSameFluidSameComponents(firstFluid, fluid)) {
                return true;
            }
        }

        return false;
    }

    private static List<FluidAllocation> calculateAllocation (List<FluidEndpoint> providers, List<FluidEndpoint> acceptors) {
        List<FluidAllocation> allocations = new ArrayList<>();
        List<FluidEndpoint> remainingAcceptors = new ArrayList<>(acceptors);
        int totalAvailable = 0;

        for (FluidEndpoint provider : providers) {
            totalAvailable += Math.min(100, provider.tank().getFluidAmount());
        }

        while (totalAvailable > 0 && !remainingAcceptors.isEmpty()) {
            int share = totalAvailable / remainingAcceptors.size();
            int remainder = totalAvailable % remainingAcceptors.size();
            int distributed = 0;

            for (int i = 0; i < remainingAcceptors.size(); i++) {
                FluidEndpoint acceptor = remainingAcceptors.get(i);
                int availableCapacity = acceptor.tank().getCapacity() - acceptor.tank().getFluidAmount();
                int allocation = share + (i < remainder ? 1 : 0);

                allocation = Math.min(allocation, availableCapacity);

                if (allocation > 0) {
                    allocations.add(new FluidAllocation(acceptor, allocation));
                    distributed += allocation;
                }
            }

            if (distributed == 0) {
                break;
            }

            totalAvailable -= distributed;

            remainingAcceptors.removeIf(acceptor -> acceptor.tank().getCapacity() - acceptor.tank().getFluidAmount() <= 0);
        }

        return allocations;
    }

    private static void executeAllocation(List<FluidEndpoint> providers, List<FluidAllocation> allocations) {
        int[] providerRemaining = new int[providers.size()];

        for (int i = 0; i < providers.size(); i++) {
            providerRemaining[i] = Math.min(100, providers.get(i).tank().getFluidAmount());
        }

        for (FluidAllocation allocation : allocations) {
            int amountRemaining = allocation.amount();

            for (int i = 0; i < providers.size() && amountRemaining > 0; i ++) {
                if (providerRemaining[i] <= 0) continue;

                FluidEndpoint provider = providers.get(i);

                int amountToTransfer = Math.min(amountRemaining, providerRemaining[i]);
                int transferred = transferFluid(provider, allocation.acceptor(), amountToTransfer);

                providerRemaining[i] -= transferred;
                amountRemaining -= transferred;
            }
        }
    }

    public record FluidEndpoint(BlockPos pos, NamedFluidTank tank){}
    public record FluidAllocation(FluidPipeNetworkTransfer.FluidEndpoint acceptor, int amount){}
}
