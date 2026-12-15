package net.aepherastudios.industreon.multiblock;

import net.aepherastudios.industreon.util.NamedFluidTank;

public interface IHaveTank {
    NamedFluidTank getFluidTank(String tankName);
}
