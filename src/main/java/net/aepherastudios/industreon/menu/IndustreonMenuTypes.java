package net.aepherastudios.industreon.menu;

import net.aepherastudios.industreon.Industreon;
import net.aepherastudios.industreon.menu.custom.ForgeAnvilMenu;
import net.aepherastudios.industreon.menu.custom.*;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.inventory.MenuType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.extensions.IMenuTypeExtension;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class IndustreonMenuTypes {
    public static final DeferredRegister<MenuType<?>> MENU_TYPES =
            DeferredRegister.create(Registries.MENU, Industreon.MOD_ID);

    public static final Supplier<MenuType<BurnerMenu>> BURNER_MENU =
            MENU_TYPES.register("burner_menu", () -> IMenuTypeExtension.create(BurnerMenu::new));

    public static final Supplier<MenuType<FireBoxMenu>> FIRE_BOX_MENU =
            MENU_TYPES.register("fire_box_menu", () -> IMenuTypeExtension.create(FireBoxMenu::new));

    public static final Supplier<MenuType<BurnerFurnaceMenu>> BURNER_FURNACE_MENU =
            MENU_TYPES.register("burner_furnace_menu", () -> IMenuTypeExtension.create(BurnerFurnaceMenu::new));

    public static final Supplier<MenuType<BasicCokingOvenMenu>> BASIC_COKING_OVEN_MENU =
            MENU_TYPES.register("basic_coking_oven_menu", () -> IMenuTypeExtension.create(BasicCokingOvenMenu::new));

    public static final Supplier<MenuType<AlloyerMenu>> ALLOYER_MENU =
            MENU_TYPES.register("alloyer_menu", () -> IMenuTypeExtension.create(AlloyerMenu::new));

    public static final Supplier<MenuType<BilletForgeMenu>> BILLET_FORGE_MENU =
            MENU_TYPES.register("billet_forge_menu", () -> IMenuTypeExtension.create(BilletForgeMenu::new));

    public static final Supplier<MenuType<ForgeAnvilMenu>> FORGE_ANVIL_MENU =
            MENU_TYPES.register("forge_anvil_menu", () -> IMenuTypeExtension.create(ForgeAnvilMenu::new));

    public static final Supplier<MenuType<FluidPortMenu>> FLUID_PORT_MENU =
            MENU_TYPES.register("fluid_port_menu", () -> IMenuTypeExtension.create(FluidPortMenu::new));

    public static final Supplier<MenuType<CokingOvenControllerMenu>> COKING_OVEN_CONTROLLER_MENU =
            MENU_TYPES.register("coking_oven_controller_menu", () -> IMenuTypeExtension.create(CokingOvenControllerMenu::new));

    public static final Supplier<MenuType<BlastFurnaceControllerMenu>> BLAST_FURNACE_CONTROLLER_MENU =
            MENU_TYPES.register("blast_furnace_controller_menu", () -> IMenuTypeExtension.create(BlastFurnaceControllerMenu::new));

    public static final Supplier<MenuType<FluidTankControllerMenu>> FLUID_TANK_CONTROLLER_MENU =
            MENU_TYPES.register("fluid_tank_controller_menu", () -> IMenuTypeExtension.create(FluidTankControllerMenu::new));

    public static final Supplier<MenuType<LargeFluidTankControllerMenu>> LARGE_FLUID_TANK_CONTROLLER_MENU =
            MENU_TYPES.register("large_fluid_tank_controller_menu", () -> IMenuTypeExtension.create(LargeFluidTankControllerMenu::new));

    public static final Supplier<MenuType<ReverberatoryFurnaceControllerMenu>> REVERBERATORY_FURNACE_CONTROLLER_MENU =
            MENU_TYPES.register("reverberatory_furnace_controller_menu", () -> IMenuTypeExtension.create(ReverberatoryFurnaceControllerMenu::new));

    public static void register(IEventBus modEventBus){
        MENU_TYPES.register(modEventBus);
    }
}
