package com.not2ho.saferelationship.blocks;

import com.not2ho.saferelationship.Constants;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.HalfTransparentBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

import javax.swing.text.html.BlockView;

public class CompressedcondomBlock extends Block {

    public String color;

    public CompressedcondomBlock(Properties properties, String _color) {
        super(properties.sound(SoundType.WOOD).destroyTime(40).noCollission());
        color = _color;
    }


//    @Override
//    public VoxelShape getShape(BlockGetter level, BlockPos pos) {
//        return Block.box(4, 0, 4, 12, 8, 12);
//    }
//

    @Override
    public String toString() {
        return "Block{" + Constants.MOD_ID + ":"  +  color + "_compressed_condom}";
    }



}
