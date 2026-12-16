// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.Version;

import org.bukkit.World;
import net.Zrips.CMILib.CMILib;
import net.Zrips.CMILib.Messages.CMIMessages;
import org.bukkit.Bukkit;

public enum Version
{
    v1_7_R1, 
    v1_7_R2, 
    v1_7_R3, 
    v1_7_R4, 
    v1_8_R1, 
    v1_8_R2, 
    v1_8_R3, 
    v1_9_R1, 
    v1_9_R2, 
    v1_10_R1, 
    v1_11_R1, 
    v1_12_R1, 
    v1_13_R1, 
    v1_13_R2, 
    v1_13_R3, 
    v1_14_R1, 
    v1_14_R2, 
    v1_15_R1, 
    v1_15_R2, 
    v1_16_R1, 
    v1_16_R2, 
    v1_16_R3, 
    v1_17_R1, 
    v1_18_R1, 
    v1_18_R2, 
    v1_19_R1, 
    v1_19_R2, 
    v1_19_R3, 
    v1_20_R1, 
    v1_20_R2, 
    v1_20_R3, 
    v1_21_R1, 
    v1_21_R2, 
    v1_21_R3, 
    v1_22_R1, 
    v1_22_R2, 
    v1_22_R3, 
    v1_23_R1, 
    v1_23_R2, 
    v1_23_R3;
    
    private Integer value;
    private String shortVersion;
    private static int subVersion;
    private static Version current;
    private static MinecraftPlatform platform;
    private static boolean testServer;
    
    private Version() {
        try {
            this.value = Integer.valueOf(this.name().replaceAll("[^\\d.]", ""));
        }
        catch (final Exception ex) {}
        this.shortVersion = this.name().substring(0, this.name().length() - 3);
    }
    
    public Integer getValue() {
        return this.value;
    }
    
    public static boolean isPaperBranch() {
        switch (getPlatform()) {
            case purpur:
            case folia:
            case paper:
            case pufferfish: {
                return true;
            }
            case craftbukkit:
            case spigot: {
                return false;
            }
        }
        return false;
    }
    
    public String getShortVersion() {
        return this.shortVersion;
    }
    
    public String getShortFormated() {
        return this.shortVersion.replace("v", "").replace("_", ".") + ".x";
    }
    
    public String getFormated() {
        return this.shortVersion.replace("v", "").replace("_", ".") + "." + Version.subVersion;
    }
    
    public static boolean isPaper() {
        return getPlatform().equals(MinecraftPlatform.paper) || getPlatform().equals(MinecraftPlatform.folia) || getPlatform().equals(MinecraftPlatform.purpur);
    }
    
    public static boolean isSpigot() {
        return !getPlatform().equals(MinecraftPlatform.craftbukkit);
    }
    
    public static boolean isFolia() {
        return getPlatform().equals(MinecraftPlatform.folia);
    }
    
    public static MinecraftPlatform getPlatform() {
        if (Version.platform != null) {
            return Version.platform;
        }
        final String[] split = Bukkit.getVersion().split("-");
        final String serverType = (split.length > 1) ? split[1] : split[0];
        if (serverType.equalsIgnoreCase("Mohist")) {
            return Version.platform = MinecraftPlatform.mohist;
        }
        if (serverType.equalsIgnoreCase("arclight")) {
            return Version.platform = MinecraftPlatform.archlight;
        }
        if (serverType.equalsIgnoreCase("Purpur")) {
            return Version.platform = MinecraftPlatform.purpur;
        }
        try {
            Class.forName("io.papermc.paper.threadedregions.RegionizedServer");
            return Version.platform = MinecraftPlatform.folia;
        }
        catch (final ClassNotFoundException ex) {
            try {
                Class.forName("com.destroystokyo.paper.PaperConfig");
                return Version.platform = MinecraftPlatform.paper;
            }
            catch (final ClassNotFoundException ex2) {
                try {
                    Class.forName("org.spigotmc.SpigotConfig");
                    Version.platform = MinecraftPlatform.spigot;
                }
                catch (final ClassNotFoundException e1) {
                    Version.platform = MinecraftPlatform.craftbukkit;
                }
                return Version.platform;
            }
        }
    }
    
