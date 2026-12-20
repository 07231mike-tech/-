package com.example.bawanmod.client;

import com.example.bawanmod.entity.BawanEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.resources.Identifier;

public class BawanEntityRenderer extends MobRenderer<BawanEntity, LivingEntityRenderState, BawanEntityModel> {
    private static final Identifier TEXTURE =
            Identifier.fromNamespaceAndPath("bawanmod", "textures/entity/bawan.png");

    public BawanEntityRenderer(EntityRendererProvider.Context context) {
        super(context, new BawanEntityModel(context.bakeLayer(BawanEntityModel.LAYER_LOCATION)), 0.5F);
    }

    @Override
    public LivingEntityRenderState createRenderState() {
        return new LivingEntityRenderState();
    }

    @Override
    public Identifier getTextureLocation(LivingEntityRenderState state) {
        return TEXTURE;
    }

    @Override
    protected RenderType getRenderType(LivingEntityRenderState state, boolean isVisible, boolean isTranslucent, boolean isGlowing) {
        return RenderTypes.entityTranslucent(TEXTURE);
    }
}
