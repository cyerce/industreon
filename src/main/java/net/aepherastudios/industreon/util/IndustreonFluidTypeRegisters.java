package net.aepherastudios.industreon.util;

import net.aepherastudios.industreon.fluid.fluid_types.CreosoteOilFluidType;
import net.aepherastudios.industreon.fluid.fluid_types.MoltenPigIronFluidType;
import net.aepherastudios.industreon.fluid.fluid_types.MoltenSlagFluidType;
import net.neoforged.bus.api.IEventBus;

public class IndustreonFluidTypeRegisters {
    public static void register(IEventBus modEventBus) {
        CreosoteOilFluidType.register(modEventBus);
        MoltenPigIronFluidType.register(modEventBus);
        MoltenSlagFluidType.register(modEventBus);
    }
}
