package com.pietrotressoldi.mansaomarombamod;

import com.pietrotressoldi.mansaomarombamod.entity.ModEntities;
import com.pietrotressoldi.mansaomarombamod.entity.client.ToguroRenderer;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.render.entity.EntityRenderer;

public class MansaoMarombaModClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {

        EntityRendererRegistry.register(ModEntities.TOGURO, ToguroRenderer::new);
    }
}
