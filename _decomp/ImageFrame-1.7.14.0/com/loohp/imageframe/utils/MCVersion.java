// 
// Decompiled by Procyon v0.6.0
// 

package com.loohp.imageframe.utils;

import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.bukkit.Bukkit;

public enum MCVersion
{
    V1_21_4("1.21.4", "1_21_R3", 30), 
    V1_21_3("1.21.3", "1_21_R2", 29), 
    V1_21_2("1.21.2", "1_21_R2", 28), 
    V1_21_1("1.21.1", "1_21_R1", 27), 
    V1_21("1.21", "1_21_R1", 26), 
    V1_20_6("1.20.6", "1_20_R4", 25), 
    V1_20_5("1.20.5", "1_20_R4", 24), 
    V1_20_3("1.20.3", "1_20_R3", 23), 
    V1_20_2("1.20.2", "1_20_R2", 22), 
    V1_20("1.20", "1_20_R1", 21), 
    V1_19_4("1.19.4", "1_19_R3", 20), 
    V1_19_3("1.19.3", "1_19_R2", 19), 
    V1_19("1.19", "1_19_R1", 18), 
    V1_18_2("1.18.2", "1_18_R2", 17), 
    V1_18("1.18", "1_18_R1", 16), 
    V1_17("1.17", "1_17_R1", 15), 
    V1_16_4("1.16.4", "1_16_R3", 14), 
    V1_16_2("1.16.2", "1_16_R2", 13), 
    V1_16("1.16", "1_16_R1", 12), 
    V1_15("1.15", "1_15_R1", 11), 
    V1_14("1.14", "1_14_R1", 10), 
    V1_13_1("1.13.1", "1_13_R2", 9), 
    V1_13("1.13", "1_13_R1", 8), 
    V1_12("1.12", "1_12_R1", 7), 
    V1_11("1.11", "1_11_R1", 6), 
    V1_10("1.10", "1_10_R1", 5), 
    V1_9_4("1.9.4", "1_9_R2", 4), 
    V1_9("1.9", "1_9_R1", 3), 
    V1_8_4("1.8.4", "1_8_R3", 2), 
    V1_8_3("1.8.3", "1_8_R2", 1), 
    V1_8("1.8", "1_8_R1", 0), 
    UNSUPPORTED("Unsupported", (String)null, -1);
    
    public static final MCVersion MINIMUM_SUPPORTED_VERSION;
    private static final MCVersion[] SUPPORTED_VALUES;
    private final String name;
    private final String packageName;
    private final int shortNum;
    
    public static MCVersion resolve() {
        final MCVersion version = fromVersion(Bukkit.getVersion());
        if (version.isSupported()) {
            return version;
        }
        return fromPackageName(Bukkit.getServer().getClass().getPackage().getName());
    }
    
    public static MCVersion fromVersion(final String bukkitVersion) {
        final Pattern versionPattern = Pattern.compile("(?i)\\(MC:? ([0-9]+\\.[0-9]+(?:\\.[0-9]+)?)\\)");
        final Matcher matcher = versionPattern.matcher(bukkitVersion);
        if (matcher.find()) {
            final String minecraftVersion = matcher.group(1);
            for (final MCVersion version : MCVersion.SUPPORTED_VALUES) {
                if (minecraftVersion.equals(version.getMinecraftVersion())) {
                    return version;
                }
            }
        }
        return MCVersion.UNSUPPORTED;
    }
    
    public static MCVersion fromPackageName(final String packageName) {
        for (final MCVersion version : MCVersion.SUPPORTED_VALUES) {
            if (packageName.contains(version.getPackageName())) {
                return version;
            }
        }
        return MCVersion.UNSUPPORTED;
    }
    
    public static MCVersion fromNumber(final int number) {
        for (final MCVersion version : MCVersion.SUPPORTED_VALUES) {
            if (version.shortNum == number) {
                return version;
            }
        }
        return MCVersion.UNSUPPORTED;
    }
    
    private MCVersion(final String name, final String packageName, final int shortNum) {
        this.name = name;
        this.packageName = packageName;
        this.shortNum = shortNum;
    }
    
    @Override
    public String toString() {
        return this.name;
    }
    
    public String getMinecraftVersion() {
        return this.name;
    }
    
    public String getPackageName() {
        return this.packageName;
    }
    
    public int getNumber() {
        return this.shortNum;
    }
    
    public int compareWith(final MCVersion version) {
        return this.shortNum - version.shortNum;
    }
    
    public boolean isOlderThan(final MCVersion version) {
        return this.compareWith(version) < 0;
    }
    
    public boolean isOlderOrEqualTo(final MCVersion version) {
        return this.compareWith(version) <= 0;
    }
    
    public boolean isNewerThan(final MCVersion version) {
        return this.compareWith(version) > 0;
    }
    
    public boolean isNewerOrEqualTo(final MCVersion version) {
        return this.compareWith(version) >= 0;
    }
    
    public boolean isBetweenInclusively(final MCVersion v1, final MCVersion v2) {
        final int difference = v1.compareWith(v2);
        if (difference == 0) {
            return this.equals(v1);
        }
        if (difference < 0) {
            return this.isNewerOrEqualTo(v1) && this.isOlderOrEqualTo(v2);
        }
        return this.isNewerOrEqualTo(v2) && this.isOlderOrEqualTo(v1);
    }
    
    public boolean isLegacy() {
        return this.isOlderOrEqualTo(MCVersion.V1_12);
    }
    
    public boolean isOld() {
        return this.isOlderOrEqualTo(MCVersion.V1_8_4);
    }
    
    public boolean isSupported() {
        return this.shortNum >= MCVersion.MINIMUM_SUPPORTED_VERSION.shortNum;
    }
    
    public boolean isLegacyRGB() {
        return this.isOlderThan(MCVersion.V1_16);
    }
    
    static {
        MINIMUM_SUPPORTED_VERSION = MCVersion.V1_16;
        SUPPORTED_VALUES = Arrays.stream(values()).filter(v -> v.isSupported()).toArray(MCVersion[]::new);
    }
}
