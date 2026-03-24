package io.github.bigcrazyofficial.showtime.entity;

import io.github.bigcrazyofficial.showtime.util.Sounds;
import io.github.bigcrazyofficial.showtime.util.UnjustifiablyObtuseParticleHelper;
import it.unimi.dsi.fastutil.doubles.DoubleDoubleImmutablePair;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.ProjectileDeflection;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.windcharge.AbstractWindCharge;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.SimpleExplosionDamageCalculator;
import net.minecraft.world.level.ExplosionDamageCalculator;
import org.jetbrains.annotations.Nullable;

import java.util.Optional;
import java.util.function.Function;

public class ShowtimeBallEntity extends AbstractWindCharge {
    private static final ExplosionDamageCalculator EXPLOSION_BEHAVIOR;
    private int deflectCooldown = 5;

    public ShowtimeBallEntity(EntityType<? extends AbstractWindCharge> entityType, Level world) {
        super(entityType, world);
    }

    public ShowtimeBallEntity(Level world, Player player, double x, double y, double z) {
        super(ModEntities.SHOWTIME_BALL, world, player, x, y, z);
    }

    @Override
    public void tick() {
        super.tick();
        this.applyGravity();
        if (!this.level().isClientSide){
            ProjectileUtil.rotateTowardsMovement(this, 0.2F);
        }
        if (this.deflectCooldown > 0) {
            --this.deflectCooldown;
        }
    }


    @Override
    protected void explode(Vec3 pos) {
        this.level().explode(this, null, EXPLOSION_BEHAVIOR, pos.x(), pos.y(), pos.z(), 1.6F, false, Level.ExplosionInteraction.TRIGGER, UnjustifiablyObtuseParticleHelper.CONFETTI_EMITTER, ParticleTypes.FLASH, Sounds.BALL_DETONATE);
    }

    @Override
    public boolean deflect(ProjectileDeflection deflection, @Nullable Entity deflector, @Nullable Entity owner, boolean fromAttack) {
        return this.deflectCooldown <= 0 && super.deflect(deflection, deflector, owner, fromAttack);
    }



    protected double getDefaultGravity() { return 0.055; }

    @Override
    public DoubleDoubleImmutablePair calculateHorizontalHurtKnockbackDirection(LivingEntity target, DamageSource source) {
        double d = this.getDeltaMovement().x * 2;
        double e = this.getDeltaMovement().z * 2;
        return DoubleDoubleImmutablePair.of(d, e);
    }

    @Nullable
    @Override
    protected ParticleOptions getTrailParticle() {
        return UnjustifiablyObtuseParticleHelper.CONFETTI;
    }

    static {
        EXPLOSION_BEHAVIOR = new SimpleExplosionDamageCalculator(true, false, Optional.of(1.4F), BuiltInRegistries.BLOCK.get(BlockTags.BLOCKS_WIND_CHARGE_EXPLOSIONS).map(Function.identity()));
    }
}
