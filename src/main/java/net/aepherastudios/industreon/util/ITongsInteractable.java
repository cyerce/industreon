package net.aepherastudios.industreon.util;

import net.aepherastudios.industreon.item.custom.TongsItem;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.ItemStack;

public interface ITongsInteractable {
    InteractionResult interactWithTongs(TongsItem.TongsState tongsState, ItemStack tongsItem);
}
