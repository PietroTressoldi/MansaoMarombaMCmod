package com.pietrotressoldi.mansaomarombamod.world.gen;

import com.pietrotressoldi.mansaomarombamod.entity.ModEntities;
import com.pietrotressoldi.mansaomarombamod.entity.custom.ToguroEntity;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.minecraft.entity.SpawnLocationTypes;
import net.minecraft.entity.SpawnRestriction;
import net.minecraft.world.Heightmap;

public class ModEntitySpawns {

    public static void addSpawns(){

        SpawnRestriction.register(
                ModEntities.TOGURO,
                SpawnLocationTypes.ON_GROUND,
                Heightmap.Type.MOTION_BLOCKING_NO_LEAVES,
                ToguroEntity::canSpawn
        );
    }
}
