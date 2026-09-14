package com.not2ho.saferelationship;

import com.not2ho.saferelationship.effects.ModEffects;
import com.not2ho.saferelationship.items.CondomItem;
import com.not2ho.saferelationship.items.ModItems;
import net.fabricmc.api.ModInitializer;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.item.Item;

public class SafeRelationship implements ModInitializer {
    
    @Override
    public void onInitialize() {
        
        // This method is invoked by the Fabric mod loader when it is ready
        // to load your mod. You can access Fabric and Common code in this
        // project.

        // Use Fabric to bootstrap the Common mod.
        Constants.LOG.info("Hello Fabric world!");
        CommonClass.init();
        ModItems.initialize();
        ModEffects.initialize();

        ModEffects.EFFECT_MAP.forEach((s, effectSupplier) -> registerEffect(effectSupplier.get(), s));
        ModItems.ITEM_MAP.forEach((s, itemSupplier) -> registerItem(itemSupplier.get(), s));

        Constants.LOG.info(String.valueOf(ModItems.ITEM_MAP.size()));
        Constants.LOG.info(String.valueOf(ModEffects.EFFECT_MAP.size()));
    }



    public static void registerItem(Item item, String id) {
        // Create the identifier for the item.
        ResourceLocation itemID = new ResourceLocation(Constants.MOD_ID, id);

        // Register the item.
        Registry.register(BuiltInRegistries.ITEM, itemID, item);
        Constants.LOG.info("registered");
        // Return the registered item!
    }

    public static void registerEffect(MobEffect effect, String id) {
        // Create the identifier for the item.
        ResourceLocation effectID = new ResourceLocation(Constants.MOD_ID, id);

        // Register the item.
        Registry.register(BuiltInRegistries.MOB_EFFECT, effectID, effect);
        Constants.LOG.info("registered");
        // Return the registered item!
    }


}

