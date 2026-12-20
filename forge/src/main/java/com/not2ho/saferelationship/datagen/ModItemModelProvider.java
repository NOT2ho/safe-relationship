package com.not2ho.saferelationship.datagen;

import com.not2ho.saferelationship.Constants;
import com.not2ho.saferelationship.items.ModItems;
import com.not2ho.saferelationship.util.Colorizer;
import net.minecraft.data.PackOutput;
import net.minecraftforge.client.model.generators.ItemModelProvider;
import net.minecraftforge.common.data.ExistingFileHelper;

public class ModItemModelProvider extends ItemModelProvider {
    public ModItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, Constants.MOD_ID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        Constants.LOG.info("Registering Models");
        Colorizer.colors.forEach(c -> {
            singleTexture(c + "_condom", mcLoc("item/generated"), "layer0" ,  modLoc("item/" + c + "_condom"));
//            withExistingParent(c + "_compressed_condom", modLoc("item/" + c + "_compressed_condom"));
            withExistingParent(c + "_compressed_condom", modLoc("item/condom")).texture("0", "block/"+c+"_compressed_condom").texture("particle", "block/"+c+"_compressed_condom");
        });

    }


}