package com.pietrotressoldi.mansaomarombamod.Item;

import net.minecraft.component.type.FoodComponent;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;

public class ModFoodComponents {

    public static final FoodComponent WHISKY_SABOR_ENERGETICO = new FoodComponent.Builder().nutrition(-1).saturationModifier(0.25f)
            .statusEffect(new StatusEffectInstance(StatusEffects.SPEED, 12000, 3), 100)
            .statusEffect(new StatusEffectInstance(StatusEffects.HASTE, 12000, 3), 100)
            .statusEffect(new StatusEffectInstance(StatusEffects.NAUSEA, 300, 2), 75)
            .build();

    public static final FoodComponent WHISKY_SABOR_JOB = new FoodComponent.Builder().nutrition(-1).saturationModifier(0.25f)
            .statusEffect(new StatusEffectInstance(StatusEffects.SPEED, 200, 2), 100)
            .statusEffect(new StatusEffectInstance(StatusEffects.REGENERATION, 12000, 2), 100)
            .statusEffect(new StatusEffectInstance(StatusEffects.HEALTH_BOOST, 12000, 2), 100)
            .statusEffect(new StatusEffectInstance(StatusEffects.NAUSEA, 300, 2), 75)
            .build();

    public static final FoodComponent WHISKY_SABOR_TIGRINHO = new FoodComponent.Builder().nutrition(-1).saturationModifier(0.25f)
            .statusEffect(new StatusEffectInstance(StatusEffects.SPEED, 12000, 2), 100)
            .statusEffect(new StatusEffectInstance(StatusEffects.LUCK, 12000, 10), 100)
            .statusEffect(new StatusEffectInstance(StatusEffects.GLOWING, 12000, 2), 100)
            .statusEffect(new StatusEffectInstance(StatusEffects.NAUSEA, 300, 2), 75)
            .build();

}
