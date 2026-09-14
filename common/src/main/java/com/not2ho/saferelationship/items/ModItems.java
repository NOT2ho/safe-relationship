package com.not2ho.saferelationship.items;



import com.mojang.datafixers.types.Func;
import com.not2ho.saferelationship.Constants;
import com.not2ho.saferelationship.util.Colorizer;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.function.Function;
import java.util.function.Supplier;


public class ModItems {
    public static final HashMap<String, Supplier<Item>> ITEM_MAP = new HashMap<>();
    public static final Supplier<Item> condomSupplier = () -> new CondomItem(new Item.Properties());


    public static void initialize() {
    }

    static {
        Colorizer.colorize("condom", condomSupplier, ITEM_MAP);
    }

    public static Item CONDOM(String color) {
        return BuiltInRegistries.ITEM.get(new ResourceLocation(Constants.MOD_ID, color + "_condom"));
    }


}
