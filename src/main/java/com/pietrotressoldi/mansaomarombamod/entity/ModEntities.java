package com.pietrotressoldi.mansaomarombamod.entity;

import com.pietrotressoldi.mansaomarombamod.MansaoMarombaMod;
import com.pietrotressoldi.mansaomarombamod.entity.custom.ToguroEntity;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModEntities {


    public static final EntityType<ToguroEntity> TOGURO = Registry.register(Registries.ENTITY_TYPE,
            Identifier.of(MansaoMarombaMod.MOD_ID, "toguro"),
            EntityType.Builder.create(ToguroEntity::new, SpawnGroup.MISC)
                    .dimensions(0.6f, 1.95f) // igual dimensões de player
                    .build("toguro"));


    public static void registerModEntities() {
        MansaoMarombaMod.LOGGER.info("Registering Mod Entities for " + MansaoMarombaMod.MOD_ID);
   }
}
