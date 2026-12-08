package net.aepherastudios.industreon.item.custom;

import net.aepherastudios.industreon.util.TongsInteractable;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ClickAction;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemContainerContents;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;

import java.util.List;

public class TongsItem extends Item {

    public TongsItem(Properties properties) {
        super(properties);
    }

    public enum TongsState {
        BILLET,
        CRUCIBLE,
        HOT_TOOL_PART,
        TOOL_PART,
    }

    public static ItemStack getHeldItem(ItemStack tongs) {
        return tongs.getOrDefault(DataComponents.CONTAINER, ItemContainerContents.EMPTY).copyOne();
    }

    public static void setHeldItem(ItemStack tongs, ItemStack heldItem) {
        if (heldItem.isEmpty()) {
            tongs.set(DataComponents.CONTAINER, ItemContainerContents.EMPTY);
        } else {
            tongs.set(
                    DataComponents.CONTAINER,
                    ItemContainerContents.fromItems(
                            List.of(heldItem.copyWithCount(1))
                    )
            );
        }
    }

    public static boolean isHoldingItem(ItemStack tongs) {
        return !getHeldItem(tongs).isEmpty();
    }

    public static void clearTongs(ItemStack tongs) {
        TongsItem.setHeldItem(tongs, ItemStack.EMPTY);
    }

    @Override
    public boolean overrideStackedOnOther(ItemStack tongs, Slot slot, ClickAction action, Player player) {

        ItemStack heldItem = getHeldItem(tongs);
        ItemStack slotItem = slot.getItem();

        if (action == ClickAction.PRIMARY) {
            if (!heldItem.isEmpty() || slotItem.isEmpty() || !(slotItem.getItem() instanceof TongsInteractableItem)) {
                return false;
            } else {
                ItemStack transferreditem = slotItem.copyWithCount(1);
                slotItem.shrink(1);
                setHeldItem(tongs, transferreditem);
                return true;
            }
        } else if (action == ClickAction.SECONDARY) {
            if (heldItem.isEmpty() || !slot.mayPlace(heldItem)) return false;
            if (slotItem.isEmpty()) {
                slot.set(heldItem.copy());
                clearTongs(tongs);
                return true;
            } else if (ItemStack.isSameItemSameComponents(slotItem, heldItem)) {
                if (slotItem.getCount() >= slot.getMaxStackSize(heldItem)) {
                    return false;
                }
                slotItem.grow(1);
                clearTongs(tongs);
                return true;
            } else {
                return false;
            }
        } else {
            return false;
        }
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        BlockEntity blockEntity = context.getLevel().getBlockEntity(context.getClickedPos());
        ItemStack tongsItem = context.getItemInHand();

        if (blockEntity instanceof TongsInteractable tongsInteractable) {
            ItemStack tongsHeldItem = TongsItem.getHeldItem(tongsItem);
            if (tongsHeldItem.getItem() instanceof TongsInteractableItem tongsInteractableItem) {
                return tongsInteractable.interactWithTongs(tongsInteractableItem.getTongsState(), tongsItem);
            } else {
                return tongsInteractable.interactWithTongs(null, tongsItem);
            }
        } else {
            return InteractionResult.PASS;
        }
    }

    @Override
    public int getMaxStackSize(ItemStack stack) {
        return 1;
    }
}
