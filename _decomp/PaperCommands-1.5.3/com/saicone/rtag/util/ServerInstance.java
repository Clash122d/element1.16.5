// 
// Decompiled by Procyon v0.6.0
// 

package com.saicone.rtag.util;

import org.bukkit.Bukkit;
import java.util.Iterator;
import org.jetbrains.annotations.ApiStatus;
import java.util.TreeMap;

public class ServerInstance
{
    public static final float VERSION;
    public static final String PACKAGE_VERSION;
    public static final int DATA_VERSION;
    public static final int MAJOR_VERSION;
    public static final int RELEASE_VERSION;
    public static final int FULL_VERSION;
    private static final TreeMap<Integer, Integer[]> VERSION_MAP;
    @Deprecated
    @ApiStatus.ScheduledForRemoval(inVersion = "1.6.0")
    public static final String version;
    @Deprecated
    @ApiStatus.ScheduledForRemoval(inVersion = "1.6.0")
    public static final int fullVersion;
    @Deprecated
    @ApiStatus.ScheduledForRemoval(inVersion = "1.6.0")
    public static final int verNumber;
    @Deprecated
    @ApiStatus.ScheduledForRemoval(inVersion = "1.6.0")
    public static final int release;
    @Deprecated
    @ApiStatus.ScheduledForRemoval(inVersion = "1.6.0")
    public static final int dataVersion;
    @Deprecated
    @ApiStatus.ScheduledForRemoval(inVersion = "1.6.0")
    public static final boolean isLegacy;
    @Deprecated
    @ApiStatus.ScheduledForRemoval(inVersion = "1.6.0")
    public static final boolean isUniversal;
    @Deprecated
    @ApiStatus.ScheduledForRemoval(inVersion = "1.6.0")
    public static final boolean isSpigot;
    @Deprecated
    @ApiStatus.ScheduledForRemoval(inVersion = "1.6.0")
    public static final boolean isPaper;
    @Deprecated
    @ApiStatus.ScheduledForRemoval(inVersion = "1.6.0")
    public static final boolean isFolia;
    @Deprecated
    @ApiStatus.ScheduledForRemoval(inVersion = "1.6.0")
    public static final boolean isMojangMapped;
    
    ServerInstance() {
    }
    
    private static int getDataVersion(final String serverPackage) {
        try {
            final Class<?> magicNumbersClass = Class.forName(serverPackage + ".util.CraftMagicNumbers");
            final Object craftMagicNumbers = magicNumbersClass.getDeclaredField("INSTANCE").get(null);
            return (int)magicNumbersClass.getDeclaredMethod("getDataVersion", (Class<?>[])new Class[0]).invoke(craftMagicNumbers, new Object[0]);
        }
        catch (final Throwable t) {
            t.printStackTrace();
            return Integer.MAX_VALUE;
        }
    }
    
    public static String version(final int dataVersion) {
        final Integer[] value = ServerInstance.VERSION_MAP.floorEntry(dataVersion).getValue();
        return "v1_" + value[0] + "_R" + value[1];
    }
    
    public static int fullVersion(final int dataVersion) {
        return ServerInstance.VERSION_MAP.floorEntry(dataVersion).getValue()[2];
    }
    
    public static int verNumber(final int dataVersion) {
        return ServerInstance.VERSION_MAP.floorEntry(dataVersion).getValue()[0];
    }
    
    public static int release(final int dataVersion) {
        return ServerInstance.VERSION_MAP.floorEntry(dataVersion).getValue()[1];
    }
    
    public static int dataVersion(final int version) {
        if (version >= 10000) {
            for (final Integer key : ServerInstance.VERSION_MAP.descendingKeySet()) {
                final Integer[] value = ServerInstance.VERSION_MAP.get(key);
                if (version >= value[2]) {
                    return key;
                }
            }
        }
        else {
            int ver;
            int rel;
            if (version < 8) {
                ver = ServerInstance.MAJOR_VERSION;
                rel = version;
            }
            else {
                ver = version;
                rel = 1;
            }
            for (final Integer key2 : ServerInstance.VERSION_MAP.descendingKeySet()) {
                final Integer[] value2 = ServerInstance.VERSION_MAP.get(key2);
                if (ver >= value2[0] && rel >= value2[1]) {
                    return key2;
                }
            }
        }
        return Integer.MIN_VALUE;
    }
    