    public static Version getCurrent() {
        if (Version.current != null) {
            return Version.current;
        }
        final String[] v = Bukkit.getServer().getClass().getPackage().getName().split("\\.");
        try {
            final String vr = Bukkit.getBukkitVersion().split("-", 2)[0];
            final String[] split = vr.split("\\.");
            if (split.length <= 2) {
                Version.subVersion = 0;
            }
            else {
                Version.subVersion = Integer.parseInt(split[2]);
            }
        }
        catch (final Throwable t) {}
        final String vv = v[v.length - 1];
        for (final Version one : values()) {
            if (one.name().equalsIgnoreCase(vv)) {
                Version.current = one;
                break;
            }
        }
        if (Version.current == null) {
            return Version.v1_13_R2;
        }
        return Version.current;
    }
    
    public boolean isLower(final Version version) {
        return this.getValue() < version.getValue();
    }
    
    public boolean isHigher(final Version version) {
        return this.getValue() > version.getValue();
    }
    
    public boolean isEqualOrLower(final Version version) {
        return this.getValue() <= version.getValue();
    }
    
    public boolean isEqualOrHigher(final Version version) {
        return this.getValue() >= version.getValue();
    }
    
    public static boolean isCurrentEqualOrHigher(final Version v) {
        return Version.current.getValue() >= v.getValue();
    }
    
    public static boolean isCurrentHigher(final Version v) {
        return Version.current.getValue() > v.getValue();
    }
    
    public static boolean isCurrentLower(final Version v) {
        return Version.current.getValue() < v.getValue();
    }
    
    public static boolean isCurrentEqualOrLower(final Version v) {
        return Version.current.getValue() <= v.getValue();
    }
    
    public static boolean isCurrentEqual(final Version v) {
        return Version.current.getValue() == v.getValue();
    }
    
    public static boolean isCurrentSubEqualOrHigher(final int subVersion) {
        return Version.subVersion >= subVersion;
    }
    
    public static boolean isCurrentSubHigher(final int subVersion) {
        return Version.subVersion > subVersion;
    }
    
    public static boolean isCurrentSubLower(final int subVersion) {
        return Version.subVersion < subVersion;
    }
    
    public static boolean isCurrentSubEqualOrLower(final int subVersion) {
        return Version.subVersion <= subVersion;
    }
    
    public static boolean isCurrentSubEqual(final int subVersion) {
        return Version.subVersion == subVersion;
    }
    
    public static Integer convertVersion(String v) {
        v = v.replaceAll("[^\\d.]", "");
        Integer version = 0;
        if (v.contains(".")) {
            String lVersion = "";
            for (String s : v.split("\\.")) {
                final String one = s;
                if (s.length() == 1) {
                    s = "0" + s;
                }
                lVersion += s;
            }
            try {
                version = Integer.parseInt(lVersion);
            }
            catch (final Exception ex) {}
        }
        else {
            try {
                version = Integer.parseInt(v);
            }
            catch (final Exception ex2) {}
        }
        return version;
    }
    
    public static String deconvertVersion(final Integer v) {
        final StringBuilder version = new StringBuilder();
        for (String vs = String.valueOf(v); vs.length() > 0; vs = vs.substring(0, vs.length() - 2)) {
            int subv = 0;
            try {
                if (vs.length() > 2) {
                    subv = Integer.parseInt(vs.substring(vs.length() - 2));
                    version.insert(0, "." + subv);
                }
                else {
                    subv = Integer.parseInt(vs);
                    version.insert(0, subv);
                }
            }
            catch (final Throwable t) {}
            if (vs.length() <= 2) {
                break;
            }
        }
        return version.toString();
    }
    
    public static boolean isTestServer() {
        return Version.testServer;
    }
    
    static {
        Version.subVersion = 0;
        Version.current = null;
        Version.platform = null;
        Version.testServer = false;
        getCurrent();
        CMIMessages.consoleMessage("&3Server version: " + Version.current.toString() + " - " + Version.current.getFormated() + " - " + getPlatform());
        if (CMILib.getInstance().getReflectionManager().getServerName().equals("LT_Craft") && Bukkit.getWorlds().get(0).getSeed() == 1782374759L) {
            Version.testServer = true;
        }
    }
}
