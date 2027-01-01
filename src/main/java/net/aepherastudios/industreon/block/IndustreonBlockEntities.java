package net.aepherastudios.industreon.block;

import net.aepherastudios.industreon.Industreon;
import net.aepherastudios.industreon.block.custom.LargeFluidTankControllerBlock;
import net.aepherastudios.industreon.block.entity.*;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

// oh yeah? could claude do this? *does cool as fuck kickflip*

public class IndustreonBlockEntities {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES =
            DeferredRegister.create(BuiltInRegistries.BLOCK_ENTITY_TYPE, Industreon.MOD_ID);

    public static final Supplier<BlockEntityType<BurnerBlockEntity>> BURNER_BE =
            BLOCK_ENTITIES.register("burner_be", () -> BlockEntityType.Builder.of(
                    BurnerBlockEntity::new, IndustreonBlocks.BURNER.get()).build(null));

    public static final Supplier<BlockEntityType<FireboxBlockEntity>> FIREBOX_BE =
            BLOCK_ENTITIES.register("firebox_be", () -> BlockEntityType.Builder.of(
                    FireboxBlockEntity::new, IndustreonBlocks.FIREBOX.get()).build(null));

    public static final Supplier<BlockEntityType<BurnerFurnaceBlockEntity>> BURNER_FURNACE_BE =
            BLOCK_ENTITIES.register("burner_furnace_be", () -> BlockEntityType.Builder.of(
                    BurnerFurnaceBlockEntity::new, IndustreonBlocks.BURNER_FURNACE.get()).build(null));

    public static final Supplier<BlockEntityType<BasicCokingOvenBlockEntity>> BASIC_COKING_OVEN_BE =
            BLOCK_ENTITIES.register("basic_coking_oven_be", () -> BlockEntityType.Builder.of(
                    BasicCokingOvenBlockEntity::new, IndustreonBlocks.BASIC_COKING_OVEN.get()).build(null));

    public static final Supplier<BlockEntityType<AlloyerBlockEntity>> ALLOYER_BE =
            BLOCK_ENTITIES.register("alloyer_be", () -> BlockEntityType.Builder.of(
                    AlloyerBlockEntity::new, IndustreonBlocks.ALLOYER.get()).build(null));

    public static final Supplier<BlockEntityType<BilletForgeBlockEntity>> BILLET_FORGE_BE =
            BLOCK_ENTITIES.register("billet_forge_be", () -> BlockEntityType.Builder.of(
                    BilletForgeBlockEntity::new, IndustreonBlocks.BILLET_FORGE.get()).build(null));

    public static final Supplier<BlockEntityType<ForgeAnvilBlockEntity>> FORGE_ANVIL_BE =
            BLOCK_ENTITIES.register("forge_anvil_be", () -> BlockEntityType.Builder.of(
                    ForgeAnvilBlockEntity::new, IndustreonBlocks.FORGE_ANVIL.get()).build(null));

    public static final Supplier<BlockEntityType<QuenchingBarrelBlockEntity>> QUENCHING_BARREL_BE =
            BLOCK_ENTITIES.register("quenching_barrel_be", () -> BlockEntityType.Builder.of(
                    QuenchingBarrelBlockEntity::new, IndustreonBlocks.QUENCHING_BARREL.get()).build(null));

    public static final Supplier<BlockEntityType<CokingOvenControllerBlockEntity>> COKING_OVEN_CONTROLLER_BE =
            BLOCK_ENTITIES.register("coking_oven_controller_be", () -> BlockEntityType.Builder.of(
                    CokingOvenControllerBlockEntity::new, IndustreonBlocks.COKING_OVEN_CONTROLLER.get()).build(null));

    public static final Supplier<BlockEntityType<BlastFurnaceControllerBlockEntity>> BLAST_FURNACE_CONTROLLER_BE =
            BLOCK_ENTITIES.register("blast_furnace_controller_be", () -> BlockEntityType.Builder.of(
                    BlastFurnaceControllerBlockEntity::new, IndustreonBlocks.BLAST_FURNACE_CONTROLLER.get()).build(null));

    public static final Supplier<BlockEntityType<FluidTankControllerBlockEntity>> FLUID_TANK_CONTROLLER_BE =
            BLOCK_ENTITIES.register("fluid_tank_controller_be", () -> BlockEntityType.Builder.of(
                    FluidTankControllerBlockEntity::new, IndustreonBlocks.FLUID_TANK_CONTROLLER.get()).build(null));

    public static final Supplier<BlockEntityType<LargeFluidTankControllerBlockEntity>> LARGE_FLUID_TANK_CONTROLLER_BE =
            BLOCK_ENTITIES.register("large_fluid_tank_controller_be", () -> BlockEntityType.Builder.of(
                    LargeFluidTankControllerBlockEntity::new, IndustreonBlocks.LARGE_FLUID_TANK_CONTROLLER.get()).build(null));

    public static final Supplier<BlockEntityType<ReverberatoryFurnaceControllerBlockEntity>> REVERBERATORY_FURNACE_CONTROLLER_BE =
            BLOCK_ENTITIES.register("reverberatory_furnace_controller_be", () -> BlockEntityType.Builder.of(
                    ReverberatoryFurnaceControllerBlockEntity::new, IndustreonBlocks.REVERBERATORY_FURNACE_CONTROLLER.get()).build(null));

    public static final Supplier<BlockEntityType<HeatDuctBlockEntity>> HEAT_DUCT_BLOCK_ENTITY_BE =
            BLOCK_ENTITIES.register("heat_duct_be", () -> BlockEntityType.Builder.of(
                    HeatDuctBlockEntity::new, IndustreonBlocks.HEAT_DUCT.get()).build(null));

    public static final Supplier<BlockEntityType<ItemPortBlockEntity>> ITEM_PORT_BE =
            BLOCK_ENTITIES.register("item_port_be", () -> BlockEntityType.Builder.of(
                    ItemPortBlockEntity::new, IndustreonBlocks.ITEM_PORT.get()).build(null));

    public static final Supplier<BlockEntityType<FluidPortBlockEntity>> FLUID_PORT_BE =
            BLOCK_ENTITIES.register("fluid_port_be", () -> BlockEntityType.Builder.of(
                    FluidPortBlockEntity::new, IndustreonBlocks.FLUID_PORT.get()).build(null));

    public static final Supplier<BlockEntityType<EnergyPortBlockEntity>> ENERGY_PORT_BE =
            BLOCK_ENTITIES.register("energy_port_be", () -> BlockEntityType.Builder.of(
                    EnergyPortBlockEntity::new, IndustreonBlocks.ENERGY_PORT.get()).build(null));

    public static final Supplier<BlockEntityType<ChimneyBlockEntity>> CHIMNEY_BE =
            BLOCK_ENTITIES.register("chimney_be", () -> BlockEntityType.Builder.of(
                    ChimneyBlockEntity::new, IndustreonBlocks.CHIMNEY.get()).build(null));

    public static final Supplier<BlockEntityType<MechanicalWaterPumpBlockEntity>> MECHANICAL_WATER_PUMP_BE =
            BLOCK_ENTITIES.register("mechanical_water_pump_be", () -> BlockEntityType.Builder.of(
                    MechanicalWaterPumpBlockEntity::new, IndustreonBlocks.MECHANICAL_WATER_PUMP.get()).build(null));





    public static void register(IEventBus eventBus) {
        BLOCK_ENTITIES.register(eventBus);
    }


}
