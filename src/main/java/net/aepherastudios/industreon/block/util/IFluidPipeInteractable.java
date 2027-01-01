package net.aepherastudios.industreon.block.util;


import net.aepherastudios.industreon.block.entity.FluidPortBlockEntity;
import net.aepherastudios.industreon.util.NamedFluidTank;

public interface IFluidPipeInteractable {
    FluidPortBlockEntity.FluidPortState getFluidPortState();
    NamedFluidTank getFluidTank();
}
