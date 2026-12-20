package com.not2ho.saferelationship.util;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.function.Function;
import java.util.function.Supplier;

public class Colorizer {
    public static HashMap<String, Supplier<Item>> colorizeItem(String name, Supplier<Item> f, HashMap<String, Supplier<Item>> hash ) {
        colors.forEach(c -> hash.put(c + "_" + name, f));
        return hash;
    }

    public static HashMap<String, Supplier<Block>> colorizeBlock(String name, Function<String, Block> f, HashMap<String, Supplier<Block>> hash ) {
        colors.forEach(c -> hash.put(c + "_" + name, () -> f.apply(c)));
        return hash;
    }

    public static List<String> colors = Arrays.asList("black", "blue", "brown", "cyan", "gray", "green", "light_blue", "light_gray", "lime", "magenta", "orange", "pink", "purple", "red", "yellow", "white");



}
