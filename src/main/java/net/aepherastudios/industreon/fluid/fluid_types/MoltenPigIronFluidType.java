package net.aepherastudios.industreon.fluid.fluid_types;

import net.aepherastudios.industreon.Industreon;
import net.aepherastudios.industreon.fluid.BaseFluidType;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.fluids.FluidType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;
import org.joml.Vector3f;

public class MoltenPigIronFluidType {
    public static final ResourceLocation STILL_RL = ResourceLocation.fromNamespaceAndPath(Industreon.MOD_ID, "block/molten_metal_still");
    public static final ResourceLocation FLOWING_RL = ResourceLocation.fromNamespaceAndPath(Industreon.MOD_ID, "block/molten_metal_flow");
    public static final ResourceLocation OVERLAY_RL = ResourceLocation.fromNamespaceAndPath(Industreon.MOD_ID, "block/molten_metal_flow");

    public static final DeferredRegister<FluidType> FLUID_TYPES =
            DeferredRegister.create(NeoForgeRegistries.Keys.FLUID_TYPES, Industreon.MOD_ID);

    public static final DeferredHolder<FluidType, FluidType> MOLTEN_PIG_IRON_FLUID_TYPE = register("molten_pig_iron_fluid",
            FluidType.Properties.create().density(15).viscosity(5));



    private static DeferredHolder<FluidType, FluidType> register(String name, FluidType.Properties properties) {
        return FLUID_TYPES.register(name, () -> new BaseFluidType(STILL_RL, FLOWING_RL, OVERLAY_RL,
                0xA1cab1a8, new Vector3f(202f / 255f, 177f / 255f, 168f / 255f), properties));
    }

    public static void register(IEventBus eventBus) {
        FLUID_TYPES.register(eventBus);
    }
}
