package com.starfish_studios.seasons_greetings.common.item;

import com.starfish_studios.seasons_greetings.registry.SGEffects;
import com.starfish_studios.seasons_greetings.registry.SGSoundEvents;
import net.minecraft.ChatFormatting;
import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

public class HotCocoaBucketItem extends Item {

    public HotCocoaBucketItem(Properties properties) {
        super(properties);
    }

    private static final int DRINK_DURATION = 40;

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag) {
        tooltip.add(Component.translatable("effect.seasonsgreetings.cozy")
                .append(" (08:00)")
                .withStyle(ChatFormatting.BLUE));
    }

    public void removeAllNegativeEffects(LivingEntity livingEntity) {
        List<MobEffect> negativeEffects = new ArrayList<>();

        for (MobEffectInstance effectInstance : livingEntity.getActiveEffects()) {
            MobEffect effect = effectInstance.getEffect();

            if (isNegativeEffect(effect)) {
                negativeEffects.add(effect);
            }
        }

        for (MobEffect effect : negativeEffects) {
            livingEntity.removeEffect(effect);
        }
    }

    private boolean isNegativeEffect(MobEffect effect) {
        return !effect.isBeneficial();
    }





    public @NotNull ItemStack finishUsingItem(ItemStack itemStack, Level level, LivingEntity livingEntity) {
        super.finishUsingItem(itemStack, level, livingEntity);
        if (livingEntity instanceof ServerPlayer serverPlayer) {
            CriteriaTriggers.CONSUME_ITEM.trigger(serverPlayer, itemStack);
            removeAllNegativeEffects(serverPlayer);
            serverPlayer.awardStat(Stats.ITEM_USED.get(this));
            serverPlayer.addEffect(new MobEffectInstance(SGEffects.COZY, 9600, 0));
        }

        if (itemStack.isEmpty()) {
            return new ItemStack(Items.BUCKET);
        } else {
            if (livingEntity instanceof Player player) {
                if (!player.getAbilities().instabuild) {
                    itemStack.shrink(1);
                    ItemStack itemStack2 = new ItemStack(Items.BUCKET);
                    if (!player.getInventory().add(itemStack2)) {
                        player.drop(itemStack2, false);
                    }
                }
            }

            return itemStack;
        }
    }

    public int getUseDuration(ItemStack itemStack, LivingEntity livingEntity) {
        return DRINK_DURATION;
    }

    public @NotNull UseAnim getUseAnimation(ItemStack itemStack) {
        return UseAnim.DRINK;
    }

    public @NotNull SoundEvent getDrinkingSound() {
        return SGSoundEvents.DRINK;
    }

    public @NotNull SoundEvent getEatingSound() {
        return this.getDrinkingSound();
    }

    public @NotNull InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand interactionHand) {
        return ItemUtils.startUsingInstantly(level, player, interactionHand);
    }
}