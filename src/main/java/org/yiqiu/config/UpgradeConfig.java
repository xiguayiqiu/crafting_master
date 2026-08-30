package org.yiqiu.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.yiqiu.item.ExperienceUpgrade;
import org.yiqiu.item.ModDataComponents;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class UpgradeConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static File configFile;
    private static Map<String, UpgradeData> upgradeDatabase = new HashMap<>();
    private static boolean dirty = false;

    public static class UpgradeData {
        public int xp;
        public int level;
        public String currentEffect;
        public boolean unbreaking;
        public boolean weapon;
        public String itemId;
        public long lastModified;

        public UpgradeData() {}

        public UpgradeData(ExperienceUpgrade.ExperienceData data, String itemId) {
            this.xp = data.xp();
            this.level = data.level();
            this.currentEffect = data.currentEffect() == null ? null : data.currentEffect().id;
            this.unbreaking = data.unbreaking();
            this.weapon = data.weapon();
            this.itemId = itemId;
            this.lastModified = System.currentTimeMillis();
        }

        public ExperienceUpgrade.ExperienceData toExperienceData() {
            return new ExperienceUpgrade.ExperienceData(xp, level, ExperienceUpgrade.PermanentEffect.fromId(currentEffect), unbreaking, weapon);
        }
    }

    public static void init(MinecraftServer server) {
        Path configDir = server.getServerDirectory().resolve("config").resolve("crafting_master");
        try {
            Files.createDirectories(configDir);
        } catch (IOException e) {
            e.printStackTrace();
        }
        configFile = configDir.resolve("upgrade_data.json").toFile();
        load();
    }

    private static void load() {
        if (!configFile.exists()) return;
        
        try (FileReader reader = new FileReader(configFile)) {
            JsonObject root = JsonParser.parseReader(reader).getAsJsonObject();
            for (Map.Entry<String, com.google.gson.JsonElement> entry : root.entrySet()) {
                UpgradeData data = GSON.fromJson(entry.getValue(), UpgradeData.class);
                upgradeDatabase.put(entry.getKey(), data);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void save() {
        if (!dirty) return;
        
        JsonObject root = new JsonObject();
        for (Map.Entry<String, UpgradeData> entry : upgradeDatabase.entrySet()) {
            root.add(entry.getKey(), GSON.toJsonTree(entry.getValue()));
        }
        
        try (FileWriter writer = new FileWriter(configFile)) {
            GSON.toJson(root, writer);
            dirty = false;
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static String generateKey(ItemStack stack) {
        Item item = stack.getItem();
        ResourceKey<Item> key = item.builtInRegistryHolder().key();
        String itemId = key.identifier().toString();
        
        String uuid = stack.get(ModDataComponents.UPGRADE_UUID);
        if (uuid != null && !uuid.isEmpty()) {
            return itemId + "_" + uuid;
        }
        
        String newUuid = UUID.randomUUID().toString();
        stack.set(ModDataComponents.UPGRADE_UUID, newUuid);
        return itemId + "_" + newUuid;
    }

    public static void saveStack(ItemStack stack) {
        if (!stack.has(ModDataComponents.EXPERIENCE_DATA)) return;
        
        String key = generateKey(stack);
        ExperienceUpgrade.ExperienceData data = stack.get(ModDataComponents.EXPERIENCE_DATA);
        upgradeDatabase.put(key, new UpgradeData(data, stack.getItem().builtInRegistryHolder().key().identifier().toString()));
        dirty = true;
    }

    public static void loadStack(ItemStack stack) {
        String uuid = stack.get(ModDataComponents.UPGRADE_UUID);
        if (uuid == null || uuid.isEmpty()) return;
        
        Item item = stack.getItem();
        ResourceKey<Item> key = item.builtInRegistryHolder().key();
        String itemId = key.identifier().toString();
        String fullKey = itemId + "_" + uuid;
        
        UpgradeData data = upgradeDatabase.get(fullKey);
        if (data != null) {
            stack.set(ModDataComponents.EXPERIENCE_DATA, data.toExperienceData());
        }
    }

    public static void onServerStop(MinecraftServer server) {
        save();
    }

    public static void markDirty() {
        dirty = true;
    }

    public static UpgradeData getData(String key) {
        return upgradeDatabase.get(key);
    }

    public static void removeData(String key) {
        upgradeDatabase.remove(key);
        dirty = true;
    }
}