// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.utils;

import org.jetbrains.annotations.NotNull;
import java.util.regex.Matcher;
import com.google.common.primitives.Ints;
import org.bukkit.Bukkit;
import java.util.regex.Pattern;
import java.util.ArrayList;
import org.bukkit.event.inventory.InventoryType;
import java.util.List;

public final class VersionHelper
{
    private static final String PACKAGE_NAME;
    public static final String NMS_VERSION;
    private static final int V1_18_1 = 1181;
    private static final int V1_17 = 1170;
    private static final int V1_13 = 1130;
    private static final int V1_14 = 1140;
    private static final int V1_16 = 1160;
    private static final int V1_16_5 = 1165;
    private static final int V1_12 = 1120;
    public static final int CURRENT_VERSION;
    private static final boolean IS_PAPER;
    public static final boolean HAS_PLAYER_PROFILES;
    public static final boolean HAS_OBFUSCATED_NAMES;
    public static final boolean IS_COMPONENT;
    public static final boolean IS_ITEM_LEGACY;
    public static final boolean IS_PDC_VERSION;
    public static final boolean IS_SKULL_OWNER_LEGACY;
    public static final boolean IS_CUSTOM_MODEL_DATA;
    public static final boolean IS_HEX_VERSION;
    private static List<InventoryType> CHEST_INVENTORY_TYPES;
    private static List<InventoryType> VALID_INVENTORY_TYPES;
    
    private static List<InventoryType> getChestInventoryTypes() {
        if (VersionHelper.CHEST_INVENTORY_TYPES != null) {
            return VersionHelper.CHEST_INVENTORY_TYPES;
        }
        if (VersionHelper.CURRENT_VERSION >= 1140) {
            return VersionHelper.CHEST_INVENTORY_TYPES = List.of(InventoryType.BARREL, InventoryType.CHEST, InventoryType.CRAFTING, InventoryType.CREATIVE, InventoryType.ENDER_CHEST, InventoryType.LECTERN, InventoryType.MERCHANT, InventoryType.SHULKER_BOX);
        }
        return VersionHelper.CHEST_INVENTORY_TYPES = List.of(InventoryType.CHEST, InventoryType.CRAFTING, InventoryType.CREATIVE, InventoryType.ENDER_CHEST, InventoryType.MERCHANT, InventoryType.SHULKER_BOX);
    }
    
    public static List<InventoryType> getValidInventoryTypes() {
        if (VersionHelper.VALID_INVENTORY_TYPES != null) {
            return VersionHelper.VALID_INVENTORY_TYPES;
        }
        final List<InventoryType> chestInventoryTypes = getChestInventoryTypes();
        final List<InventoryType> validInventoryTypes = new ArrayList<InventoryType>();
        for (final InventoryType inventoryType : InventoryType.values()) {
            if (inventoryType == InventoryType.CHEST || !chestInventoryTypes.contains(inventoryType)) {
                validInventoryTypes.add(inventoryType);
            }
        }
        return VersionHelper.VALID_INVENTORY_TYPES = validInventoryTypes;
    }
    
    private static boolean checkPaper() {
        try {
            Class.forName("com.destroystokyo.paper.PaperConfig");
            return true;
        }
        catch (final ClassNotFoundException ignored) {
            return false;
        }
    }
    
    private static int getCurrentVersion() {
        final Matcher matcher = Pattern.compile("(?<version>\\d+\\.\\d+)(?<patch>\\.\\d+)?").matcher(Bukkit.getBukkitVersion());
        final StringBuilder stringBuilder = new StringBuilder();
        if (matcher.find()) {
            stringBuilder.append(matcher.group("version").replace(".", ""));
            final String patch = matcher.group("patch");
            if (patch == null) {
                stringBuilder.append("0");
            }
            else {
                stringBuilder.append(patch.replace(".", ""));
            }
        }
        final Integer version = Ints.tryParse(stringBuilder.toString());
        if (version == null) {
            throw new RuntimeException("Could not retrieve server version!");
        }
        return version;
    }
    
    public static String getNmsVersion() {
        final String version = Bukkit.getServer().getClass().getPackage().getName();
        return version.substring(version.lastIndexOf(46) + 1);
    }
    
    public static Class<?> getNMSClass(final String pkg, final String className) throws ClassNotFoundException {
        if (VersionHelper.HAS_OBFUSCATED_NAMES) {
            return Class.forName("net.minecraft." + pkg + "." + className);
        }
        return Class.forName("net.minecraft.server." + VersionHelper.NMS_VERSION + "." + className);
    }
    
    public static Class<?> getCraftClass(@NotNull final String name) throws ClassNotFoundException {
        return Class.forName("org.bukkit.craftbukkit." + VersionHelper.NMS_VERSION + "." + name);
    }
    
    static {
        PACKAGE_NAME = Bukkit.getServer().getClass().getPackage().getName();
        NMS_VERSION = VersionHelper.PACKAGE_NAME.substring(VersionHelper.PACKAGE_NAME.lastIndexOf(46) + 1);
        CURRENT_VERSION = getCurrentVersion();
        IS_PAPER = checkPaper();
        HAS_PLAYER_PROFILES = (VersionHelper.CURRENT_VERSION >= 1181);
        HAS_OBFUSCATED_NAMES = (VersionHelper.CURRENT_VERSION >= 1170);
        IS_COMPONENT = (VersionHelper.IS_PAPER && VersionHelper.CURRENT_VERSION >= 1165);
        IS_ITEM_LEGACY = (VersionHelper.CURRENT_VERSION < 1130);
        IS_PDC_VERSION = (VersionHelper.CURRENT_VERSION >= 1140);
        IS_SKULL_OWNER_LEGACY = (VersionHelper.CURRENT_VERSION <= 1120);
        IS_CUSTOM_MODEL_DATA = (VersionHelper.CURRENT_VERSION >= 1140);
        IS_HEX_VERSION = (VersionHelper.CURRENT_VERSION >= 1160);
        VersionHelper.CHEST_INVENTORY_TYPES = null;
        VersionHelper.VALID_INVENTORY_TYPES = null;
    }
}
