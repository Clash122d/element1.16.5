// 
// Decompiled by Procyon v0.6.0
// 

package me.jasperjh.animatedscoreboard.objects;

import org.bukkit.Bukkit;
import me.jasperjh.animatedscoreboard.enums.MinecraftVersion;

public class ServerVersion
{
    private static final ServerVersion CURRENT;
    private final MinecraftVersion minecraftVersion;
    private final int minorVersion;
    private final String exactVersion;
    private final boolean relocated;
    
    private static boolean extractRelocationState() {
        final String packageName = Bukkit.getServer().getClass().getPackage().getName();
        return packageName.lastIndexOf(46) >= "org.bukkit.craftbukkit".length();
    }
    
    private static String extractExactVersion(final boolean relocated) {
        final String packageName = Bukkit.getServer().getClass().getPackage().getName();
        if (relocated) {
            try {
                return packageName.split("\\.")[3];
            }
            catch (final Exception e) {
                e.printStackTrace();
            }
        }
        return "v" + Bukkit.getServer().getBukkitVersion().split("-")[0].replace('.', '_');
    }
    
    private static int extractMinorVersion() {
        final String version = Bukkit.getServer().getBukkitVersion().split("-")[0];
        final String[] split = version.split("\\.");
        if (split.length < 3) {
            return -1;
        }
        try {
            return Integer.parseInt(split[2]);
        }
        catch (final NumberFormatException e) {
            return -1;
        }
    }
    
    public static ServerVersion current() {
        return ServerVersion.CURRENT;
    }
    
    public boolean isLegacy() {
        return this.minecraftVersion.isLegacy();
    }
    
    public boolean isFullySupported() {
        return this.minecraftVersion.isFullySupported();
    }
    
    public boolean isNewerThanOrEqualTo(final MinecraftVersion version) {
        return this.minecraftVersion.isNewerThanOrEqualTo(version);
    }
    
    public boolean isNewerThan(final MinecraftVersion version) {
        return this.minecraftVersion.isNewerThan(version);
    }
    
    public boolean isNewerThanOrEqualTo(final MinecraftVersion version, final int minorVersion) {
        return this.minecraftVersion.isNewerThan(version) || (this.minorVersion >= minorVersion && this.minecraftVersion.isNewerThanOrEqualTo(version));
    }
    
    public int getTitleLength() {
        return this.minecraftVersion.getTitleLength();
    }
    
    public int getScoreboardLength() {
        return this.minecraftVersion.getScoreboardLength();
    }
    
    public String getScoreboardActionClass() {
        return this.minecraftVersion.getScoreboardActionClass();
    }
    
    public String getScoreboardColorField() {
        return this.minecraftVersion.getScoreboardColorField();
    }
    
    public String getScoreboardNamesField(final boolean isNewerThan1_20_5) {
        return this.minecraftVersion.getScoreboardNamesField(isNewerThan1_20_5);
    }
    
    public String getScoreboardModeField(final boolean isNewerThan1_20_5) {
        return this.minecraftVersion.getScoreboardModeField(isNewerThan1_20_5);
    }
    
    public String getScoreboardOptionsField() {
        return this.minecraftVersion.getScoreboardOptionsField();
    }
    
    public String getScoreboardCollisionField() {
        return this.minecraftVersion.getScoreboardCollisionField();
    }
    
    public String getScoreboardObjectiveNameField(final boolean isNewerThan1_20_5) {
        return this.minecraftVersion.getScoreboardObjectiveNameField(isNewerThan1_20_5);
    }
    
    public String getScoreboardObjectiveDisplayNameField(final boolean isNewerThan1_20_5) {
        return this.minecraftVersion.getScoreboardObjectiveDisplayNameField(isNewerThan1_20_5);
    }
    
    public String getScoreboardObjectiveHealthDisplayField(final boolean isNewerThan1_20_5) {
        return this.minecraftVersion.getScoreboardObjectiveHealthDisplayField(isNewerThan1_20_5);
    }
    
    public String getScoreboardObjectiveModeField(final boolean isNewerThan1_20_3, final boolean isNewerThan1_20_5) {
        return this.minecraftVersion.getScoreboardObjectiveModeField(isNewerThan1_20_3, isNewerThan1_20_5);
    }
    
    public String getScoreboardTeamNameField(final boolean isNewerThan1_20_5) {
        return this.minecraftVersion.getScoreboardTeamNameField(isNewerThan1_20_5);
    }
    
    public String getScoreboardTeamDisplayNameField() {
        return this.minecraftVersion.getScoreboardTeamDisplayNameField();
    }
    
    public String getScoreboardTeamPrefixField() {
        return this.minecraftVersion.getScoreboardTeamPrefixField();
    }
    
    public String getScoreboardTeamSuffixField() {
        return this.minecraftVersion.getScoreboardTeamSuffixField();
    }
    
    public String getScoreboardTeamDataField(final boolean isNewerThan1_20_5) {
        return this.minecraftVersion.getScoreboardTeamDataField(isNewerThan1_20_5);
    }
    
    public final int compareTo(final MinecraftVersion o) {
        return this.minecraftVersion.compareTo(o);
    }
    
    public String getVersionName() {
        return this.minecraftVersion.name();
    }
    
    public ServerVersion(final MinecraftVersion minecraftVersion, final int minorVersion, final String exactVersion, final boolean relocated) {
        this.minecraftVersion = minecraftVersion;
        this.minorVersion = minorVersion;
        this.exactVersion = exactVersion;
        this.relocated = relocated;
    }
    
    public MinecraftVersion getMinecraftVersion() {
        return this.minecraftVersion;
    }
    
    public int getMinorVersion() {
        return this.minorVersion;
    }
    
    public String getExactVersion() {
        return this.exactVersion;
    }
    
    public boolean isRelocated() {
        return this.relocated;
    }
    
    static {
        boolean relocated = false;
        String exactVersion = "unknown";
        MinecraftVersion version = MinecraftVersion.UNKNOWN;
        int minorVersion = 0;
        try {
            relocated = extractRelocationState();
            exactVersion = extractExactVersion(relocated);
            minorVersion = extractMinorVersion();
            for (final MinecraftVersion minecraftVersion : MinecraftVersion.values()) {
                if (exactVersion.contains(minecraftVersion.name())) {
                    version = minecraftVersion;
                    break;
                }
            }
        }
        finally {
            CURRENT = new ServerVersion(version, minorVersion, exactVersion, relocated);
        }
    }
}
