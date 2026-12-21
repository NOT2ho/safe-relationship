package com.not2ho.saferelationship.items;

import com.not2ho.saferelationship.Constants;
import com.not2ho.saferelationship.effects.ModEffects;
import com.not2ho.saferelationship.effects.SafetyMobEffect;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.ComponentContents;
import net.minecraft.network.chat.Style;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;


import javax.annotation.Nullable;
import java.lang.constant.Constable;
import java.util.List;

public class CondomItem extends Item {


    public CondomItem(Properties properties) {
        super(properties);
    }


    @Override
    public InteractionResult interactLivingEntity(ItemStack stack, Player player, LivingEntity target, InteractionHand usedHand) {

        if (target instanceof Animal) {
            Animal animal = (Animal) target;
            if (animal.isBaby()) {
                return InteractionResult.PASS;
            }
            else {
                makeSafe(animal);
                stack.shrink(1);
                return InteractionResult.CONSUME;
            }

        }
        return InteractionResult.PASS;
    }

    public void makeSafe(Animal target) {
        boolean b = target.addEffect(new MobEffectInstance(ModEffects.SAFETY(), 600, 1));
        Constants.LOG.info(String.valueOf(b));
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltipComponents, TooltipFlag isAdvanced) {
        tooltipComponents.add(Component.translatable("tooltip.condom.condom").withStyle(ChatFormatting.RED).withStyle(ChatFormatting.ITALIC));
        super.appendHoverText(stack, level, tooltipComponents, isAdvanced);
    }

}
