package com.not2ho.saferelationship.mixin;

import com.not2ho.saferelationship.Constants;
import com.not2ho.saferelationship.effects.ModEffects;
import com.not2ho.saferelationship.effects.SafetyMobEffect;
import net.minecraft.client.Minecraft;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import javax.annotation.Nullable;

@Mixin(Animal.class)
public abstract class MixinAnimal extends AgeableMob {

    protected MixinAnimal(EntityType<? extends AgeableMob> entityType, Level level) {
        super(entityType, level);
    }

    @Shadow
    public abstract void finalizeSpawnChildFromBreeding(ServerLevel level, Animal animal, @Nullable AgeableMob baby);

    @Inject(method ="spawnChildFromBreeding", at= @At("HEAD"), cancellable = true)
    public void onSpawnChildFromBreeding(ServerLevel level, Animal mate, CallbackInfo ci) {
        if (mate.hasEffect(ModEffects.SAFETY()) || this.hasEffect(ModEffects.SAFETY())) {
            Constants.LOG.info("baby prevented!");
            this.finalizeSpawnChildFromBreeding(level, mate, null);
            mate.removeEffect(ModEffects.SAFETY());
            this.removeEffect(ModEffects.SAFETY());
            ci.cancel();
        }
        else {
            this.getActiveEffects().forEach(mei -> {
                Constants.LOG.info(String.valueOf(MobEffect.getId(mei.getEffect())));
            });

        }
    }

}