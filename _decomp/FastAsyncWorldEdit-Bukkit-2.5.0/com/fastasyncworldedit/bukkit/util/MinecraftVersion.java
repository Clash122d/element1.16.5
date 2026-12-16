// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.bukkit.util;

import com.google.common.collect.ComparisonChain;
import javax.annotation.Nonnull;
import java.util.regex.Pattern;
import org.bukkit.Bukkit;
import com.sk89q.worldedit.bukkit.paperlib.PaperLib;

public class MinecraftVersion implements Comparable<MinecraftVersion>
{
    public static final MinecraftVersion NETHER;
    public static final MinecraftVersion CAVES_17;
    public static final MinecraftVersion CAVES_18;
    private static MinecraftVersion current;
    private final int major;
    private final int minor;
    private final int release;
    
    public MinecraftVersion(final int major, final int minor, final int release) {
        this.major = major;
        this.minor = minor;
        this.release = release;
    }
    
    public MinecraftVersion(final int major, final int minor) {
        this(major, minor, 0);
    }
    
    @Deprecated(since = "2.4.10", forRemoval = true)
    public MinecraftVersion() {
        final MinecraftVersion current = getCurrent();
        this.major = current.getMajor();
        this.minor = current.getMinor();
        this.release = current.getRelease();
    }
    
    public static MinecraftVersion getCurrent() {
        if (MinecraftVersion.current == null) {
            return MinecraftVersion.current = detectMinecraftVersion();
        }
        return MinecraftVersion.current;
    }
    
    private static MinecraftVersion detectMinecraftVersion() {
        int major;
        int minor;
        int release;
        if (PaperLib.isPaper()) {
            final String[] parts = Bukkit.getMinecraftVersion().split(Pattern.quote("."));
            if (parts.length != 2 && parts.length != 3) {
                throw new IllegalStateException("Failed to determine minecraft version!");
            }
            major = Integer.parseInt(parts[0]);
            minor = Integer.parseInt(parts[1]);
            release = ((parts.length == 3) ? Integer.parseInt(parts[2]) : 0);
        }
        else {
            final String[] parts = getPackageVersion().split("_");
            if (parts.length != 3) {
                throw new IllegalStateException("Failed to determine minecraft version!");
            }
            major = Integer.parseInt(parts[0].substring(1));
            minor = Integer.parseInt(parts[1]);
            release = Integer.parseInt(parts[2].substring(1));
        }
        return new MinecraftVersion(major, minor, release);
    }
    
    private static String getPackageVersion() {
        final String fullPackagePath = Bukkit.getServer().getClass().getPackage().getName();
        return fullPackagePath.substring(fullPackagePath.lastIndexOf(46) + 1);
    }
    
    public boolean isEqual(final MinecraftVersion other) {
        return this.compareTo(other) == 0;
    }
    
    public boolean isEqualOrHigherThan(final MinecraftVersion other) {
        return this.compareTo(other) >= 0;
    }
    
    public boolean isEqualOrLowerThan(final MinecraftVersion other) {
        return this.compareTo(other) <= 0;
    }
    
    public boolean isHigherThan(final MinecraftVersion other) {
        return this.compareTo(other) > 0;
    }
    
    public boolean isLowerThan(final MinecraftVersion other) {
        return this.compareTo(other) < 0;
    }
    
    public int getMajor() {
        return this.major;
    }
    
    public int getMinor() {
        return this.minor;
    }
    
    public int getRelease() {
        return this.release;
    }
    
    @Override
    public int compareTo(@Nonnull final MinecraftVersion other) {
        if (other.equals(this)) {
            return 0;
        }
        return ComparisonChain.start().compare(this.getMajor(), other.getMajor()).compare(this.getMinor(), other.getMinor()).compare(this.getRelease(), other.getRelease()).result();
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final MinecraftVersion that = (MinecraftVersion)o;
        return this.getMajor() == that.getMajor() && this.getMinor() == that.getMinor() && this.getRelease() == that.getRelease();
    }
    
    @Override
    public String toString() {
        return this.major + "." + this.minor + "." + this.release;
    }
    
    static {
        NETHER = new MinecraftVersion(1, 16);
        CAVES_17 = new MinecraftVersion(1, 17);
        CAVES_18 = new MinecraftVersion(1, 18);
        MinecraftVersion.current = null;
    }
}
