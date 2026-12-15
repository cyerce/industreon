package net.aepherastudios.industreon.util;

import net.neoforged.fml.ModContainer;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.common.ModConfigSpec;

public class IndustreonClientConfig {
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    public static final ModConfigSpec.BooleanValue THANK_YOU =
            BUILDER
                    .comment("Show thank you message upon joining a world.")
                    .define("thankYou", true);

    public static final ModConfigSpec SPEC = BUILDER.build();

    public static void register(ModContainer container) {
        container.registerConfig(ModConfig.Type.CLIENT, IndustreonClientConfig.SPEC);
    }
}