package org.yiqiu.item;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.buffer.ByteBuf;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.boss.enderdragon.EnderDragon;
import net.minecraft.world.entity.boss.wither.WitherBoss;
import net.minecraft.world.entity.monster.Creeper;
import net.minecraft.world.entity.monster.ElderGuardian;
import net.minecraft.world.entity.monster.Phantom;
import net.minecraft.world.entity.monster.Ravager;
import net.minecraft.world.entity.monster.skeleton.WitherSkeleton;
import net.minecraft.world.entity.monster.illager.Evoker;
import net.minecraft.world.entity.monster.illager.Pillager;
import net.minecraft.world.entity.monster.illager.Vindicator;
import net.minecraft.world.entity.monster.warden.Warden;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.tags.ItemTags;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class ExperienceUpgrade {
    public static final int MAX_LEVEL = 5;
    public static final int[] XP_REQUIREMENTS = {0, 1000, 1000, 1500, 3500, 7500};

    /**
     * 永久效果：武器/工具在升级时随机的效果。
     * 效果只在首次升级时随机一次并固定，但强度会随物品等级 1-5 提升。
     * 「不毁」只在满级奖励池中出现（见 randomBonusEffect）。
     */
    public enum PermanentEffect {
        // 近战武器专用
        SHARPNESS("sharpness", "锋利", "增加攻击伤害", Enchantments.SHARPNESS),
        SMITE("smite", "亡灵杀手", "对亡灵生物额外伤害", Enchantments.SMITE),
        BANE_OF_ARTHROPODS("bane_of_arthropods", "节肢杀手", "对节肢动物额外伤害", Enchantments.BANE_OF_ARTHROPODS),
        KNOCKBACK("knockback", "击退", "增加击退距离", Enchantments.KNOCKBACK),
        FIRE_ASPECT("fire_aspect", "火焰附加", "攻击点燃目标", Enchantments.FIRE_ASPECT),
        LOOTING("looting", "掠夺", "增加掉落数量", Enchantments.LOOTING),
        SWEEPING("sweeping_edge", "横扫", "扩大横扫攻击范围", Enchantments.SWEEPING_EDGE),

        // 工具专用
        EFFICIENCY("efficiency", "效率", "增加挖掘速度", Enchantments.EFFICIENCY),
        SILK_TOUCH("silk_touch", "精准采集", "原样采集方块", Enchantments.SILK_TOUCH),
        FORTUNE("fortune", "时运", "增加掉落数量", Enchantments.FORTUNE),

        // 通用
        UNBREAKING("unbreaking", "不毁", "永不损坏", Enchantments.UNBREAKING),
        MENDING("mending", "经验修补", "经验值修复耐久", Enchantments.MENDING);

        public final String id;
        public final String name;
        public final String description;
        public final ResourceKey<Enchantment> enchantmentKey;

        PermanentEffect(String id, String name, String description, ResourceKey<Enchantment> enchantmentKey) {
            this.id = id;
            this.name = name;
            this.description = description;
            this.enchantmentKey = enchantmentKey;
        }

        public static PermanentEffect fromId(String id) {
            if (id == null) return null;
            for (PermanentEffect effect : values()) {
                if (effect.id.equals(id)) return effect;
            }
            return null;
        }
    }

    /**
     * 记录武器/工具的升级数据。
     * @param xp            当前经验
     * @param level         当前等级 (0-5)
     * @param currentEffect 固定的永久效果（1-5级随等级强度提升）
     * @param unbreaking    是否通过满级奖励获得「不毁」（只可能为 true 时表示永不损坏）
     * @param weapon        是否武器分类（true=武器池，false=工具池）；由 ModTools 自动写入
     */
    public record ExperienceData(int xp, int level, PermanentEffect currentEffect, boolean unbreaking, boolean weapon) {
        public static final Codec<ExperienceData> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            Codec.INT.fieldOf("xp").forGetter(ExperienceData::xp),
            Codec.INT.fieldOf("level").forGetter(ExperienceData::level),
            Codec.STRING.fieldOf("currentEffect").orElse("").forGetter(d -> d.currentEffect == null ? "" : d.currentEffect.id),
            Codec.BOOL.optionalFieldOf("unbreaking", false).forGetter(ExperienceData::unbreaking),
            Codec.BOOL.optionalFieldOf("weapon", false).forGetter(ExperienceData::weapon)
        ).apply(instance, (xp, level, effectId, ub, wp) -> new ExperienceData(xp, level, PermanentEffect.fromId(effectId), ub, wp)));
        public static final StreamCodec<ByteBuf, ExperienceData> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.INT,
            ExperienceData::xp,
            ByteBufCodecs.INT,
            ExperienceData::level,
            ByteBufCodecs.STRING_UTF8,
            d -> d.currentEffect == null ? "" : d.currentEffect.id,
            ByteBufCodecs.BOOL,
            ExperienceData::unbreaking,
            ByteBufCodecs.BOOL,
            ExperienceData::weapon,
            (xp, level, effectId, ub, wp) -> new ExperienceData(xp, level, PermanentEffect.fromId(effectId), ub, wp)
        );

        /** 工具分类的空数据。 */
        public static ExperienceData empty() {
            return new ExperienceData(0, 0, null, false, false);
        }

        /** 按分类创建空数据（weapon=true 为武器，false 为工具）。 */
        public static ExperienceData empty(boolean weapon) {
            return new ExperienceData(0, 0, null, false, weapon);
        }

        public int getTotalXpRequired() {
            int total = 0;
            for (int i = 1; i <= level; i++) {
                total += XP_REQUIREMENTS[i];
            }
            return total;
        }

        public int getXpForNextLevel() {
            if (level >= MAX_LEVEL) return 0;
            return XP_REQUIREMENTS[level + 1];
        }

        public boolean canLevelUp() {
            return level < MAX_LEVEL && xp >= XP_REQUIREMENTS[level + 1];
        }

        public ExperienceData addXp(int amount) {
            int newXp = xp + amount;
            int newLevel = level;
            while (newLevel < MAX_LEVEL && newXp >= XP_REQUIREMENTS[newLevel + 1]) {
                newXp -= XP_REQUIREMENTS[newLevel + 1];
                newLevel++;
            }
            return new ExperienceData(newXp, newLevel, currentEffect, unbreaking, weapon);
        }

        /** 在首次升级时固定一个随机效果（之后不再更换）。 */
        public ExperienceData rollEffect(PermanentEffect effect) {
            if (currentEffect != null) return this;
            return new ExperienceData(xp, level, effect, unbreaking, weapon);
        }

        /** 标记是否已通过满级奖励获得「不毁」。 */
        public ExperienceData setUnbreaking(boolean value) {
            return new ExperienceData(xp, level, currentEffect, value, weapon);
        }
    }
