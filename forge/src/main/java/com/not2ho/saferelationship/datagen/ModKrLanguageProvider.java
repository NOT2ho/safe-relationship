package com.not2ho.saferelationship.datagen;

import com.not2ho.saferelationship.blocks.ModBlocks;
import com.not2ho.saferelationship.items.ModItems;
import com.not2ho.saferelationship.util.Colorizer;
import net.minecraft.data.PackOutput;
import net.minecraftforge.common.data.LanguageProvider;
import org.apache.commons.lang3.StringUtils;

import java.util.Arrays;
import java.util.List;

public class ModKrLanguageProvider extends LanguageProvider {
    public ModKrLanguageProvider(PackOutput output, String modid, String locale) {
        super(output, modid, locale);
    }

    @Override
    protected void addTranslations() {
        for(int i = 0; i< colors.size(); i++) {

            var c = Colorizer.colors.get(i);
            var s = colors.get(i);

                this.addBlock(() -> ModBlocks.COMPRESSED_CONDOM(c), s+ " 압축된 콘돔");
                this.addItem(() -> ModItems.CONDOM(c), s +  " 콘돔");
    }
        this.addItem(() -> ModItems.LATEX_BUCKET(), "라텍스 양동이");
        this.addItem(() ->  ModItems.SCRATCHER(),  "긁개");
        this.add("fluid_type.condom.latex", "라텍스");

    }
    public static List<String> colors = Arrays.asList("검은색", "파란색", "갈색", "청록색", "회색", "초록색", "하늘색", "회백색", "연두색", "자홍색", "주황색", "분홍색", "보라색", "빨간색", "노란색", "하얀색");
    }
