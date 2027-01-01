package net.aepherastudios.industreon.damage;

import net.aepherastudios.industreon.Industreon;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageType;

public class IndustreonDamageSources {

    public static final ResourceKey<DamageType> ELECTRIC_EXPLOSION =
            ResourceKey.create(Registries.DAMAGE_TYPE, ResourceLocation.fromNamespaceAndPath(Industreon.MOD_ID, "electric_explosion"));

    public static DamageSource electricExplosion(ServerLevel level) {
        return level.damageSources().source(ELECTRIC_EXPLOSION);
    }
}
