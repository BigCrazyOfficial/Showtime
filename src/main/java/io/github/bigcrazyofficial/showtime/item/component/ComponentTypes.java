package io.github.bigcrazyofficial.showtime.item.component;

import com.mojang.serialization.Codec;
import io.github.bigcrazyofficial.showtime.Showtime;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceLocation;

public class ComponentTypes {
    public static void initialize() {
        Showtime.LOGGER.info("yaaay");
    }
    public static final DataComponentType<Integer> BALL_CHARGES = Registry.register(
            BuiltInRegistries.DATA_COMPONENT_TYPE,
            ResourceLocation.fromNamespaceAndPath(Showtime.MOD_ID, "charges"),
            DataComponentType.<Integer>builder().persistent(Codec.INT).build()
    );
    public static final DataComponentType<Integer> RECHARGE_TIMER = Registry.register(
            BuiltInRegistries.DATA_COMPONENT_TYPE,
            ResourceLocation.fromNamespaceAndPath(Showtime.MOD_ID, "recharge_timer"),
            DataComponentType.<Integer>builder().persistent(Codec.INT).build()
    );
}
