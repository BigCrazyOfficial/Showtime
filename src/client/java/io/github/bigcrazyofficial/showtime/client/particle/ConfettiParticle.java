package io.github.bigcrazyofficial.showtime.client.particle;

import io.github.bigcrazyofficial.showtime.Showtime;
import io.github.bigcrazyofficial.showtime.client.mixin.ParticleMixin;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.particle.*;
import net.minecraft.client.Camera;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.client.renderer.state.level.QuadParticleRenderState;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.tags.FluidTags;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.phys.Vec3;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.jspecify.annotations.Nullable;

import java.awt.*;

public class ConfettiParticle extends SingleQuadParticle {
    public float rotationX;
    public float rotationY;
    public float rotationZ;
    public float rotationSpeedX;
    public float rotationSpeedY;
    public float rotationSpeedZ;
    public float offsetY;


    public ConfettiParticle(ClientLevel world, double x, double y, double z, double velocityX, double velocityY, double velocityZ, SpriteSet spriteProvider) {
        super(world, x, y, z, velocityX, velocityY, velocityZ, spriteProvider.first());

        this.alpha = 1f;
        this.rCol = world.getRandom().nextFloat();
        this.bCol = world.getRandom().nextFloat();
        this.gCol = world.getRandom().nextFloat();
        this.quadSize *= 0.55F + (world.getRandom().nextFloat() / 10);
        this.lifetime = 1000 + (world.getRandom().nextIntBetweenInclusive(0, 60) * 5);
        this.gravity = 0.1f + (world.getRandom().nextFloat() / 3);
        this.friction = 1.8f;
        this.setSprite(spriteProvider.first());

        this.rotationX = world.getRandom().nextFloat() * 360f;
        this.rotationY = world.getRandom().nextFloat() * 360f;
        this.rotationZ = world.getRandom().nextFloat() * 360f;
        this.rotationSpeedX = world.getRandom().nextFloat() * 10f * (random.nextBoolean() ? -1 : 1);
        this.rotationSpeedY = world.getRandom().nextFloat() * 10f * (random.nextBoolean() ? -1 : 1);
        this.rotationSpeedZ = world.getRandom().nextFloat() * 10f * (random.nextBoolean() ? -1 : 1);
        this.offsetY = 0.01f + (world.getRandom().nextFloat() / 100f);
    }


    public float hammers(float pitch, float yaw, float roll){
        pitch *= ((float) Math.PI / 180F);
        yaw *= ((float) Math.PI / 180F);
        roll *= ((float) Math.PI / 180F);
        float sinPitch = Mth.sin(0.5F * pitch);
        float cosPitch = Mth.cos(0.5F * pitch);
        float sinYaw = Mth.sin(0.5F * yaw);
        float cosYaw = Mth.cos(0.5F * yaw);
        float sinRoll = Mth.sin(0.5F * roll);
        float cosRoll = Mth.cos(0.5F * roll);
        return cosPitch * cosYaw * cosRoll - sinPitch * sinYaw * sinRoll;
    }
    //i still don't really understand this but as long as it works that's fine
    public Quaternionf manifestQuaternion(float pitch, float yaw, float roll) {
        pitch *= ((float) Math.PI / 180F);
        yaw *= ((float) Math.PI / 180F);
        roll *= ((float) Math.PI / 180F);
        float sinPitch = Mth.sin(0.5F * pitch);
        float cosPitch = Mth.cos(0.5F * pitch);
        float sinYaw = Mth.sin(0.5F * yaw);
        float cosYaw = Mth.cos(0.5F * yaw);
        float sinRoll = Mth.sin(0.5F * roll);
        float cosRoll = Mth.cos(0.5F * roll);
        pitch = sinPitch * cosYaw * cosRoll + cosPitch * sinYaw * sinRoll;
        yaw = cosPitch * sinYaw * cosRoll - sinPitch * cosYaw * sinRoll;
        roll = sinPitch * sinYaw * cosRoll + cosPitch * cosYaw * sinRoll;
        float w = cosPitch * cosYaw * cosRoll - sinPitch * sinYaw * sinRoll;
        return new Quaternionf(pitch, yaw, roll, w);
    }

