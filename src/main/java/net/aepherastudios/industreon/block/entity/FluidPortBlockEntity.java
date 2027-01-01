package net.aepherastudios.industreon.block.entity;

import com.mojang.serialization.Codec;
import net.aepherastudios.industreon.Industreon;
import net.aepherastudios.industreon.block.IndustreonBlockEntities;
import net.aepherastudios.industreon.block.custom.FluidPipeBlock;
import net.aepherastudios.industreon.block.custom.FluidPortBlock;
import net.aepherastudios.industreon.block.util.IFluidPipeInteractable;
import net.aepherastudios.industreon.block.util.FluidPipeNetwork;
import net.aepherastudios.industreon.block.util.FluidPipeNetworkManager;
import net.aepherastudios.industreon.menu.custom.FluidPortMenu;
import net.aepherastudios.industreon.menu.custom.FluidTankControllerMenu;
import net.aepherastudios.industreon.multiblock.IHaveController;
import net.aepherastudios.industreon.multiblock.IHaveTank;
import net.aepherastudios.industreon.util.NamedFluidTank;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

public class FluidPortBlockEntity extends BlockEntity implements MenuProvider, IHaveController, IFluidPipeInteractable {

    private BlockPos controllerPos;
    private String tankName;
    private FluidPortState fluidPortState;

    public FluidPortBlockEntity(BlockPos pos, BlockState blockState) {
        super(IndustreonBlockEntities.FLUID_PORT_BE.get(), pos, blockState);
        fluidPortState = FluidPortState.NONE;
    }

    @Override
    public void setController(BlockPos controllerPos) {
        this.controllerPos = controllerPos;
    }

    @Override
    public void invalidateController() {
        this.controllerPos = null;
        this.tankName = null;
        this.fluidPortState = FluidPortState.NONE;

        setState(FluidPortState.NONE);

        refreshNetworkMembership();
        invalidateCapabilities();
    }

    @Override
    public BlockPos getControllerPos() {
        return controllerPos;
    }

    public NamedFluidTank getTank() {

        if (controllerPos == null || level == null || tankName == null) {
            return null;
        }

        BlockEntity be = level.getBlockEntity(controllerPos);

        if (be instanceof IHaveTank iHaveTank) {
            NamedFluidTank tank = iHaveTank.getFluidTank(tankName);
            return tank;
        }

        return null;
    }

    public void setTankName(String tankName) {
        this.tankName = tankName;
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);

        if (controllerPos != null) {
            tag.putLong("controller_pos", controllerPos.asLong());
        }

        if (tankName != null) {
            tag.putString("tank_name", tankName);
        }

        tag.putString("fluid_port_state", fluidPortState.getState());

    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);

        if (tag.contains("controller_pos")) {
            controllerPos = BlockPos.of(tag.getLong("controller_pos"));
        } else {
            controllerPos = null;
        }

        if (tag.contains("tank_name")) {
            tankName = tag.getString("tank_name");
        } else {
            tankName = null;
        }

        fluidPortState = FluidPortState.getFluidPortState(tag.getString("fluid_port_state"));
    }

    @Override
    public FluidPortState getFluidPortState() {
        return fluidPortState;
    }

    @Override
    public Component getDisplayName() {
        return Component.translatable("block.industreon.fluid_port");
    }

    @Override
    public @Nullable AbstractContainerMenu createMenu(int i, Inventory inventory, Player player) {
        return new FluidPortMenu(i, inventory, this, null);
    }

    public enum FluidPortState implements StringRepresentable {
        NONE("none"),
        ACCEPTOR("acceptor"),
        PROVIDER("provider");

        public static final Codec<FluidPortState> CODEC = StringRepresentable.fromEnum(FluidPortState::values);
        private final String state;

        FluidPortState(String state) {;
            this.state = state;
        }

        public String getState() {
            return state;
        }

        public static FluidPortState getFluidPortState(String name) {
            for (FluidPortState portState : FluidPortState.values()) {
                if (portState.getState().equalsIgnoreCase(name)) {
                    return portState;
                }
            }
            return null;
        }

        @Override
        public String getSerializedName() {
            return this.state;
        }
    }


    @Override
    public NamedFluidTank getFluidTank() {
        return getTank();
    }

    public void setFluidPortState(FluidPortState fluidPortState) {
        this.fluidPortState = fluidPortState;
        setState(fluidPortState);
    }

    public void refreshNetworkMembership() {
        if (!(level instanceof ServerLevel serverLevel)) return;

        FluidPipeNetworkManager manager = FluidPipeNetworkManager.get(serverLevel);

        manager.removeEndpoint(worldPosition);

        if (controllerPos == null || fluidPortState == FluidPortState.NONE || getFluidTank() == null) {
            return;
        }

        for (Direction direction : Direction.values()) {
            BlockPos pipePos = worldPosition.relative(direction);
            BlockState pipeState = level.getBlockState(pipePos);

            if (!(pipeState.getBlock() instanceof FluidPipeBlock)) continue;

            if (!pipeState.getValue(FluidPipeBlock.getConnectionProperty(direction.getOpposite()))) {
                continue;
            }

            FluidPipeNetwork network = manager.getNetworkAt(pipePos);

            if (network != null) {
                manager.addEndpoint(worldPosition, network);
                return;
            }
        }

        setState(fluidPortState);
    }

    public void setState(FluidPortState fluidPortState) {
        level.setBlock(
                this.getBlockPos(),
                level.getBlockState(this.getBlockPos())
                        .setValue(FluidPortBlock.PORT_STATE, fluidPortState),
                3
        );
    }

    @Override
    public Packet<ClientGamePacketListener> getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    @Override
    public CompoundTag getUpdateTag(HolderLookup.Provider registries) {
        CompoundTag tag = new CompoundTag();
        saveAdditional(tag, registries);
        return tag;
    }

    @Override
    public void handleUpdateTag(CompoundTag tag, HolderLookup.Provider registries) {
        loadAdditional(tag, registries);
    }
}
