package io.github.bigcrazyofficial.showtime.util;

import io.github.bigcrazyofficial.showtime.Showtime;
import net.fabricmc.fabric.api.particle.v1.FabricParticleTypes;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceLocation;

public class UnjustifiablyObtuseParticleHelper {
    public static final SimpleParticleType CONFETTI =
            registerParticle("confetti", FabricParticleTypes.simple());
    public static final SimpleParticleType CONFETTI_EMITTER =
            registerParticle("confetti_emitter", FabricParticleTypes.simple());

    private static SimpleParticleType registerParticle(String name, SimpleParticleType particleType) {
        return Registry.register(BuiltInRegistries.PARTICLE_TYPE, ResourceLocation.fromNamespaceAndPath(Showtime.MOD_ID, name), particleType);
    }

    public static void initialize() {
    }
}
