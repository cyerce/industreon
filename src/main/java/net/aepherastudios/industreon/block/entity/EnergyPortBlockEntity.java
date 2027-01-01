package net.aepherastudios.industreon.block.entity;

import com.mojang.serialization.Codec;
import net.aepherastudios.industreon.block.IndustreonBlockEntities;
import net.aepherastudios.industreon.block.util.Battery;
import net.aepherastudios.industreon.block.util.IConduitInteractable;
import net.aepherastudios.industreon.block.util.IEnergyConduitConnectable;
import net.aepherastudios.industreon.multiblock.IHaveBattery;
import net.aepherastudios.industreon.multiblock.IHaveController;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.energy.EnergyStorage;

public class EnergyPortBlockEntity extends BlockEntity implements IHaveController, IConduitInteractable {

    private BlockPos controllerPos;
    private String batteryName;
    private EnergyPortState energyPortState;
    private int ratedVoltage;
    private int maximumVoltage;
    private int providedVoltage;
    private int requiredCurrent;
    private int providedCurrent;

    public EnergyPortBlockEntity(BlockPos pos, BlockState blockState) {
        super(IndustreonBlockEntities.ENERGY_PORT_BE.get(), pos, blockState);
        energyPortState = EnergyPortState.NONE;
    }

    @Override
    public void setController(BlockPos controllerPos) {
        this.controllerPos = controllerPos;
    }

    @Override
    public void invalidateController() {
        this.controllerPos = null;
        this.batteryName = null;
        this.energyPortState = EnergyPortState.NONE;
        invalidateCapabilities();
    }

    @Override
    public BlockPos getControllerPos() {
        return controllerPos;
    }

    public Battery getBattery() {
        if (controllerPos == null || level == null) {
            return null;
        } else {
            BlockEntity be = level.getBlockEntity(controllerPos);
            if (be == null) {
                return null;
            } else if (be instanceof IHaveBattery iHaveBattery) {
                return iHaveBattery.getBattery(batteryName);
            } else {
                return null;
            }
        }
    }

    public void setBatteryName(String batteryName) {
        this.batteryName = batteryName;
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);

        if (controllerPos != null) {
            tag.putLong("controller_pos", controllerPos.asLong());
        }

        if (batteryName != null) {
            tag.putString("battery_name", batteryName);
        }

        tag.putString("energy_port_state", energyPortState.getState());

    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);

        if (tag.contains("controller_pos")) {
            controllerPos = BlockPos.of(tag.getLong("controller_pos"));
        } else {
            controllerPos = null;
        }

        if (tag.contains("battery_name")) {
            batteryName = tag.getString("battery_name");
        } else {
            batteryName = null;
        }

        energyPortState = EnergyPortState.getEnergyPortState(tag.getString("energy_port_state"));
    }

    @Override
    public EnergyPortState getEnergyPortState() {
        return energyPortState;
    }

    public enum EnergyPortState implements StringRepresentable {
        NONE("none"),
        BATTERY("battery"),
        ACCEPTOR("acceptor"),
        PROVIDER("provider");

        public static final Codec<EnergyPortBlockEntity.EnergyPortState> CODEC = StringRepresentable.fromEnum(EnergyPortBlockEntity.EnergyPortState::values);
        private final String state;

        EnergyPortState(String state) {;
            this.state = state;
        }

        public String getState() {
            return state;
        }

        public static EnergyPortBlockEntity.EnergyPortState getEnergyPortState(String name) {
            for (EnergyPortBlockEntity.EnergyPortState portState : EnergyPortBlockEntity.EnergyPortState.values()) {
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
}
