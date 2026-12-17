package com.not2ho.saferelationship.datagen;

import com.not2ho.saferelationship.Constants;
import com.not2ho.saferelationship.blocks.CompressedcondomBlock;
import com.not2ho.saferelationship.blocks.ModBlocks;
import com.not2ho.saferelationship.util.Colorizer;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraftforge.client.model.generators.BlockModelBuilder;
import net.minecraftforge.client.model.generators.BlockStateProvider;
import net.minecraftforge.client.model.generators.ModelBuilder;
import net.minecraftforge.client.model.generators.ModelFile;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.fml.common.Mod;

public class ModBlockStateProvider extends BlockStateProvider {
    public ModBlockStateProvider(PackOutput output, String modid, ExistingFileHelper exFileHelper) {
        super(output, modid, exFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {
        Colorizer.colors.forEach(c -> {

//                this.itemModels().getBuilder(
////                    new ResourceLocation(Constants.MOD_ID, c + "_compressed_condom").getPath()
////                ).parent(models().getExistingFile(modLoc("block/" + c + "_compressed_condom")));
        System.out.println(c);
        System.out.println(modLoc("block/compressed_condom"));
            simpleBlock(
                    ModBlocks.COMPRESSED_CONDOM(c),
                    models().withExistingParent(c + "_compressed_condom", modLoc("block/compressed_condom")).texture("0", "block/"+c+"_compressed_condom").texture("particle", "block/"+c+"_compressed_condom")
            );
        });
    }
}
