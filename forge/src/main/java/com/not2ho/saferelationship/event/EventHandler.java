package com.not2ho.saferelationship.event;

import com.not2ho.saferelationship.Constants;
import com.not2ho.saferelationship.blocks.ModBlocks;
import com.not2ho.saferelationship.datagen.ModBlockModelProvider;
import com.not2ho.saferelationship.datagen.ModBlockStateProvider;
import com.not2ho.saferelationship.datagen.ModItemModelProvider;
import com.not2ho.saferelationship.datagen.ModRecipeProvider;
import com.not2ho.saferelationship.items.ModItems;
import com.not2ho.saferelationship.util.Colorizer;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.data.event.GatherDataEvent;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.RegisterEvent;

import static com.not2ho.saferelationship.SafeRelationship.*;

@Mod.EventBusSubscriber(modid = Constants.MOD_ID, bus=Mod.EventBusSubscriber.Bus.MOD)
public class EventHandler {


    @SubscribeEvent
    public static void gatherData(GatherDataEvent event) {
        DataGenerator generator = event.getGenerator();
        PackOutput output = generator.getPackOutput();
        ExistingFileHelper existingFileHelper = event.getExistingFileHelper();
        generator.addProvider(
                event.includeClient(),
                new ModBlockStateProvider(output, Constants.MOD_ID, existingFileHelper)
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

