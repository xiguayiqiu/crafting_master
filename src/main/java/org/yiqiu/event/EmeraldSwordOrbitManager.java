package org.yiqiu.event;

import com.mojang.math.Transformation;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Display;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix3f;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.yiqiu.item.EffectTool;
import org.yiqiu.item.ModSwords;
import org.yiqiu.mixin.DisplayAccessor;
import org.yiqiu.mixin.ItemDisplayAccessor;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 绿宝石剑护体机制，服务器端管理：
 * 按下技能键（默认左 Ctrl）时在玩家周围生成最多五把环绕旋转的绿宝石剑实体（Item Display），
 * 剑身水平摆放：剑刃朝外、剑柄朝向玩家，随环绕水平旋转；
 * 只要任意一把旋转剑触碰到敌对生物就造成伤害
 * （带短暂无敌帧），并触发绿宝石剑特性（给予玩家 2 秒随机正向效果），松开技能键即停止。
 */
public class EmeraldSwordOrbitManager {
    private static final int MAX_SWORDS = 5;
    private static final double ORBIT_RADIUS = 2.0;
    private static final double CONTACT_REACH = 1.0;  // 每把剑的接触判定范围
    private static final float SWORD_DAMAGE = 6.0f;
    private static final int INVULNERABLE_TIME = 10;  // 短暂无敌帧（0.5s）
    private static final int EFFECT_TICKS = 40;       // 2 秒正向效果
    private static final double SWORD_SCALE = 0.55;

    /** 一次护体旋转的状态。 */
    private static final class Orbit {
        final Player player;
        final List<Display.ItemDisplay> swords = new ArrayList<>();
        int angleTicks;

        Orbit(Player player) {
            this.player = player;
        }
    }

    private static final Map<java.util.UUID, Orbit> ORBITS = new HashMap<>();

    /**
     * 注册服务端 tick 监听：每 tick 维护所有正在运行的剑阵。
     */
    public static void register() {
        ServerTickEvents.END_SERVER_TICK.register(server -> tickAll());
    }

    /**
     * 开始生成护体旋转剑（由技能键“左 Ctrl”按下时触发，仅服务端调用）。
     * 会先停掉该玩家可能残留的旧剑阵，再在玩家周围创建 MAX_SWORDS 把剑。
     */
    public static void startOrbit(Player player) {
        if (player.level().isClientSide()) return;
        stopOrbit(player); // 防止重复开启：先清理旧剑阵

        ServerLevel level = (ServerLevel) player.level();
        Orbit orbit = new Orbit(player);
        // 环绕圆心 = 玩家眼睛位置稍微偏下（胸口高度），剑绕此圆心水平旋转
        Vec3 center = player.getEyePosition().add(0, -0.3, 0);

        for (int i = 0; i < MAX_SWORDS; i++) {
            Display.ItemDisplay display = EntityTypes.ITEM_DISPLAY.create(level, EntitySpawnReason.COMMAND);
            if (display == null) continue;

            // 五把剑等分圆周放置
            double angle = (Math.PI * 2.0 / MAX_SWORDS) * i;
            double x = center.x + Math.cos(angle) * ORBIT_RADIUS;
            double z = center.z + Math.sin(angle) * ORBIT_RADIUS;
            display.setPos(x, center.y, z);

            // 让实体显示绿宝石剑的模型（固定朝向，不受相机影响）
            ((ItemDisplayAccessor) display).crafting_master$setItemStack(new ItemStack(ModSwords.EMERALD_SWORD));
            ((ItemDisplayAccessor) display).crafting_master$setItemTransform(ItemDisplayContext.FIXED);
            ((DisplayAccessor) display).crafting_master$setBillboardConstraints(Display.BillboardConstraints.FIXED);

            level.addFreshEntity(display);
            orbit.swords.add(display);
        }

        ORBITS.put(player.getUUID(), orbit);
    }

    /** 停止并清理护体旋转剑。 */
    public static void stopOrbit(Player player) {
        Orbit orbit = ORBITS.remove(player.getUUID());
        if (orbit != null) {
            discard(orbit);
        }
    }

    private static void discard(Orbit orbit) {
        for (Display.ItemDisplay sword : orbit.swords) {
            if (sword != null && !sword.isRemoved()) {
                sword.discard();
            }
        }
        orbit.swords.clear();
    }

    /** 每服务端 tick 更新所有护体（旋转 + 接触伤害判定），并清理失效剑阵。 */
    private static void tickAll() {
        ORBITS.values().removeIf(orbit -> {
            Player player = orbit.player;
            // 玩家无效（死亡/换手/断开等）时回收剑实体
            if (player == null || !canKeepOrbit(player)) {
                discard(orbit);
                return true;
            }
            orbit.angleTicks++;
            updateSwords(orbit, player);
            return false;
        });
    }

