package org.yiqiu.item;

import com.mojang.serialization.Codec;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;

public class ModDataComponents {
    public static final DataComponentType<ExperienceUpgrade.ExperienceData> EXPERIENCE_DATA = DataComponentType.<ExperienceUpgrade.ExperienceData>builder()
        .persistent(ExperienceUpgrade.ExperienceData.CODEC)
        .networkSynchronized(ExperienceUpgrade.ExperienceData.STREAM_CODEC)
        .build();

    public static final DataComponentType<String> UPGRADE_UUID = DataComponentType.<String>builder()
        .persistent(Codec.STRING)
        .networkSynchronized(ByteBufCodecs.STRING_UTF8)
        .build();

    // 部件绑定的材料 id（如 "iron"），用于通用部件物品
    public static final DataComponentType<String> PART_MATERIAL = DataComponentType.<String>builder()
        .persistent(Codec.STRING)
        .networkSynchronized(ByteBufCodecs.STRING_UTF8)
        .build();

    // 模块化工具各部件的材料 id 列表（逗号分隔，顺序对应 ToolDefinition 的部件顺序）
    public static final DataComponentType<String> TOOL_MATERIALS = DataComponentType.<String>builder()
        .persistent(Codec.STRING)
        .networkSynchronized(ByteBufCodecs.STRING_UTF8)
        .build();

    public static void register() {
    }
}