package com.not2ho.saferelationship.event;

import com.not2ho.saferelationship.Constants;
import com.not2ho.saferelationship.blocks.ModBlocks;
import com.not2ho.saferelationship.datagen.*;
import com.not2ho.saferelationship.items.ModItems;
import com.not2ho.saferelationship.util.Colorizer;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSet;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.data.event.GatherDataEvent;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.RegisterEvent;

import java.util.List;
import java.util.Set;

import static com.not2ho.saferelationship.Constants.MOD_ID;
import static com.not2ho.saferelationship.SafeRelationship.*;

@Mod.EventBusSubscriber(modid = MOD_ID, bus=Mod.EventBusSubscriber.Bus.MOD)
public class EventHandler {


    @SubscribeEvent
    public static void gatherData(GatherDataEvent event) {
        DataGenerator generator = event.getGenerator();
        PackOutput output = generator.getPackOutput();
        ExistingFileHelper existingFileHelper = event.getExistingFileHelper();
        generator.addProvider(
                event.includeClient(),
                new ModBlockStateProvider(output, MOD_ID, existingFileHelper)
        );
//        generator.addProvider(
//                event.includeClient(),
//                new ModBlockModelProvider(output, Constants.MOD_ID, existingFileHelper)
//        );
        generator.addProvider(
                event.includeClient(),
                new ModItemModelProvider(output, existingFileHelper)
        );
        generator.addProvider(
                event.includeClient(),
                new ModRecipeProvider(output)
        );
        generator.addProvider(
                event.includeClient(),
                new ModEnLanguageProvider(output, MOD_ID, "en_us")
        );
        generator.addProvider(
                event.includeClient(),
                new ModKrLanguageProvider(output, MOD_ID, "ko_kr")
        );
        generator.addProvider(
                event.includeClient(),
                new ModLootTableProvider(output, Set.of(), List.of(new LootTableProvider.SubProviderEntry(() -> new ModBlockLootSubProvider(Set.of(), FeatureFlags.DEFAULT_FLAGS), LootContextParamSets.BLOCK)))
        );
    }

    @SubscribeEvent
    public static void buildContents(BuildCreativeModeTabContentsEvent event) {

        if (event.getTabKey() == CreativeModeTabs.INGREDIENTS) {
            event.accept(ModItems.LATEX_BUCKET());
        }
        Colorizer.colors.forEach(c -> {
        if (event.getTabKey() == CreativeModeTabs.COLORED_BLOCKS) {

            event.accept(ModBlocks.COMPRESSED_CONDOM(c));
        }
            if (event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
                event.accept(ModItems.CONDOM(c));}
        });
        if (event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
            event.accept(ModItems.SCRATCHER());
        }
    }
}

