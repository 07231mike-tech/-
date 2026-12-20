package com.example.bawanmod.client;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.resources.Identifier;

public class BawanEntityModel extends EntityModel<LivingEntityRenderState> {
    public static final ModelLayerLocation LAYER_LOCATION =
            new ModelLayerLocation(Identifier.fromNamespaceAndPath("bawanmod", "bawan"), "main");

    public BawanEntityModel(ModelPart root) {
        super(root);
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        root.addOrReplaceChild("filling",
                CubeListBuilder.create().texOffs(0, 24).addBox(-4.0F, 17.0F, -4.0F, 8.0F, 6.0F, 8.0F),
                PartPose.ZERO);

        root.addOrReplaceChild("skin",
                CubeListBuilder.create().texOffs(0, 0).addBox(-6.0F, 15.0F, -6.0F, 12.0F, 9.0F, 12.0F),
                PartPose.ZERO);

        return LayerDefinition.create(mesh, 64, 64);
    }
}

