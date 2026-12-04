package net.aepherastudios.industreon.particle.custom;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.*;
import net.minecraft.core.particles.SimpleParticleType;

public class ChimneySmokeParticle extends TextureSheetParticle {

    private final SpriteSet sprites;

    protected ChimneySmokeParticle(ClientLevel level, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed, SpriteSet sprites) {
        super(level, x, y, z, xSpeed, ySpeed, zSpeed);

        this.setSpriteFromAge(sprites);

        this.sprites = sprites;

        this.gravity = 0.0F;
        this.lifetime = 150;
        this.quadSize = 5.0F;
        this.alpha = 0.0F;

        this.xd += (this.random.nextDouble() - 0.5) * 0.01;
        this.yd += 0.015;
        this.zd += (this.random.nextDouble() - 0.5) * 0.01;
    }

    @Override
    public void tick() {
        super.tick();

        this.setSpriteFromAge(sprites);

        this.xd *= 0.95;
        this.yd *= 1.0;
        this.zd *= 0.85;

        float fadeStart = 0.65F;
        float progress = (float) this.age / this.lifetime;

        if (progress < fadeStart) {
            this.alpha = 1.0F;
        } else {
            this.alpha = 1.0F - (progress - fadeStart) / (1.0F - fadeStart);
        }

        this.quadSize = 1.0f + progress * 0.12F;
    }

    @Override
    public ParticleRenderType getRenderType() {
        return ParticleRenderType.PARTICLE_SHEET_TRANSLUCENT;
    }

    public static class Provider implements ParticleProvider<SimpleParticleType> {
        private final SpriteSet sprites;

        public Provider(SpriteSet sprites) {
            this.sprites = sprites;
        }

        @Override
        public Particle createParticle(SimpleParticleType type, ClientLevel level, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed) {
            return new ChimneySmokeParticle(level, x, y, z, xSpeed, ySpeed, zSpeed, sprites);
        }
    }
}
