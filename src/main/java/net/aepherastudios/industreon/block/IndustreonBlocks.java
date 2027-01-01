package net.aepherastudios.industreon.block;

import net.aepherastudios.industreon.Industreon;
import net.aepherastudios.industreon.block.custom.*;
import net.aepherastudios.industreon.block.custom.FluidPipeBlock;
import net.aepherastudios.industreon.fluid.IndustreonFluids;
import net.aepherastudios.industreon.item.IndustreonItems;
import net.aepherastudios.industreon.item.custom.BurnableBlockItem;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class IndustreonBlocks {
    public static final DeferredRegister.Blocks BLOCKS =
            DeferredRegister.createBlocks(Industreon.MOD_ID);

    public static final DeferredBlock<Block> ALUMINUM_ORE = registerBlock("aluminum_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(3.0f, 3.0f).requiresCorrectToolForDrops()));
    public static final DeferredBlock<Block> TIN_ORE = registerBlock("tin_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(3.0f, 3.0f).requiresCorrectToolForDrops()));
    public static final DeferredBlock<Block> NICKEL_ORE = registerBlock("nickel_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(3.0f, 3.0f).requiresCorrectToolForDrops()));
    public static final DeferredBlock<Block> CHROMIUM_ORE = registerBlock("chromium_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(3.0f, 3.0f).requiresCorrectToolForDrops()));
    public static final DeferredBlock<Block> LITHIUM_ORE = registerBlock("lithium_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(3.0f, 3.0f).requiresCorrectToolForDrops()));
    public static final DeferredBlock<Block> NETHER_TUNGSTEN_ORE = registerBlock("nether_tungsten_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(3.0f, 3.0f).requiresCorrectToolForDrops()));
    public static final DeferredBlock<Block> APHELITE_0RE = registerBlock("aphelite_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(4.5f, 3.0f).requiresCorrectToolForDrops()));
    public static final DeferredBlock<Block> DEEPSLATE_ALUMINUM_ORE = registerBlock("deepslate_aluminum_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(4.5f, 3.0f).requiresCorrectToolForDrops()));
    public static final DeferredBlock<Block> DEEPSLATE_TIN_ORE = registerBlock("deepslate_tin_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(4.5f, 3.0f).requiresCorrectToolForDrops()));
    public static final DeferredBlock<Block> DEEPSLATE_NICKEL_ORE = registerBlock("deepslate_nickel_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(4.5f, 3.0f).requiresCorrectToolForDrops()));
    public static final DeferredBlock<Block> DEEPSLATE_CHROMIUM_ORE = registerBlock("deepslate_chromium_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(4.5f, 3.0f).requiresCorrectToolForDrops()));
    public static final DeferredBlock<Block> DEEPSLATE_LITHIUM_ORE = registerBlock("deepslate_lithium_ore",
            () -> new Block(BlockBehaviour.Properties.of().strength(4.5f, 3.0f).requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> COAL_COKE_BLOCK = registerBurnableBlock("coal_coke_block",
            () -> new Block(BlockBehaviour.Properties.of().strength(1f, 1.0f).requiresCorrectToolForDrops()), 32000);
    public static final DeferredBlock<Block> ALUMINUM_BLOCK = registerBlock("aluminum_block",
            () -> new Block(BlockBehaviour.Properties.of().strength(3.0f, 6.0f).requiresCorrectToolForDrops()));
    public static final DeferredBlock<Block> TIN_BLOCK = registerBlock("tin_block",
            () -> new Block(BlockBehaviour.Properties.of().strength(3.0f, 6.0f).requiresCorrectToolForDrops()));
    public static final DeferredBlock<Block> NICKEL_BLOCK = registerBlock("nickel_block",
            () -> new Block(BlockBehaviour.Properties.of().strength(5.0f, 6.0f).requiresCorrectToolForDrops()));
    public static final DeferredBlock<Block> CHROMIUM_BLOCK = registerBlock("chromium_block",
            () -> new Block(BlockBehaviour.Properties.of().strength(4.0f, 6.0f).requiresCorrectToolForDrops()));
    public static final DeferredBlock<Block> LITHIUM_BLOCK = registerBlock("lithium_block",
            () -> new Block(BlockBehaviour.Properties.of().strength(3.0f, 6.0f).requiresCorrectToolForDrops()));
    public static final DeferredBlock<Block> TUNGSTEN_BLOCK = registerBlock("tungsten_block",
            () -> new Block(BlockBehaviour.Properties.of().strength(6.0f, 6.0f).requiresCorrectToolForDrops()));
    public static final DeferredBlock<Block> PIG_IRON_BLOCK = registerBlock("pig_iron_block",
            () -> new Block(BlockBehaviour.Properties.of().strength(5.0f, 3.0f).requiresCorrectToolForDrops()));
    public static final DeferredBlock<Block> SLAG_BLOCK = registerBlock("slag_block",
            () -> new Block(BlockBehaviour.Properties.of().strength(3.0f, 3.0f).requiresCorrectToolForDrops()));
    public static final DeferredBlock<Block> BRONZE_BLOCK = registerBlock("bronze_block",
            () -> new Block(BlockBehaviour.Properties.of().strength(4.0f, 6.0f).requiresCorrectToolForDrops()));
    public static final DeferredBlock<Block> STEEL_BLOCK = registerBlock("steel_block",
            () -> new Block(BlockBehaviour.Properties.of().strength(6.0f, 6.0f).requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> RAW_ALUMINUM_BLOCK = registerBlock("raw_aluminum_block",
            () -> new Block(BlockBehaviour.Properties.of().strength(5.0f, 6.0f).requiresCorrectToolForDrops()));
    public static final DeferredBlock<Block> RAW_TIN_BLOCK = registerBlock("raw_tin_block",
            () -> new Block(BlockBehaviour.Properties.of().strength(5.0f, 6.0f).requiresCorrectToolForDrops()));
    public static final DeferredBlock<Block> RAW_NICKEL_BLOCK = registerBlock("raw_nickel_block",
            () -> new Block(BlockBehaviour.Properties.of().strength(5.0f, 6.0f).requiresCorrectToolForDrops()));
    public static final DeferredBlock<Block> RAW_CHROMIUM_BLOCK = registerBlock("raw_chromium_block",
            () -> new Block(BlockBehaviour.Properties.of().strength(5.0f, 6.0f).requiresCorrectToolForDrops()));
    public static final DeferredBlock<Block> RAW_LITHIUM_BLOCK = registerBlock("raw_lithium_block",
            () -> new Block(BlockBehaviour.Properties.of().strength(5.0f, 6.0f).requiresCorrectToolForDrops()));
    public static final DeferredBlock<Block> RAW_TUNGSTEN_BLOCK = registerBlock("raw_tungsten_block",
            () -> new Block(BlockBehaviour.Properties.of().strength(5.0f, 6.0f).requiresCorrectToolForDrops()));
    public static final DeferredBlock<Block> RAW_BRONZE_BLOCK = registerBlock("raw_bronze_block",
            () -> new Block(BlockBehaviour.Properties.of().strength(5.0f, 6.0f).requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> BURNER = registerBlock("burner",
            () -> new BurnerBlock(BlockBehaviour.Properties.of().strength(1.0f).requiresCorrectToolForDrops().lightLevel(state -> state.getValue(BurnerBlock.LIT) ? 14 : 0)));
    public static final DeferredBlock<Block> FIREBOX = registerBlock("firebox",
            () -> new FireboxBlock(BlockBehaviour.Properties.of().strength(1.0f).requiresCorrectToolForDrops().lightLevel(state -> state.getValue(FireboxBlock.LIT) ? 14 : 0)));
    public static final DeferredBlock<Block> BURNER_FURNACE = registerBlock("burner_furnace",
            () -> new BurnerFurnaceBlock(BlockBehaviour.Properties.of().strength(1.0f).requiresCorrectToolForDrops()));
    public static final DeferredBlock<Block> BASIC_COKING_OVEN = registerBlock("basic_coking_oven",
            () -> new BasicCokingOvenBlock(BlockBehaviour.Properties.of().strength(1.0f).requiresCorrectToolForDrops()));
    public static final DeferredBlock<Block> ALLOYER = registerBlock("alloyer",
            () -> new AlloyerBlock(BlockBehaviour.Properties.of().strength(1.0f).requiresCorrectToolForDrops()));
    public static final DeferredBlock<Block> BILLET_FORGE = registerBlock("billet_forge",
            () -> new BilletForgeBlock(BlockBehaviour.Properties.of().strength(1.0f).requiresCorrectToolForDrops()));
    public static final DeferredBlock<Block> FORGE_ANVIL = registerBlock("forge_anvil",
            () -> new ForgeAnvilBlock(BlockBehaviour.Properties.of().strength(2.0f).requiresCorrectToolForDrops()));
    public static final DeferredBlock<Block> QUENCHING_BARREL = registerBlock("quenching_barrel",
            () -> new QuenchingBarrelBlock(BlockBehaviour.Properties.of().strength(1.0f).requiresCorrectToolForDrops()));
    public static final DeferredBlock<Block> HEAT_DUCT = registerBlock("heat_duct",
            () -> new HeatDuctBlock(BlockBehaviour.Properties.of().strength(2.0f).requiresCorrectToolForDrops()));
    public static final DeferredBlock<Block> IRON_PLATING = registerBlock("iron_plating",
            () -> new Block(BlockBehaviour.Properties.of().strength(1.0f).requiresCorrectToolForDrops()));
    public static final DeferredBlock<Block> IRON_PLATING_STAIRS = registerBlock("iron_plating_stairs",
            () -> new StairBlock(IndustreonBlocks.IRON_PLATING.get().defaultBlockState(), BlockBehaviour.Properties.of().strength(1.0f).requiresCorrectToolForDrops()));
    public static final DeferredBlock<Block> IRON_PLATING_SLAB = registerBlock("iron_plating_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.of().strength(1.0f).requiresCorrectToolForDrops()));
    public static final DeferredBlock<Block> ITEM_PORT = registerBlock("item_port",
            () -> new ItemPortBlock(BlockBehaviour.Properties.of().strength(1.0f).requiresCorrectToolForDrops()));
    public static final DeferredBlock<Block> FLUID_PORT = registerBlock("fluid_port",
            () -> new FluidPortBlock(BlockBehaviour.Properties.of().strength(1.0f).requiresCorrectToolForDrops()));
    public static final DeferredBlock<Block> ENERGY_PORT = registerBlock("energy_port",
            () -> new EnergyPortBlock(BlockBehaviour.Properties.of().strength(1.0f).requiresCorrectToolForDrops()));
    public static final DeferredBlock<Block> CHIMNEY = registerBlock("chimney",
            () -> new ChimneyBlock(BlockBehaviour.Properties.of().strength(1.0f).requiresCorrectToolForDrops()));
    public static final DeferredBlock<Block> FLUID_PIPE = registerBlock("fluid_pipe",
            () -> new FluidPipeBlock(BlockBehaviour.Properties.of().strength(0.5f).requiresCorrectToolForDrops()));
    public static final DeferredBlock<Block> MECHANICAL_WATER_PUMP = registerBlock("mechanical_water_pump",
            () -> new MechanicalWaterPumpBlock(BlockBehaviour.Properties.of().strength(0.5f).requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> REFRACTORY_CLAY = registerBlock("refractory_clay",
            () -> new Block(BlockBehaviour.Properties.of().strength(1.0f).mapColor(MapColor.TERRACOTTA_WHITE).sound(SoundType.GRAVEL)));

    public static final DeferredBlock<Block> REFRACTORY_BRICKS = registerBlock("refractory_bricks",
            () -> new Block(BlockBehaviour.Properties.of().strength(1.0f).mapColor(MapColor.TERRACOTTA_WHITE).sound(SoundType.STONE).strength(2.0f, 6.0f)));
    public static final DeferredBlock<Block> REFRACTORY_BRICK_STAIRS = registerBlock("refractory_brick_stairs",
            () -> new StairBlock(REFRACTORY_BRICKS.get().defaultBlockState(), BlockBehaviour.Properties.ofFullCopy(REFRACTORY_BRICKS.get())));
    public static final DeferredBlock<Block> REFRACTORY_BRICK_SLAB = registerBlock("refractory_brick_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(REFRACTORY_BRICKS.get())));
    public static final DeferredBlock<Block> REFRACTORY_BRICK_WALL = registerBlock("refractory_brick_wall",
            () -> new WallBlock(BlockBehaviour.Properties.ofFullCopy(REFRACTORY_BRICKS.get())));
    public static final DeferredBlock<Block> REFRACTORY_TILES = registerBlock("refractory_tiles",
            () -> new Block(BlockBehaviour.Properties.of().strength(1.0f).mapColor(MapColor.TERRACOTTA_WHITE).sound(SoundType.STONE).strength(2.0f, 6.0f)));
    public static final DeferredBlock<Block> REFRACTORY_TILE_STAIRS = registerBlock("refractory_tile_stairs",
            () -> new StairBlock(REFRACTORY_TILES.get().defaultBlockState(), BlockBehaviour.Properties.ofFullCopy(REFRACTORY_TILES.get())));
    public static final DeferredBlock<Block> REFRACTORY_TILE_SLAB = registerBlock("refractory_tile_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(REFRACTORY_TILES.get())));
    public static final DeferredBlock<Block> REFRACTORY_TILE_WALL = registerBlock("refractory_tile_wall",
            () -> new WallBlock(BlockBehaviour.Properties.ofFullCopy(REFRACTORY_TILES.get())));
    public static final DeferredBlock<Block> BLAST_BRICKS = registerBlock("blast_bricks",
            () -> new Block(BlockBehaviour.Properties.of().strength(1.0f).mapColor(MapColor.TERRACOTTA_WHITE).sound(SoundType.STONE).strength(2.0f, 6.0f)));
    public static final DeferredBlock<Block> BLAST_BRICK_STAIRS = registerBlock("blast_brick_stairs",
            () -> new StairBlock(BLAST_BRICKS.get().defaultBlockState(), BlockBehaviour.Properties.ofFullCopy(BLAST_BRICKS.get())));
    public static final DeferredBlock<Block> BLAST_BRICK_SLAB = registerBlock("blast_brick_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(BLAST_BRICKS.get())));
    public static final DeferredBlock<Block> BLAST_BRICK_WALL = registerBlock("blast_brick_wall",
            () -> new WallBlock(BlockBehaviour.Properties.ofFullCopy(BLAST_BRICKS.get())));
    public static final DeferredBlock<Block> BLAST_TILES = registerBlock("blast_tiles",
            () -> new Block(BlockBehaviour.Properties.of().strength(1.0f).mapColor(MapColor.TERRACOTTA_WHITE).sound(SoundType.STONE).strength(2.0f, 6.0f)));
    public static final DeferredBlock<Block> BLAST_TILE_STAIRS = registerBlock("blast_tile_stairs",
            () -> new StairBlock(BLAST_TILES.get().defaultBlockState(), BlockBehaviour.Properties.ofFullCopy(BLAST_TILES.get())));
    public static final DeferredBlock<Block> BLAST_TILE_SLAB = registerBlock("blast_tile_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(BLAST_TILES.get())));
    public static final DeferredBlock<Block> BLAST_TILE_WALL = registerBlock("blast_tile_wall",
            () -> new WallBlock(BlockBehaviour.Properties.ofFullCopy(BLAST_TILES.get())));
    public static final DeferredBlock<Block> FROSTED_GLASS = registerBlock("frosted_glass",
            () -> new HalfTransparentBlock(BlockBehaviour.Properties.of().strength(0.5f).noOcclusion().mapColor(MapColor.TERRACOTTA_WHITE).sound(SoundType.GLASS)));

    public static final DeferredBlock<Block> REFRACTORY_VENT = registerBlock("refractory_vent",
            () -> new Block(BlockBehaviour.Properties.of().strength(1.0f).mapColor(MapColor.TERRACOTTA_WHITE).sound(SoundType.STONE).strength(2.0f, 6.0f)));
    public static final DeferredBlock<Block> COKING_OVEN_CONTROLLER = registerBlock("coking_oven_controller",
            () -> new CokingOvenControllerBlock(BlockBehaviour.Properties.of().strength(1.0f).mapColor(MapColor.TERRACOTTA_WHITE).sound(SoundType.STONE).strength(2.0f, 6.0f)));
    public static final DeferredBlock<Block> BLAST_FURNACE_VENT = registerBlock("blast_furnace_vent",
            () -> new Block(BlockBehaviour.Properties.of().strength(1.0f).mapColor(MapColor.TERRACOTTA_WHITE).sound(SoundType.STONE).strength(2.0f, 6.0f)));
    public static final DeferredBlock<Block> BLAST_FURNACE_CONTROLLER = registerBlock("blast_furnace_controller",
            () -> new BlastFurnaceControllerBlock(BlockBehaviour.Properties.of().strength(1.0f).mapColor(MapColor.TERRACOTTA_WHITE).sound(SoundType.STONE).strength(2.0f, 6.0f)));
    public static final DeferredBlock<Block> FLUID_TANK_CONTROLLER = registerBlock("fluid_tank_controller",
            () -> new FluidTankControllerBlock(BlockBehaviour.Properties.of().strength(1.0f).mapColor(MapColor.TERRACOTTA_WHITE).sound(SoundType.STONE).strength(2.0f, 6.0f)));
    public static final DeferredBlock<Block> LARGE_FLUID_TANK_CONTROLLER = registerBlock("large_fluid_tank_controller",
            () -> new LargeFluidTankControllerBlock(BlockBehaviour.Properties.of().strength(1.0f).mapColor(MapColor.TERRACOTTA_WHITE).sound(SoundType.STONE).strength(2.0f, 6.0f)));
    public static final DeferredBlock<Block> REVERBERATORY_FURNACE_CONTROLLER = registerBlock("reverberatory_furnace_controller",
            () -> new ReverberatoryFurnaceControllerBlock(BlockBehaviour.Properties.of().strength(1.0f).mapColor(MapColor.TERRACOTTA_WHITE).sound(SoundType.STONE).strength(2.0f, 6.0f)));

    public static final DeferredBlock<LiquidBlock> CREOSOTE_OIL = BLOCKS.register("creosote_oil",
            () -> new OilBlock(IndustreonFluids.SOURCE_CREOSOTE_OIL, BlockBehaviour.Properties.of().replaceable().pushReaction(PushReaction.DESTROY)));
    public static final DeferredBlock<LiquidBlock> MOLTEN_PIG_IRON = BLOCKS.register("molten_pig_iron",
            () -> new MoltenMetalBlock(IndustreonFluids.SOURCE_MOLTEN_PIG_IRON.get(), BlockBehaviour.Properties.of().replaceable().pushReaction(PushReaction.DESTROY)));
    public static final DeferredBlock<LiquidBlock> MOLTEN_SLAG = BLOCKS.register("molten_slag",
            () -> new MoltenMetalBlock(IndustreonFluids.SOURCE_MOLTEN_SLAG.get(), BlockBehaviour.Properties.of().replaceable().pushReaction(PushReaction.DESTROY)));


    private static <T extends Block> DeferredBlock<T> registerBlock(String name, Supplier<T> block) {
        DeferredBlock<T> toReturn = BLOCKS.register(name, block);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    private static <T extends Block> DeferredBlock<T> registerBurnableBlock(String name, Supplier<T> block, int burnTime) {
        DeferredBlock<T> toReturn = BLOCKS.register(name, block);
        registerBurnableBlockItem(name, toReturn, burnTime);
        return toReturn;
    }

    private static <T extends Block> void registerBlockItem(String name, DeferredBlock<T> block) {
        IndustreonItems.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
    }

    private static <T extends Block> void registerBurnableBlockItem(String name, DeferredBlock<T> block, int burnTime) {
        IndustreonItems.ITEMS.register(name, () -> new BurnableBlockItem(block.get(), new Item.Properties(), burnTime));
    }

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }

}