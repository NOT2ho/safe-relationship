package com.not2ho.saferelationship.items;

import com.not2ho.saferelationship.Constants;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.context.UseOnContext;

public class scratcherItem extends Item {

    public scratcherItem(Properties properties) {
        super(properties);
    }

    public InteractionResult useOn(UseOnContext context) {
        if (context.getPlayer().getOffhandItem().getItem() == Items.BUCKET && context.getLevel().getBlockState(context.getClickedPos()).is(BlockTags.LOGS)) {
            context.getPlayer().setItemSlot(EquipmentSlot.OFFHAND, new ItemStack(ModItems.LATEX_BUCKET()));
        }
        return InteractionResult.PASS;
    }
}
