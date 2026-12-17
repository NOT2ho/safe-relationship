package com.not2ho.saferelationship.effects;

import com.not2ho.saferelationship.Constants;
import com.not2ho.saferelationship.items.CondomItem;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.Item;

import java.util.HashMap;
import java.util.function.Supplier;

public class ModEffects {

    public static final HashMap<String, Supplier<MobEffect>> EFFECT_MAP =new HashMap<>();
    public static final Supplier<MobEffect> safetySupplier = SafetyMobEffect::new;

    static {
        EFFECT_MAP.put("safety", safetySupplier);
    }

    public static MobEffect SAFETY  () {
        return BuiltInRegistries.MOB_EFFECT.get(new ResourceLocation(Constants.MOD_ID, "safety"));
    }

    public static void initialize() {
    }


}


