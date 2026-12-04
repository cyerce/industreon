package net.aepherastudios.industreon.block.entity;

import net.aepherastudios.industreon.block.IndustreonBlockEntities;
import net.aepherastudios.industreon.block.custom.FireboxBlock;
import net.aepherastudios.industreon.menu.custom.FireBoxMenu;
import net.aepherastudios.industreon.util.IHeatEmitter;
import net.aepherastudios.industreon.util.HeatLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.items.ItemStackHandler;
import org.jetbrains.annotations.Nullable;

public class FireboxBlockEntity extends BlockEntity implements MenuProvider, IHeatEmitter {

    private static final int FUEL_SLOT = 0;

    private final ContainerData containerData = new ContainerData() {
        @Override
        public int get(int index) {
            return switch (index) {
                case 0 -> litTime;
                case 1 -> litDuration;
                default -> 0;
            };
        }

        @Override
        public void set(int index, int value) {
            switch (index) {
                case 0 -> litTime = value;
                case 1 -> litDuration = value;
            }
        }

        @Override
        public int getCount() {
            return 2;
        }
    };

    public ContainerData getContainerData() {
        return containerData;
    }

    private final ItemStackHandler fuelHandler = new ItemStackHandler(1) {
        @Override
        protected void onContentsChanged(int slot) {
            setChanged();
        }

        @Override
        public boolean isItemValid(int slot, ItemStack stack) {
            return stack.getBurnTime(null) > 0;
        }
    };

    private HeatLevel heatLevel;
    private int litTime;
    private int litDuration;

    public FireboxBlockEntity(BlockPos pos, BlockState blockState) {
        super(IndustreonBlockEntities.FIREBOX_BE.get(), pos, blockState);
        heatLevel = HeatLevel.UNHEATED;
    }

    public static void serverTick(Level level, BlockPos pos, BlockState state, FireboxBlockEntity be) {
        boolean wasLit = be.litTime > 0;
        boolean litChanged = false;

        if (be.litTime > 0) {
            be.litTime-= 2;
        }

        if (be.litTime <= 0) {
            ItemStack fuel = be.fuelHandler.getStackInSlot(FUEL_SLOT);
            int burnTime = fuel.getBurnTime(null);

            if (!fuel.isEmpty() && burnTime > 0) {
                be.litTime = burnTime;
                be.litDuration = burnTime;
                fuel.shrink(1);
                be.setChanged();
            } else {
                be.litDuration = 0;
            }
        }

        boolean isLit = be.litTime > 0;
        HeatLevel newLevel = isLit ? HeatLevel.MEDIUM : HeatLevel.UNHEATED;
        if (newLevel != be.heatLevel) {
            be.heatLevel = newLevel;
            be.setChanged();
        }

        if (isLit != wasLit) {
            litChanged = true;
        }

        if (litChanged) {
            level.setBlock(pos, state.setValue(FireboxBlock.LIT, isLit), Block.UPDATE_ALL);
        }
    }

    public HeatLevel getHeatLevel() {
        return heatLevel;
    }

    public void setHeatLevel(HeatLevel heatLevel) {
        this.heatLevel = heatLevel;
    }

    public ItemStackHandler getFuelHandler() {
        return fuelHandler;
    }

    public boolean isLit() {
        return litTime > 0;
    }

    @Override
    public Component getDisplayName() {
        return Component.translatable("block.industreon.fire_box");
    }

    @Override
    public @Nullable AbstractContainerMenu createMenu(int containerId, Inventory inventory, Player player) {
        return new FireBoxMenu(containerId, inventory, this);
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        tag.put("FuelInventory", fuelHandler.serializeNBT(registries));
        tag.putInt("LitTime", litTime);
        tag.putInt("LitDuration", litDuration);
        tag.putString("HeatLevel", heatLevel.name());
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        fuelHandler.deserializeNBT(registries, tag.getCompound("FuelInventory"));
        litTime = tag.getInt("LitTime");
        litDuration = tag.getInt("LitDuration");
        if (tag.contains("HeatLevel")) {
            heatLevel = HeatLevel.valueOf(tag.getString("HeatLevel"));
        }
    }
}
