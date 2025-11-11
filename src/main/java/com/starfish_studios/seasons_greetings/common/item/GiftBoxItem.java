package com.starfish_studios.seasons_greetings.common.item;

import net.minecraft.ChatFormatting;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.*;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class GiftBoxItem extends BlockItem {
    public GiftBoxItem(Block block, Properties properties) {
        super(block, properties);
    }

    @Override
    public boolean canFitInsideContainerItems() {
        return false;
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag) {
        CompoundTag tag = stack.getTag();
        if (tag != null && tag.contains("BowColor")) {
            DyeColor bowColor = DyeColor.byId(tag.getByte("BowColor"));
            tooltip.add(Component.translatable("color.minecraft." + bowColor.getName())
                    .withStyle(ChatFormatting.GRAY)
                    .append(" ")
                    .append(Component.translatable("tooltip.seasons_greetings.bow")));
        }
        tooltip.add(Component.translatable("item.dyeable").withStyle(ChatFormatting.DARK_GRAY).withStyle(ChatFormatting.ITALIC));
    }
}
