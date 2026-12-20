package com.example.bawanmod.registry;

import com.example.bawanmod.entity.BawanEntity;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;

public class ModEntities {
    public static final ResourceKey<EntityType<?>> BAWAN_KEY =
            ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath("bawanmod", "bawan"));

    public static final EntityType<BawanEntity> BAWAN = Registry.register(
            BuiltInRegistries.ENTITY_TYPE,
            BAWAN_KEY,
            EntityType.Builder.of(BawanEntity::new, MobCategory.CREATURE)
                    .sized(0.75F, 0.56F)
                    .build(BAWAN_KEY)
    );

    public static void register() {}
}

