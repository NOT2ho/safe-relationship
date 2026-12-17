package com.not2ho.saferelationship.datagen;

import com.not2ho.saferelationship.Constants;
import com.not2ho.saferelationship.util.Colorizer;
import net.minecraft.data.PackOutput;
import net.minecraftforge.client.model.generators.BlockModelProvider;
import net.minecraftforge.common.data.ExistingFileHelper;

public class ModBlockModelProvider extends BlockModelProvider {
    public ModBlockModelProvider(PackOutput output, String modid, ExistingFileHelper existingFileHelper) {
        super(output, modid, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        Constants.LOG.info("Registering Models");
        Colorizer.colors.forEach(c -> {
//            withExistingParent(c + "_compressed_condom", modLoc("block/" + c + "_compressed_condom"));
//            withExistingParent(c + "_compressed_condom", modLoc("block/compressed_condom")).texture("1", "block/"+c+"_compressed_condom");
        });
    }
}
