package com.not2ho.saferelationship;

import com.not2ho.saferelationship.blocks.ModBlocks;
import com.not2ho.saferelationship.effects.ModEffects;
import com.not2ho.saferelationship.fluids.ModFluids;
import com.not2ho.saferelationship.items.ModItems;
import com.not2ho.saferelationship.util.Colorizer;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.material.Fluid;

public class SafeRelationship implements ModInitializer {
    
    @Override
    public void onInitialize() {
        
        // This method is invoked by the Fabric mod loader when it is ready
        // to load your mod. You can access Fabric and Common code in this
        // project.

        // Use Fabric to bootstrap the Common mod.
        Constants.LOG.info("Welcome to the Fabric world!");

        CommonClass.init();

        ModFluids.initialize();
        ModEffects.initialize();
        ModBlocks.initialize();
        ModItems.initialize();


        ModFluids.FLUID_MAP.forEach((s, fluidSupplier) -> registerFluid(fluidSupplier.get(), s));
        ModBlocks.BLOCK_MAP.forEach((s, blockSupplier)-> registerBlock(blockSupplier.get(), s));
        ModEffects.EFFECT_MAP.forEach((s, effectSupplier) -> registerEffect(effectSupplier.get(), s));
        ModItems.ITEM_MAP.forEach((s, itemSupplier) -> registerItem(itemSupplier.get(), s));

        Constants.LOG.info(String.valueOf(ModItems.ITEM_MAP.size()));

        Constants.LOG.info(String.valueOf(ModEffects.EFFECT_MAP.size()));
        Constants.LOG.info(String.valueOf(ModFluids.FLUID_MAP.size()));
        Constants.LOG.info(String.valueOf(ModBlocks.BLOCK_MAP.size()));

        Colorizer.colors.forEach(c -> ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.COLORED_BLOCKS).register(content -> {
            content.accept(ModItems.COMPRESSED_CONDOM(c));
        }));
        Colorizer.colors.forEach(c -> ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.TOOLS_AND_UTILITIES).register(content -> {
            content.accept(ModItems.CONDOM(c));
        }));
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.TOOLS_AND_UTILITIES).register(content -> {
            content.accept(ModItems.SCRATCHER());
        });
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.INGREDIENTS).register(content -> {
            content.accept(ModItems.LATEX_BUCKET());
        });

        Colorizer.colors.forEach(c -> BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.COMPRESSED_CONDOM(c), RenderType.translucent() ));

    }



    public static void registerItem(Item item, String id) {
        // Create the identifier for the item.
        ResourceLocation itemID = new ResourceLocation(Constants.MOD_ID, id);

        // Register the item.
        Registry.register(BuiltInRegistries.ITEM, itemID, item);
        Constants.LOG.info(itemID + " item registered");
        // Return the registered item!
    }

    public static void registerEffect(MobEffect effect, String id) {
        ResourceLocation effectID = new ResourceLocation(Constants.MOD_ID, id);

        Registry.register(BuiltInRegistries.MOB_EFFECT, effectID, effect);
        Constants.LOG.info(effectID + " effect registered");
    }

    public static void registerFluid(Fluid fluid, String id) {
        ResourceLocation fluidID = new ResourceLocation(Constants.MOD_ID, id);

        Registry.register(BuiltInRegistries.FLUID, fluidID, fluid);
        Constants.LOG.info(fluidID + " fluid registered");
    }

    public static void registerBlock(Block block, String id) {
        ResourceLocation blockID = new ResourceLocation(Constants.MOD_ID, id);
        Registry.register(BuiltInRegistries.BLOCK, blockID, block);
        Constants.LOG.info(blockID + " block registered");
    }
}
