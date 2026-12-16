// 
// Decompiled by Procyon v0.6.0
// 

package fr.k0bus.creativemanager_libs.tr7zw.lib.nbtapi.utils;

import java.util.logging.Level;
import org.bukkit.Bukkit;
import java.util.logging.Logger;

public enum MinecraftVersion
{
    UNKNOWN(Integer.MAX_VALUE), 
    MC1_7_R4(174), 
    MC1_8_R3(183), 
    MC1_9_R1(191), 
    MC1_9_R2(192), 
    MC1_10_R1(1101), 
    MC1_11_R1(1111), 
    MC1_12_R1(1121), 
    MC1_13_R1(1131), 
    MC1_13_R2(1132), 
    MC1_14_R1(1141), 
    MC1_15_R1(1151), 
    MC1_16_R1(1161), 
    MC1_16_R2(1162), 
    MC1_16_R3(1163), 
    MC1_17_R1(1171), 
    MC1_18_R1(1181, true), 
    MC1_18_R2(1182, true), 
    MC1_19_R1(1191, true), 
    MC1_19_R2(1192, true);
    
    private static MinecraftVersion version;
    private static Boolean hasGsonSupport;
    private static Boolean isForgePresent;
    private static boolean bStatsDisabled;
    private static boolean disablePackageWarning;
    private static boolean updateCheckDisabled;
    private static Logger logger;
    protected static final String VERSION = "2.11.1";
    private final int versionId;
    private final boolean mojangMapping;
    
    private MinecraftVersion(final int versionId) {
        this(versionId, false);
    }
    
    private MinecraftVersion(final int versionId, final boolean mojangMapping) {
        this.versionId = versionId;
        this.mojangMapping = mojangMapping;
    }
    
    public int getVersionId() {
        return this.versionId;
    }
    
    public boolean isMojangMapping() {
        return this.mojangMapping;
    }
    
    public String getPackageName() {
        if (this == MinecraftVersion.UNKNOWN) {
            return Bukkit.getServer().getClass().getPackage().getName().split("\\.")[3];
        }
        return this.name().replace("MC", "v");
    }
    
    public static boolean isAtLeastVersion(final MinecraftVersion version) {
        return getVersion().getVersionId() >= version.getVersionId();
    }
    
    public static boolean isNewerThan(final MinecraftVersion version) {
        return getVersion().getVersionId() > version.getVersionId();
    }
    
    public static MinecraftVersion getVersion() {
        if (MinecraftVersion.version != null) {
            return MinecraftVersion.version;
        }
        final String ver = Bukkit.getServer().getClass().getPackage().getName().split("\\.")[3];
        MinecraftVersion.logger.info("[NBTAPI] Found Spigot: " + ver + "! Trying to find NMS support");
        try {
            MinecraftVersion.version = valueOf(ver.replace("v", "MC"));
        }
        catch (final IllegalArgumentException ex) {
            MinecraftVersion.version = MinecraftVersion.UNKNOWN;
        }
        if (MinecraftVersion.version != MinecraftVersion.UNKNOWN) {
            MinecraftVersion.logger.info("[NBTAPI] NMS support '" + MinecraftVersion.version.name() + "' loaded!");
        }
        else {
            MinecraftVersion.logger.warning("[NBTAPI] This Server-Version(" + ver + ") is not supported by this NBT-API Version(" + "2.11.1" + ") located at " + MinecraftVersion.class.getName() + ". The NBT-API will try to work as good as it can! Some functions may not work!");
        }
        init();
        return MinecraftVersion.version;
    }
    
    private static void init() {
        try {
            if (hasGsonSupport() && !MinecraftVersion.bStatsDisabled) {
                new ApiMetricsLite();
            }
        }
        catch (final Exception ex) {
            MinecraftVersion.logger.log(Level.WARNING, "[NBTAPI] Error enabling Metrics!", ex);
        }
        if (hasGsonSupport() && !MinecraftVersion.updateCheckDisabled) {
            new Thread(() -> {
                try {
                    VersionChecker.checkForUpdates();
                }
                catch (final Exception ex2) {
                    MinecraftVersion.logger.log(Level.WARNING, "[NBTAPI] Error while checking for updates! Error: " + ex2.getMessage());
                }
                return;
            }).start();
        }
        final String defaultPackage = new String(new byte[] { 100, 101, 46, 116, 114, 55, 122, 119, 46, 99, 104, 97, 110, 103, 101, 109, 101, 46, 110, 98, 116, 97, 112, 105, 46, 117, 116, 105, 108, 115 });
        if (!MinecraftVersion.disablePackageWarning && MinecraftVersion.class.getPackage().getName().equals(defaultPackage)) {
            MinecraftVersion.logger.warning("#########################################- NBTAPI -#########################################");
            MinecraftVersion.logger.warning("The NBT-API package has not been moved! This *will* cause problems with other plugins containing");
            MinecraftVersion.logger.warning("a different version of the api! Please read the guide on the plugin page on how to get the");
            MinecraftVersion.logger.warning("Maven Shade plugin to relocate the api to your personal location! If you are not the developer,");
            MinecraftVersion.logger.warning("please check your plugins and contact their developer, so they can fix this issue.");
            MinecraftVersion.logger.warning("#########################################- NBTAPI -#########################################");
        }
    }
    
    public static boolean hasGsonSupport() {
        if (MinecraftVersion.hasGsonSupport != null) {
            return MinecraftVersion.hasGsonSupport;
        }
        try {
            MinecraftVersion.logger.info("[NBTAPI] Found Gson: " + Class.forName("com.google.gson.Gson"));
            MinecraftVersion.hasGsonSupport = true;
        }
        catch (final Exception ex) {
            MinecraftVersion.logger.info("[NBTAPI] Gson not found! This will not allow the usage of some methods!");
            MinecraftVersion.hasGsonSupport = false;
        }
        return MinecraftVersion.hasGsonSupport;
    }
    
    public static boolean isForgePresent() {
        if (MinecraftVersion.isForgePresent != null) {
            return MinecraftVersion.isForgePresent;
        }
        try {
            MinecraftVersion.logger.info("[NBTAPI] Found Forge: " + ((getVersion() == MinecraftVersion.MC1_7_R4) ? Class.forName("cpw.mods.fml.common.Loader") : Class.forName("net.minecraftforge.fml.common.Loader")));
            MinecraftVersion.isForgePresent = true;
        }
        catch (final Exception ex) {
            MinecraftVersion.isForgePresent = false;
        }
        return MinecraftVersion.isForgePresent;
    }
    
    public static void disableBStats() {
        MinecraftVersion.bStatsDisabled = true;
    }
    
    public static void disableUpdateCheck() {
        MinecraftVersion.updateCheckDisabled = true;
    }
    
    public static void disablePackageWarning() {
        MinecraftVersion.disablePackageWarning = true;
    }
    
    public static Logger getLogger() {
        return MinecraftVersion.logger;
    }
    
    public static void replaceLogger(final Logger logger) {
        if (logger == null) {
            throw new NullPointerException("Logger can not be null!");
        }
        MinecraftVersion.logger = logger;
    }
    
    static {
        MinecraftVersion.bStatsDisabled = false;
        MinecraftVersion.disablePackageWarning = false;
        MinecraftVersion.updateCheckDisabled = false;
        MinecraftVersion.logger = Logger.getLogger("NBTAPI");
    }
}
