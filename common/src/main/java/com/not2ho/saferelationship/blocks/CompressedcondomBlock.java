package com.not2ho.saferelationship.blocks;

import com.not2ho.saferelationship.Constants;
import net.minecraft.world.level.block.Block;

public class CompressedcondomBlock extends Block {

    public String color;

    public CompressedcondomBlock(Properties properties, String _color) {
        super(properties.noCollission());
        color = _color;
    }

    @Override
    public String toString() {
        return "Block{" + Constants.MOD_ID + ":"  +  color + "_compressed_condom}";
    }

}
