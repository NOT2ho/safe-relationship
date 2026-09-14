package com.not2ho.saferelationship.util;

import com.google.gson.JsonObject;
import com.not2ho.saferelationship.Constants;
import net.minecraft.client.model.Model;
import net.minecraft.data.models.model.ModelLocationUtils;
import net.minecraft.data.models.model.ModelTemplate;
import net.minecraft.data.models.model.TextureMapping;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;
import java.util.function.Supplier;

public class Colorizer {
    public static HashMap<String, Supplier<Item>> colorize(String name, Supplier<Item> f, HashMap<String, Supplier<Item>> hash ) {
        colors.forEach(c -> hash.put(c + "_" + name, f));
        return hash;
    }

    public static List<String> colors = Arrays.asList("red", "white", "light_gray", "gray", "black", "brown", "red", "orange", "yellow", "lime", "green", "cyan", "light_blue", "blue", "purple", "magenta", "pink");



}
