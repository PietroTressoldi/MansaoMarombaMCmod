package com.pietrotressoldi.mansaomarombamod;

import com.pietrotressoldi.mansaomarombamod.Item.ModItems;
import com.pietrotressoldi.mansaomarombamod.entity.ModEntities;
import com.pietrotressoldi.mansaomarombamod.entity.custom.ToguroEntity;
import com.pietrotressoldi.mansaomarombamod.world.gen.ModEntitySpawns;
import net.fabricmc.api.ModInitializer;

import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.util.Identifier;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class MansaoMarombaMod implements ModInitializer {
	public static final String MOD_ID = "mansaomarombamod";

	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {

		ModItems.registerModItems();
		ModEntities.registerModEntities();

		FabricDefaultAttributeRegistry.register(ModEntities.TOGURO, ToguroEntity.createToguroAttributes());

		ModEntitySpawns.addSpawns();
	}

	public static Identifier id(String path) {
		return Identifier.of(MOD_ID, path);
	}
}
