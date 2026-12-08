package net.aepherastudios.industreon.item.client;

import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.neoforged.neoforge.client.extensions.common.IClientItemExtensions;

public class TongsClientExtensions implements IClientItemExtensions {

    private final TongsItemRenderer renderer = new TongsItemRenderer();

    @Override
    public BlockEntityWithoutLevelRenderer getCustomRenderer() {
        return renderer;
    }
}
