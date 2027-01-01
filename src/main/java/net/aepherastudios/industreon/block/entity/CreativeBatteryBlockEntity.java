package net.aepherastudios.industreon.block.entity;

import net.aepherastudios.industreon.block.util.Battery;
import net.aepherastudios.industreon.block.util.IConduitInteractable;
import net.aepherastudios.industreon.block.util.IEnergyProvider;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

public class CreativeBatteryBlockEntity extends BlockEntity implements IConduitInteractable, IEnergyProvider, MenuProvider {

    private int outputVoltage;
    private int outputCurrent;
    private final Battery battery = new Battery(0, "battery");

    public CreativeBatteryBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState blockState) {
        super(type, pos, blockState);
    }

    @Override
    public EnergyPortBlockEntity.EnergyPortState getEnergyPortState() {
        return EnergyPortBlockEntity.EnergyPortState.PROVIDER;
    }

    public void setOutputVoltage(int outputVoltage) {
        this.outputVoltage = outputVoltage;
    }

    public void setOutputCurrent(int outputCurrent) {
        this.outputCurrent = outputCurrent;
    }

    @Override
    public int outputVoltage() {
        return outputVoltage;
    }

    @Override
    public int outputCurrent() {
        return outputCurrent;
    }

    @Override
    public Battery getBattery() {
        return battery;
    }

    @Override
    public Component getDisplayName() {
        return Component.translatable("block.industreon.creative_battery");
    }

    @Override
    public @Nullable AbstractContainerMenu createMenu(int i, Inventory inventory, Player player) {
        return null;
    }

    @Override
    public boolean providing() {
        return true;
    }
}
