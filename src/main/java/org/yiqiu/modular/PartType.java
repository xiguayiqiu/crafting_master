package org.yiqiu.modular;

/**
 * 部件类型（对应匠魂的 MaterialStatsId）。
 * 一把工具由若干槽位组成，每个槽位要求一种 PartType。
 */
public enum PartType {
    /** 头/刃：提供耐久、挖掘速度、采矿等级、攻击 */
    HEAD,
    /** 柄：对头的各项属性进行乘性修正 */
    HANDLE,
    /** 额外部件（绑定/护手）：附加少量属性 */
    EXTRA
}
