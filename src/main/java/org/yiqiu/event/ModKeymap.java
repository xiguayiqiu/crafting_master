package org.yiqiu.event;

import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.yiqiu.Crafting_Master;

/**
 * 技能键位（左 Ctrl）总控机制。
 *
 * <p><b>工作原理（客户端 → 服务端）：</b>
 * <ul>
 *   <li>客户端在“选项 → 控制”中注册了一个名为“特殊技能”的按键，默认绑定左 Ctrl；
 *       {@code ModKeymapClient} 在每个客户端 tick 检测该键的按下/松开边沿，
 *       并通过自定义数据包 {@link SkillPacket} 把状态发给服务端。</li>
 *   <li>服务端收到 {@link SkillPacket} 后，调度到服务端主线程（server tick 线程）执行，
 *       检查玩家<b>主手</b>物品是否实现了 {@link SkillProvider} 接口。</li>
 *   <li>实现了该接口的物品即可获得“按住左 Ctrl 触发、松开停止”的特殊技能，
 *       例如绿宝石剑的环绕剑阵（{@code EmeraldGuardSword}）。</li>
 * </ul>
 *
 * <p>这样设计之后，鼠标右键就不再被技能占用，可以统一用作所有剑的格挡
 * （见 {@code SwordBlockingMixin}）。
 */
public final class ModKeymap {
    /** 技能数据包的唯一 ID：crafting_master:skill。 */
    public static final Identifier SKILL_PACKET_ID = Crafting_Master.id("skill");

    /**
     * 特殊技能接口：由具体物品类实现。
     * 服务端在玩家主手物品 instanceof 本接口时，把技能键的按下/松开分发给对应回调。
     */
    public interface SkillProvider {
        /** 按下技能键（左 Ctrl）时触发（仅服务端调用）。 */
        void onSkillActivate(Player player, Level level, ItemStack stack);

        /**
         * 松开技能键（左 Ctrl）时触发（仅服务端调用）。
         * 适合“持续型技能”：按下启动、松开停止（例如绿宝石剑剑阵）。
         */
        default void onSkillRelease(Player player, Level level, ItemStack stack) {
        }
    }

    /**
     * 客户端 → 服务端的自定义数据包（CustomPayload）。
     * 只携带一个布尔值：{@code pressed=true} 表示按下，{@code pressed=false} 表示松开。
     */
    public record SkillPacket(boolean pressed) implements CustomPacketPayload {
        /** 数据包类型标识，与两端注册的编解码器、服务端处理器一一对应。 */
        public static final CustomPacketPayload.Type<SkillPacket> TYPE =
                new CustomPacketPayload.Type<>(SKILL_PACKET_ID);

        /** 编解码器：把 record 的 boolean 字段在网络上按 1 字节序列化。 */
        public static final StreamCodec<RegistryFriendlyByteBuf, SkillPacket> CODEC =
                StreamCodec.composite(
                        ByteBufCodecs.BOOL, SkillPacket::pressed,
                        SkillPacket::new);

        @Override
        public CustomPacketPayload.Type<? extends CustomPacketPayload> type() {
            return TYPE;
        }
    }

    private ModKeymap() {
    }

    /**
     * 注册技能数据包（服务端 + 客户端都要调用）：
     * <ol>
     *   <li>在 Fabric 网络层注册数据包类型——两端必须一致注册，否则无法编解码；</li>
     *   <li>注册服务端全局接收器，收到 {@link SkillPacket} 后转发给技能处理器。</li>
     * </ol>
     */
    public static void register() {
        // 注册 play 阶段、客户端→服务端方向的数据包类型
        PayloadTypeRegistry.serverboundPlay().register(SkillPacket.TYPE, SkillPacket.CODEC);

        // 服务端接收器：Fabric 在【网络 IO 线程】上解码并回调这里
        ServerPlayNetworking.registerGlobalReceiver(SkillPacket.TYPE, (packet, context) -> {
            ServerPlayer player = context.player();
            // 涉及实体/世界的操作必须在【服务端主线程】执行，
            // 因此通过 context 拿到 MinecraftServer 并调度到主线程
            context.server().execute(() -> handleSkill(player, packet.pressed()));
        });
    }

    /**
     * 服务端主线程上的技能路由逻辑：
     * 取玩家主手物品，若它实现了 {@link SkillProvider}，则按“按下/松开”分发回调。
     */
    private static void handleSkill(ServerPlayer player, boolean pressed) {
        // 玩家已被移除或正在死亡时不再处理，避免对失效实体执行操作
        if (player.isRemoved() || player.isDeadOrDying()) return;
        ItemStack stack = player.getMainHandItem();
        // 只有主手物品具备技能接口时才触发；副手或其他物品不响应技能键
        if (stack.getItem() instanceof SkillProvider provider) {
            if (pressed) {
                provider.onSkillActivate(player, player.level(), stack);
            } else {
                provider.onSkillRelease(player, player.level(), stack);
            }
        }
    }
}