package com.example.bawanmod;

import com.example.bawanmod.entity.BawanEntity;
import com.example.bawanmod.registry.ModEntities;
import com.example.bawanmod.registry.ModItems;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.world.item.CreativeModeTabs;

public class BawanMod implements ModInitializer {
    @Override
    public void onInitialize() {
        ModEntities.register();
        ModItems.register();
        FabricDefaultAttributeRegistry.register(ModEntities.BAWAN, BawanEntity.createAttributes());

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.FOOD_AND_DRINKS).register(entries -> {
            entries.accept(ModItems.BAWAN_BALL);
            entries.accept(ModItems.BAWAN_SPAWN_EGG);
        });
    }
}

