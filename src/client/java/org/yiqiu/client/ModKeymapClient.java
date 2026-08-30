package org.yiqiu.client;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import org.lwjgl.glfw.GLFW;
import org.yiqiu.Crafting_Master;
import org.yiqiu.event.ModKeymap;

/**
 * 客户端技能键位：
 * 负责注册“特殊技能”按键（默认左 Ctrl），并在每个客户端 tick 检测该键的
 * 按下/松开<b>边沿变化</b>，向服务端发送 {@link ModKeymap.SkillPacket}。
 *
 * <p>为什么用“边沿检测”而不是每 tick 持续发包：按下瞬间只发一次、松开瞬间只发一次，
 * 包量极小；服务端根据数据包里的 pressed 布尔值来启动/停止技能，且不会重复触发。
 *
 * <p>注意：左 Ctrl 同时也是原版默认的疾跑键，可在“选项 → 控制”里改绑技能键或疾跑键。
 */
public final class ModKeymapClient {
    /** 技能按键映射（注册后可在“选项 → 控制”中重新绑定）。 */
    private static KeyMapping skillKey;
    /** 上一 tick 的技能键按下状态，用于检测按下/松开的边沿。 */
    private static boolean wasDown = false;

    private ModKeymapClient() {
    }

    /** 在客户端初始化时调用：注册按键 + 挂接每 tick 的监听。 */
    public static void register() {
        // 用 Fabric 的 KeyMappingHelper 注册按键：
        // 默认绑定左 Ctrl（GLFW_KEY_LEFT_CONTROL），显示在“合成大师”分类下。
        skillKey = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.crafting_master.skill",
                InputConstants.Type.KEYSYM,
                GLFW.GLFW_KEY_LEFT_CONTROL,
                KeyMapping.Category.register(Crafting_Master.id("keys"))));

        // 每个客户端 tick 结束后检测一次按键状态
        ClientTickEvents.END_CLIENT_TICK.register(ModKeymapClient::tick);
    }

    /**
     * 每 tick 的按键状态检测：
     * 与上一 tick 的 wasDown 比较，只有状态发生变化（按下或松开）时才发送数据包。
     */
    private static void tick(Minecraft minecraft) {
        // 打开界面（聊天/菜单等）或未进入存档时不处理；
        // 同时把 wasDown 重置为 false，避免下次回到游戏时把“仍按着的键”误判成新按下
        if (minecraft.gui.screen() != null || minecraft.gui.overlay() != null || minecraft.player == null) {
            wasDown = false;
            return;
        }
        boolean down = skillKey.isDown();
        // 检测到“按下”或“松开”的边沿变化
        if (down != wasDown) {
            wasDown = down;
            // 确认当前处于 play 阶段、双方已交换网络握手信息后才发送
            if (ClientPlayNetworking.canSend(ModKeymap.SkillPacket.TYPE)) {
                ClientPlayNetworking.send(new ModKeymap.SkillPacket(down));
            }
        }
    }
}