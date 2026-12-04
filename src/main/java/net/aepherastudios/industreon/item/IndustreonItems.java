package net.aepherastudios.industreon.item;

import net.aepherastudios.industreon.Industreon;
import net.aepherastudios.industreon.fluid.IndustreonFluids;
import net.aepherastudios.industreon.item.custom.*;
import net.minecraft.world.item.*;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class IndustreonItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(Industreon.MOD_ID);

    public static final DeferredItem<Item> LIGNITE_COAL = ITEMS.register("lignite_coal", () -> new BurnableItem(new Item.Properties(), 800));
    public static final DeferredItem<Item> BITUMINOUS_COAL = ITEMS.register("bituminous_coal", () -> new BurnableItem(new Item.Properties(), 1600));
    public static final DeferredItem<Item> ANTHRACITE_COAL = ITEMS.register("anthracite_coal", () -> new BurnableItem(new Item.Properties(), 3200));

    public static final DeferredItem<Item> REFRACTORY_CLAY_BALL = ITEMS.register("refractory_clay_ball", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> REFRACTORY_BRICK = ITEMS.register("refractory_brick", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> BLAST_CLAY_BALL = ITEMS.register("blast_clay_ball", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> BLAST_BRICK = ITEMS.register("blast_brick", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> GRAPHITE = ITEMS.register("graphite", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> GRAPHITE_BRICK = ITEMS.register("graphite_brick", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> COAL_COKE = ITEMS.register("coal_coke", () -> new BurnableItem(new Item.Properties(), 3200));

    public static final DeferredItem<Item> ALUMINUM_INGOT = ITEMS.register("aluminum_ingot", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> NICKEL_INGOT = ITEMS.register("nickel_ingot", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> LITHIUM_INGOT = ITEMS.register("lithium_ingot", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> CHROMIUM_INGOT = ITEMS.register("chromium_ingot", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> TUNGSTEN_INGOT = ITEMS.register("tungsten_ingot", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> STEEL_INGOT = ITEMS.register("steel_ingot", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> PIG_IRON_INGOT = ITEMS.register("pig_iron_ingot", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> SLAG_INGOT = ITEMS.register("slag_ingot", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> STAINLESS_STEEL_INGOT = ITEMS.register("stainless_steel_ingot", () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> RAW_ALUMINUM = ITEMS.register("raw_aluminum", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> RAW_NICKEL = ITEMS.register("raw_nickel", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> RAW_CHROMIUM = ITEMS.register("raw_chromium", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> RAW_TUNGSTEN = ITEMS.register("raw_tungsten", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> RAW_LITHIUM = ITEMS.register("raw_lithium", () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> CREOSOTE_OIL_BUCKET = ITEMS.register("creosote_oil_bucket", () -> new BucketItem(IndustreonFluids.SOURCE_CREOSOTE_OIL.get(), new Item.Properties()));
    public static final DeferredItem<Item> MOLTEN_PIG_IRON_BUCKET = ITEMS.register("molten_pig_iron_bucket", () -> new BucketItem(IndustreonFluids.SOURCE_MOLTEN_PIG_IRON.get(), new Item.Properties()));
    public static final DeferredItem<Item> MOLTEN_SLAG_BUCKET = ITEMS.register("molten_slag_bucket", () -> new BucketItem(IndustreonFluids.SOURCE_MOLTEN_SLAG.get(), new Item.Properties()));

    public static final DeferredItem<Item> STAINLESS_STEEL_UPGRADE_SMITHING_TEMPLATE = ITEMS.register("stainless_steel_upgrade_smithing_template", () -> new StainlessSteelUpgradeItem(new Item.Properties()));
    public static final DeferredItem<Item> SIDEREAL_UPGRADE_SMITHING_TEMPLATE = ITEMS.register("sidereal_upgrade_smithing_template", () -> new SiderealUpgradeItem(new Item.Properties()));

    public static final DeferredItem<Item> TONGS = ITEMS.register("tongs", () -> new TongsItem(new Item.Properties()));

    public static final DeferredItem<Item> WOODEN_HAMMER = ITEMS.register("wooden_hammer",
            () -> new HammerItem(Tiers.STONE, new Item.Properties().attributes(HammerItem.createAttributes(Tiers.WOOD, 6, -3.2f))));
    public static final DeferredItem<Item> STONE_HAMMER = ITEMS.register("stone_hammer",
            () -> new HammerItem(Tiers.STONE, new Item.Properties().attributes(HammerItem.createAttributes(Tiers.STONE, 6, -3.2f))));
    public static final DeferredItem<Item> IRON_HAMMER = ITEMS.register("iron_hammer",
            () -> new HammerItem(Tiers.IRON, new Item.Properties().attributes(HammerItem.createAttributes(Tiers.IRON, 6, -3.2f))));
    public static final DeferredItem<Item> GOLDEN_HAMMER = ITEMS.register("golden_hammer",
            () -> new HammerItem(Tiers.GOLD, new Item.Properties().attributes(HammerItem.createAttributes(Tiers.GOLD, 6, -3.2f))));
    public static final DeferredItem<Item> DIAMOND_HAMMER = ITEMS.register("diamond_hammer",
            () -> new HammerItem(Tiers.DIAMOND, new Item.Properties().attributes(HammerItem.createAttributes(Tiers.DIAMOND, 6, -3.2f))));
    public static final DeferredItem<Item> STEEL_HAMMER = ITEMS.register("steel_hammer",
            () -> new HammerItem(IndustreonToolTiers.STEEL, new Item.Properties().attributes(HammerItem.createAttributes(IndustreonToolTiers.STEEL, 6, -3.2f))));
    public static final DeferredItem<Item> NETHERITE_HAMMER = ITEMS.register("netherite_hammer",
            () -> new HammerItem(Tiers.NETHERITE, new Item.Properties().attributes(HammerItem.createAttributes(Tiers.NETHERITE, 6, -3.2f))));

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

