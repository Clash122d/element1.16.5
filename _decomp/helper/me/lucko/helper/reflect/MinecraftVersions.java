// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.reflect;

import org.bukkit.Bukkit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class MinecraftVersions
{
    public static final MinecraftVersion v1_20;
    public static final MinecraftVersion v1_19;
    public static final MinecraftVersion v1_18;
    public static final MinecraftVersion v1_17;
    public static final MinecraftVersion v1_16;
    public static final MinecraftVersion v1_15;
    public static final MinecraftVersion v1_14;
    public static final MinecraftVersion v1_13;
    public static final MinecraftVersion v1_12;
    public static final MinecraftVersion v1_11;
    public static final MinecraftVersion v1_10;
    public static final MinecraftVersion v1_9;
    public static final MinecraftVersion v1_8;
    public static final MinecraftVersion v1_7_8;
    public static final MinecraftVersion v1_7_2;
    public static final MinecraftVersion v1_6_1;
    public static final MinecraftVersion v1_5_0;
    public static final MinecraftVersion v1_4_2;
    private static final Pattern VERSION_PATTERN;
    static final MinecraftVersion RUNTIME_VERSION;
    
    private static MinecraftVersion parseServerVersion(final String serverVersion) {
        final Matcher version = MinecraftVersions.VERSION_PATTERN.matcher(serverVersion);
        if (version.matches() && version.group(1) != null) {
            return MinecraftVersion.parse(version.group(1));
        }
        throw new IllegalStateException("Cannot parse version String '" + serverVersion + "'");
    }
    
    private MinecraftVersions() {
    }
    
    static {
        v1_20 = MinecraftVersion.parse("1.20");
        v1_19 = MinecraftVersion.parse("1.19");
        v1_18 = MinecraftVersion.parse("1.18");
        v1_17 = MinecraftVersion.parse("1.17");
        v1_16 = MinecraftVersion.parse("1.16");
        v1_15 = MinecraftVersion.parse("1.15");
        v1_14 = MinecraftVersion.parse("1.14");
        v1_13 = MinecraftVersion.parse("1.13");
        v1_12 = MinecraftVersion.parse("1.12");
        v1_11 = MinecraftVersion.parse("1.11");
        v1_10 = MinecraftVersion.parse("1.10");
        v1_9 = MinecraftVersion.parse("1.9");
        v1_8 = MinecraftVersion.parse("1.8");
        v1_7_8 = MinecraftVersion.parse("1.7.8");
        v1_7_2 = MinecraftVersion.parse("1.7.2");
        v1_6_1 = MinecraftVersion.parse("1.6.1");
        v1_5_0 = MinecraftVersion.parse("1.5.0");
        v1_4_2 = MinecraftVersion.parse("1.4.2");
        VERSION_PATTERN = Pattern.compile(".*\\(.*MC.\\s*([a-zA-z0-9\\-\\.]+)\\s*\\)");
        RUNTIME_VERSION = parseServerVersion(Bukkit.getVersion());
    }
}
