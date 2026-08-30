package org.yiqiu.modular;

/** 工具定义中的一个部件槽位要求。 */
public record PartRequirement(PartType partType, int weight) {
    public PartRequirement(PartType partType) {
        this(partType, 1);
    }
}
