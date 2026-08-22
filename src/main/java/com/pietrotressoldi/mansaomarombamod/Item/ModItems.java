package com.pietrotressoldi.mansaomarombamod.Item;

import com.pietrotressoldi.mansaomarombamod.MansaoMarombaMod;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModItems {

    public static final Item WHISKY_SABOR_ENERGETICO = registerItem("whisky_sabor_energetico", new Item(new Item.Settings()));

    private static Item registerItem(String name, Item item){
        return Registry.register(Registries.ITEM, Identifier.of(MansaoMarombaMod.MOD_ID, name), item);
    }


    public static void registerModItems(){
        MansaoMarombaMod.LOGGER.info("Registering Mod Items for - " + MansaoMarombaMod.MOD_ID);

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FOOD_AND_DRINK).register(entries -> {
            entries.add(WHISKY_SABOR_ENERGETICO);
        });
    }



}
