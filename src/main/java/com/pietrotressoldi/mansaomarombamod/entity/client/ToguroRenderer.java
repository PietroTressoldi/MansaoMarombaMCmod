package com.pietrotressoldi.mansaomarombamod.entity.client;

import com.pietrotressoldi.mansaomarombamod.MansaoMarombaMod;
import com.pietrotressoldi.mansaomarombamod.entity.custom.ToguroEntity;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.LivingEntityRenderer;
import net.minecraft.client.render.entity.feature.ArmorFeatureRenderer;
import net.minecraft.client.render.entity.feature.HeldItemFeatureRenderer;
import net.minecraft.client.render.entity.model.BipedEntityModel;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.util.Identifier;


public class ToguroRenderer extends LivingEntityRenderer<ToguroEntity, PlayerEntityModel<ToguroEntity>> {

    private static final Identifier TEXTURE =
            Identifier.of(MansaoMarombaMod.MOD_ID, "textures/entity/toguro.png");

    public ToguroRenderer(EntityRendererFactory.Context ctx) {
        super(ctx, new PlayerEntityModel<>(ctx.getPart(EntityModelLayers.PLAYER), false), 0.5f);

    }

    @Override
    public Identifier getTexture(ToguroEntity entity) {
        return TEXTURE;
    }
}

