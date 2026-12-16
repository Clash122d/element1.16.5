// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.utility;

import java.util.Objects;
import java.util.Comparator;
import com.google.common.collect.Ordering;
import com.google.common.collect.ComparisonChain;
import org.bukkit.Bukkit;
import java.util.regex.Matcher;
import java.text.SimpleDateFormat;
import java.util.Locale;
import org.bukkit.Server;
import java.util.regex.Pattern;
import java.io.Serializable;

public final class MinecraftVersion implements Comparable<MinecraftVersion>, Serializable
{
    public static final MinecraftVersion v1_21_0;
    public static final MinecraftVersion v1_20_5;
    public static final MinecraftVersion v1_20_4;
    public static final MinecraftVersion CONFIG_PHASE_PROTOCOL_UPDATE;
    public static final MinecraftVersion TRAILS_AND_TAILS;
    public static final MinecraftVersion FEATURE_PREVIEW_2;
    public static final MinecraftVersion FEATURE_PREVIEW_UPDATE;
    public static final MinecraftVersion WILD_UPDATE;
    public static final MinecraftVersion CAVES_CLIFFS_2;
    public static final MinecraftVersion CAVES_CLIFFS_1;
    public static final MinecraftVersion NETHER_UPDATE_4;
    public static final MinecraftVersion NETHER_UPDATE_2;
    public static final MinecraftVersion NETHER_UPDATE;
    public static final MinecraftVersion BEE_UPDATE;
    public static final MinecraftVersion VILLAGE_UPDATE;
    public static final MinecraftVersion AQUATIC_UPDATE;
    public static final MinecraftVersion COLOR_UPDATE;
    public static final MinecraftVersion EXPLORATION_UPDATE;
    public static final MinecraftVersion FROSTBURN_UPDATE;
    public static final MinecraftVersion COMBAT_UPDATE;
    public static final MinecraftVersion BOUNTIFUL_UPDATE;
    public static final MinecraftVersion SKIN_UPDATE;
    public static final MinecraftVersion WORLD_UPDATE;
    public static final MinecraftVersion HORSE_UPDATE;
    public static final MinecraftVersion REDSTONE_UPDATE;
    public static final MinecraftVersion SCARY_UPDATE;
    public static final MinecraftVersion LATEST;
    private static final long serialVersionUID = -8695133558996459770L;
    private static final Pattern VERSION_PATTERN;
    private static MinecraftVersion currentVersion;
    private final int major;
    private final int minor;
    private final int build;
    private final String development;
    private final SnapshotVersion snapshot;
    private volatile Boolean atCurrentOrAbove;
    
    public MinecraftVersion(final Server server) {
        this(extractVersion(server.getVersion()));
    }
    
    public MinecraftVersion(final String versionOnly) {
        this(versionOnly, true);
    }
    
    private MinecraftVersion(final String versionOnly, final boolean parseSnapshot) {
        final String[] section = versionOnly.split("-");
        SnapshotVersion snapshot = null;
        int[] numbers = new int[3];
        try {
            numbers = this.parseVersion(section[0]);
        }
        catch (final NumberFormatException cause) {
            if (!parseSnapshot) {
                throw cause;
            }
            try {
                snapshot = new SnapshotVersion(section[0]);
                final SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd", Locale.US);
                final MinecraftVersion latest = new MinecraftVersion("1.21.1", false);
                final boolean newer = snapshot.getSnapshotDate().compareTo(format.parse("2024-08-08")) > 0;
                numbers[0] = latest.getMajor();
                numbers[1] = latest.getMinor() + (newer ? 1 : -1);
            }
            catch (final Exception e) {
                throw new IllegalStateException("Cannot parse " + section[0], e);
            }
        }
        this.major = numbers[0];
        this.minor = numbers[1];
        this.build = numbers[2];
        this.development = ((section.length > 1) ? section[1] : ((snapshot != null) ? "snapshot" : null));
        this.snapshot = snapshot;
    }
    
    public MinecraftVersion(final int major, final int minor, final int build) {
        this(major, minor, build, null);
    }
    
    public MinecraftVersion(final int major, final int minor, final int build, final String development) {
        this.major = major;
        this.minor = minor;
        this.build = build;
        this.development = development;
        this.snapshot = null;
    }
    
    public static String extractVersion(final String text) {
        final Matcher version = MinecraftVersion.VERSION_PATTERN.matcher(text);
        if (version.matches() && version.group(1) != null) {
            return version.group(1);
        }
        throw new IllegalStateException("Cannot parse version String '" + text + "'");
    }
    
    public static MinecraftVersion fromServerVersion(final String serverVersion) {
        return new MinecraftVersion(extractVersion(serverVersion));
    }
    
    public static MinecraftVersion getCurrentVersion() {
        if (MinecraftVersion.currentVersion == null) {
            MinecraftVersion.currentVersion = fromServerVersion(Bukkit.getVersion());
        }
        return MinecraftVersion.currentVersion;
    }
    
