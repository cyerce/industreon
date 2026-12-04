package net.aepherastudios.industreon.util;

import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.capability.templates.FluidTank;

import java.util.function.Predicate;

public class NamedFluidTank extends FluidTank {

    private final String name;

    public NamedFluidTank(int capacity, String name) {
        super(capacity);
        this.name = name;
    }

    public NamedFluidTank(int capacity, Predicate<FluidStack> validator, String name) {
        super(capacity, validator);
        this.name = name;
    }

    public String getName() {
        return name;
    }
}