private static final Random RANDOM = new Random();

    // 近战武器效果池（所有武器效果）
    private static final List<PermanentEffect> WEAPON_POOL = List.of(
        PermanentEffect.SHARPNESS,
        PermanentEffect.SMITE,
        PermanentEffect.BANE_OF_ARTHROPODS,
        PermanentEffect.KNOCKBACK,
        PermanentEffect.FIRE_ASPECT,
        PermanentEffect.LOOTING,
        PermanentEffect.SWEEPING
    );

    // 工具效果池（所有工具效果）
    private static final List<PermanentEffect> TOOL_POOL = List.of(
        PermanentEffect.EFFICIENCY,
        PermanentEffect.SILK_TOUCH,
        PermanentEffect.FORTUNE
    );

/** 判断是否属于可升级的武器/工具。
     * 凡是拥有 EXPERIENCE_DATA 组件的物品（所有 ModTools 注册的工具/武器）都自动可升级，
     * 也包括原版武器/工具（剑/矛/斧/镐/铲/锄）。 */
    public static boolean isLevelable(ItemStack stack) {
        if (stack.isEmpty()) return false;
        if (stack.has(ModDataComponents.EXPERIENCE_DATA)) return true;
        return stack.is(ItemTags.SWORDS)
            || stack.is(ItemTags.SPEARS)
            || stack.is(ItemTags.AXES)
            || stack.is(ItemTags.PICKAXES)
            || stack.is(ItemTags.SHOVELS)
            || stack.is(ItemTags.HOES);
    }

    /** 武器（剑/矛/武器标记）归入武器池，工具归入工具池。 */
    private static List<PermanentEffect> categoryPool(ItemStack stack) {
        return isWeapon(stack) ? WEAPON_POOL : TOOL_POOL;
    }

    private static boolean isWeapon(ItemStack stack) {
        if (stack.is(ItemTags.SWORDS) || stack.is(ItemTags.SPEARS)) return true;
        ExperienceData data = stack.get(ModDataComponents.EXPERIENCE_DATA);
        return data != null && data.weapon();
    }

    public static int getKillXp(LivingEntity target) {
        if (target instanceof EnderDragon) return 2000;
        if (target instanceof WitherBoss) return 1500;
        if (target instanceof Warden) return 1000;
        if (target instanceof Evoker || target instanceof Ravager || target instanceof Vindicator)
            return 7 + RANDOM.nextInt(6);
        if (target instanceof Pillager) return 9;
        if (target instanceof Creeper creeper && creeper.isPowered()) return 12;
        if (target instanceof ElderGuardian) return 8;
        if (target instanceof Phantom) return 13;
        if (target instanceof WitherSkeleton) return 7;
        return 1 + RANDOM.nextInt(6);
    }

    public static void onEntityKilled(ItemStack stack, LivingEntity target, Player attacker) {
        if (target instanceof Player) return;
        if (target.getType().builtInRegistryHolder().key().identifier().toString().contains("armor_stand")) return;

        addExperience(stack, getKillXp(target), attacker, attacker.level());
    }

    public static void onBlockBroken(ItemStack stack, BlockState state, Level level, Player player) {
        if (level.isClientSide()) return;
        addExperience(stack, 1 + RANDOM.nextInt(3), player, level);
    }

    public static void onFarmlandTilled(ItemStack stack, Level level, Player player) {
        if (level.isClientSide()) return;
        addExperience(stack, 1, player, level);
    }

    /**
     * 核心：增加经验并处理升级。
     * 首次升级（机制A）：随机一个永久效果并固定，强度随等级 1-5 提升。
     * 满级（机制B）：100% 额外随机一个对应分类的附魔（如附魔书直接给予），
     *             只有此机制才会出现「不毁」，使武器/工具永不损坏。
     */