    static {
        (VERSION_MAP = new TreeMap<Integer, Integer[]>()).put(98, new Integer[] { 8, 3, 10803 });
        ServerInstance.VERSION_MAP.put(169, new Integer[] { 9, 1, 10901 });
        ServerInstance.VERSION_MAP.put(183, new Integer[] { 9, 2, 10902 });
        ServerInstance.VERSION_MAP.put(510, new Integer[] { 10, 1, 11001 });
        ServerInstance.VERSION_MAP.put(819, new Integer[] { 11, 1, 11101 });
        ServerInstance.VERSION_MAP.put(1139, new Integer[] { 12, 1, 11201 });
        ServerInstance.VERSION_MAP.put(1519, new Integer[] { 13, 1, 11301 });
        ServerInstance.VERSION_MAP.put(1631, new Integer[] { 13, 2, 11302 });
        ServerInstance.VERSION_MAP.put(1952, new Integer[] { 14, 1, 11401 });
        ServerInstance.VERSION_MAP.put(2225, new Integer[] { 15, 1, 11501 });
        ServerInstance.VERSION_MAP.put(2566, new Integer[] { 16, 1, 11601 });
        ServerInstance.VERSION_MAP.put(2578, new Integer[] { 16, 2, 11602 });
        ServerInstance.VERSION_MAP.put(2584, new Integer[] { 16, 3, 11603 });
        ServerInstance.VERSION_MAP.put(2724, new Integer[] { 17, 1, 11701 });
        ServerInstance.VERSION_MAP.put(2860, new Integer[] { 18, 1, 11801 });
        ServerInstance.VERSION_MAP.put(2975, new Integer[] { 18, 2, 11802 });
        ServerInstance.VERSION_MAP.put(3105, new Integer[] { 19, 1, 11901 });
        ServerInstance.VERSION_MAP.put(3218, new Integer[] { 19, 2, 11902 });
        ServerInstance.VERSION_MAP.put(3337, new Integer[] { 19, 3, 11903 });
        ServerInstance.VERSION_MAP.put(3463, new Integer[] { 20, 1, 12001 });
        ServerInstance.VERSION_MAP.put(3578, new Integer[] { 20, 2, 12002 });
        ServerInstance.VERSION_MAP.put(3698, new Integer[] { 20, 3, 12003 });
        ServerInstance.VERSION_MAP.put(3837, new Integer[] { 20, 4, 12004 });
        ServerInstance.VERSION_MAP.put(3953, new Integer[] { 21, 1, 12101 });
        ServerInstance.VERSION_MAP.put(4080, new Integer[] { 21, 2, 12102 });
        final String serverPackage = Bukkit.getServer().getClass().getPackage().getName();
        if (serverPackage.startsWith("org.bukkit.craftbukkit.v1_")) {
            PACKAGE_VERSION = serverPackage.split("\\.")[3];
            final String[] split = ServerInstance.PACKAGE_VERSION.split("_");
            MAJOR_VERSION = Integer.parseInt(split[1]);
            split[2] = split[2].substring(1);
            RELEASE_VERSION = Integer.parseInt(split[2]);
            split[0] = split[0].substring(1);
            if (split[1].length() <= 1) {
                split[1] = "0" + split[1];
            }
            if (split[2].length() <= 1) {
                split[2] = "0" + split[2];
            }
            FULL_VERSION = Integer.parseInt(String.join("", (CharSequence[])split));
            if (ServerInstance.MAJOR_VERSION >= 13) {
                DATA_VERSION = getDataVersion(serverPackage);
            }
            else {
                DATA_VERSION = dataVersion(ServerInstance.FULL_VERSION);
            }
        }
        else {
            DATA_VERSION = getDataVersion(serverPackage);
            PACKAGE_VERSION = version(ServerInstance.DATA_VERSION);
            FULL_VERSION = fullVersion(ServerInstance.DATA_VERSION);
            MAJOR_VERSION = verNumber(ServerInstance.DATA_VERSION);
            RELEASE_VERSION = release(ServerInstance.DATA_VERSION);
        }
        VERSION = Float.parseFloat(ServerInstance.MAJOR_VERSION + "." + ((ServerInstance.RELEASE_VERSION < 10) ? "0" : "") + ServerInstance.RELEASE_VERSION);
        ServerInstance.VERSION_MAP.put(Integer.MIN_VALUE, new Integer[] { ServerInstance.MAJOR_VERSION, ServerInstance.RELEASE_VERSION, ServerInstance.FULL_VERSION });
        version = ServerInstance.PACKAGE_VERSION;
        fullVersion = ServerInstance.FULL_VERSION;
        verNumber = ServerInstance.MAJOR_VERSION;
        release = ServerInstance.RELEASE_VERSION;
        dataVersion = ServerInstance.DATA_VERSION;
        isLegacy = Release.LEGACY;
        isUniversal = Release.UNIVERSAL;
        isSpigot = Platform.SPIGOT;
        isPaper = Platform.PAPER;
        isFolia = Platform.FOLIA;
        isMojangMapped = Type.MOJANG_MAPPED;
    }
    
    public static class Release
    {
        public static final boolean LEGACY;
        public static final boolean FLAT;
        public static final boolean UNIVERSAL;
        public static final boolean COMPONENT;
        
        static {
            LEGACY = (ServerInstance.MAJOR_VERSION <= 12);
            FLAT = (ServerInstance.MAJOR_VERSION >= 13);
            UNIVERSAL = (ServerInstance.MAJOR_VERSION >= 17);
            COMPONENT = (ServerInstance.VERSION >= 20.04);
        }
    }
    
    public static class Type
    {
        public static final boolean MOJANG_MAPPED;
        public static final boolean CRAFTBUKKIT_RELOCATED;
        
        static {
            boolean mojangMapped = false;
            try {
                Class.forName("net.minecraft.nbt.CompoundTag");
                mojangMapped = true;
            }
            catch (final ClassNotFoundException ex) {}
            MOJANG_MAPPED = mojangMapped;
            final String serverPackage = Bukkit.getServer().getClass().getPackage().getName();
            CRAFTBUKKIT_RELOCATED = serverPackage.startsWith("org.bukkit.craftbukkit.v1_");
        }
    }
    
    public static class Platform
    {
        public static final boolean SPIGOT;
        public static final boolean PAPER;
        public static final boolean FOLIA;
        
        static {
            boolean spigot = false;
            boolean paper = false;
            boolean folia = false;
            try {
                Class.forName("org.spigotmc.SpigotConfig");
                spigot = true;
            }
            catch (final ClassNotFoundException ex) {}
            try {
                Class.forName("com.destroystokyo.paper.Title");
                paper = true;
            }
            catch (final ClassNotFoundException ex2) {}
            try {
                Class.forName("io.papermc.paper.threadedregions.RegionizedServer");
                folia = true;
            }
            catch (final ClassNotFoundException ex3) {}
            SPIGOT = spigot;
            PAPER = paper;
            FOLIA = folia;
        }
    }
}
