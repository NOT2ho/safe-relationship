package com.not2ho.saferelationship.datagen;

import com.not2ho.saferelationship.blocks.ModBlocks;
import com.not2ho.saferelationship.util.Colorizer;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlagSet;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

import java.util.Set;

public class ModBlockLootSubProvider extends BlockLootSubProvider {
    public ModBlockLootSubProvider(Set<Item> explosionResistant, FeatureFlagSet enabledFeatures) {
        super(explosionResistant, enabledFeatures);
    }

    @Override
    protected void generate() {
        Colorizer.colors.forEach(c -> dropSelf(ModBlocks.COMPRESSED_CONDOM(c)));
    }

    @Override
    protected Iterable<Block> getKnownBlocks() {
        return Colorizer.colors.stream().map(c -> ModBlocks.COMPRESSED_CONDOM(c)).toList();
    }

}
