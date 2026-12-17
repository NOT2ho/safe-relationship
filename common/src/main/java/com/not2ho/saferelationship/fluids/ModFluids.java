package com.not2ho.saferelationship.fluids;

import com.not2ho.saferelationship.Constants;
import com.not2ho.saferelationship.blocks.CompressedcondomBlock;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.Fluid;

import java.util.HashMap;
import java.util.function.Supplier;

public class ModFluids {
    public static final HashMap<String, Supplier<Fluid>> FLUID_MAP = new HashMap<>();
    public static final Supplier<Fluid> latexSupplier = LatexFluid::new;

    public static void initialize() {
    }

    static {
        FLUID_MAP.put("latex", latexSupplier);
    }
    public static Fluid LATEX() {
        return BuiltInRegistries.FLUID.get(new ResourceLocation(Constants.MOD_ID, "latex"));
    }
}
