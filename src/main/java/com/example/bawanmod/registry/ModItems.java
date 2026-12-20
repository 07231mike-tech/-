package com.example.bawanmod.registry;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SpawnEggItem;

public class ModItems {
    public static final ResourceKey<Item> BAWAN_BALL_KEY =
            ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath("bawanmod", "bawan_ball"));

    public static final Item BAWAN_BALL = Registry.register(
            BuiltInRegistries.ITEM,
            BAWAN_BALL_KEY,
            new Item(new Item.Properties()
                    .setId(BAWAN_BALL_KEY)
                    .food(new FoodProperties.Builder().nutrition(4).saturationModifier(0.4F).build()))
    );

    public static final ResourceKey<Item> BAWAN_SPAWN_EGG_KEY =
            ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath("bawanmod", "bawan_spawn_egg"));

    public static final Item BAWAN_SPAWN_EGG = Registry.register(
            BuiltInRegistries.ITEM,
            BAWAN_SPAWN_EGG_KEY,
            new SpawnEggItem(new Item.Properties()
                    .setId(BAWAN_SPAWN_EGG_KEY)
                    .spawnEgg(ModEntities.BAWAN))
    );

    public static void register() {}
}

