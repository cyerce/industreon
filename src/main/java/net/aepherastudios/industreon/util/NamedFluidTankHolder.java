package net.aepherastudios.industreon.util;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class NamedFluidTankHolder {
    private final List<NamedFluidTank> namedFluidTanks;

    public NamedFluidTankHolder(List<NamedFluidTank> namedFluidTanks) {
        this.namedFluidTanks = namedFluidTanks;
    }

    public List<NamedFluidTank> getNamedFluidTanks() {
        return namedFluidTanks;
    }

    public NamedFluidTank getTankByName(String name){
        for (NamedFluidTank fluidTank : namedFluidTanks){
            if (name.equals(fluidTank.getName())){
                return fluidTank;
            }
        }
        return null;
    }
}
