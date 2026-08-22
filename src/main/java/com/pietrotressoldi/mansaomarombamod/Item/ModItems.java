package com.pietrotressoldi.mansaomarombamod.Item;

import com.pietrotressoldi.mansaomarombamod.Item.custom.EnergeticoItem;
import com.pietrotressoldi.mansaomarombamod.MansaoMarombaMod;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.component.type.FoodComponent;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModItems {

    public static final Item WHISKY_SABOR_ENERGETICO = registerItem(
            "whisky_sabor_energetico",
            new EnergeticoItem(new Item.Settings().food(ModFoodComponents.WHISKY_SABOR_ENERGETICO)));

    public static final Item WHISKY_SABOR_JOB = registerItem(
            "whisky_sabor_job",
            new EnergeticoItem(new Item.Settings().food(ModFoodComponents.WHISKY_SABOR_JOB)));

    public static final Item WHISKY_SABOR_TIGRINHO = registerItem(
            "whisky_sabor_tigrinho",
            new EnergeticoItem(new Item.Settings().food(ModFoodComponents.WHISKY_SABOR_TIGRINHO)));


    private static Item registerItem(String name, Item item){
        return Registry.register(Registries.ITEM, Identifier.of(MansaoMarombaMod.MOD_ID, name), item);
    }


    public static void registerModItems(){
        MansaoMarombaMod.LOGGER.info("Registering Mod Items for - " + MansaoMarombaMod.MOD_ID);

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FOOD_AND_DRINK).register(entries -> {
            entries.add(WHISKY_SABOR_ENERGETICO);
            entries.add(WHISKY_SABOR_JOB);
            entries.add(WHISKY_SABOR_TIGRINHO);
        });
    }



}
