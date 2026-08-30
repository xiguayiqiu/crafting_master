# 自定义工具材质与工具添加指南

本文档基于 `ModTools.java` 工具类，说明如何为模组添加新的工具材质及对应的工具（剑、镐、斧、铲、锄、矛等）。

---

## 核心流程（3 步）

### 1. 定义修复材料标签
每种材质需要一个物品标签，用于铁砧修复判定：

```java
public static final TagKey<Item> YOUR_MATERIAL_REPAIR = ModTools.createItemTag(MOD_ID, "repairs_your_material");
```

需在 `data/<modid>/tags/item/repairs_your_material.json` 中声明修复物品：
```json
{
  "values": ["minecraft:your_repair_item"]
}
```

### 2. 创建工具材质
使用 `ModTools.createMaterial()`：

```java
public static final ToolMaterial YOUR_MATERIAL = ModTools.createMaterial(
    "diamond",    // 等级名：决定无效方块标签
    600,          // 耐久度
    8.0f,         // 挖掘速度
    3.5f,         // 攻击伤害加成（加到基础伤害上）
    10,           // 附魔值
    YOUR_MATERIAL_REPAIR
);
```

**等级名对应的无效方块标签**：

| 等级名 | 无效方块标签 |
|--------|-------------|
| `wood` | `minecraft:incorrect_for_wooden_tool` |
| `stone` | `minecraft:incorrect_for_stone_tool` |
| `copper` | `minecraft:incorrect_for_copper_tool` |
| `iron` | `minecraft:incorrect_for_iron_tool` |
| `gold` | `minecraft:incorrect_for_gold_tool` |
| `diamond` | `minecraft:incorrect_for_diamond_tool` |
| `netherite` | `minecraft:incorrect_for_netherite_tool` |

### 3. 注册工具
按需调用对应方法：

```java
// 剑
public static final Item YOUR_SWORD = ModTools.registerSword("your_sword", YOUR_MATERIAL, damage, attackSpeed);

// 镐子
public static final Item YOUR_PICKAXE = ModTools.registerPickaxe("your_pickaxe", YOUR_MATERIAL, damage, attackSpeed);

// 斧头
public static final Item YOUR_AXE = ModTools.registerAxe("your_axe", YOUR_MATERIAL, damage, attackSpeed);

// 铲子
public static final Item YOUR_SHOVEL = ModTools.registerShovel("your_shovel", YOUR_MATERIAL, damage, attackSpeed);

// 锄头
public static final Item YOUR_HOE = ModTools.registerHoe("your_hoe", YOUR_MATERIAL, damage, attackSpeed);

// 矛
public static final Item YOUR_SPEAR = ModTools.registerSpear("your_spear", YOUR_MATERIAL, ...);
```

---

## 参数计算公式

### 伤害参数
```java
// 实际伤害 = damage参数 + material.attackDamageBonus()
// 因此：damage参数 = 目标伤害 - material.attackDamageBonus()
```

### 攻击速度参数
```java
// 基础攻击速度 = 4.0
// 最终攻速 = 4.0 + attackSpeed参数
// 因此：attackSpeed参数 = 目标攻速 - 4.0
```

### 常见数值对照表

| 目标伤害 | 材质加成 | damage参数 |
|---------|---------|-----------|
| 7.5 | 3.5 | 4.0f |
| 6.0 | 2.0 | 4.0f |
| 9.0 | 4.0 | 5.0f |

| 目标攻速 | attackSpeed参数 |
|---------|----------------|
| 1.6 (剑标准) | -2.4f |
| 1.5 | -2.5f |
| 1.2 (斧头) | -2.8f |
| 1.0 (重型) | -3.0f |

---

## 必需的资源文件（每个工具 3 个文件）

```
src/main/resources/assets/<modid>/
├── models/item/your_tool.json          # 模型定义
├── items/your_tool.json                # 1.21+ 物品引用（必需！）
└── textures/item/your_tool.png         # 16x16 贴图
```

### models/item/your_tool.json
```json
{
  "parent": "minecraft:item/handheld",
  "textures": { "layer0": "<modid>:item/your_tool" }
}
```

### items/your_tool.json（1.21+ 新格式，必须有！）
```json
{
  "model": { "type": "minecraft:model", "model": "<modid>:item/your_tool" }
}
```

> **注意**：1.21+ 版本必须在 `items/` 目录下创建同名 json，否则模型不生效。

---

## 语言文件

`src/main/resources/assets/<modid>/lang/en_us.json` + `zh_cn.json`：
```json
{
  "item.<modid>.your_tool": "Your Tool"
}
```

---

## 加入创造模式标签

在 `ModCreativeTabs.java` 的 `displayItems` 中添加：
```java
.displayItems((params, output) -> {
    output.accept(Moditem.YOUR_SWORD);
    output.accept(Moditem.YOUR_PICKAXE);
    output.accept(Moditem.YOUR_AXE);
    output.accept(Moditem.YOUR_SHOVEL);
    output.accept(Moditem.YOUR_HOE);
})
```

