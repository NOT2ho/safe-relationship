package com.not2ho.saferelationship.blocks;

import com.not2ho.saferelationship.Constants;
import com.not2ho.saferelationship.util.Colorizer;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;

import java.util.HashMap;
import java.util.function.Function;
import java.util.function.Supplier;

public class ModBlocks {

    public static final HashMap<String, Supplier<Block>> BLOCK_MAP = new HashMap<>();
    public static final Function<String, Block> compressedcondomSupplier = (color) -> new CompressedcondomBlock(BlockBehaviour.Properties.of(), color);


    public static void initialize() {
    }

    static {
        Colorizer.colorizeBlock("compressed_condom", compressedcondomSupplier, BLOCK_MAP);
    }

    public static Block COMPRESSED_CONDOM(String color) {
        return BuiltInRegistries.BLOCK.get(new ResourceLocation(Constants.MOD_ID, color + "_compressed_condom"));
    }

}