private static void addExperience(ItemStack stack, int amount, Player player, Level level) {
        // 确保 EXPERIENCE_DATA 组件存在并正确初始化
        // 如果组件缺失，根据物品类型自动添加（防止经验收集失败）
        if (!stack.has(ModDataComponents.EXPERIENCE_DATA)) {
            // 检查是否为可升级的武器/工具类型（矛专门排除，不收集经验）
            boolean isSpear = stack.is(ItemTags.SPEARS);
            boolean isUsable = stack.is(ItemTags.SWORDS)
                || isSpear
                || stack.is(ItemTags.AXES)
                || stack.is(ItemTags.PICKAXES)
                || stack.is(ItemTags.SHOVELS)
                || stack.is(ItemTags.HOES);
            // 对于矛，直接返回不收集经验（满足“矛不支持升级系统”的需求）
            if (isSpear) return;
            if (!isUsable) return; // 非可升级物品，直接返回

            // 根据物品类型设置 weapon 标志：剑/矛为武器(true)，工具为(false)
            // 这里は矛的処理をスキップしているため、仅 SWORDS 判定
            boolean isWeapon = stack.is(ItemTags.SWORDS);
            stack.set(ModDataComponents.EXPERIENCE_DATA, ExperienceData.empty(isWeapon));
        } else if (stack.is(ItemTags.SPEARS)) {
            // 矛已有 EXPERIENCE_DATA 组件，也不收集经验（保持系统不激活）
            return;
        }

        // 重新获取（或刚刚设置的）经验数据
        ExperienceData data = stack.get(ModDataComponents.EXPERIENCE_DATA);
        // 增加经验值
        ExperienceData newData = data.addXp(amount);

        if (newData.level > data.level) {
            // ---- 机制A：永久效果（首次随机并固定，随等级提升）----
            boolean firstEffect = newData.currentEffect == null;
            if (firstEffect) {
                newData = newData.rollEffect(randomFixedEffect(stack, level));
            }
            applyEnchantment(stack, newData.currentEffect, newData.level, level);

            // ---- 机制B：满级奖励（100% 随机一个对应分类附魔）----
            if (newData.level >= MAX_LEVEL) {
                PermanentEffect bonus = randomBonusEffect(stack, level);
                applyEnchantment(stack, bonus, MAX_LEVEL, level);
                if (bonus == PermanentEffect.UNBREAKING) {
                    newData = newData.setUnbreaking(true);
                }
                player.sendSystemMessage(
                    Component.translatable("experience_upgrade.bonus_enchant", newData.level, bonus.name)
                        .withStyle(net.minecraft.ChatFormatting.DARK_PURPLE));
            }

            // 升级提示
            PermanentEffect effect = newData.currentEffect;
            net.minecraft.network.chat.MutableComponent msg = (effect == null)
                ? Component.translatable("experience_upgrade.levelup_no_effect", newData.level)
                : Component.translatable("experience_upgrade.levelup", newData.level, effect.name, newData.level);
            player.sendSystemMessage(msg.withStyle(net.minecraft.ChatFormatting.GOLD));
        }

        // 保存经验数据到物品堆
        stack.set(ModDataComponents.EXPERIENCE_DATA, newData);
        org.yiqiu.config.UpgradeConfig.saveStack(stack);
    }

    /** 机制A：固定永久效果池 = 对应分类效果 + 经验修补（不含「不毁」）。 */
    private static PermanentEffect randomFixedEffect(ItemStack stack, Level level) {
        List<PermanentEffect> pool = new ArrayList<>(categoryPool(stack));
        pool.add(PermanentEffect.MENDING);
        return pool.get(RANDOM.nextInt(pool.size()));
    }

    /** 机制B：满级奖励池 = 对应分类效果 + 「不毁」（仅满级可获得不毁）。 */
    private static PermanentEffect randomBonusEffect(ItemStack stack, Level level) {
        List<PermanentEffect> pool = new ArrayList<>(categoryPool(stack));
        pool.add(PermanentEffect.UNBREAKING);
        return pool.get(RANDOM.nextInt(pool.size()));
    }

    /** 施加永久效果对应的附魔，强度为物品当前等级（不超过该附魔的自然满级）。 */
    private static void applyEnchantment(ItemStack stack, PermanentEffect effect, int level, Level world) {
        if (effect == null) return;
        Registry<Enchantment> registry = world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT);
        Holder<Enchantment> holder = registry.getOrThrow(effect.enchantmentKey);
        int strength = Math.max(1, Math.min(level, holder.value().getMaxLevel()));
        stack.enchant(holder, strength);
    }