---

## 完整示例：添加“绿宝石工具套装”

### Moditem.java
```java
public class Moditem {
    // 修复标签
    public static final TagKey<Item> EMERALD_TOOLS_REPAIR = ModTools.createItemTag(MOD_ID, "repairs_emerald_tools");

    // 材质
    public static final ToolMaterial EMERALD = ModTools.createMaterial(
        "diamond", 600, 8.0f, 3.5f, 10, EMERALD_TOOLS_REPAIR
    );

    // 工具注册
    public static final Item EMERALD_SWORD = ModTools.registerSword(
        "emerald_sword", EMERALD, 4.0f, -2.5f   // 伤害7.5，攻速1.5
    );
    public static final Item EMERALD_PICKAXE = ModTools.registerPickaxe(
        "emerald_pickaxe", EMERALD, 4.0f, -2.8f // 伤害7.5，攻速1.2
    );
    public static final Item EMERALD_AXE = ModTools.registerAxe(
        "emerald_axe", EMERALD, 6.0f, -3.0f     // 伤害9.5，攻速1.0
    );
    public static final Item EMERALD_SHOVEL = ModTools.registerShovel(
        "emerald_shovel", EMERALD, 3.0f, -3.0f  // 伤害6.5，攻速1.0
    );
    public static final Item EMERALD_HOE = ModTools.registerHoe(
        "emerald_hoe", EMERALD, 0.0f, -3.0f     // 锄头通常不加伤害
    );

    public static void initialize() {}
}
```

### data/crafting_master/tags/item/repairs_emerald_tools.json
```json
{
  "values": ["minecraft:emerald"]
}
```

### 资源文件（每个工具重复）
- `models/item/emerald_sword.json` / `items/emerald_sword.json` / `textures/item/emerald_sword.png`
- `models/item/emerald_pickaxe.json` / `items/emerald_pickaxe.json` / `textures/item/emerald_pickaxe.png`
- ... 以此类推

### 语言文件
```json
"item.crafting_master.emerald_sword": "Emerald Sword",
"item.crafting_master.emerald_pickaxe": "Emerald Pickaxe",
"item.crafting_master.emerald_axe": "Emerald Axe",
"item.crafting_master.emerald_shovel": "Emerald Shovel",
"item.crafting_master.emerald_hoe": "Emerald Hoe"
```

---

## 进阶：自定义无效方块标签

如果材质等级不在预设列表，可用 `registerTool()` 手动指定：

```java
// 自定义挖掘标签
TagKey<Block> customBlocks = ModTools.createBlockTag("minecraft", "incorrect_for_diamond_tool");

Item customTool = ModTools.registerTool(
    "custom_tool", MATERIAL, customBlocks, damage, attackSpeed
);
```

---

## ModTools 方法速查表

| 方法 | 说明 |
|------|------|
| `createMaterial(tier, durability, speed, attackBonus, enchant, repairTag)` | 创建材质 |
| `registerSword(name, mat, damage, speed)` | 注册剑 |
| `registerPickaxe(name, mat, damage, speed)` | 注册镐 |
| `registerAxe(name, mat, damage, speed)` | 注册斧 |
| `registerShovel(name, mat, damage, speed)` | 注册铲 |
| `registerHoe(name, mat, damage, speed)` | 注册锄 |
| `registerSpear(name, mat, ...)` | 注册矛（10参数） |
| `registerTool(name, mat, blocks, damage, speed, 1.0f)` | 通用工具 |
| `registerItem(name, properties)` | 普通物品 |
| `createItemTag(ns, path)` | 创建物品标签 |
| `createBlockTag(ns, path)` | 创建方块标签 |

---

## 常见问题

**Q: 贴图不显示？**  
A: 检查 `items/your_tool.json` 是否存在（1.21+ 必需），路径是否正确。

**Q: 攻击速度不对？**  
A: 确认 `attackSpeed参数 = 目标攻速 - 4.0`。

**Q: 伤害比预期高？**  
A: `damage参数` 不要加上材质加成，`sword()` 内部会自动加。

**Q: 无法修复？**  
A: 确认 `data/<modid>/tags/item/repairs_xxx.json` 格式正确且包含修复物品。

---

## 参考文件位置

| 文件 | 位置 |
|------|------|
| 工具工具类 | `src/main/java/org/yiqiu/item/ModTools.java` |
| 物品注册 | `src/main/java/org/yiqiu/item/Moditem.java` |
| 创造标签 | `src/main/java/org/yiqiu/ModCreativeTabs.java` |
| 模型/贴图 | `src/main/resources/assets/crafting_master/` |
| 语言文件 | `src/main/resources/assets/crafting_master/lang/` |
| 修复标签 | `src/main/resources/data/crafting_master/tags/item/` |