package net.aepherastudios.industreon.item;

import net.aepherastudios.industreon.Industreon;
import net.aepherastudios.industreon.block.IndustreonBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.awt.event.ItemListener;
import java.util.List;
import java.util.function.Supplier;

public class IndustreonCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Industreon.MOD_ID);

    public static final List<Supplier<? extends ItemLike>> MACHINERY_ITEMS = List.of(
            IndustreonBlocks.BURNER,
            IndustreonBlocks.FIREBOX,
            IndustreonBlocks.ALLOYER,
            IndustreonBlocks.BASIC_COKING_OVEN,
            IndustreonBlocks.BILLET_FORGE,
            IndustreonBlocks.FORGE_ANVIL,
            IndustreonBlocks.QUENCHING_BARREL,
            IndustreonBlocks.FLUID_PIPE,
            IndustreonBlocks.MECHANICAL_WATER_PUMP,

            IndustreonBlocks.COKING_OVEN_CONTROLLER,
            IndustreonBlocks.REFRACTORY_VENT,
            IndustreonBlocks.BLAST_FURNACE_CONTROLLER,
            IndustreonBlocks.BLAST_FURNACE_VENT,
            IndustreonBlocks.FLUID_TANK_CONTROLLER,
            IndustreonBlocks.LARGE_FLUID_TANK_CONTROLLER,
            IndustreonBlocks.REVERBERATORY_FURNACE_CONTROLLER,
            IndustreonBlocks.ITEM_PORT,
            IndustreonBlocks.FLUID_PORT,
            IndustreonBlocks.ENERGY_PORT,
            IndustreonBlocks.CHIMNEY,
            IndustreonBlocks.HEAT_DUCT

    );

    public static final List<Supplier<? extends ItemLike>> BUILDING_BLOCK_ITEMS = List.of(
            IndustreonBlocks.REFRACTORY_BRICKS,
            IndustreonBlocks.REFRACTORY_BRICK_STAIRS,
            IndustreonBlocks.REFRACTORY_BRICK_SLAB,
            IndustreonBlocks.REFRACTORY_BRICK_WALL,
            IndustreonBlocks.REFRACTORY_TILES,
            IndustreonBlocks.REFRACTORY_TILE_STAIRS,
            IndustreonBlocks.REFRACTORY_TILE_SLAB,
            IndustreonBlocks.REFRACTORY_TILE_WALL,
            IndustreonBlocks.BLAST_BRICKS,
            IndustreonBlocks.BLAST_BRICK_STAIRS,
            IndustreonBlocks.BLAST_BRICK_SLAB,
            IndustreonBlocks.BLAST_BRICK_WALL,
            IndustreonBlocks.BLAST_TILES,
            IndustreonBlocks.BLAST_TILE_STAIRS,
            IndustreonBlocks.BLAST_TILE_SLAB,
            IndustreonBlocks.BLAST_TILE_WALL,
            IndustreonBlocks.IRON_PLATING,
            IndustreonBlocks.IRON_PLATING_STAIRS,
            IndustreonBlocks.IRON_PLATING_SLAB,
            IndustreonBlocks.FROSTED_GLASS
    );

    public static final List<Supplier<? extends ItemLike>> FORGING_ITEMS = List.of(
            IndustreonItems.TONGS,
            IndustreonItems.PUDDLING_RABBLE,
            IndustreonItems.SMALL_COPPER_BILLET,
            IndustreonItems.MEDIUM_COPPER_BILLET,
            IndustreonItems.LARGE_COPPER_BILLET,
            IndustreonItems.SMALL_IRON_BILLET,
            IndustreonItems.MEDIUM_IRON_BILLET,
            IndustreonItems.LARGE_IRON_BILLET,
            IndustreonItems.SMALL_BRONZE_BILLET,
            IndustreonItems.MEDIUM_BRONZE_BILLET,
            IndustreonItems.LARGE_BRONZE_BILLET,
            IndustreonItems.SMALL_GOLD_BILLET,
            IndustreonItems.MEDIUM_GOLD_BILLET,
            IndustreonItems.LARGE_GOLD_BILLET,
            IndustreonItems.SMALL_STEEL_BILLET,
            IndustreonItems.MEDIUM_STEEL_BILLET,
            IndustreonItems.LARGE_STEEL_BILLET,
            IndustreonItems.IRON_BLOOM,
            IndustreonItems.HEATED_COPPER_SWORD_BLADE,
            IndustreonItems.HEATED_COPPER_SWORD_GUARD,
            IndustreonItems.HEATED_COPPER_PICKAXE_HEAD,
            IndustreonItems.HEATED_COPPER_AXE_HEAD,
            IndustreonItems.HEATED_COPPER_SHOVEL_HEAD,
            IndustreonItems.HEATED_COPPER_HOE_HEAD,
            IndustreonItems.HEATED_COPPER_HAMMER_HEAD,
            IndustreonItems.HEATED_IRON_SWORD_BLADE,
            IndustreonItems.HEATED_IRON_SWORD_GUARD,
            IndustreonItems.HEATED_IRON_PICKAXE_HEAD,
            IndustreonItems.HEATED_IRON_AXE_HEAD,
            IndustreonItems.HEATED_IRON_SHOVEL_HEAD,
            IndustreonItems.HEATED_IRON_HOE_HEAD,
            IndustreonItems.HEATED_IRON_HAMMER_HEAD,
            IndustreonItems.HEATED_GOLDEN_SWORD_BLADE,
            IndustreonItems.HEATED_GOLDEN_SWORD_GUARD,
            IndustreonItems.HEATED_GOLDEN_PICKAXE_HEAD,
            IndustreonItems.HEATED_GOLDEN_AXE_HEAD,
            IndustreonItems.HEATED_GOLDEN_SHOVEL_HEAD,
            IndustreonItems.HEATED_GOLDEN_HOE_HEAD,
            IndustreonItems.HEATED_GOLDEN_HAMMER_HEAD,
            IndustreonItems.HEATED_BRONZE_SWORD_BLADE,
            IndustreonItems.HEATED_BRONZE_SWORD_GUARD,
            IndustreonItems.HEATED_BRONZE_PICKAXE_HEAD,
            IndustreonItems.HEATED_BRONZE_AXE_HEAD,
            IndustreonItems.HEATED_BRONZE_SHOVEL_HEAD,
            IndustreonItems.HEATED_BRONZE_HOE_HEAD,
            IndustreonItems.HEATED_BRONZE_HAMMER_HEAD,
            IndustreonItems.HEATED_STEEL_SWORD_BLADE,
            IndustreonItems.HEATED_STEEL_SWORD_GUARD,
            IndustreonItems.HEATED_STEEL_PICKAXE_HEAD,
            IndustreonItems.HEATED_STEEL_AXE_HEAD,
            IndustreonItems.HEATED_STEEL_SHOVEL_HEAD,
            IndustreonItems.HEATED_STEEL_HOE_HEAD,
            IndustreonItems.HEATED_STEEL_HAMMER_HEAD,
            IndustreonItems.UNSHARPENED_COPPER_SWORD_BLADE,
            IndustreonItems.UNSHARPENED_COPPER_AXE_HEAD,
            IndustreonItems.UNSHARPENED_IRON_SWORD_BLADE,
            IndustreonItems.UNSHARPENED_IRON_AXE_HEAD,
            IndustreonItems.UNSHARPENED_GOLDEN_SWORD_BLADE,
            IndustreonItems.UNSHARPENED_GOLDEN_AXE_HEAD,
            IndustreonItems.UNSHARPENED_BRONZE_SWORD_BLADE,
            IndustreonItems.UNSHARPENED_BRONZE_AXE_HEAD,
            IndustreonItems.UNSHARPENED_STEEL_SWORD_BLADE,
            IndustreonItems.UNSHARPENED_STEEL_AXE_HEAD,
            IndustreonItems.COPPER_SWORD_BLADE,
            IndustreonItems.COPPER_SWORD_GUARD,
            IndustreonItems.COPPER_PICKAXE_HEAD,
            IndustreonItems.COPPER_AXE_HEAD,
            IndustreonItems.COPPER_SHOVEL_HEAD,
            IndustreonItems.COPPER_HOE_HEAD,
            IndustreonItems.COPPER_HAMMER_HEAD,
            IndustreonItems.IRON_SWORD_BLADE,
            IndustreonItems.IRON_SWORD_GUARD,
            IndustreonItems.IRON_PICKAXE_HEAD,
            IndustreonItems.IRON_AXE_HEAD,
            IndustreonItems.IRON_SHOVEL_HEAD,
            IndustreonItems.IRON_HOE_HEAD,
            IndustreonItems.IRON_HAMMER_HEAD,
            IndustreonItems.GOLDEN_SWORD_BLADE,
            IndustreonItems.GOLDEN_SWORD_GUARD,
            IndustreonItems.GOLDEN_PICKAXE_HEAD,
            IndustreonItems.GOLDEN_AXE_HEAD,
            IndustreonItems.GOLDEN_SHOVEL_HEAD,
            IndustreonItems.GOLDEN_HOE_HEAD,
            IndustreonItems.GOLDEN_HAMMER_HEAD,
            IndustreonItems.BRONZE_SWORD_BLADE,
            IndustreonItems.BRONZE_SWORD_GUARD,
            IndustreonItems.BRONZE_PICKAXE_HEAD,
            IndustreonItems.BRONZE_AXE_HEAD,
            IndustreonItems.BRONZE_SHOVEL_HEAD,
            IndustreonItems.BRONZE_HOE_HEAD,
            IndustreonItems.BRONZE_HAMMER_HEAD,
            IndustreonItems.STEEL_SWORD_BLADE,
            IndustreonItems.STEEL_SWORD_GUARD,
            IndustreonItems.STEEL_PICKAXE_HEAD,
            IndustreonItems.STEEL_AXE_HEAD,
            IndustreonItems.STEEL_SHOVEL_HEAD,
            IndustreonItems.STEEL_HOE_HEAD,
            IndustreonItems.STEEL_HAMMER_HEAD,
            IndustreonItems.DIAMOND_SWORD_BLADE,
            IndustreonItems.DIAMOND_SWORD_GUARD,
            IndustreonItems.DIAMOND_PICKAXE_HEAD,
            IndustreonItems.DIAMOND_AXE_HEAD,
            IndustreonItems.DIAMOND_SHOVEL_HEAD,
            IndustreonItems.DIAMOND_HOE_HEAD,
            IndustreonItems.DIAMOND_HAMMER_HEAD,
            IndustreonItems.NETHERITE_SWORD_BLADE,
            IndustreonItems.NETHERITE_SWORD_GUARD,
            IndustreonItems.NETHERITE_PICKAXE_HEAD,
            IndustreonItems.NETHERITE_AXE_HEAD,
            IndustreonItems.NETHERITE_SHOVEL_HEAD,
            IndustreonItems.NETHERITE_HOE_HEAD,
            IndustreonItems.NETHERITE_HAMMER_HEAD,
            IndustreonItems.STAINLESS_STEEL_UPGRADE_SMITHING_TEMPLATE,
            IndustreonItems.SIDEREAL_UPGRADE_SMITHING_TEMPLATE
    );

    public static final List<Supplier<? extends ItemLike>> RESOURCE_ITEMS = List.of(
            IndustreonItems.ALUMINUM_INGOT,
            IndustreonItems.ALUMINUM_NUGGET,
            IndustreonBlocks.ALUMINUM_BLOCK,
            IndustreonBlocks.ALUMINUM_ORE,
            IndustreonBlocks.DEEPSLATE_ALUMINUM_ORE,
            IndustreonItems.RAW_ALUMINUM,
            IndustreonBlocks.RAW_ALUMINUM_BLOCK,
            IndustreonItems.COPPER_SHEET,
            IndustreonItems.COPPER_GEAR,
            IndustreonItems.IRON_SHEET,
            IndustreonItems.GOLD_SHEET,
            IndustreonItems.TIN_INGOT,
            IndustreonItems.TIN_NUGGET,
            IndustreonBlocks.TIN_BLOCK,
            IndustreonBlocks.TIN_ORE,
            IndustreonBlocks.DEEPSLATE_TIN_ORE,
            IndustreonItems.RAW_TIN,
            IndustreonBlocks.RAW_TIN_BLOCK,
            IndustreonItems.NICKEL_INGOT,
            IndustreonItems.NICKEL_NUGGET,
            IndustreonBlocks.NICKEL_BLOCK,
            IndustreonBlocks.NICKEL_ORE,
            IndustreonBlocks.DEEPSLATE_NICKEL_ORE,
            IndustreonItems.RAW_NICKEL,
            IndustreonBlocks.RAW_NICKEL_BLOCK,
            IndustreonItems.CHROMIUM_INGOT,
            IndustreonItems.CHROMIUM_NUGGET,
            IndustreonBlocks.CHROMIUM_BLOCK,
            IndustreonBlocks.CHROMIUM_ORE,
            IndustreonBlocks.DEEPSLATE_CHROMIUM_ORE,
            IndustreonItems.RAW_CHROMIUM,
            IndustreonBlocks.RAW_CHROMIUM_BLOCK,
            IndustreonItems.LITHIUM_INGOT,
            IndustreonItems.LITHIUM_NUGGET,
            IndustreonBlocks.LITHIUM_BLOCK,
            IndustreonBlocks.LITHIUM_ORE,
            IndustreonBlocks.DEEPSLATE_LITHIUM_ORE,
            IndustreonItems.RAW_LITHIUM,
            IndustreonBlocks.RAW_LITHIUM_BLOCK,
            IndustreonItems.TUNGSTEN_INGOT,
            IndustreonItems.TUNGSTEN_NUGGET,
            IndustreonBlocks.TUNGSTEN_BLOCK,
            IndustreonBlocks.NETHER_TUNGSTEN_ORE,
            IndustreonItems.RAW_TUNGSTEN,
            IndustreonBlocks.RAW_TUNGSTEN_BLOCK,
            IndustreonItems.BRONZE_INGOT,
            IndustreonItems.BRONZE_SHEET,
            IndustreonItems.BRONZE_NUGGET,
            IndustreonItems.RAW_BRONZE,
            IndustreonBlocks.BRONZE_BLOCK,
            IndustreonBlocks.RAW_BRONZE_BLOCK,
            IndustreonItems.STEEL_INGOT,
            IndustreonItems.STEEL_SHEET,
            IndustreonItems.STEEL_NUGGET,
            IndustreonBlocks.STEEL_BLOCK,
            IndustreonItems.PIG_IRON_INGOT,
            IndustreonItems.PIG_IRON_NUGGET,
            IndustreonBlocks.PIG_IRON_BLOCK,
            IndustreonItems.MOLTEN_PIG_IRON_BUCKET,
            IndustreonItems.SLAG_INGOT,
            IndustreonItems.SLAG_NUGGET,
            IndustreonBlocks.SLAG_BLOCK,
            IndustreonItems.MOLTEN_SLAG_BUCKET,
            IndustreonItems.COAL_COKE,
            IndustreonBlocks.COAL_COKE_BLOCK,
            IndustreonItems.GRAPHITE_BRICK,
            IndustreonItems.REFRACTORY_CLAY_BALL,
            IndustreonItems.REFRACTORY_BRICK,
            IndustreonBlocks.REFRACTORY_CLAY,
            IndustreonItems.BLAST_CLAY_BALL,
            IndustreonItems.BLAST_BRICK,
            IndustreonItems.POWDERED_SILICA,
            IndustreonItems.POWDERED_CARBON,
            IndustreonItems.CREOSOTE_OIL_BUCKET
    );

    public static final List<Supplier<? extends ItemLike>> EQUIPMENT_ITEMS = List.of(
            IndustreonItems.TONGS,
            IndustreonItems.PUDDLING_RABBLE,
            IndustreonItems.COPPER_SAW_BLADE,
            IndustreonItems.BRONZE_SAW_BLADE,
            IndustreonItems.IRON_SAW_BLADE,
            IndustreonItems.STEEL_SAW_BLADE,
            IndustreonItems.COPPER_SWORD,
            IndustreonItems.COPPER_PICKAXE,
            IndustreonItems.COPPER_AXE,
            IndustreonItems.COPPER_SHOVEL,
            IndustreonItems.COPPER_HOE,
            IndustreonItems.COPPER_HAMMER,
            IndustreonItems.BRONZE_SWORD,
            IndustreonItems.BRONZE_PICKAXE,
            IndustreonItems.BRONZE_AXE,
            IndustreonItems.BRONZE_SHOVEL,
            IndustreonItems.BRONZE_HOE,
            IndustreonItems.BRONZE_HAMMER,
            IndustreonItems.STEEL_SWORD,
            IndustreonItems.STEEL_PICKAXE,
            IndustreonItems.STEEL_AXE,
            IndustreonItems.STEEL_SHOVEL,
            IndustreonItems.STEEL_HOE,
            IndustreonItems.STEEL_HAMMER,
            IndustreonItems.WOODEN_HAMMER,
            IndustreonItems.STONE_HAMMER,
            IndustreonItems.IRON_HAMMER,
            IndustreonItems.GOLDEN_HAMMER,
            IndustreonItems.DIAMOND_HAMMER,
            IndustreonItems.NETHERITE_HAMMER
    );

    public static List<List> lists = List.of(
            MACHINERY_ITEMS,
            BUILDING_BLOCK_ITEMS,
            FORGING_ITEMS,
            RESOURCE_ITEMS,
            EQUIPMENT_ITEMS
    );

    public static final List<Supplier<? extends ItemLike>> TAB_ICONS = List.of(
            IndustreonBlocks.ALLOYER,
            IndustreonBlocks.REFRACTORY_BRICKS,
            IndustreonItems.TONGS,
            IndustreonItems.ALUMINUM_INGOT,
            IndustreonItems.STEEL_PICKAXE
    );

    public static final Supplier<CreativeModeTab> INDUSTREON = CREATIVE_MODE_TABS.register("industreon",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(IndustreonItems.ALUMINUM_INGOT.get()))
                    .title(Component.empty())
                    .displayItems((itemDisplayParameters, output) -> {
                        for (List<Supplier<? extends ItemLike>> list : lists) {
                            for (Supplier<? extends ItemLike> itemLike : list) {
                                output.accept(itemLike.get());
                            }
                        }
                    })
                    .build());

    public static void register(IEventBus modEventBus){
        CREATIVE_MODE_TABS.register(modEventBus);
    }
}
