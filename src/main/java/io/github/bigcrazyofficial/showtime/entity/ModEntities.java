package io.github.bigcrazyofficial.showtime.entity;

import io.github.bigcrazyofficial.showtime.Showtime;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;

public class ModEntities {
    private static final ResourceKey<EntityType<?>> SHOWTIME_BALL_KEY =
            ResourceKey.create(Registries.ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath(Showtime.MOD_ID, "showtime_ball"));

    public static final EntityType<ShowtimeBallEntity> SHOWTIME_BALL = Registry.register(BuiltInRegistries.ENTITY_TYPE,
            ResourceLocation.fromNamespaceAndPath(Showtime.MOD_ID, "showtime_ball"),
            EntityType.Builder.<ShowtimeBallEntity>of(ShowtimeBallEntity::new, MobCategory.MISC)
                    .sized(0.5f, 0.5f).build(SHOWTIME_BALL_KEY));

    public static void initialize() {
        Showtime.LOGGER.info("yaaay");
    }
}