    @Override
    public void extract(final QuadParticleRenderState particleTypeRenderState, final Camera camera, final float partialTickTime){
        Vec3 cameraPos = camera.position();
        float camX = (float) (Mth.lerp(partialTickTime, this.xo, this.x) - cameraPos.x());
        float camY = (float) (Mth.lerp(partialTickTime, this.yo, this.y) - cameraPos.y());
        float camZ = (float) (Mth.lerp(partialTickTime, this.zo, this.z) - cameraPos.z());
        Vector3f[] vec3f = new Vector3f[]{new Vector3f(-1, -1, 0), new Vector3f(-1, 1, 0), new Vector3f(1, 1, 0), new Vector3f(1, -1, 0)};
        float size = this.quadSize;
        float offsetY;
        if(this.onGround){
            rotationY = 90f;
            rotationX = 90f;
            offsetY = this.offsetY;
        } else {
            rotationX += rotationSpeedX;
            rotationY += rotationSpeedY;
            rotationZ += rotationSpeedZ;
            offsetY = 0f;
        }
        for(int k = 0; k < 4; ++k) {
            Vector3f vec3f2 = vec3f[k];
            //vec3f2.rotate(manifestQuaternion(rotationX, rotationY, rotationZ));
            vec3f2.normalize(size);
            vec3f2.add(camX, camY + offsetY, camZ);
        }

        float minU = this.getU0();
        float maxU = this.getU1();
        float minV = this.getV0();
        float maxV = this.getV1();
        int light = this.getLightCoords(partialTickTime);


        particleTypeRenderState.add(this.getLayer(), vec3f[0].x(), vec3f[0].y(), vec3f[0].z(),
                rotationX, rotationY, rotationZ,
                hammers(rotationX, rotationY, rotationZ), size,
                minU, maxU, minV, maxV,
                new Color(rCol, gCol, bCol, alpha).getRGB(), light);
        /*particleTypeRenderState.add(this.getLayer(), vec3f[0].x(), vec3f[0].y(), vec3f[0].z(),
                rotationX, rotationY, rotationZ,
                hammers(rotationX, rotationY, rotationZ), size,
                maxU, minU, maxV, minV,
                new Color(rCol, gCol, bCol, alpha).getRGB(), light);
        /particleTypeRenderState.add(this.getLayer(), vec3f[2].x(), vec3f[2].y(), vec3f[2].z(),
                rotationX, rotationY, rotationZ,
                hammers(rotationX, rotationY, rotationZ), size,
                minU, maxU, minV, maxV,
                new Color(rCol, gCol, bCol, alpha).getRGB(), light);*/
        particleTypeRenderState.add(this.getLayer(), vec3f[3].x(), vec3f[2].y(), vec3f[3].z(),
                rotationX, rotationY, rotationZ,
                hammers(rotationX, rotationY, rotationZ), size,
                minU, maxU, minV, maxV,
                new Color(rCol, gCol, bCol, alpha).getRGB(), light);




        //Oh, no. Oh, we're out of time.

        /*particleTypeRenderState.add(vec3f[0].x(), vec3f[0].y(), vec3f[0].z()).setUv(maxU, maxV).setColor(rCol, gCol, bCol, alpha).setLight(light);
        particleTypeRenderState.add(vec3f[1].x(), vec3f[1].y(), vec3f[1].z()).setUv(maxU, minV).setColor(rCol, gCol, bCol, alpha).setLight(light);
        particleTypeRenderState.add(vec3f[2].x(), vec3f[2].y(), vec3f[2].z()).setUv(minU, minV).setColor(rCol, gCol, bCol, alpha).setLight(light);
        particleTypeRenderState.add(vec3f[3].x(), vec3f[3].y(), vec3f[3].z()).setUv(minU, maxV).setColor(rCol, gCol, bCol, alpha).setLight(light);
        particleTypeRenderState.add(this.getLayer(), vec3f[0].x(), vec3f[0].y(), vec3f[0].z()).setUv(maxU, maxV).setColor(rCol, gCol, bCol, alpha).setLight(light);
        particleTypeRenderState.add(vec3f[3].x(), vec3f[3].y(), vec3f[3].z()).setUv(maxU, minV).setColor(rCol, gCol, bCol, alpha).setLight(light);
        particleTypeRenderState.add(vec3f[2].x(), vec3f[2].y(), vec3f[2].z()).setUv(minU, minV).setColor(rCol, gCol, bCol, alpha).setLight(light);
        particleTypeRenderState.add(vec3f[1].x(), vec3f[1].y(), vec3f[1].z()).setUv(minU, maxV).setColor(rCol, gCol, bCol, alpha).setLight(light);
    */

    }

    @Override
    public void tick() {
        this.xo = this.x;
        this.yo = this.y;
        this.zo = this.z;
        if(this.age++ >= this.lifetime || this.alpha <= 0) {
            this.remove();
        } else {
            if(this.level.getFluidState(BlockPos.containing(this.x, (this.y + 0.2), this.z)).isEmpty()) {
                if(this.level.getFluidState(BlockPos.containing(this.x, (this.y - 0.01), this.z)).is(FluidTags.WATER)) {
                    this.remove();
                } else {
                    this.yd -= 0.06d * (double) this.gravity;
                    this.move(this.xd, this.yd, this.zd);
                    if(this.y == this.yo && !this.onGround) {
                        ((ParticleMixin) this).setStoppedByCollision(false);
                    }
                    this.xd *= this.friction;
                    this.yd *= this.friction;
                    this.zd *= this.friction;

                    this.friction = Math.min(0.98f, this.friction * 1.15f);

                    if((double) this.lifetime / this.age <= 1.1){
                        this.setAlpha(this.alpha -= 0.03f);
                        if(this.alpha <= 0){
                            this.setAlpha(0);
                        }
                    }
                }
            } else {
                this.remove();
            }
        }
    }

    @Override
    protected Layer getLayer() {
        return Layer.OPAQUE;
    }

    @Environment(EnvType.CLIENT)
    public static class Factory implements ParticleProvider<SimpleParticleType> {
        private final SpriteSet spriteProvider;

        public Factory(SpriteSet spriteProvider) {
            this.spriteProvider = spriteProvider;
        }

        public Particle createParticle(SimpleParticleType options, ClientLevel world, double x, double y, double z, double velocityX, double velocityY, double velocityZ, RandomSource random) {
            return new ConfettiParticle(world, x, y, z, velocityX, velocityY, velocityZ, this.spriteProvider);
        }

    }
}
