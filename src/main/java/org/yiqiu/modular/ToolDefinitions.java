package org.yiqiu.modular;

import net.minecraft.tags.BlockTags;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 模块化工具「抽象定义」层：声明有哪些工具、由哪些部件槽位组成、属于武器还是采集工具。
 * 本阶段仅作为数据模型/框架存在，不把部件或工具注册为游戏内物品，也不注册拼装配方。
 */
public final class ToolDefinitions {
    private static final Map<String, ToolDefinition> BY_ID = new HashMap<>();

    public static ToolDefinition MODULAR_SWORD;
    public static ToolDefinition MODULAR_PICKAXE;
    public static ToolDefinition MODULAR_AXE;
    public static ToolDefinition MODULAR_SHOVEL;
    public static ToolDefinition MODULAR_HOE;

    private ToolDefinitions() {}

    public static ToolDefinition get(String id) {
        return BY_ID.get(id);
    }

    public static void initialize() {
        // 模块化剑：1 刃(HEAD) + 1 柄(HANDLE) + 1 宽护手(EXTRA)
        MODULAR_SWORD = new ToolDefinition("crafting_master:modular_sword",
                List.of(new PartRequirement(PartType.HEAD), new PartRequirement(PartType.HANDLE), new PartRequirement(PartType.EXTRA)),
                ToolDefinition.ToolKind.SWORD, -2.4f, null);
        BY_ID.put(MODULAR_SWORD.getId(), MODULAR_SWORD);

        // 模块化镐：1 头(HEAD) + 1 柄(HANDLE) + 1 绑定(EXTRA)
        MODULAR_PICKAXE = new ToolDefinition("crafting_master:modular_pickaxe",
                List.of(new PartRequirement(PartType.HEAD), new PartRequirement(PartType.HANDLE), new PartRequirement(PartType.EXTRA)),
                ToolDefinition.ToolKind.HARVEST, -2.8f, BlockTags.MINEABLE_WITH_PICKAXE);
        BY_ID.put(MODULAR_PICKAXE.getId(), MODULAR_PICKAXE);

        // 模块化斧
        MODULAR_AXE = new ToolDefinition("crafting_master:modular_axe",
                List.of(new PartRequirement(PartType.HEAD), new PartRequirement(PartType.HANDLE), new PartRequirement(PartType.EXTRA)),
                ToolDefinition.ToolKind.HARVEST, -3.0f, BlockTags.MINEABLE_WITH_AXE);
        BY_ID.put(MODULAR_AXE.getId(), MODULAR_AXE);

        // 模块化铲
        MODULAR_SHOVEL = new ToolDefinition("crafting_master:modular_shovel",
                List.of(new PartRequirement(PartType.HEAD), new PartRequirement(PartType.HANDLE), new PartRequirement(PartType.EXTRA)),
                ToolDefinition.ToolKind.HARVEST, -2.8f, BlockTags.MINEABLE_WITH_SHOVEL);
        BY_ID.put(MODULAR_SHOVEL.getId(), MODULAR_SHOVEL);

        // 模块化锄
        MODULAR_HOE = new ToolDefinition("crafting_master:modular_hoe",
                List.of(new PartRequirement(PartType.HEAD), new PartRequirement(PartType.HANDLE), new PartRequirement(PartType.EXTRA)),
                ToolDefinition.ToolKind.HARVEST, -2.8f, BlockTags.MINEABLE_WITH_HOE);
        BY_ID.put(MODULAR_HOE.getId(), MODULAR_HOE);
    }
}
