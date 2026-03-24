package io.github.bigcrazyofficial.showtime.util;

import io.github.bigcrazyofficial.showtime.Showtime;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.Registry;
import net.minecraft.core.Holder;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.resources.ResourceLocation;

public class Sounds {

    private static SoundEvent register(String id) {
        ResourceLocation identifier = ResourceLocation.fromNamespaceAndPath(Showtime.MOD_ID, id);
        return Registry.register(BuiltInRegistries.SOUND_EVENT, identifier, SoundEvent.createVariableRangeEvent(identifier));
    }
    //we have to do it this way because apparently only references to sounds can be used in createExplosion()
    private static Holder.Reference<SoundEvent> registerAsReference(String id) {
        ResourceLocation identifier = ResourceLocation.fromNamespaceAndPath(Showtime.MOD_ID, id);
        return Registry.registerForHolder(BuiltInRegistries.SOUND_EVENT, identifier, SoundEvent.createVariableRangeEvent(identifier));
    }

    public static final Holder<SoundEvent> BALL_DETONATE = registerAsReference("ball_detonate");
    public static final SoundEvent BALL_THROW = register("ball_throw");
    public static final SoundEvent STAFF_RECHARGE = register("staff_recharge");
    public static void initialize() {
        Showtime.LOGGER.info("yaaay");
    }
}
