package net.aepherastudios.industreon.fluid;

import net.aepherastudios.industreon.Industreon;
import net.aepherastudios.industreon.block.IndustreonBlocks;
import net.aepherastudios.industreon.fluid.fluid_types.CreosoteOilFluidType;
import net.aepherastudios.industreon.fluid.fluid_types.MoltenPigIronFluidType;
import net.aepherastudios.industreon.fluid.fluid_types.MoltenSlagFluidType;
import net.aepherastudios.industreon.item.IndustreonItems;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.fluids.BaseFlowingFluid;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class IndustreonFluids {
    public static final DeferredRegister<Fluid> FLUIDS =
            DeferredRegister.create(BuiltInRegistries.FLUID, Industreon.MOD_ID);

    public static final DeferredHolder<Fluid, FlowingFluid> SOURCE_CREOSOTE_OIL = FLUIDS.register("creosote_oil",
            () -> new BaseFlowingFluid.Source(IndustreonFluids.CREOSOTE_OIL_PROPERTIES));
    public static final DeferredHolder<Fluid, FlowingFluid> FLOWING_CREOSOTE_OIL = FLUIDS.register("flowing_creosote_oil",
            () -> new BaseFlowingFluid.Flowing(IndustreonFluids.CREOSOTE_OIL_PROPERTIES));

    public static final DeferredHolder<Fluid, FlowingFluid> SOURCE_MOLTEN_PIG_IRON = FLUIDS.register("molten_pig_iron",
            () -> new BaseFlowingFluid.Source(IndustreonFluids.MOLTEN_PIG_IRON_PROPERTIES));
    public static final DeferredHolder<Fluid, FlowingFluid> FLOWING_MOLTEN_PIG_IRON = FLUIDS.register("flowing_molten_pig_iron",
            () -> new BaseFlowingFluid.Flowing(IndustreonFluids.MOLTEN_PIG_IRON_PROPERTIES));

    public static final DeferredHolder<Fluid, FlowingFluid> SOURCE_MOLTEN_SLAG = FLUIDS.register("molten_slag",
            () -> new BaseFlowingFluid.Source(IndustreonFluids.MOLTEN_SLAG_PROPERTIES));
    public static final DeferredHolder<Fluid, FlowingFluid> FLOWING_MOLTEN_SLAG = FLUIDS.register("flowing_molten_slag",
            () -> new BaseFlowingFluid.Flowing(IndustreonFluids.MOLTEN_SLAG_PROPERTIES));



    public static final BaseFlowingFluid.Properties CREOSOTE_OIL_PROPERTIES = new BaseFlowingFluid.Properties(
            CreosoteOilFluidType.CREOSOTE_OIL_FLUID_TYPE, SOURCE_CREOSOTE_OIL, FLOWING_CREOSOTE_OIL)
            .slopeFindDistance(2).levelDecreasePerBlock(2).block(IndustreonBlocks.CREOSOTE_OIL)
            .bucket(IndustreonItems.CREOSOTE_OIL_BUCKET);

    public static final BaseFlowingFluid.Properties MOLTEN_PIG_IRON_PROPERTIES = new BaseFlowingFluid.Properties(
            MoltenPigIronFluidType.MOLTEN_PIG_IRON_FLUID_TYPE, SOURCE_MOLTEN_PIG_IRON, FLOWING_MOLTEN_PIG_IRON)
            .slopeFindDistance(2).levelDecreasePerBlock(2).block(IndustreonBlocks.MOLTEN_PIG_IRON)
            .bucket(IndustreonItems.MOLTEN_PIG_IRON_BUCKET);

    public static final BaseFlowingFluid.Properties MOLTEN_SLAG_PROPERTIES = new BaseFlowingFluid.Properties(
            MoltenSlagFluidType.MOLTEN_SLAG_FLUID_TYPE, SOURCE_MOLTEN_SLAG, FLOWING_MOLTEN_SLAG)
            .slopeFindDistance(2).levelDecreasePerBlock(2).block(IndustreonBlocks.MOLTEN_SLAG)
            .bucket(IndustreonItems.MOLTEN_SLAG_BUCKET);


    public static void register(IEventBus eventBus) {
        FLUIDS.register(eventBus);
    }

}
