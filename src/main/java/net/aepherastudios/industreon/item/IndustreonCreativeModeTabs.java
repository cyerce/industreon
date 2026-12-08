package net.aepherastudios.industreon.item;

import net.aepherastudios.industreon.Industreon;
import net.aepherastudios.industreon.block.IndustreonBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class IndustreonCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Industreon.MOD_ID);

    public static final Supplier<CreativeModeTab> INDUSTREON = CREATIVE_MODE_TABS.register("industreon",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(IndustreonItems.ALUMINUM_INGOT.get()))
                    .title(Component.translatable("creativetab.industreon.industreon"))
                    .displayItems((itemDisplayParameters, output) -> {

                        output.accept(IndustreonBlocks.BURNER.get());
                        output.accept(IndustreonBlocks.FIREBOX.get());
                        output.accept(IndustreonBlocks.BASIC_COKING_OVEN.get());
                        output.accept(IndustreonBlocks.ALLOYER.get());
                        output.accept(IndustreonBlocks.COKING_OVEN_CONTROLLER.get());
                        output.accept(IndustreonBlocks.REFRACTORY_VENT.get());
                        output.accept(IndustreonBlocks.BLAST_FURNACE_CONTROLLER.get());
                        output.accept(IndustreonBlocks.BLAST_FURNACE_VENT.get());
                        output.accept(IndustreonBlocks.FLUID_TANK_CONTROLLER.get());
                        output.accept(IndustreonBlocks.HEAT_DUCT.get());
                        output.accept(IndustreonBlocks.IRON_PLATING.get());
                        output.accept(IndustreonBlocks.IRON_PLATING_STAIRS.get());
                        output.accept(IndustreonBlocks.IRON_PLATING_SLAB.get());
                        output.accept(IndustreonBlocks.ITEM_PORT.get());
                        output.accept(IndustreonBlocks.FLUID_PORT.get());
                        output.accept(IndustreonBlocks.ENERGY_PORT.get());
                        output.accept(IndustreonBlocks.CHIMNEY.get());
                        output.accept(IndustreonBlocks.FLUID_PIPE.get());

                        output.accept(IndustreonItems.SMALL_COPPER_BILLET.get());
                        output.accept(IndustreonItems.MEDIUM_COPPER_BILLET.get());
                        output.accept(IndustreonItems.LARGE_COPPER_BILLET.get());
                        output.accept(IndustreonItems.SMALL_IRON_BILLET.get());
                        output.accept(IndustreonItems.MEDIUM_IRON_BILLET.get());
                        output.accept(IndustreonItems.LARGE_IRON_BILLET.get());
                        output.accept(IndustreonItems.SMALL_GOLD_BILLET.get());
                        output.accept(IndustreonItems.MEDIUM_GOLD_BILLET.get());
                        output.accept(IndustreonItems.LARGE_GOLD_BILLET.get());
                        output.accept(IndustreonItems.SMALL_STEEL_BILLET.get());
                        output.accept(IndustreonItems.MEDIUM_STEEL_BILLET.get());
                        output.accept(IndustreonItems.LARGE_STEEL_BILLET.get());

                        output.accept(IndustreonItems.HEATED_COPPER_SWORD_BLADE.get());
                        output.accept(IndustreonItems.HEATED_COPPER_SWORD_GUARD.get());
                        output.accept(IndustreonItems.HEATED_COPPER_PICKAXE_HEAD.get());
                        output.accept(IndustreonItems.HEATED_COPPER_AXE_HEAD.get());
                        output.accept(IndustreonItems.HEATED_COPPER_SHOVEL_HEAD.get());
                        output.accept(IndustreonItems.HEATED_COPPER_HOE_HEAD.get());
                        output.accept(IndustreonItems.HEATED_COPPER_HAMMER_HEAD.get());
                        output.accept(IndustreonItems.HEATED_IRON_SWORD_BLADE.get());
                        output.accept(IndustreonItems.HEATED_IRON_SWORD_GUARD.get());
                        output.accept(IndustreonItems.HEATED_IRON_PICKAXE_HEAD.get());
                        output.accept(IndustreonItems.HEATED_IRON_AXE_HEAD.get());
                        output.accept(IndustreonItems.HEATED_IRON_SHOVEL_HEAD.get());
                        output.accept(IndustreonItems.HEATED_IRON_HOE_HEAD.get());
                        output.accept(IndustreonItems.HEATED_IRON_HAMMER_HEAD.get());
                        output.accept(IndustreonItems.HEATED_GOLDEN_SWORD_BLADE.get());
                        output.accept(IndustreonItems.HEATED_GOLDEN_SWORD_GUARD.get());
                        output.accept(IndustreonItems.HEATED_GOLDEN_PICKAXE_HEAD.get());
                        output.accept(IndustreonItems.HEATED_GOLDEN_AXE_HEAD.get());
                        output.accept(IndustreonItems.HEATED_GOLDEN_SHOVEL_HEAD.get());
                        output.accept(IndustreonItems.HEATED_GOLDEN_HOE_HEAD.get());
                        output.accept(IndustreonItems.HEATED_GOLDEN_HAMMER_HEAD.get());
                        output.accept(IndustreonItems.HEATED_BRONZE_SWORD_BLADE.get());
                        output.accept(IndustreonItems.HEATED_BRONZE_SWORD_GUARD.get());
                        output.accept(IndustreonItems.HEATED_BRONZE_PICKAXE_HEAD.get());
                        output.accept(IndustreonItems.HEATED_BRONZE_AXE_HEAD.get());
                        output.accept(IndustreonItems.HEATED_BRONZE_SHOVEL_HEAD.get());
                        output.accept(IndustreonItems.HEATED_BRONZE_HOE_HEAD.get());
                        output.accept(IndustreonItems.HEATED_BRONZE_HAMMER_HEAD.get());
                        output.accept(IndustreonItems.HEATED_STEEL_SWORD_BLADE.get());
                        output.accept(IndustreonItems.HEATED_STEEL_SWORD_GUARD.get());
                        output.accept(IndustreonItems.HEATED_STEEL_PICKAXE_HEAD.get());
                        output.accept(IndustreonItems.HEATED_STEEL_AXE_HEAD.get());
                        output.accept(IndustreonItems.HEATED_STEEL_SHOVEL_HEAD.get());
                        output.accept(IndustreonItems.HEATED_STEEL_HOE_HEAD.get());
                        output.accept(IndustreonItems.HEATED_STEEL_HAMMER_HEAD.get());

                        output.accept(IndustreonItems.COAL_COKE.get());
                        output.accept(IndustreonItems.GRAPHITE_BRICK.get());
                        output.accept(IndustreonItems.REFRACTORY_CLAY_BALL.get());
                        output.accept(IndustreonItems.REFRACTORY_BRICK.get());
                        output.accept(IndustreonBlocks.REFRACTORY_CLAY.get());
                        output.accept(IndustreonBlocks.REFRACTORY_BRICKS.get());
                        output.accept(IndustreonBlocks.REFRACTORY_BRICK_STAIRS.get());
                        output.accept(IndustreonBlocks.REFRACTORY_BRICK_SLAB.get());
                        output.accept(IndustreonBlocks.REFRACTORY_BRICK_WALL.get());
                        output.accept(IndustreonBlocks.REFRACTORY_TILES.get());
                        output.accept(IndustreonBlocks.REFRACTORY_TILE_STAIRS.get());
                        output.accept(IndustreonBlocks.REFRACTORY_TILE_SLAB.get());
                        output.accept(IndustreonBlocks.REFRACTORY_TILE_WALL.get());
                        output.accept(IndustreonItems.BLAST_CLAY_BALL.get());
                        output.accept(IndustreonItems.BLAST_BRICK.get());
                        output.accept(IndustreonBlocks.BLAST_BRICKS.get());
                        output.accept(IndustreonBlocks.BLAST_BRICK_STAIRS.get());
                        output.accept(IndustreonBlocks.BLAST_BRICK_SLAB.get());
                        output.accept(IndustreonBlocks.BLAST_BRICK_WALL.get());
                        output.accept(IndustreonBlocks.BLAST_TILES.get());
                        output.accept(IndustreonBlocks.BLAST_TILE_STAIRS.get());
                        output.accept(IndustreonBlocks.BLAST_TILE_SLAB.get());
                        output.accept(IndustreonBlocks.BLAST_TILE_WALL.get());

                        output.accept(IndustreonItems.ALUMINUM_INGOT.get());
                        output.accept(IndustreonItems.TIN_INGOT.get());
                        output.accept(IndustreonItems.NICKEL_INGOT.get());
                        output.accept(IndustreonItems.CHROMIUM_INGOT.get());
                        output.accept(IndustreonItems.TUNGSTEN_INGOT.get());
                        output.accept(IndustreonItems.LITHIUM_INGOT.get());
                        output.accept(IndustreonItems.PIG_IRON_INGOT.get());
                        output.accept(IndustreonItems.SLAG_INGOT.get());
                        output.accept(IndustreonItems.BRONZE_INGOT.get());
                        output.accept(IndustreonItems.STEEL_INGOT.get());

                        output.accept(IndustreonBlocks.COAL_COKE_BLOCK.get());
                        output.accept(IndustreonBlocks.ALUMINUM_BLOCK.get());
                        output.accept(IndustreonBlocks.TIN_BLOCK.get());
                        output.accept(IndustreonBlocks.NICKEL_BLOCK.get());
                        output.accept(IndustreonBlocks.CHROMIUM_BLOCK.get());
                        output.accept(IndustreonBlocks.LITHIUM_BLOCK.get());
                        output.accept(IndustreonBlocks.TUNGSTEN_BLOCK.get());
                        output.accept(IndustreonBlocks.PIG_IRON_BLOCK.get());
                        output.accept(IndustreonBlocks.SLAG_BLOCK.get());
                        output.accept(IndustreonBlocks.BRONZE_BLOCK.get());
                        output.accept(IndustreonBlocks.STEEL_BLOCK.get());

                        output.accept(IndustreonItems.RAW_ALUMINUM.get());
                        output.accept(IndustreonItems.RAW_TIN.get());
                        output.accept(IndustreonItems.RAW_TUNGSTEN.get());
                        output.accept(IndustreonItems.RAW_NICKEL.get());
                        output.accept(IndustreonItems.RAW_CHROMIUM.get());
                        output.accept(IndustreonItems.RAW_TUNGSTEN.get());
                        output.accept(IndustreonItems.RAW_LITHIUM.get());
                        output.accept(IndustreonItems.RAW_BRONZE.get());

                        output.accept(IndustreonBlocks.RAW_ALUMINUM_BLOCK.get());
                        output.accept(IndustreonBlocks.RAW_TIN_BLOCK.get());
                        output.accept(IndustreonBlocks.RAW_NICKEL_BLOCK.get());
                        output.accept(IndustreonBlocks.RAW_CHROMIUM_BLOCK.get());
                        output.accept(IndustreonBlocks.RAW_TUNGSTEN_BLOCK.get());
                        output.accept(IndustreonBlocks.RAW_LITHIUM_BLOCK.get());
                        output.accept(IndustreonBlocks.RAW_BRONZE_BLOCK.get());

                        output.accept(IndustreonBlocks.ALUMINUM_ORE.get());
                        output.accept(IndustreonBlocks.DEEPSLATE_ALUMINUM_ORE.get());
                        output.accept(IndustreonBlocks.TIN_ORE.get());
                        output.accept(IndustreonBlocks.DEEPSLATE_TIN_ORE.get());
                        output.accept(IndustreonBlocks.NICKEL_ORE.get());
                        output.accept(IndustreonBlocks.DEEPSLATE_NICKEL_ORE.get());
                        output.accept(IndustreonBlocks.CHROMIUM_ORE.get());
                        output.accept(IndustreonBlocks.DEEPSLATE_CHROMIUM_ORE.get());
                        output.accept(IndustreonBlocks.LITHIUM_ORE.get());
                        output.accept(IndustreonBlocks.DEEPSLATE_LITHIUM_ORE.get());
                        output.accept(IndustreonBlocks.APHELITE_0RE.get());
                        output.accept(IndustreonBlocks.NETHER_TUNGSTEN_ORE.get());

                        output.accept(IndustreonItems.TONGS.get());
                        output.accept(IndustreonItems.WOODEN_HAMMER.get());
                        output.accept(IndustreonItems.STONE_HAMMER.get());
                        output.accept(IndustreonItems.IRON_HAMMER.get());
                        output.accept(IndustreonItems.GOLDEN_HAMMER.get());
                        output.accept(IndustreonItems.DIAMOND_HAMMER.get());
                        output.accept(IndustreonItems.STEEL_HAMMER.get());
                        output.accept(IndustreonItems.NETHERITE_HAMMER.get());

                        output.accept(IndustreonItems.STEEL_SWORD.get());
                        output.accept(IndustreonItems.STEEL_PICKAXE.get());
                        output.accept(IndustreonItems.STEEL_AXE.get());
                        output.accept(IndustreonItems.STEEL_SHOVEL.get());
                        output.accept(IndustreonItems.STEEL_HOE.get());

                        output.accept(IndustreonItems.STAINLESS_STEEL_UPGRADE_SMITHING_TEMPLATE.get());
                        output.accept(IndustreonItems.SIDEREAL_UPGRADE_SMITHING_TEMPLATE.get());

                        output.accept(IndustreonItems.CREOSOTE_OIL_BUCKET.get());
                        output.accept(IndustreonItems.MOLTEN_PIG_IRON_BUCKET.get());
                        output.accept(IndustreonItems.MOLTEN_SLAG_BUCKET.get());

                    })
                    .build());

    public static void register(IEventBus modEventBus){
        CREATIVE_MODE_TABS.register(modEventBus);
    }
}
