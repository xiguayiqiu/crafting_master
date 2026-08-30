package org.yiqiu.item;

import net.minecraft.world.item.Item;
import static org.yiqiu.item.Moditem.EMERALD_MATERIAL;

public class ModAxes {
    public static final Item EMERALD_AXE = ModTools.registerAxe(
            "emerald_axe",
            EMERALD_MATERIAL,
            3.5f,
            -3.0f
    );

    public static void initialize() {
    }
}