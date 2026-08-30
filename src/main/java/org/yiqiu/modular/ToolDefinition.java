package org.yiqiu.modular;

import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

import java.util.List;

/**
 * 一把模块化工具的定义：由哪些部件槽位组成、属于武器还是采集工具、基础攻速，
 * 以及（采集工具）对应的「可被该工具开采」方块标签。仿匠魂 ToolDefinition，但精简为本地描述。
 */
public class ToolDefinition {
    private final String id;
    private final List<PartRequirement> parts;
    private final ToolKind kind;
    private final float baseAttackSpeed;
    private final TagKey<Block> mineableTag;
    private Item resultItem;

    public ToolDefinition(String id, List<PartRequirement> parts, ToolKind kind, float baseAttackSpeed, TagKey<Block> mineableTag) {
        this.id = id;
        this.parts = parts;
        this.kind = kind;
        this.baseAttackSpeed = baseAttackSpeed;
        this.mineableTag = mineableTag;
    }

    public String getId() { return id; }
    public List<PartRequirement> getParts() { return parts; }
    public ToolKind getKind() { return kind; }
    public float getBaseAttackSpeed() { return baseAttackSpeed; }
    public TagKey<Block> getMineableTag() { return mineableTag; }
    public Item getResultItem() { return resultItem; }
    public void setResultItem(Item item) { this.resultItem = item; }

    public enum ToolKind { SWORD, HARVEST }
}