/** 追加升级信息到 tooltip（用于 Item.appendHoverText 注入/自定义物品）。 */
    public static void appendTooltip(ItemStack stack, java.util.function.Consumer<Component> tooltip) {
        if (!isLevelable(stack)) return;

        if (stack.is(ItemTags.SPEARS)) {
            tooltip.accept(Component.translatable("experience_upgrade.spear_disabled")
                .withStyle(net.minecraft.ChatFormatting.GRAY));
            return;
        }

        ExperienceData data = stack.get(ModDataComponents.EXPERIENCE_DATA);
        if (data == null) data = ExperienceData.empty();

        // 等级和经验显示
        if (data.level >= MAX_LEVEL) {
            tooltip.accept(Component.translatable("experience_upgrade.max_level")
                .withStyle(net.minecraft.ChatFormatting.GOLD));
        } else {
            tooltip.accept(Component.translatable("experience_upgrade.level", data.level)
                .withStyle(net.minecraft.ChatFormatting.GOLD));
            tooltip.accept(Component.translatable("experience_upgrade.xp", data.xp, data.getXpForNextLevel())
                .withStyle(net.minecraft.ChatFormatting.GRAY));
        }

        if (data.currentEffect != null) {
            tooltip.accept(Component.translatable("experience_upgrade.current_effect",
                data.currentEffect.name, data.level)
                .withStyle(net.minecraft.ChatFormatting.LIGHT_PURPLE));
        }

        if (data.unbreaking) {
            tooltip.accept(Component.translatable("experience_upgrade.unbreaking")
                .withStyle(net.minecraft.ChatFormatting.RED));
        }
    }

    public static PermanentEffect getCurrentEffect(ItemStack stack) {
        if (!stack.has(ModDataComponents.EXPERIENCE_DATA)) return null;
        return stack.get(ModDataComponents.EXPERIENCE_DATA).currentEffect();
    }

    public static int getLevel(ItemStack stack) {
        if (!stack.has(ModDataComponents.EXPERIENCE_DATA)) return 0;
        return stack.get(ModDataComponents.EXPERIENCE_DATA).level();
    }

    /** 是否拥有「不毁」（满级奖励），用于永不损坏处理。 */
    public static boolean hasUnbreaking(ItemStack stack) {
        if (!stack.has(ModDataComponents.EXPERIENCE_DATA)) return false;
        return stack.get(ModDataComponents.EXPERIENCE_DATA).unbreaking();
    }

    public static boolean hasUpgradeData(ItemStack stack) {
        return stack.has(ModDataComponents.EXPERIENCE_DATA);
    }
}