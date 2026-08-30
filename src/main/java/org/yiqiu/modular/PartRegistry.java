package org.yiqiu.modular;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.yiqiu.item.Moditem;

import java.util.HashMap;
import java.util.Map;

/**
 * 部件注册表（抽象）：声明「哪些已有物品对应哪种部件、使用什么材料」。
 * 这里只维护数据与映射模型，不负责把部件做成可合成的物品，也不包含拼装逻辑。
 */
public final class PartRegistry {
    private static final Map<Item, PartBinding> KNOWN = new HashMap<>();

    private PartRegistry() {}

    public static void registerPart(Item item, PartType type, String materialId) {
        KNOWN.put(item, new PartBinding(type, materialId));
    }

    public static boolean isPart(ItemStack stack) {
        return !stack.isEmpty() && KNOWN.containsKey(stack.getItem());
    }

    public static PartType getPartType(ItemStack stack) {
        PartBinding b = KNOWN.get(stack.getItem());
        return b != null ? b.type() : null;
    }

    public static String getMaterial(ItemStack stack) {
        PartBinding b = KNOWN.get(stack.getItem());
        return b != null ? b.materialId() : null;
    }

    /** 把现有按材料分的手柄物品登记为 HANDLE 部件（抽象映射示例）。 */
    public static void init() {
        MaterialRegistry.init();
        if (!KNOWN.isEmpty()) return;
        registerPart(Moditem.WOODEN_HANDLE,    PartType.HANDLE, "wood");
        registerPart(Moditem.BONE_HANDLE,      PartType.HANDLE, "bone");
        registerPart(Moditem.GOLDEN_HANDLE,    PartType.HANDLE, "gold");
        registerPart(Moditem.DIAMOND_HANDLE,   PartType.HANDLE, "diamond");
        registerPart(Moditem.COBBLESTONE_HANDLE, PartType.HANDLE, "cobblestone");
        registerPart(Moditem.FLINT_HANDLE,     PartType.HANDLE, "flint");
        registerPart(Moditem.COPPER_HANDLE,    PartType.HANDLE, "copper");
        registerPart(Moditem.IRON_HANDLE,      PartType.HANDLE, "iron");
    }

    private record PartBinding(PartType type, String materialId) {}
}
