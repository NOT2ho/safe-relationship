package com.not2ho.saferelationship.blocks;

import com.google.common.collect.ImmutableMap;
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
import java.util.function.Function;

public class CompressedcondomBlock extends Block {

    public String color;

    public CompressedcondomBlock(Properties properties, String _color) {
        super(properties.sound(SoundType.WOOD).destroyTime(0.5f));
        color = _color;
    }

    VoxelShape SHAPE = box(4, 0, 4, 12, 10, 12);


    @Override
    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPE;
    }


    @Override
    public String toString() {
        return "Block{" + Constants.MOD_ID + ":"  +  color + "_compressed_condom}";
    }




}