    public static void setCurrentVersion(final MinecraftVersion version) {
        MinecraftVersion.currentVersion = version;
    }
    
    private static boolean atOrAbove(final MinecraftVersion version) {
        return getCurrentVersion().isAtLeast(version);
    }
    
    private int[] parseVersion(final String version) {
        final String[] elements = version.split("\\.");
        final int[] numbers = new int[3];
        if (elements.length < 1) {
            throw new IllegalStateException("Corrupt MC version: " + version);
        }
        for (int i = 0; i < Math.min(numbers.length, elements.length); ++i) {
            numbers[i] = Integer.parseInt(elements[i].trim());
        }
        return numbers;
    }
    
    public int getMajor() {
        return this.major;
    }
    
    public int getMinor() {
        return this.minor;
    }
    
    public int getBuild() {
        return this.build;
    }
    
    public String getDevelopmentStage() {
        return this.development;
    }
    
    public SnapshotVersion getSnapshot() {
        return this.snapshot;
    }
    
    public boolean isSnapshot() {
        return this.snapshot != null;
    }
    
    public boolean atOrAbove() {
        if (this.atCurrentOrAbove == null) {
            this.atCurrentOrAbove = atOrAbove(this);
        }
        return this.atCurrentOrAbove;
    }
    
    public String getVersion() {
        if (this.getDevelopmentStage() == null) {
            return String.format("%s.%s.%s", this.getMajor(), this.getMinor(), this.getBuild());
        }
        return String.format("%s.%s.%s-%s%s", this.getMajor(), this.getMinor(), this.getBuild(), this.getDevelopmentStage(), this.isSnapshot() ? this.snapshot : "");
    }
    
    @Override
    public int compareTo(final MinecraftVersion o) {
        if (o == null) {
            return 1;
        }
        return ComparisonChain.start().compare(this.getMajor(), o.getMajor()).compare(this.getMinor(), o.getMinor()).compare(this.getBuild(), o.getBuild()).compare((Object)this.getDevelopmentStage(), (Object)o.getDevelopmentStage(), (Comparator)Ordering.natural().nullsLast()).compare((Object)this.getSnapshot(), (Object)o.getSnapshot(), (Comparator)Ordering.natural().nullsFirst()).result();
    }
    
    public boolean isAtLeast(final MinecraftVersion other) {
        return other != null && this.compareTo(other) >= 0;
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (obj instanceof MinecraftVersion) {
            final MinecraftVersion other = (MinecraftVersion)obj;
            return this.getMajor() == other.getMajor() && this.getMinor() == other.getMinor() && this.getBuild() == other.getBuild() && Objects.equals(this.getDevelopmentStage(), other.getDevelopmentStage());
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.getMajor(), this.getMinor(), this.getBuild());
    }
    
    @Override
    public String toString() {
        return String.format("(MC: %s)", this.getVersion());
    }
    
    static {
        v1_21_0 = new MinecraftVersion("1.21.0");
        v1_20_5 = new MinecraftVersion("1.20.5");
        v1_20_4 = new MinecraftVersion("1.20.4");
        CONFIG_PHASE_PROTOCOL_UPDATE = new MinecraftVersion("1.20.2");
        TRAILS_AND_TAILS = new MinecraftVersion("1.20");
        FEATURE_PREVIEW_2 = new MinecraftVersion("1.19.4");
        FEATURE_PREVIEW_UPDATE = new MinecraftVersion("1.19.3");
        WILD_UPDATE = new MinecraftVersion("1.19");
        CAVES_CLIFFS_2 = new MinecraftVersion("1.18");
        CAVES_CLIFFS_1 = new MinecraftVersion("1.17");
        NETHER_UPDATE_4 = new MinecraftVersion("1.16.4");
        NETHER_UPDATE_2 = new MinecraftVersion("1.16.2");
        NETHER_UPDATE = new MinecraftVersion("1.16");
        BEE_UPDATE = new MinecraftVersion("1.15");
        VILLAGE_UPDATE = new MinecraftVersion("1.14");
        AQUATIC_UPDATE = new MinecraftVersion("1.13");
        COLOR_UPDATE = new MinecraftVersion("1.12");
        EXPLORATION_UPDATE = new MinecraftVersion("1.11");
        FROSTBURN_UPDATE = new MinecraftVersion("1.10");
        COMBAT_UPDATE = new MinecraftVersion("1.9");
        BOUNTIFUL_UPDATE = new MinecraftVersion("1.8");
        SKIN_UPDATE = new MinecraftVersion("1.7.8");
        WORLD_UPDATE = new MinecraftVersion("1.7.2");
        HORSE_UPDATE = new MinecraftVersion("1.6.1");
        REDSTONE_UPDATE = new MinecraftVersion("1.5.0");
        SCARY_UPDATE = new MinecraftVersion("1.4.2");
        LATEST = MinecraftVersion.v1_21_0;
        VERSION_PATTERN = Pattern.compile(".*\\(.*MC.\\s*([a-zA-z0-9\\-.]+).*");
    }
}
