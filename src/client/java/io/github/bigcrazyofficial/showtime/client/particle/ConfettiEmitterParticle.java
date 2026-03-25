package io.github.bigcrazyofficial.showtime.client.particle;

import io.github.bigcrazyofficial.showtime.util.UnjustifiablyObtuseParticleHelper;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.particle.*;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.core.particles.ColorParticleOption;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.util.RandomSource;

public class ConfettiEmitterParticle extends NoRenderParticle {
    private int emitterAge;
    private final int maxEmitterAge;
    private final ParticleOptions parameters;

    private ConfettiEmitterParticle(ClientLevel world, double x, double y, double z) {
        super(world, x, y, z);
        this.x = x;
        this.y = y;
        this.z = z;
        this.maxEmitterAge = 2;
        this.parameters = UnjustifiablyObtuseParticleHelper.CONFETTI;
        this.tick();
    }

    public void tick() {
        if(this.emitterAge == 0){
            this.level.addParticle(ColorParticleOption.create(ParticleTypes.FLASH, 0xffffff),
                    this.x,
                    this.y,
                    this.z,
                    0, 0, 0);

        }
        for(int i = 0; i < 64; ++i) {
            this.level.addParticle(this.parameters,
                    this.x,
                    this.y,
                    this.z,
                    random.nextGaussian() / 6f,
                    Math.abs(random.nextGaussian() / 10f),
                    random.nextGaussian() / 6f);
        }

        ++this.emitterAge;
        if (this.emitterAge >= this.maxEmitterAge) {
            this.remove();
        }

    }

    @Environment(EnvType.CLIENT)
    public static class Factory implements ParticleProvider<SimpleParticleType> {
        //apparently, despite the particle not rendering, we still have to give it a SpriteProvider or it won't register
        private final SpriteSet spriteProvider;
        public Factory(SpriteSet spriteProvider){
            this.spriteProvider = spriteProvider;
        }
        public Particle createParticle(SimpleParticleType parameters, ClientLevel world, double x, double y, double z, double velocityX, double velocityY, double velocityZ, RandomSource random) {
            return new ConfettiEmitterParticle(world, x, y, z);
        }
    }
}
