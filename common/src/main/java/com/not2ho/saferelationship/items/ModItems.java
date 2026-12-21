package com.not2ho.saferelationship.items;



import com.not2ho.saferelationship.Constants;
import com.not2ho.saferelationship.blocks.CompressedcondomBlock;
import com.not2ho.saferelationship.blocks.ModBlocks;
import com.not2ho.saferelationship.fluids.ModFluids;
import com.not2ho.saferelationship.util.Colorizer;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.state.BlockBehaviour;

import java.util.HashMap;
import java.util.function.Supplier;

import static com.not2ho.saferelationship.blocks.ModBlocks.BLOCK_MAP;


public class ModItems {
    public static final HashMap<String, Supplier<Item>> ITEM_MAP = new HashMap<>();
    public static final Supplier<Item> condomSupplier = () -> new CondomItem(new Item.Properties());
    public static final Supplier<Item> latexbucketSupplier = () -> new BucketItem(ModFluids.LATEX(), new Item.Properties().craftRemainder(Items.BUCKET));
    public static final Supplier<Item> scratcherSupplier = () -> new scratcherItem(new Item.Properties());

    public static void initialize() {
    }

    static {
        Colorizer.colorizeItem("condom", condomSupplier, ITEM_MAP);
        ITEM_MAP.put("latex_bucket", latexbucketSupplier);
        ITEM_MAP.put("scratcher", scratcherSupplier);
        Colorizer.colors.forEach(c -> ITEM_MAP.put(c + "_compressed_condom", () -> new BlockItem(ModBlocks.COMPRESSED_CONDOM(c), new Item.Properties())));


    }

    public static Item CONDOM(String color) {
        return BuiltInRegistries.ITEM.get(new ResourceLocation(Constants.MOD_ID, color + "_condom"));
    }

    public static Item LATEX_BUCKET() {
        return BuiltInRegistries.ITEM.get(new ResourceLocation(Constants.MOD_ID, "latex_bucket"));
    }

    public static Item SCRATCHER() {
        return BuiltInRegistries.ITEM.get(new ResourceLocation(Constants.MOD_ID, "scratcher"));
    }


    public static Item COMPRESSED_CONDOM(String color) {
        return BuiltInRegistries.ITEM.get(new ResourceLocation(Constants.MOD_ID, color + "_compressed_condom"));
    }
}
