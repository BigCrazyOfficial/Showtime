package io.github.bigcrazyofficial.showtime.item;

import io.github.bigcrazyofficial.showtime.Showtime;
import io.github.bigcrazyofficial.showtime.item.component.ComponentTypes;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.component.UseCooldown;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Rarity;
import net.minecraft.util.Unit;

import java.util.function.Function;

public class ModItems {
    public static Item register(String name, Function<Item.Properties, Item> itemFactory, Item.Properties settings) {
        ResourceKey<Item> itemKey = ResourceKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath(Showtime.MOD_ID, name));
        Item item = itemFactory.apply(settings.setId(itemKey));
        Registry.register(BuiltInRegistries.ITEM, itemKey, item);
        return item;
    }
    public static final Item SHOWSTOPPER = register("showstopper", ShowstopperItem::new,
            new Item.Properties()
                    .component(DataComponents.USE_COOLDOWN, new UseCooldown(0.25f))
                    .component(ComponentTypes.BALL_CHARGES, 4)
                    .component(ComponentTypes.RECHARGE_TIMER, 0)
                    .component(DataComponents.UNBREAKABLE, Unit.INSTANCE)
                    .rarity(Rarity.EPIC)
                    .sword(ToolMaterial.GOLD, 0.0f, -2.4f));



    public static final ResourceKey<CreativeModeTab> GROUP_KEY = ResourceKey.create(BuiltInRegistries.CREATIVE_MODE_TAB.key(), ResourceLocation.fromNamespaceAndPath(Showtime.MOD_ID, "item_group"));
    public static final CreativeModeTab ITEM_GROUP = FabricItemGroup.builder()
            .icon(() -> new ItemStack(ModItems.SHOWSTOPPER))
            .title(Component.translatable("itemGroup.showtime"))
            .build();


    public static void initialize() {
        Showtime.LOGGER.info("yaaay");
    }
}