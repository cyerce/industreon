package net.aepherastudios.industreon.event;

import net.aepherastudios.industreon.Industreon;
import net.aepherastudios.industreon.block.IndustreonBlockEntities;
import net.aepherastudios.industreon.block.client.ForgeAnvilRenderer;
import net.aepherastudios.industreon.block.client.QuenchingBarrelRenderer;
import net.aepherastudios.industreon.block.util.FluidPipeNetworkManager;
import net.aepherastudios.industreon.block.util.FluidPipeNetworkTransfer;
import net.aepherastudios.industreon.item.custom.HammerItem;
import net.aepherastudios.industreon.util.IHotItem;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.event.level.BlockEvent;
import net.neoforged.neoforge.event.tick.LevelTickEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

import java.util.HashSet;
import java.util.Set;

@EventBusSubscriber(modid = Industreon.MOD_ID)
public class IndustreonEvents {
    private static final Set<BlockPos> HARVESTED_BLOCKS = new HashSet<>();

    @SubscribeEvent
    public static void onHammerUsage(BlockEvent.BreakEvent event) {
        Player player = event.getPlayer();
        ItemStack mainHandItem = player.getMainHandItem();

        if(mainHandItem.getItem() instanceof HammerItem hammer && player instanceof ServerPlayer serverPlayer) {
            BlockPos initialBlockPos = event.getPos();
            if(HARVESTED_BLOCKS.contains(initialBlockPos)) {
                return;
            }

            for(BlockPos pos : HammerItem.getBlocksToBeDestroyed(1, initialBlockPos, serverPlayer)) {
                if(pos == initialBlockPos || !hammer.isCorrectToolForDrops(mainHandItem, event.getLevel().getBlockState(pos))) {
                    continue;
                }

                HARVESTED_BLOCKS.add(pos);
                serverPlayer.gameMode.destroyBlock(pos);
                HARVESTED_BLOCKS.remove(pos);
            }
        }
    }

    @SubscribeEvent
    public static void onRegisterCapabilities(RegisterCapabilitiesEvent event){
        event.registerBlockEntity(
                Capabilities.ItemHandler.BLOCK,
                IndustreonBlockEntities.BURNER_BE.get(),
                (be, side) -> be.getFuelHandler()
        );

        event.registerBlockEntity(
                Capabilities.ItemHandler.BLOCK,
                IndustreonBlockEntities.BASIC_COKING_OVEN_BE.get(),
                (be, side) -> be.getInventory()
        );

        event.registerBlockEntity(
                Capabilities.ItemHandler.BLOCK,
                IndustreonBlockEntities.ITEM_PORT_BE.get(),
                (be, side) -> be.getInventory()
        );

        event.registerBlockEntity(
                Capabilities.FluidHandler.BLOCK,
                IndustreonBlockEntities.FLUID_PORT_BE.get(),
                (be, side) -> be.getTank()
        );

        event.registerBlockEntity(
                Capabilities.FluidHandler.BLOCK,
                IndustreonBlockEntities.QUENCHING_BARREL_BE.get(),
                (be, side) -> be.getFluidTank()
        );

        event.registerBlockEntity(
                Capabilities.FluidHandler.BLOCK,
                IndustreonBlockEntities.MECHANICAL_WATER_PUMP_BE.get(),
                (be, side) -> be.getFluidTank()
        );
    }

    @SubscribeEvent
    public static void onLevelTick(LevelTickEvent.Post event) {
        if (!(event.getLevel() instanceof ServerLevel level)) {
            return;
        }

        FluidPipeNetworkManager manager =
                FluidPipeNetworkManager.get(level);

        FluidPipeNetworkTransfer.tick(level, manager);
    }

    @SubscribeEvent
    public static void holdHotItem(PlayerTickEvent.Post event) {
        Player player = event.getEntity();

        if (!player.isCreative() && !player.isSpectator()) {
            for (ItemStack stack : player.getInventory().items) {
                if (stack.getItem() instanceof IHotItem) {
                    player.hurt(
                            player.damageSources().hotFloor(),
                            1.0F
                    );
                    break;
                }
            }
        }

    }

    @SubscribeEvent
    public static void registerBlockEntityRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerBlockEntityRenderer(
                IndustreonBlockEntities.FORGE_ANVIL_BE.get(),
                ForgeAnvilRenderer::new
        );

        event.registerBlockEntityRenderer(
                IndustreonBlockEntities.QUENCHING_BARREL_BE.get(),
                QuenchingBarrelRenderer::new
        );
    }
}
