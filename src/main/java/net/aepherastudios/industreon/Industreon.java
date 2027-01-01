package net.aepherastudios.industreon;

import net.aepherastudios.industreon.block.IndustreonBlockEntities;
import net.aepherastudios.industreon.block.IndustreonBlocks;
import net.aepherastudios.industreon.data.IndustreonDataComponents;
import net.aepherastudios.industreon.effect.IndustreonEffects;
import net.aepherastudios.industreon.event.HotItemRenderer;
import net.aepherastudios.industreon.fluid.IndustreonFluids;
import net.aepherastudios.industreon.item.IndustreonCreativeModeTabs;
import net.aepherastudios.industreon.item.IndustreonItems;
import net.aepherastudios.industreon.menu.IndustreonMenuTypes;
import net.aepherastudios.industreon.menu.client.*;
import net.aepherastudios.industreon.multiblock.MultiblockLoader;
import net.aepherastudios.industreon.particle.IndustreonParticles;
import net.aepherastudios.industreon.recipe.IndustreonRecipeTypes;
import net.aepherastudios.industreon.util.IndustreonClientConfig;
import net.aepherastudios.industreon.util.IndustreonFluidTypeRegisters;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import net.neoforged.neoforge.event.AddReloadListenerEvent;
import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.server.ServerStartingEvent;

@Mod(Industreon.MOD_ID)
public class Industreon {
    public static final String MOD_ID = "industreon";
    public static final Logger LOGGER = LogUtils.getLogger();

    public Industreon(IEventBus modEventBus, ModContainer modContainer) {
        modEventBus.addListener(this::commonSetup);
        NeoForge.EVENT_BUS.register(this);

        IndustreonItems.register(modEventBus);
        IndustreonBlocks.register(modEventBus);
        IndustreonBlockEntities.register(modEventBus);
        IndustreonCreativeModeTabs.register(modEventBus);
        IndustreonMenuTypes.register(modEventBus);
        IndustreonRecipeTypes.register(modEventBus);
        IndustreonEffects.register(modEventBus);
        IndustreonFluids.register(modEventBus);
        IndustreonParticles.register(modEventBus);
        IndustreonDataComponents.register(modEventBus);

        IndustreonFluidTypeRegisters.register(modEventBus);

        IndustreonClientConfig.register(modContainer);

        modEventBus.addListener(HotItemRenderer::registerItemColors);
        modEventBus.addListener(this::addCreative);
        NeoForge.EVENT_BUS.addListener(this::addReloadListeners);
    }

    private void addReloadListeners(AddReloadListenerEvent event) {
        event.addListener(new MultiblockLoader());
    }

    private void commonSetup(FMLCommonSetupEvent event) {
    }

    private void addCreative(BuildCreativeModeTabContentsEvent event) {
    }

    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {
    }

    @EventBusSubscriber(modid = Industreon.MOD_ID, value = Dist.CLIENT)
    static class ClientModEvents {
        @SubscribeEvent
        static void onClientSetup(FMLClientSetupEvent event) {
        }

        @SubscribeEvent
        public static void registerScreens(RegisterMenuScreensEvent event) {
            event.register(IndustreonMenuTypes.BURNER_MENU.get(), BurnerScreen::new);
            event.register(IndustreonMenuTypes.FIRE_BOX_MENU.get(), FireBoxScreen::new);
            event.register(IndustreonMenuTypes.BURNER_FURNACE_MENU.get(), BurnerFurnaceScreen::new);
            event.register(IndustreonMenuTypes.BASIC_COKING_OVEN_MENU.get(), BasicCokingOvenScreen::new);
            event.register(IndustreonMenuTypes.ALLOYER_MENU.get(), AlloyerScreen::new);
            event.register(IndustreonMenuTypes.BILLET_FORGE_MENU.get(), BilletForgeScreen::new);
            event.register(IndustreonMenuTypes.FORGE_ANVIL_MENU.get(), ForgeAnvilScreen::new);
            event.register(IndustreonMenuTypes.FLUID_PORT_MENU.get(), FluidPortScreen::new);
            event.register(IndustreonMenuTypes.COKING_OVEN_CONTROLLER_MENU.get(), CokingOvenControllerScreen::new);
            event.register(IndustreonMenuTypes.BLAST_FURNACE_CONTROLLER_MENU.get(), BlastFurnaceControllerScreen::new);
            event.register(IndustreonMenuTypes.FLUID_TANK_CONTROLLER_MENU.get(), FluidTankControllerScreen::new);
            event.register(IndustreonMenuTypes.LARGE_FLUID_TANK_CONTROLLER_MENU.get(), LargeFluidTankControllerScreen::new);
            event.register(IndustreonMenuTypes.REVERBERATORY_FURNACE_CONTROLLER_MENU.get(), ReverberatoryFurnaceControllerScreen::new);
        }
    }

    public static ResourceLocation asResource(String path) {
        return ResourceLocation.fromNamespaceAndPath(MOD_ID, path);
    }
}
