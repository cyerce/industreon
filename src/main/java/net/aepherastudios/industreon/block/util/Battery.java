package net.aepherastudios.industreon.block.util;

import com.sun.jna.platform.win32.WinDef;
import net.neoforged.neoforge.fluids.capability.IFluidHandler;

public class Battery {
    private final String name;
    private final int capacity;
    private int amount;

    public Battery(int capacity, int amount, String name) {
        this.capacity = capacity;
        this.amount = amount;
        this.name = name;
    }

    public Battery(int capacity, String name) {
        this.capacity = capacity;
        this.amount = 0;
        this.name = name;
    }

    public int getAmount() {
        return amount;
    }

    public String getName() {
        return name;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }

    public int fill(int amount, BatteryAction action) {
        int accepted = Math.min(amount, capacity - this.amount);

        if (capacity == 0) {
            return 0;
        }

        if (action.execute()) {
            this.amount += accepted;
        }

        return accepted;
    }

    public int drain(int amount, BatteryAction action) {
        int drained = Math.min(amount, this.amount);

        if (capacity == 0) {
            return amount;
        }

        if (action.execute()) {
            this.amount -= drained;
        }

        return drained;
    }

    public enum BatteryAction {
        SIMULATE,
        EXECUTE;

        private BatteryAction(){
        }

        public boolean simulate() { return this == SIMULATE; }
        public boolean execute() { return this == EXECUTE; }

    }
}
