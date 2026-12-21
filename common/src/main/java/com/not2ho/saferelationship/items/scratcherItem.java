package com.not2ho.saferelationship.items;

import com.not2ho.saferelationship.Constants;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;

import javax.annotation.Nullable;
import java.util.List;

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

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltipComponents, TooltipFlag isAdvanced) {
        tooltipComponents.add(Component.translatable("tooltip.condom.scratcher").withStyle(ChatFormatting.RED));
        super.appendHoverText(stack, level, tooltipComponents, isAdvanced);
    }

}
