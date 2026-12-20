package com.example.bawanmod;

import com.example.bawanmod.client.BawanEntityModel;
import com.example.bawanmod.client.BawanEntityRenderer;
import com.example.bawanmod.registry.ModEntities;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;

public class BawanModClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        EntityModelLayerRegistry.registerModelLayer(BawanEntityModel.LAYER_LOCATION, BawanEntityModel::createBodyLayer);
        EntityRendererRegistry.register(ModEntities.BAWAN, BawanEntityRenderer::new);
    }
}

