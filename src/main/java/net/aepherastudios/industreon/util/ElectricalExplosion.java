package net.aepherastudios.industreon.util;

import net.aepherastudios.industreon.damage.IndustreonDamageSources;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.level.Explosion;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.event.EventHooks;

public class ElectricalExplosion {

    public static void electricExplode(Level level, BlockPos pos, int voltage, ElectricalExplosionCalculationType calculationType) {

        if (level instanceof ServerLevel serverLevel) {

            int intensity;

            if (calculationType == ElectricalExplosionCalculationType.INTENSITY) {
                intensity = voltage;
            } else {
                intensity = switch (voltage) {
                    case 120 -> 1;
                    case 240 -> 2;
                    case 480 -> 3;
                    case 960 -> 4;
                    case 1920 -> 5;
                    case 3840 -> 6;
                    default -> 0;
                };
            };

            Explosion explosion = new Explosion(
                    serverLevel,
                    null,
                    IndustreonDamageSources.electricExplosion(serverLevel),
                    null,
                    pos.getX() + 0.5f, pos.getY() + 0.5f, pos.getZ() + 0.5f,
                    intensity,
                    true,
                    Explosion.BlockInteraction.DESTROY,
                    ParticleTypes.POOF,
                    ParticleTypes.EXPLOSION,
                    SoundEvents.GENERIC_EXPLODE
            );

            if (EventHooks.onExplosionStart(level, explosion)) {
                return;
            }

            serverLevel.playSound(null, pos, SoundEvents.FIREWORK_ROCKET_LARGE_BLAST, SoundSource.BLOCKS, 5.0f, 0.75f);
            serverLevel.playSound(null, pos, SoundEvents.FIREWORK_ROCKET_LARGE_BLAST_FAR, SoundSource.BLOCKS, 5.0f, 0.75f);
            serverLevel.playSound(null, pos, SoundEvents.FIREWORK_ROCKET_TWINKLE, SoundSource.BLOCKS, 5.0f, 0.5f);
            serverLevel.playSound(null, pos, SoundEvents.FIREWORK_ROCKET_TWINKLE_FAR, SoundSource.BLOCKS, 5.0f, 0.5f);

            serverLevel.sendParticles(
                    ParticleTypes.FLASH,
                    pos.getX() + 0.5f, pos.getY() + 1f, pos.getZ() + 0.5f,
                    10,
                    1, 1, 1,
                    5
            );

            serverLevel.sendParticles(
                    ParticleTypes.CAMPFIRE_COSY_SMOKE,
                    pos.getX() + 0.5f, pos.getY() + 0.5f, pos.getZ() + 0.5f,
                    50,
                    0.25, 0.25, 0.25,
                    0.05
            );

            serverLevel.sendParticles(
                    ParticleTypes.FIREWORK,
                    pos.getX() + 0.5f, pos.getY() + 0.5f, pos.getZ() + 0.5f,
                    50,
                    0.25, 0.25, 0.25,
                    0.5
            );

            explosion.explode();
            explosion.finalizeExplosion(true);
        }
    }

    public enum ElectricalExplosionCalculationType {
        VOLTAGE,
        INTENSITY
    }
}
