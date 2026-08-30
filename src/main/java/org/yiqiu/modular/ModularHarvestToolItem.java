package org.yiqiu.modular;

import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.tags.TagKey;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

import java.util.List;
import java.util.function.Supplier;

public class ModularHarvestToolItem extends Item {
    private final ToolStats stats;
    private final TagKey<Block> mineableTag;

    public ModularHarvestToolItem(Item.Properties properties, ToolStats stats, TagKey<Block> mineableTag) {
        super(properties);
        this.stats = stats;
        this.mineableTag = mineableTag;
    }

    @Override
    public boolean mineBlock(ItemStack stack, Level level, BlockState state, BlockPos pos, LivingEntity entityLiving) {
        if (!level.isClientSide() && state.getDestroySpeed(level, pos) != 0.0f) {
            stack.hurtAndBreak(1, entityLiving, EquipmentSlot.MAINHAND);
        }
        return true;
    }

    @Override
    public void hurtEnemy(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        Level level = attacker.level();
        if (!level.isClientSide()) {
            if (stats.causesBleeding() && stats.bleedingDuration() > 0) {
                target.addEffect(new MobEffectInstance(MobEffects.POISON, stats.bleedingDuration(), 0, false, true));
            }
            if (stats.appliesWither() && stats.witherDuration() > 0) {
                target.addEffect(new MobEffectInstance(MobEffects.WITHER, stats.witherDuration(), 0, false, true));
            }
            if (stats.appliesSlowness() && stats.slownessDuration() > 0) {
                target.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, stats.slownessDuration(), 0, false, true));
            }
        }
        super.hurtEnemy(stack, target, attacker);
    }

    @Override
    public void appendHoverText(ItemStack stack, Item.TooltipContext context, net.minecraft.world.item.component.TooltipDisplay display, java.util.function.Consumer<Component> tooltip, net.minecraft.world.item.TooltipFlag flag) {
        super.appendHoverText(stack, context, display, tooltip, flag);
        tooltip.accept(Component.translatable("item.crafting_master.modular_tool.desc").withStyle(ChatFormatting.GRAY));
        tooltip.accept(Component.literal("耐久: " + stats.durability()).withStyle(ChatFormatting.GREEN));
        tooltip.accept(Component.literal("挖掘速度: " + String.format("%.1f", stats.miningSpeed())).withStyle(ChatFormatting.BLUE));
        tooltip.accept(Component.literal("采矿等级: " + stats.harvestLevel()).withStyle(ChatFormatting.YELLOW));
        tooltip.accept(Component.literal("攻击: " + String.format("%.1f", stats.attackDamage())).withStyle(ChatFormatting.RED));
        tooltip.accept(Component.literal("攻速: " + String.format("%.2f", stats.attackSpeed())).withStyle(ChatFormatting.YELLOW));
        if (stats.healsOverTime()) tooltip.accept(Component.literal("§a大自然的恩赐: 随时间修复耐久").withStyle(ChatFormatting.GREEN));
        if (stats.appliesSlowness()) tooltip.accept(Component.literal("§f碎骨: 击中施加迟缓").withStyle(ChatFormatting.WHITE));
        if (stats.causesBleeding()) tooltip.accept(Component.literal("§b流血: 击中造成持续伤害").withStyle(ChatFormatting.AQUA));
        if (stats.appliesWither()) tooltip.accept(Component.literal("§4凋零之际: 击中施加凋零").withStyle(ChatFormatting.DARK_RED));
        if (stats.thorns()) tooltip.accept(Component.literal("§2荆棘: 反弹 " + (int)(stats.thornsDamageRatio()*100) + "% 伤害").withStyle(ChatFormatting.GREEN));
        if (stats.lightDependentDamage()) tooltip.accept(Component.literal("§d透明: 亮度相关伤害").withStyle(ChatFormatting.LIGHT_PURPLE));
        if (stats.absorbsDamage()) tooltip.accept(Component.literal("§b吸收: 承受伤害时吸收部分").withStyle(ChatFormatting.AQUA));
        if (stats.oxidizes()) tooltip.accept(Component.literal("§6腐朽: 随时间氧化").withStyle(ChatFormatting.GOLD));
        if (stats.increasedDamage()) tooltip.accept(Component.literal("§f锋利: 伤害提高").withStyle(ChatFormatting.WHITE));
    }
}