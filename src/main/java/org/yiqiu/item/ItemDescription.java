package org.yiqiu.item;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import java.util.List;
import java.util.function.Predicate;

public class ItemDescription {
    private final String translationKey;
    private final Predicate<ItemStack> condition;
    private final String fallbackKey;
    private final ChatFormatting color;

    private ItemDescription(String translationKey, Predicate<ItemStack> condition, String fallbackKey, ChatFormatting color) {
        this.translationKey = translationKey;
        this.condition = condition;
        this.fallbackKey = fallbackKey;
        this.color = color;
    }

    public void addToTooltip(ItemStack stack, Item.TooltipContext context, TooltipDisplay display, List<Component> tooltip, TooltipFlag flag) {
        if (condition == null || condition.test(stack)) {
            tooltip.add(Component.translatable(translationKey).withStyle(color));
        } else if (fallbackKey != null) {
            tooltip.add(Component.translatable(fallbackKey).withStyle(ChatFormatting.GRAY));
        }
    }

    public static ItemDescription create(String translationKey) {
        return new ItemDescription(translationKey, null, null, ChatFormatting.DARK_PURPLE);
    }

    public static ItemDescription create(String translationKey, ChatFormatting color) {
        return new ItemDescription(translationKey, null, null, color);
    }

    public static ItemDescription conditional(String translationKey, Predicate<ItemStack> condition) {
        return new ItemDescription(translationKey, condition, null, ChatFormatting.DARK_PURPLE);
    }

    public static ItemDescription conditional(String translationKey, Predicate<ItemStack> condition, String fallbackKey) {
        return new ItemDescription(translationKey, condition, fallbackKey, ChatFormatting.DARK_PURPLE);
    }

    public static ItemDescription conditional(String translationKey, Predicate<ItemStack> condition, String fallbackKey, ChatFormatting color) {
        return new ItemDescription(translationKey, condition, fallbackKey, color);
    }

    public static void addToTooltip(ItemStack stack, Item.TooltipContext context, TooltipDisplay display, List<Component> tooltip, TooltipFlag flag, ItemDescription... descriptions) {
        for (ItemDescription desc : descriptions) {
            desc.addToTooltip(stack, context, display, tooltip, flag);
        }
    }
}