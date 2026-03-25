package io.github.bigcrazyofficial.showtime.item.component;

import com.mojang.serialization.Codec;
import io.github.bigcrazyofficial.showtime.Showtime;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.Registry;
import net.minecraft.resources.Identifier;

public class ComponentTypes {
    public static void initialize() {
    }
    public static final DataComponentType<Integer> BALL_CHARGES = Registry.register(
            BuiltInRegistries.DATA_COMPONENT_TYPE,
            Identifier.fromNamespaceAndPath(Showtime.MOD_ID, "charges"),
            DataComponentType.<Integer>builder().persistent(Codec.INT).build()
    );
    public static final DataComponentType<Integer> RECHARGE_TIMER = Registry.register(
            BuiltInRegistries.DATA_COMPONENT_TYPE,
            Identifier.fromNamespaceAndPath(Showtime.MOD_ID, "recharge_timer"),
            DataComponentType.<Integer>builder().persistent(Codec.INT).build()
    );
}
