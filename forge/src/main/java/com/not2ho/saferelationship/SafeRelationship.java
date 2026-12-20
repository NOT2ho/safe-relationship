package com.not2ho.saferelationship;


import com.not2ho.saferelationship.blocks.ModBlocks;
import com.not2ho.saferelationship.effects.ModEffects;
import com.not2ho.saferelationship.event.EventHandler;
import com.not2ho.saferelationship.fluids.ModFluids;
import com.not2ho.saferelationship.items.ModItems;
import com.not2ho.saferelationship.util.Colorizer;
import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.material.Fluid;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.ForgeRegistry;

import java.util.function.Supplier;

import static net.minecraftforge.common.MinecraftForge.EVENT_BUS;


@Mod(Constants.MOD_ID)
public class SafeRelationship {

    public SafeRelationship() {




        // Use Forge to bootstrap the Common mod.
        Constants.LOG.info("Hello Forge world!");
        CommonClass.init();

        ModFluids.FLUID_MAP.forEach((s, fluidSupplier) -> registerFluid(fluidSupplier, s));
        ModBlocks.BLOCK_MAP.forEach((s, blockSupplier)-> registerBlock(blockSupplier, s));
        ModEffects.EFFECT_MAP.forEach((s, effectSupplier) -> registerEffect(effectSupplier, s));
        ModItems.ITEM_MAP.forEach((s, itemSupplier) -> registerItem(itemSupplier, s));

        var modbus = FMLJavaModLoadingContext.get().getModEventBus();

        BLOCKS.register(modbus);
        FLUIDS.register(modbus);
        EFFECTS.register(modbus);
        ITEMS.register(modbus);


//        Colorizer.colors.forEach(c -> ItemBlockRenderTypes.setRenderLayer(ModBlocks.COMPRESSED_CONDOM(c), RenderType.translucent()));


    }


    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(
            ForgeRegistries.BLOCKS,
            Constants.MOD_ID
    );
    public static final DeferredRegister<MobEffect> EFFECTS = DeferredRegister.create(
            ForgeRegistries.MOB_EFFECTS,
            Constants.MOD_ID
    );
    public static final DeferredRegister<Fluid> FLUIDS = DeferredRegister.create(
            ForgeRegistries.FLUIDS,
            Constants.MOD_ID
    );
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(
            ForgeRegistries.ITEMS,
            Constants.MOD_ID
    );



    public Supplier<Block> registerBlock(Supplier<Block> blockSupplier, String name) {
        return BLOCKS.register(name, blockSupplier);
    }

    public Supplier<MobEffect> registerEffect(Supplier<MobEffect> effectSupplier, String name) {
        return EFFECTS.register(name, effectSupplier);
    }

    public Supplier<Fluid> registerFluid(Supplier<Fluid> fluidSupplier, String name) {
        return FLUIDS.register(name, fluidSupplier);
    }
    public Supplier<Item> registerItem(Supplier<Item> itemSupplier, String name) {
        return ITEMS.register(name, itemSupplier);
    }




}