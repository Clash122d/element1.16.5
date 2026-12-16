// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.nbtapi.utils;

import java.util.HashMap;
import org.bukkit.plugin.Plugin;
import java.util.logging.Level;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.Bukkit;
import java.util.Map;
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
    MC1_19_R2(1192, true), 
    MC1_19_R3(1193, true), 
    MC1_20_R1(1201, true), 
    MC1_20_R2(1202, true), 
    MC1_20_R3(1203, true), 
    MC1_20_R4(1204, true), 
    MC1_21_R1(1211, true), 
    MC1_21_R2(1212, true), 
    MC1_21_R3(1213, true);
    
    private static MinecraftVersion version;
    private static Boolean hasGsonSupport;
    private static Boolean isForgePresent;
    private static Boolean isFoliaPresent;
    private static boolean bStatsDisabled;
    private static boolean disablePackageWarning;
    private static boolean updateCheckDisabled;
    private static Logger logger;
    protected static final String VERSION = "2.14.1";
    private final int versionId;
    private final boolean mojangMapping;
    private static final Map<String, MinecraftVersion> VERSION_TO_REVISION;
    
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
            try {
                return Bukkit.getServer().getClass().getPackage().getName().split("\\.")[3];
            }
            catch (final Exception ex) {}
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
        try {
            final String ver = Bukkit.getServer().getClass().getPackage().getName().split("\\.")[3];
            MinecraftVersion.logger.info("[NBTAPI] Found Minecraft: " + ver + "! Trying to find NMS support");
            MinecraftVersion.version = valueOf(ver.replace("v", "MC"));
        }
        catch (final Exception ex) {
            MinecraftVersion.logger.info("[NBTAPI] Found Minecraft: " + Bukkit.getServer().getBukkitVersion().split("-")[0] + "! Trying to find NMS support");
            MinecraftVersion.version = MinecraftVersion.VERSION_TO_REVISION.getOrDefault(Bukkit.getServer().getBukkitVersion().split("-")[0], MinecraftVersion.UNKNOWN);
        }
        if (MinecraftVersion.version != MinecraftVersion.UNKNOWN) {
            MinecraftVersion.logger.info("[NBTAPI] NMS support '" + MinecraftVersion.version.name() + "' loaded!");
        }
        else {
            MinecraftVersion.logger.warning("[NBTAPI] This Server-Version(" + Bukkit.getServer().getBukkitVersion() + ") is not supported by this NBT-API Version(" + "2.14.1" + ") located in " + VersionChecker.getPlugin() + ". The NBT-API will try to work as good as it can! Some functions may not work!");
        }
        init();
        return MinecraftVersion.version;
    }
    
    public static String getNBTAPIVersion() {
        return "2.14.1";
    }
    
    private static void init() {
        try {
            if (hasGsonSupport() && !MinecraftVersion.bStatsDisabled) {
                final Plugin plugin = Bukkit.getPluginManager().getPlugin(VersionChecker.getPlugin());
                if (plugin != null && plugin instanceof JavaPlugin) {
                    getLogger().info("[NBTAPI] Using the plugin '" + plugin.getName() + "' to create a bStats instance!");
                    new Metrics((JavaPlugin)plugin, 1058);
                }
                else if (plugin == null) {
                    getLogger().info("[NBTAPI] Unable to create a bStats instance!!");
                }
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
        final String reservedPackage = new String(new byte[] { 100, 101, 46, 116, 114, 55, 122, 119, 46, 110, 98, 116, 97, 112, 105, 46, 117, 116, 105, 108, 115 });
        if (!MinecraftVersion.disablePackageWarning && MinecraftVersion.class.getPackage().getName().equals(defaultPackage)) {
            MinecraftVersion.logger.warning("#########################################- NBTAPI -#########################################");
            MinecraftVersion.logger.warning("The NBT-API package has not been moved! This *will* cause problems with other plugins containing");
            MinecraftVersion.logger.warning("a different version of the api! Please read the guide on the plugin page on how to get the");
            MinecraftVersion.logger.warning("Maven Shade plugin to relocate the api to your personal location! If you are not the developer,");
            MinecraftVersion.logger.warning("please check your plugins and contact their developer, so they can fix this issue.");
            MinecraftVersion.logger.warning("#########################################- NBTAPI -#########################################");
        }
        if (!MinecraftVersion.disablePackageWarning && !"NBTAPI".equals(VersionChecker.getPlugin())) {
            if (!"de.tr7zw.nbtapi.utils".equals(reservedPackage)) {
                MinecraftVersion.logger.warning("#########################################- NBTAPI -#########################################");
                MinecraftVersion.logger.warning("The NBT-API inside " + VersionChecker.getPlugin() + " is the plugin version, not the API!");
                MinecraftVersion.logger.warning("The plugin itself should never be shaded! Remove the `-plugin` from the dependency and fix your shading setup.");
                MinecraftVersion.logger.warning("For more info check: https://github.com/tr7zw/Item-NBT-API/wiki/Using-Maven#option-2-shading-the-nbt-api-into-your-plugin");
                MinecraftVersion.logger.warning("#########################################- NBTAPI -#########################################");
                return;
            }
            if (MinecraftVersion.class.getPackage().getName().equals("de.tr7zw.nbtapi.utils")) {
                MinecraftVersion.logger.warning("#########################################- NBTAPI -#########################################");
                MinecraftVersion.logger.warning("The NBT-API inside " + VersionChecker.getPlugin() + " is located at 'de.tr7zw.nbtapi.utils'!");
                MinecraftVersion.logger.warning("This package name is reserved for the official NBTAPI plugin, and not intended to be used for shading!");
                MinecraftVersion.logger.warning("Please change the relocate to something else. For example: com.example.util.nbtapi");
                MinecraftVersion.logger.warning("#########################################- NBTAPI -#########################################");
            }
        }
    }
    
    public static boolean hasGsonSupport() {
        if (MinecraftVersion.hasGsonSupport != null) {
            return MinecraftVersion.hasGsonSupport;
        }
        try {
            Class.forName("ru.elementcraft.commons.__libraries__.com.google.gson.Gson");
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
    
    public static boolean isFoliaPresent() {
        if (MinecraftVersion.isFoliaPresent != null) {
            return MinecraftVersion.isFoliaPresent;
        }
        try {
            MinecraftVersion.logger.info("[NBTAPI] Found Folia: " + Class.forName("io.papermc.paper.threadedregions.RegionizedServer"));
            MinecraftVersion.isFoliaPresent = true;
        }
        catch (final Exception ex) {
            MinecraftVersion.isFoliaPresent = false;
        }
        return MinecraftVersion.isFoliaPresent;
    }
    
    public static void disableBStats() {
        MinecraftVersion.bStatsDisabled = true;
    }
    
    public static void disableUpdateCheck() {
        MinecraftVersion.updateCheckDisabled = true;
    }
    
    public static void enableUpdateCheck() {
        MinecraftVersion.updateCheckDisabled = false;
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
        MinecraftVersion.updateCheckDisabled = true;
        MinecraftVersion.logger = Logger.getLogger("NBTAPI");
        VERSION_TO_REVISION = new HashMap<String, MinecraftVersion>() {
            {
                this.put("1.20", MinecraftVersion.MC1_20_R1);
                this.put("1.20.1", MinecraftVersion.MC1_20_R1);
                this.put("1.20.2", MinecraftVersion.MC1_20_R2);
                this.put("1.20.3", MinecraftVersion.MC1_20_R3);
                this.put("1.20.4", MinecraftVersion.MC1_20_R3);
                this.put("1.20.5", MinecraftVersion.MC1_20_R4);
                this.put("1.20.6", MinecraftVersion.MC1_20_R4);
                this.put("1.21", MinecraftVersion.MC1_21_R1);
                this.put("1.21.1", MinecraftVersion.MC1_21_R1);
                this.put("1.21.2", MinecraftVersion.MC1_21_R2);
                this.put("1.21.3", MinecraftVersion.MC1_21_R2);
                this.put("1.21.4", MinecraftVersion.MC1_21_R3);
            }
        };
    }
}
