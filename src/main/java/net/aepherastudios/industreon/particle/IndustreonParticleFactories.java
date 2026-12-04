package net.aepherastudios.industreon.particle;

import net.aepherastudios.industreon.Industreon;
import net.aepherastudios.industreon.particle.custom.ChimneySmokeParticle;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterParticleProvidersEvent;

@EventBusSubscriber(modid = Industreon.MOD_ID, value = Dist.CLIENT)
public class IndustreonParticleFactories {

    @SubscribeEvent
    public static void registerParticleFactories(RegisterParticleProvidersEvent event) {
        event.registerSpriteSet(IndustreonParticles.CHIMNEY_SMOKE.get(), ChimneySmokeParticle.Provider::new);
    }
}
