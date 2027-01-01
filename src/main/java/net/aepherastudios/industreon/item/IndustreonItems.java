package net.aepherastudios.industreon.item;

import net.aepherastudios.industreon.Industreon;
import net.aepherastudios.industreon.data.IndustreonDataComponents;
import net.aepherastudios.industreon.fluid.IndustreonFluids;
import net.aepherastudios.industreon.item.custom.*;
import net.aepherastudios.industreon.item.custom.TongsItem;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.*;
import net.minecraft.world.item.component.ItemContainerContents;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class IndustreonItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(Industreon.MOD_ID);

    public static final DeferredItem<Item> HEATED_COPPER_SWORD_BLADE = ITEMS.register("heated_copper_sword_blade", () -> new HotToolPartItem(new Item.Properties()));
    public static final DeferredItem<Item> HEATED_COPPER_SWORD_GUARD = ITEMS.register("heated_copper_sword_guard", () -> new HotToolPartItem(new Item.Properties()));
    public static final DeferredItem<Item> HEATED_COPPER_AXE_HEAD = ITEMS.register("heated_copper_axe_head", () -> new HotToolPartItem(new Item.Properties()));
    public static final DeferredItem<Item> HEATED_COPPER_PICKAXE_HEAD = ITEMS.register("heated_copper_pickaxe_head", () -> new HotToolPartItem(new Item.Properties()));
    public static final DeferredItem<Item> HEATED_COPPER_SHOVEL_HEAD = ITEMS.register("heated_copper_shovel_head", () -> new HotToolPartItem(new Item.Properties()));
    public static final DeferredItem<Item> HEATED_COPPER_HOE_HEAD = ITEMS.register("heated_copper_hoe_head", () -> new HotToolPartItem(new Item.Properties()));
    public static final DeferredItem<Item> HEATED_COPPER_HAMMER_HEAD = ITEMS.register("heated_copper_hammer_head", () -> new HotToolPartItem(new Item.Properties()));
    public static final DeferredItem<Item> HEATED_IRON_SWORD_BLADE = ITEMS.register("heated_iron_sword_blade", () -> new HotToolPartItem(new Item.Properties()));
    public static final DeferredItem<Item> HEATED_IRON_SWORD_GUARD = ITEMS.register("heated_iron_sword_guard", () -> new HotToolPartItem(new Item.Properties()));
    public static final DeferredItem<Item> HEATED_IRON_AXE_HEAD = ITEMS.register("heated_iron_axe_head", () -> new HotToolPartItem(new Item.Properties()));
    public static final DeferredItem<Item> HEATED_IRON_PICKAXE_HEAD = ITEMS.register("heated_iron_pickaxe_head", () -> new HotToolPartItem(new Item.Properties()));
    public static final DeferredItem<Item> HEATED_IRON_SHOVEL_HEAD = ITEMS.register("heated_iron_shovel_head", () -> new HotToolPartItem(new Item.Properties()));
    public static final DeferredItem<Item> HEATED_IRON_HOE_HEAD = ITEMS.register("heated_iron_hoe_head", () -> new HotToolPartItem(new Item.Properties()));
    public static final DeferredItem<Item> HEATED_IRON_HAMMER_HEAD = ITEMS.register("heated_iron_hammer_head", () -> new HotToolPartItem(new Item.Properties()));
    public static final DeferredItem<Item> HEATED_GOLDEN_SWORD_BLADE = ITEMS.register("heated_golden_sword_blade", () -> new HotToolPartItem(new Item.Properties()));
    public static final DeferredItem<Item> HEATED_GOLDEN_SWORD_GUARD = ITEMS.register("heated_golden_sword_guard", () -> new HotToolPartItem(new Item.Properties()));
    public static final DeferredItem<Item> HEATED_GOLDEN_AXE_HEAD = ITEMS.register("heated_golden_axe_head", () -> new HotToolPartItem(new Item.Properties()));
    public static final DeferredItem<Item> HEATED_GOLDEN_PICKAXE_HEAD = ITEMS.register("heated_golden_pickaxe_head", () -> new HotToolPartItem(new Item.Properties()));
    public static final DeferredItem<Item> HEATED_GOLDEN_SHOVEL_HEAD = ITEMS.register("heated_golden_shovel_head", () -> new HotToolPartItem(new Item.Properties()));
    public static final DeferredItem<Item> HEATED_GOLDEN_HOE_HEAD = ITEMS.register("heated_golden_hoe_head", () -> new HotToolPartItem(new Item.Properties()));
    public static final DeferredItem<Item> HEATED_GOLDEN_HAMMER_HEAD = ITEMS.register("heated_golden_hammer_head", () -> new HotToolPartItem(new Item.Properties()));
    public static final DeferredItem<Item> HEATED_STEEL_SWORD_BLADE = ITEMS.register("heated_steel_sword_blade", () -> new HotToolPartItem(new Item.Properties()));
    public static final DeferredItem<Item> HEATED_STEEL_SWORD_GUARD = ITEMS.register("heated_steel_sword_guard", () -> new HotToolPartItem(new Item.Properties()));
    public static final DeferredItem<Item> HEATED_STEEL_AXE_HEAD = ITEMS.register("heated_steel_axe_head", () -> new HotToolPartItem(new Item.Properties()));
    public static final DeferredItem<Item> HEATED_STEEL_PICKAXE_HEAD = ITEMS.register("heated_steel_pickaxe_head", () -> new HotToolPartItem(new Item.Properties()));
    public static final DeferredItem<Item> HEATED_STEEL_SHOVEL_HEAD = ITEMS.register("heated_steel_shovel_head", () -> new HotToolPartItem(new Item.Properties()));
    public static final DeferredItem<Item> HEATED_STEEL_HOE_HEAD = ITEMS.register("heated_steel_hoe_head", () -> new HotToolPartItem(new Item.Properties()));
    public static final DeferredItem<Item> HEATED_STEEL_HAMMER_HEAD = ITEMS.register("heated_steel_hammer_head", () -> new HotToolPartItem(new Item.Properties()));
    public static final DeferredItem<Item> HEATED_BRONZE_SWORD_BLADE = ITEMS.register("heated_bronze_sword_blade", () -> new HotToolPartItem(new Item.Properties()));
    public static final DeferredItem<Item> HEATED_BRONZE_SWORD_GUARD = ITEMS.register("heated_bronze_sword_guard", () -> new HotToolPartItem(new Item.Properties()));
    public static final DeferredItem<Item> HEATED_BRONZE_AXE_HEAD = ITEMS.register("heated_bronze_axe_head", () -> new HotToolPartItem(new Item.Properties()));
    public static final DeferredItem<Item> HEATED_BRONZE_PICKAXE_HEAD = ITEMS.register("heated_bronze_pickaxe_head", () -> new HotToolPartItem(new Item.Properties()));
    public static final DeferredItem<Item> HEATED_BRONZE_SHOVEL_HEAD = ITEMS.register("heated_bronze_shovel_head", () -> new HotToolPartItem(new Item.Properties()));
    public static final DeferredItem<Item> HEATED_BRONZE_HOE_HEAD = ITEMS.register("heated_bronze_hoe_head", () -> new HotToolPartItem(new Item.Properties()));
    public static final DeferredItem<Item> HEATED_BRONZE_HAMMER_HEAD = ITEMS.register("heated_bronze_hammer_head", () -> new HotToolPartItem(new Item.Properties()));

    public static final DeferredItem<Item> COPPER_SWORD_BLADE = ITEMS.register("copper_sword_blade", () -> new ToolPartItem(new Item.Properties()));
    public static final DeferredItem<Item> COPPER_SWORD_GUARD = ITEMS.register("copper_sword_guard", () -> new ToolPartItem(new Item.Properties()));
    public static final DeferredItem<Item> COPPER_PICKAXE_HEAD = ITEMS.register("copper_pickaxe_head", () -> new ToolPartItem(new Item.Properties()));
    public static final DeferredItem<Item> COPPER_AXE_HEAD = ITEMS.register("copper_axe_head", () -> new ToolPartItem(new Item.Properties()));
    public static final DeferredItem<Item> COPPER_SHOVEL_HEAD = ITEMS.register("copper_shovel_head", () -> new ToolPartItem(new Item.Properties()));
    public static final DeferredItem<Item> COPPER_HOE_HEAD = ITEMS.register("copper_hoe_head", () -> new ToolPartItem(new Item.Properties()));
    public static final DeferredItem<Item> COPPER_HAMMER_HEAD = ITEMS.register("copper_hammer_head", () -> new ToolPartItem(new Item.Properties()));
    public static final DeferredItem<Item> IRON_SWORD_BLADE = ITEMS.register("iron_sword_blade", () -> new ToolPartItem(new Item.Properties()));
    public static final DeferredItem<Item> IRON_SWORD_GUARD = ITEMS.register("iron_sword_guard", () -> new ToolPartItem(new Item.Properties()));
    public static final DeferredItem<Item> IRON_PICKAXE_HEAD = ITEMS.register("iron_pickaxe_head", () -> new ToolPartItem(new Item.Properties()));
    public static final DeferredItem<Item> IRON_AXE_HEAD = ITEMS.register("iron_axe_head", () -> new ToolPartItem(new Item.Properties()));
    public static final DeferredItem<Item> IRON_SHOVEL_HEAD = ITEMS.register("iron_shovel_head", () -> new ToolPartItem(new Item.Properties()));
    public static final DeferredItem<Item> IRON_HOE_HEAD = ITEMS.register("iron_hoe_head", () -> new ToolPartItem(new Item.Properties()));
    public static final DeferredItem<Item> IRON_HAMMER_HEAD = ITEMS.register("iron_hammer_head", () -> new ToolPartItem(new Item.Properties()));
    public static final DeferredItem<Item> BRONZE_SWORD_BLADE = ITEMS.register("bronze_sword_blade", () -> new ToolPartItem(new Item.Properties()));
    public static final DeferredItem<Item> BRONZE_SWORD_GUARD = ITEMS.register("bronze_sword_guard", () -> new ToolPartItem(new Item.Properties()));
    public static final DeferredItem<Item> BRONZE_PICKAXE_HEAD = ITEMS.register("bronze_pickaxe_head", () -> new ToolPartItem(new Item.Properties()));
    public static final DeferredItem<Item> BRONZE_AXE_HEAD = ITEMS.register("bronze_axe_head", () -> new ToolPartItem(new Item.Properties()));
    public static final DeferredItem<Item> BRONZE_SHOVEL_HEAD = ITEMS.register("bronze_shovel_head", () -> new ToolPartItem(new Item.Properties()));
    public static final DeferredItem<Item> BRONZE_HOE_HEAD = ITEMS.register("bronze_hoe_head", () -> new ToolPartItem(new Item.Properties()));
    public static final DeferredItem<Item> BRONZE_HAMMER_HEAD = ITEMS.register("bronze_hammer_head", () -> new ToolPartItem(new Item.Properties()));
    public static final DeferredItem<Item> GOLDEN_SWORD_BLADE = ITEMS.register("golden_sword_blade", () -> new ToolPartItem(new Item.Properties()));
    public static final DeferredItem<Item> GOLDEN_SWORD_GUARD = ITEMS.register("golden_sword_guard", () -> new ToolPartItem(new Item.Properties()));
    public static final DeferredItem<Item> GOLDEN_PICKAXE_HEAD = ITEMS.register("golden_pickaxe_head", () -> new ToolPartItem(new Item.Properties()));
    public static final DeferredItem<Item> GOLDEN_AXE_HEAD = ITEMS.register("golden_axe_head", () -> new ToolPartItem(new Item.Properties()));
    public static final DeferredItem<Item> GOLDEN_SHOVEL_HEAD = ITEMS.register("golden_shovel_head", () -> new ToolPartItem(new Item.Properties()));
    public static final DeferredItem<Item> GOLDEN_HOE_HEAD = ITEMS.register("golden_hoe_head", () -> new ToolPartItem(new Item.Properties()));
    public static final DeferredItem<Item> GOLDEN_HAMMER_HEAD = ITEMS.register("golden_hammer_head", () -> new ToolPartItem(new Item.Properties()));
    public static final DeferredItem<Item> STEEL_SWORD_BLADE = ITEMS.register("steel_sword_blade", () -> new ToolPartItem(new Item.Properties()));
    public static final DeferredItem<Item> STEEL_SWORD_GUARD = ITEMS.register("steel_sword_guard", () -> new ToolPartItem(new Item.Properties()));
    public static final DeferredItem<Item> STEEL_PICKAXE_HEAD = ITEMS.register("steel_pickaxe_head", () -> new ToolPartItem(new Item.Properties()));
    public static final DeferredItem<Item> STEEL_AXE_HEAD = ITEMS.register("steel_axe_head", () -> new ToolPartItem(new Item.Properties()));
    public static final DeferredItem<Item> STEEL_SHOVEL_HEAD = ITEMS.register("steel_shovel_head", () -> new ToolPartItem(new Item.Properties()));
    public static final DeferredItem<Item> STEEL_HOE_HEAD = ITEMS.register("steel_hoe_head", () -> new ToolPartItem(new Item.Properties()));
    public static final DeferredItem<Item> STEEL_HAMMER_HEAD = ITEMS.register("steel_hammer_head", () -> new ToolPartItem(new Item.Properties()));
    public static final DeferredItem<Item> DIAMOND_SWORD_BLADE = ITEMS.register("diamond_sword_blade", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> DIAMOND_SWORD_GUARD = ITEMS.register("diamond_sword_guard", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> DIAMOND_PICKAXE_HEAD = ITEMS.register("diamond_pickaxe_head", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> DIAMOND_AXE_HEAD = ITEMS.register("diamond_axe_head", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> DIAMOND_SHOVEL_HEAD = ITEMS.register("diamond_shovel_head", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> DIAMOND_HOE_HEAD = ITEMS.register("diamond_hoe_head", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> DIAMOND_HAMMER_HEAD = ITEMS.register("diamond_hammer_head", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> NETHERITE_SWORD_BLADE = ITEMS.register("netherite_sword_blade", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> NETHERITE_SWORD_GUARD = ITEMS.register("netherite_sword_guard", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> NETHERITE_PICKAXE_HEAD = ITEMS.register("netherite_pickaxe_head", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> NETHERITE_AXE_HEAD = ITEMS.register("netherite_axe_head", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> NETHERITE_SHOVEL_HEAD = ITEMS.register("netherite_shovel_head", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> NETHERITE_HOE_HEAD = ITEMS.register("netherite_hoe_head", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> NETHERITE_HAMMER_HEAD = ITEMS.register("netherite_hammer_head", () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> COPPER_SAW_BLADE = ITEMS.register("copper_saw_blade", () -> new SawBladeItem(new Item.Properties().durability(200)));
    public static final DeferredItem<Item> BRONZE_SAW_BLADE = ITEMS.register("bronze_saw_blade", () -> new SawBladeItem(new Item.Properties().durability(250)));
    public static final DeferredItem<Item> IRON_SAW_BLADE = ITEMS.register("iron_saw_blade", () -> new SawBladeItem(new Item.Properties().durability(250)));
    public static final DeferredItem<Item> STEEL_SAW_BLADE = ITEMS.register("steel_saw_blade", () -> new SawBladeItem(new Item.Properties().durability(1800)));

    public static final DeferredItem<Item> UNSHARPENED_COPPER_SWORD_BLADE = ITEMS.register("unsharpened_copper_sword_blade", () -> new UnsharpenedToolPartItem(new Item.Properties().component(IndustreonDataComponents.MAX_SHARPENING, 100).component(IndustreonDataComponents.SHARPENING_PROGRESS, 0), COPPER_SWORD_BLADE));
    public static final DeferredItem<Item> UNSHARPENED_COPPER_AXE_HEAD = ITEMS.register("unsharpened_copper_axe_head", () -> new UnsharpenedToolPartItem(new Item.Properties().component(IndustreonDataComponents.MAX_SHARPENING, 100).component(IndustreonDataComponents.SHARPENING_PROGRESS, 0), COPPER_AXE_HEAD));
    public static final DeferredItem<Item> UNSHARPENED_IRON_SWORD_BLADE = ITEMS.register("unsharpened_iron_sword_blade", () -> new UnsharpenedToolPartItem(new Item.Properties().component(IndustreonDataComponents.MAX_SHARPENING, 100).component(IndustreonDataComponents.SHARPENING_PROGRESS, 0), IRON_SWORD_BLADE));
    public static final DeferredItem<Item> UNSHARPENED_IRON_AXE_HEAD = ITEMS.register("unsharpened_iron_axe_head", () -> new UnsharpenedToolPartItem(new Item.Properties().component(IndustreonDataComponents.MAX_SHARPENING, 100).component(IndustreonDataComponents.SHARPENING_PROGRESS, 0), IRON_AXE_HEAD));
    public static final DeferredItem<Item> UNSHARPENED_BRONZE_SWORD_BLADE = ITEMS.register("unsharpened_bronze_sword_blade", () -> new UnsharpenedToolPartItem(new Item.Properties().component(IndustreonDataComponents.MAX_SHARPENING, 100).component(IndustreonDataComponents.SHARPENING_PROGRESS, 0), BRONZE_SWORD_BLADE));
    public static final DeferredItem<Item> UNSHARPENED_BRONZE_AXE_HEAD = ITEMS.register("unsharpened_bronze_axe_head", () -> new UnsharpenedToolPartItem(new Item.Properties().component(IndustreonDataComponents.MAX_SHARPENING, 100).component(IndustreonDataComponents.SHARPENING_PROGRESS, 0), BRONZE_AXE_HEAD));
    public static final DeferredItem<Item> UNSHARPENED_GOLDEN_SWORD_BLADE = ITEMS.register("unsharpened_golden_sword_blade", () -> new UnsharpenedToolPartItem(new Item.Properties().component(IndustreonDataComponents.MAX_SHARPENING, 100).component(IndustreonDataComponents.SHARPENING_PROGRESS, 0), GOLDEN_SWORD_BLADE));
    public static final DeferredItem<Item> UNSHARPENED_GOLDEN_AXE_HEAD = ITEMS.register("unsharpened_golden_axe_head", () -> new UnsharpenedToolPartItem(new Item.Properties().component(IndustreonDataComponents.MAX_SHARPENING, 100).component(IndustreonDataComponents.SHARPENING_PROGRESS, 0), GOLDEN_AXE_HEAD));
    public static final DeferredItem<Item> UNSHARPENED_STEEL_SWORD_BLADE = ITEMS.register("unsharpened_steel_sword_blade", () -> new UnsharpenedToolPartItem(new Item.Properties().component(IndustreonDataComponents.MAX_SHARPENING, 100).component(IndustreonDataComponents.SHARPENING_PROGRESS, 0), STEEL_SWORD_BLADE));
    public static final DeferredItem<Item> UNSHARPENED_STEEL_AXE_HEAD = ITEMS.register("unsharpened_steel_axe_head", () -> new UnsharpenedToolPartItem(new Item.Properties().component(IndustreonDataComponents.MAX_SHARPENING, 100).component(IndustreonDataComponents.SHARPENING_PROGRESS, 0), STEEL_AXE_HEAD));

    public static final DeferredItem<Item> REFRACTORY_CLAY_BALL = ITEMS.register("refractory_clay_ball", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> REFRACTORY_BRICK = ITEMS.register("refractory_brick", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> BLAST_CLAY_BALL = ITEMS.register("blast_clay_ball", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> BLAST_BRICK = ITEMS.register("blast_brick", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> GRAPHITE_BRICK = ITEMS.register("graphite_brick", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> COAL_COKE = ITEMS.register("coal_coke", () -> new BurnableItem(new Item.Properties(), 3200));
    public static final DeferredItem<Item> POWDERED_SILICA = ITEMS.register("powdered_silica", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> POWDERED_CARBON = ITEMS.register("powdered_carbon", () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> SMALL_COPPER_BILLET = ITEMS.register("small_copper_billet", () -> new HotBilletItem(new Item.Properties()));
    public static final DeferredItem<Item> MEDIUM_COPPER_BILLET = ITEMS.register("medium_copper_billet", () -> new HotBilletItem(new Item.Properties()));
    public static final DeferredItem<Item> LARGE_COPPER_BILLET = ITEMS.register("large_copper_billet", () -> new HotBilletItem(new Item.Properties()));
    public static final DeferredItem<Item> SMALL_IRON_BILLET = ITEMS.register("small_iron_billet", () -> new HotBilletItem(new Item.Properties()));
    public static final DeferredItem<Item> MEDIUM_IRON_BILLET = ITEMS.register("medium_iron_billet", () -> new HotBilletItem(new Item.Properties()));
    public static final DeferredItem<Item> LARGE_IRON_BILLET = ITEMS.register("large_iron_billet", () -> new HotBilletItem(new Item.Properties()));
    public static final DeferredItem<Item> SMALL_GOLD_BILLET = ITEMS.register("small_gold_billet", () -> new HotBilletItem(new Item.Properties()));
    public static final DeferredItem<Item> MEDIUM_GOLD_BILLET = ITEMS.register("medium_gold_billet", () -> new HotBilletItem(new Item.Properties()));
    public static final DeferredItem<Item> LARGE_GOLD_BILLET = ITEMS.register("large_gold_billet", () -> new HotBilletItem(new Item.Properties()));
    public static final DeferredItem<Item> SMALL_STEEL_BILLET = ITEMS.register("small_steel_billet", () -> new HotBilletItem(new Item.Properties()));
    public static final DeferredItem<Item> MEDIUM_STEEL_BILLET = ITEMS.register("medium_steel_billet", () -> new HotBilletItem(new Item.Properties()));
    public static final DeferredItem<Item> LARGE_STEEL_BILLET = ITEMS.register("large_steel_billet", () -> new HotBilletItem(new Item.Properties()));
    public static final DeferredItem<Item> SMALL_BRONZE_BILLET = ITEMS.register("small_bronze_billet", () -> new HotBilletItem(new Item.Properties()));
    public static final DeferredItem<Item> MEDIUM_BRONZE_BILLET = ITEMS.register("medium_bronze_billet", () -> new HotBilletItem(new Item.Properties()));
    public static final DeferredItem<Item> LARGE_BRONZE_BILLET = ITEMS.register("large_bronze_billet", () -> new HotBilletItem(new Item.Properties()));
    public static final DeferredItem<Item> IRON_BLOOM = ITEMS.register("iron_bloom", () -> new HotBilletItem(new Item.Properties()));

    public static final DeferredItem<Item> ALUMINUM_INGOT = ITEMS.register("aluminum_ingot", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> TIN_INGOT = ITEMS.register("tin_ingot", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> NICKEL_INGOT = ITEMS.register("nickel_ingot", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> LITHIUM_INGOT = ITEMS.register("lithium_ingot", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> CHROMIUM_INGOT = ITEMS.register("chromium_ingot", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> TUNGSTEN_INGOT = ITEMS.register("tungsten_ingot", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> BRONZE_INGOT = ITEMS.register("bronze_ingot", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> STEEL_INGOT = ITEMS.register("steel_ingot", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> PIG_IRON_INGOT = ITEMS.register("pig_iron_ingot", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> SLAG_INGOT = ITEMS.register("slag_ingot", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> STAINLESS_STEEL_INGOT = ITEMS.register("stainless_steel_ingot", () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> COPPER_SHEET = ITEMS.register("copper_sheet", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> IRON_SHEET = ITEMS.register("iron_sheet", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> BRONZE_SHEET = ITEMS.register("bronze_sheet", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> GOLD_SHEET = ITEMS.register("gold_sheet", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> STEEL_SHEET = ITEMS.register("steel_sheet", () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> COPPER_GEAR = ITEMS.register("copper_gear", () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> ALUMINUM_NUGGET = ITEMS.register("aluminum_nugget", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> TIN_NUGGET = ITEMS.register("tin_nugget", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> NICKEL_NUGGET = ITEMS.register("nickel_nugget", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> LITHIUM_NUGGET = ITEMS.register("lithium_nugget", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> CHROMIUM_NUGGET = ITEMS.register("chromium_nugget", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> TUNGSTEN_NUGGET = ITEMS.register("tungsten_nugget", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> BRONZE_NUGGET = ITEMS.register("bronze_nugget", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> STEEL_NUGGET = ITEMS.register("steel_nugget", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> PIG_IRON_NUGGET = ITEMS.register("pig_iron_nugget", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> SLAG_NUGGET = ITEMS.register("slag_nugget", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> STAINLESS_STEEL_NUGGET = ITEMS.register("stainless_steel_nugget", () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> RAW_ALUMINUM = ITEMS.register("raw_aluminum", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> RAW_TIN = ITEMS.register("raw_tin", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> RAW_NICKEL = ITEMS.register("raw_nickel", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> RAW_CHROMIUM = ITEMS.register("raw_chromium", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> RAW_TUNGSTEN = ITEMS.register("raw_tungsten", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> RAW_LITHIUM = ITEMS.register("raw_lithium", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> RAW_BRONZE = ITEMS.register("raw_bronze", () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> CREOSOTE_OIL_BUCKET = ITEMS.register("creosote_oil_bucket", () -> new BucketItem(IndustreonFluids.SOURCE_CREOSOTE_OIL.get(), new Item.Properties()));
    public static final DeferredItem<Item> MOLTEN_PIG_IRON_BUCKET = ITEMS.register("molten_pig_iron_bucket", () -> new BucketItem(IndustreonFluids.SOURCE_MOLTEN_PIG_IRON.get(), new Item.Properties()));
    public static final DeferredItem<Item> MOLTEN_SLAG_BUCKET = ITEMS.register("molten_slag_bucket", () -> new BucketItem(IndustreonFluids.SOURCE_MOLTEN_SLAG.get(), new Item.Properties()));

    public static final DeferredItem<Item> STAINLESS_STEEL_UPGRADE_SMITHING_TEMPLATE = ITEMS.register("stainless_steel_upgrade_smithing_template", () -> new StainlessSteelUpgradeItem(new Item.Properties()));
    public static final DeferredItem<Item> SIDEREAL_UPGRADE_SMITHING_TEMPLATE = ITEMS.register("sidereal_upgrade_smithing_template", () -> new SiderealUpgradeItem(new Item.Properties()));

    public static final DeferredItem<Item> TONGS = ITEMS.register("tongs", () -> new TongsItem(new Item.Properties().component(DataComponents.CONTAINER, ItemContainerContents.EMPTY)));
    public static final DeferredItem<Item> PUDDLING_RABBLE = ITEMS.register("puddling_rabble", () -> new RabbleItem(new Item.Properties().stacksTo(1).durability(250)));

    public static final DeferredItem<Item> WOODEN_HAMMER = ITEMS.register("wooden_hammer",
            () -> new HammerItem(Tiers.STONE, new Item.Properties().attributes(HammerItem.createAttributes(Tiers.WOOD, 6, -3.2f)), 40));
    public static final DeferredItem<Item> STONE_HAMMER = ITEMS.register("stone_hammer",
            () -> new HammerItem(Tiers.STONE, new Item.Properties().attributes(HammerItem.createAttributes(Tiers.STONE, 6, -3.2f)), 30));
    public static final DeferredItem<Item> COPPER_HAMMER = ITEMS.register("copper_hammer",
            () -> new HammerItem(IndustreonToolTiers.COPPER, new Item.Properties().attributes(HammerItem.createAttributes(IndustreonToolTiers.COPPER, 6, -3.2f)), 24));
    public static final DeferredItem<Item> IRON_HAMMER = ITEMS.register("iron_hammer",
            () -> new HammerItem(Tiers.IRON, new Item.Properties().attributes(HammerItem.createAttributes(Tiers.IRON, 6, -3.2f)), 20));
    public static final DeferredItem<Item> GOLDEN_HAMMER = ITEMS.register("golden_hammer",
            () -> new HammerItem(Tiers.GOLD, new Item.Properties().attributes(HammerItem.createAttributes(Tiers.GOLD, 6, -3.2f)), 30));
    public static final DeferredItem<Item> BRONZE_HAMMER = ITEMS.register("bronze_hammer",
            () -> new HammerItem(IndustreonToolTiers.BRONZE, new Item.Properties().attributes(HammerItem.createAttributes(IndustreonToolTiers.BRONZE, 6, -3.2f)), 20));
    public static final DeferredItem<Item> DIAMOND_HAMMER = ITEMS.register("diamond_hammer",
            () -> new HammerItem(Tiers.DIAMOND, new Item.Properties().attributes(HammerItem.createAttributes(Tiers.DIAMOND, 6, -3.2f)), 12));
    public static final DeferredItem<Item> STEEL_HAMMER = ITEMS.register("steel_hammer",
            () -> new HammerItem(IndustreonToolTiers.STEEL, new Item.Properties().attributes(HammerItem.createAttributes(IndustreonToolTiers.STEEL, 6, -3.2f)), 12));
    public static final DeferredItem<Item> NETHERITE_HAMMER = ITEMS.register("netherite_hammer",
            () -> new HammerItem(Tiers.NETHERITE, new Item.Properties().attributes(HammerItem.createAttributes(Tiers.NETHERITE, 6, -3.2f)), 8));

    public static final DeferredItem<Item> COPPER_SWORD = ITEMS.register("copper_sword",
            () -> new SwordItem(IndustreonToolTiers.COPPER, new Item.Properties().attributes(HammerItem.createAttributes(IndustreonToolTiers.COPPER, 3, -2.4f))));
    public static final DeferredItem<Item> COPPER_PICKAXE = ITEMS.register("copper_pickaxe",
            () -> new PickaxeItem(IndustreonToolTiers.COPPER, new Item.Properties().attributes(HammerItem.createAttributes(IndustreonToolTiers.COPPER, 1, -2.8f))));
    public static final DeferredItem<Item> COPPER_AXE = ITEMS.register("copper_axe",
            () -> new AxeItem(IndustreonToolTiers.COPPER, new Item.Properties().attributes(HammerItem.createAttributes(IndustreonToolTiers.COPPER, 6, -3.2f))));
    public static final DeferredItem<Item> COPPER_SHOVEL = ITEMS.register("copper_shovel",
            () -> new ShovelItem(IndustreonToolTiers.COPPER, new Item.Properties().attributes(HammerItem.createAttributes(IndustreonToolTiers.COPPER, 1.5f, -3.0f))));
    public static final DeferredItem<Item> COPPER_HOE = ITEMS.register("copper_hoe",
            () -> new HoeItem(IndustreonToolTiers.COPPER, new Item.Properties().attributes(HammerItem.createAttributes(IndustreonToolTiers.COPPER, 0f, -3.0f))));

    public static final DeferredItem<Item> BRONZE_SWORD = ITEMS.register("bronze_sword",
            () -> new SwordItem(IndustreonToolTiers.BRONZE, new Item.Properties().attributes(HammerItem.createAttributes(IndustreonToolTiers.BRONZE, 3, -2.4f))));
    public static final DeferredItem<Item> BRONZE_PICKAXE = ITEMS.register("bronze_pickaxe",
            () -> new PickaxeItem(IndustreonToolTiers.BRONZE, new Item.Properties().attributes(HammerItem.createAttributes(IndustreonToolTiers.BRONZE, 1, -2.8f))));
    public static final DeferredItem<Item> BRONZE_AXE = ITEMS.register("bronze_axe",
            () -> new AxeItem(IndustreonToolTiers.BRONZE, new Item.Properties().attributes(HammerItem.createAttributes(IndustreonToolTiers.BRONZE, 6, -3.2f))));
    public static final DeferredItem<Item> BRONZE_SHOVEL = ITEMS.register("bronze_shovel",
            () -> new ShovelItem(IndustreonToolTiers.BRONZE, new Item.Properties().attributes(HammerItem.createAttributes(IndustreonToolTiers.BRONZE, 1.5f, -3.0f))));
    public static final DeferredItem<Item> BRONZE_HOE = ITEMS.register("bronze_hoe",
            () -> new HoeItem(IndustreonToolTiers.BRONZE, new Item.Properties().attributes(HammerItem.createAttributes(IndustreonToolTiers.BRONZE, 0f, -3.0f))));

    public static final DeferredItem<Item> STEEL_SWORD = ITEMS.register("steel_sword",
            () -> new SwordItem(IndustreonToolTiers.STEEL, new Item.Properties().attributes(HammerItem.createAttributes(IndustreonToolTiers.STEEL, 3, -2.4f))));
    public static final DeferredItem<Item> STEEL_PICKAXE = ITEMS.register("steel_pickaxe",
            () -> new PickaxeItem(IndustreonToolTiers.STEEL, new Item.Properties().attributes(HammerItem.createAttributes(IndustreonToolTiers.STEEL, 1, -2.8f))));
    public static final DeferredItem<Item> STEEL_AXE = ITEMS.register("steel_axe",
            () -> new AxeItem(IndustreonToolTiers.STEEL, new Item.Properties().attributes(HammerItem.createAttributes(IndustreonToolTiers.STEEL, 6, -3.2f))));
    public static final DeferredItem<Item> STEEL_SHOVEL = ITEMS.register("steel_shovel",
            () -> new ShovelItem(IndustreonToolTiers.STEEL, new Item.Properties().attributes(HammerItem.createAttributes(IndustreonToolTiers.STEEL, 1.5f, -3.0f))));
    public static final DeferredItem<Item> STEEL_HOE = ITEMS.register("steel_hoe",
            () -> new HoeItem(IndustreonToolTiers.STEEL, new Item.Properties().attributes(HammerItem.createAttributes(IndustreonToolTiers.STEEL, 0f, -3.0f))));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}