    /**
     * 环绕剑阵在以下情况下需要停止：
     * 玩家死亡/被移除，或主手不再持有绿宝石剑（换手、丢弃、断开连接等）。
     * 技能按下的持续时间完全由“技能键按住期间”的服务端 start/stop 状态决定。
     */
    private static boolean canKeepOrbit(Player player) {
        if (!player.isAlive()) return false;
        if (!(player.level() instanceof ServerLevel)) return false;
        return player.getMainHandItem().is(ModSwords.EMERALD_SWORD);
    }

    /** 更新每把剑的位置与水平旋转朝向，并进行接触伤害判定。 */
    private static void updateSwords(Orbit orbit, Player player) {
        Vec3 center = player.getEyePosition().add(0, -0.3, 0);
        List<Display.ItemDisplay> swords = orbit.swords;
        int count = swords.size();

        for (int i = 0; i < count; i++) {
            Display.ItemDisplay sword = swords.get(i);
            if (sword == null || sword.isRemoved()) continue;
            if (!(sword.level() instanceof ServerLevel level)) continue;

            // 当前环绕角度：每秒约一整圈
            double angle = (Math.PI * 2.0 / count) * i
                    + ((double) orbit.angleTicks / 20.0) * 2.0;
            double x = center.x + Math.cos(angle) * ORBIT_RADIUS;
            double z = center.z + Math.sin(angle) * ORBIT_RADIUS;
            sword.setPos(x, center.y, z);

            // 水平旋转：剑刃水平朝外（径向向外）、剑柄朝向玩家，剑面朝上，形成旋转剑阵。
            // 构造旋转使模型坐标：
            //   +Y（剑刃）-> 径向向外 (cos, 0, sin)
            //   -Y（剑柄）-> 径向向内（即朝向玩家）
            //   +Z（剑面）-> 竖直向上 (0, 1, 0)
            //   +X        -> 环绕切线方向 (-sin, 0, cos)
            //（Matrix3f 9 参数构造按列排列，即依次为三个目标轴向。）
            float cos = (float) Math.cos(angle);
            float sin = (float) Math.sin(angle);
            Quaternionf rotation = new Quaternionf().setFromNormalized(new Matrix3f(
                    -sin, 0.0f, cos,    // 模型 +X -> 环绕切线方向
                    cos, 0.0f, sin,     // 模型 +Y(剑刃) -> 径向向外（剑柄朝向玩家）
                    0.0f, 1.0f, 0.0f)); // 模型 +Z(剑面) -> 竖直向上
            // 补偿贴图倾角：emerald_sword.png 里剑身本身是右倾 45° 绘制的，
            // 先绕剑面法线(+Z)旋转 +45° 把剑身掰正到竖直，再被上面的矩阵映射成径向朝外，
            // 这样从剑柄到剑刃就是一条笔直的线（rotateZ 为右乘，先作用于模型）。
            rotation.rotateZ((float) (Math.PI / 4.0));
            ((DisplayAccessor) sword).crafting_master$setTransformation(
                    new Transformation(new Vector3f(0.0f, 0.0f, 0.0f), rotation,
                            new Vector3f((float) SWORD_SCALE, (float) SWORD_SCALE, (float) SWORD_SCALE),
                            new Quaternionf()));

            damageOnContact(level, player, sword);
        }
    }

    /** 任意一把剑触碰到敌对生物就对其造成伤害并触发绿宝石剑特性。 */
    private static void damageOnContact(ServerLevel level, Player player, Entity sword) {
        AABB box = sword.getBoundingBox().inflate(CONTACT_REACH);
        for (Entity entity : level.getEntities(sword, box, e -> e instanceof LivingEntity)) {
            if (!(entity instanceof LivingEntity living)) continue;
            if (living == player) continue;
            if (living.isInvulnerable()) continue;
            if (!isHostileToPlayer(living, player)) continue;

            living.setLastHurtByPlayer(player, 0);
            boolean hurt = living.hurtServer(level, player.damageSources().playerAttack(player), SWORD_DAMAGE);
            if (hurt) {
                if (living.invulnerableTime < INVULNERABLE_TIME) {
                    living.invulnerableTime = INVULNERABLE_TIME;
                }
                // 触发绿宝石剑特性：给玩家 2 秒随机正向效果
                EffectTool.applyRandomPositiveEffect(player, EFFECT_TICKS);
            }
        }
    }

    private static boolean isHostileToPlayer(LivingEntity living, Player player) {
        if (living instanceof Player) return false;
        if (living instanceof Monster) return true;
        if (living instanceof Mob mob && mob.getTarget() == player) return true;
        return living.getLastHurtByMob() == player;
    }
}
