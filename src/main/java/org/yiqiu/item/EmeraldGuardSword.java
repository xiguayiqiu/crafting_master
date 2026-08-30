package org.yiqiu.item;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.level.Level;
import org.yiqiu.event.EmeraldSwordOrbitManager;
import org.yiqiu.event.ModKeymap;

import java.util.List;

/**
 * 绿宝石剑（基础）：
 * <p>
 * <b>技能触发（左 Ctrl）</b>：实现了 {@link ModKeymap.SkillProvider}，由技能键触发——
 * 按下后在玩家周围生成最多五把绿宝石剑水平环绕旋转，敌对生物靠近会受到伤害并触发
 * 绿宝石剑特性（给予玩家 2 秒随机正向效果），松开技能键即停止。
 * <p>
 * <b>右键格挡</b>：与其他所有剑一样，右键用于格挡（减少 25% 伤害），
 * 由 {@code SwordBlockingMixin}/{@code SwordDamageBlockingMixin} 统一提供，
 * 因此本类不再覆写 {@code use} 相关方法。
 * <p>
 * 该类继承自 {@link EffectTool}，保留了攻击命中敌人时的随机效果/火焰/缓慢等被动能力。
 */
public class EmeraldGuardSword extends EffectTool implements ModKeymap.SkillProvider {

    /**
     * 构造方法，调用父类 EffectTool 的构造方法。
     *
     * @param material         工具材料（决定基础属性如耐久、挖掘等级等）
     * @param damage           基础攻击伤害加成
     * @param attackSpeed      攻击速度
     * @param properties       物品属性（如最大堆叠数、创造模式标签等）
     * @param effectType       效果类型（来自父类，用于定义随机增益效果的类型）
     * @param descriptions     物品描述列表（用于显示在物品提示中）
     * @param fireDuration     火焰附加持续时间（继承自父类）
     * @param slownessDuration 缓慢效果持续时间（继承自父类）
     */
    public EmeraldGuardSword(ToolMaterial material, int damage, float attackSpeed, Properties properties,
                             EffectType effectType, List<ItemDescription> descriptions, int fireDuration, int slownessDuration) {
        super(material, damage, attackSpeed, properties, effectType, descriptions, fireDuration, slownessDuration);
    }

    /** 按下技能键（左 Ctrl）：启动环绕剑阵（仅服务端生效）。 */
    @Override
    public void onSkillActivate(Player player, Level level, ItemStack stack) {
        // 服务端才创建实体；客户端不参与剑阵逻辑
        if (level.isClientSide()) return;
        EmeraldSwordOrbitManager.startOrbit(player);
    }

    /** 松开技能键（左 Ctrl）：停止并清理环绕剑阵（仅服务端生效）。 */
    @Override
    public void onSkillRelease(Player player, Level level, ItemStack stack) {
        if (level.isClientSide()) return;
        EmeraldSwordOrbitManager.stopOrbit(player);
    }
}