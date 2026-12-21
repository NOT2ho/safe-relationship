package com.not2ho.saferelationship.datagen;

import com.not2ho.saferelationship.blocks.ModBlocks;
import com.not2ho.saferelationship.effects.ModEffects;
import com.not2ho.saferelationship.items.ModItems;
import com.not2ho.saferelationship.util.Colorizer;
import net.minecraft.data.PackOutput;
import net.minecraftforge.common.data.LanguageProvider;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.text.WordUtils;

public class ModEnLanguageProvider extends LanguageProvider {
    public ModEnLanguageProvider(PackOutput output, String modid, String locale) {
        super(output, modid, locale);
    }

    @Override
    protected void addTranslations() {
        Colorizer.colors.forEach(c -> {
                    this.addBlock(() -> ModBlocks.COMPRESSED_CONDOM(c), WordUtils.capitalize(c.replace('_', ' ') + " Compressed Condom"));
                    this.addItem(() -> ModItems.CONDOM(c), WordUtils.capitalize(c.replace('_', ' ') +  " Condom"));
                });
                this.addItem(() -> ModItems.LATEX_BUCKET(), "Latex Bucket");
                this.addItem(() ->  ModItems.SCRATCHER(),  "Scratcher");
                this.addEffect(() -> ModEffects.SAFETY(), "Safety");
                this.add("fluid_type.condom.latex", "latex");
                this.add("tooltip.condom.condom", """
                Use this to animal who does not want babies.
                Non-recyclable.""");
                this.add("tooltip.condom.scratcher", """
                    Hold this item in your main hand and empty bucket in your offhand.
                    Right click any log then you will get something good..""");
    }
}
