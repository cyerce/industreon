package net.aepherastudios.industreon.effect;

import net.aepherastudios.industreon.Industreon;
import net.aepherastudios.industreon.effect.custom.TarredEffect;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

public class IndustreonEffects {
    public static final DeferredRegister<MobEffect> MOB_EFFECTS =
            DeferredRegister.create(BuiltInRegistries.MOB_EFFECT, Industreon.MOD_ID);

    public static final Holder<MobEffect> TARRED = MOB_EFFECTS.register("tarred",
            () -> new TarredEffect(MobEffectCategory.HARMFUL, 1710618));

    public static void register(IEventBus eventBus) {
        MOB_EFFECTS.register(eventBus);
    }
}
