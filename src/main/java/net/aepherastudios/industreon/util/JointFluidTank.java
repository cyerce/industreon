package net.aepherastudios.industreon.util;

import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.capability.IFluidHandler;
import net.neoforged.neoforge.fluids.capability.templates.FluidTank;

import java.util.List;
import java.util.Map;

public class JointFluidTank {

    private List<FluidTank> fluidTanks;
    private int capacity;
    private int tankCount;

    public JointFluidTank(int capacity, int tankCount) {
        for (int i = 0; i <= tankCount; i++){
            fluidTanks.add(i, new FluidTank(capacity));
        }

        this.capacity = capacity;
        this.tankCount = tankCount;
    }

    public Map.Entry<Boolean, Integer> isFluidValid(FluidStack stack) {
        for (int i = 0; i <= tankCount; i++) {
            if (FluidStack.isSameFluid(fluidTanks.get(i).getFluid(), stack) || fluidTanks.get(i).isEmpty()){
                return Map.entry(true, i);
            }
        }

        return Map.entry(false, 0);
    }

    public void setCapacity(int capacity){
        this.capacity = capacity;
        for (FluidTank fluidTank : fluidTanks) {
            fluidTank.setCapacity(capacity);
        }
    }

    public boolean canFill(FluidStack resource) {
        Map.Entry<Boolean, Integer> map = this.isFluidValid(resource);
        boolean isValid = map.getKey();
        int tankCanFill = map.getValue();
        int totalAmount = 0;
        for (int i = 0; i <= tankCount; i++) {
            totalAmount += fluidTanks.get(i).getFluidAmount();
        }

        if (!resource.isEmpty() && isValid) {
            if (totalAmount + resource.getAmount() > capacity) {
                return false;
            } else {
                return true;
            }
        } else {
            return false;
        }
    }

    public void fill(FluidStack stack) {
        for (int i = 0; i <= tankCount; i++) {
            if (FluidStack.isSameFluid(fluidTanks.get(i).getFluid(), stack) || fluidTanks.get(i).isEmpty()){
                fluidTanks.get(i).fill(stack, IFluidHandler.FluidAction.EXECUTE);
            }
        }
    }

    public void drain(FluidStack stack, int tank) {
        FluidTank fluidTank = fluidTanks.get(tank);

        if (fluidTank.getFluidAmount() - stack.getAmount() <= 0) {
            fluidTank.setFluid(FluidStack.EMPTY);
        } else {
            fluidTank.setFluid(new FluidStack(fluidTank.getFluid().getFluid(), fluidTank.getFluidAmount() - stack.getAmount()));
        }
    }
}
