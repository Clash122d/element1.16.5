// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.reflect;

import java.util.function.Function;
import java.util.Objects;
import javax.annotation.Nonnull;
import java.text.SimpleDateFormat;
import java.util.Locale;
import javax.annotation.Nullable;
import java.util.Comparator;

public final class MinecraftVersion implements Comparable<MinecraftVersion>
{
    public static final Comparator<MinecraftVersion> COMPARATOR;
    private static final String NEWEST_MINECRAFT_VERSION = "1.20.1";
    private static final String MINECRAFT_LAST_RELEASE_DATE = "2023-06-07";
    private final int major;
    private final int minor;
    private final int build;
    @Nullable
    private final String development;
    @Nullable
    private final SnapshotVersion snapshot;
    
    public static MinecraftVersion getRuntimeVersion() {
        return MinecraftVersions.RUNTIME_VERSION;
    }
    
    public static MinecraftVersion of(final int major, final int minor, final int build) {
        return new MinecraftVersion(major, minor, build, null, null);
    }
    
    public static MinecraftVersion parse(final String version) throws IllegalArgumentException {
        return parse(version, true);
    }
    
    public static MinecraftVersion parse(final String version, final boolean parseSnapshot) throws IllegalArgumentException {
        final String[] parts = version.split("-");
        SnapshotVersion snapshot = null;
        int[] versionComponents = new int[3];
        try {
            versionComponents = parseVersion(parts[0]);
        }
        catch (final NumberFormatException cause) {
            if (!parseSnapshot) {
                throw cause;
            }
            try {
                snapshot = SnapshotVersion.parse(parts[0]);
                final SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd", Locale.US);
                final MinecraftVersion latest = parse("1.20.1", false);
                final boolean newer = snapshot.getSnapshotDate().compareTo(format.parse("2023-06-07")) > 0;
                versionComponents[0] = latest.getMajor();
                versionComponents[1] = latest.getMinor() + (newer ? 1 : -1);
                versionComponents[2] = 0;
            }
            catch (final Exception e) {
                throw new IllegalArgumentException("Cannot parse " + parts[0], e);
            }
        }
        final int major = versionComponents[0];
        final int minor = versionComponents[1];
        final int build = versionComponents[2];
        final String development = (parts.length > 1) ? parts[1] : ((snapshot != null) ? "snapshot" : null);
        return new MinecraftVersion(major, minor, build, development, snapshot);
    }
    
    private static int[] parseVersion(final String version) {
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
    
    private MinecraftVersion(final int major, final int minor, final int build, @Nullable final String development, @Nullable final SnapshotVersion snapshot) {
        this.major = major;
        this.minor = minor;
        this.build = build;
        this.development = development;
        this.snapshot = snapshot;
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
    
    @Nullable
    public String getDevelopmentStage() {
        return this.development;
    }
    
    @Nullable
    public SnapshotVersion getSnapshot() {
        return this.snapshot;
    }
    
    public boolean isSnapshot() {
        return this.snapshot != null;
    }
    
    @Nonnull
    public String getVersion() {
        if (this.getDevelopmentStage() == null) {
            return String.format("%s.%s.%s", this.getMajor(), this.getMinor(), this.getBuild());
        }
        return String.format("%s.%s.%s-%s%s", this.getMajor(), this.getMinor(), this.getBuild(), this.getDevelopmentStage(), this.isSnapshot() ? this.snapshot : "");
    }
    
    @Override
    public int compareTo(final MinecraftVersion that) {
        return MinecraftVersion.COMPARATOR.compare(this, that);
    }
    
    public boolean isAfter(final MinecraftVersion other) {
        return this.compareTo(other) > 0;
    }
    
    public boolean isAfterOrEq(final MinecraftVersion other) {
        return this.compareTo(other) >= 0;
    }
    
    public boolean isBefore(final MinecraftVersion other) {
        return this.compareTo(other) < 0;
    }
    
    public boolean isBeforeOrEq(final MinecraftVersion other) {
        return this.compareTo(other) <= 0;
    }
    
    public boolean isBetween(final MinecraftVersion o1, final MinecraftVersion o2) {
        return (this.isAfterOrEq(o1) && this.isBeforeOrEq(o2)) || (this.isBeforeOrEq(o1) && this.isAfterOrEq(o2));
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MinecraftVersion)) {
            return false;
        }
        final MinecraftVersion other = (MinecraftVersion)obj;
        return this.getMajor() == other.getMajor() && this.getMinor() == other.getMinor() && this.getBuild() == other.getBuild() && Objects.equals(this.getDevelopmentStage(), other.getDevelopmentStage());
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
        COMPARATOR = Comparator.nullsFirst((Comparator<? super MinecraftVersion>)Comparator.comparingInt(MinecraftVersion::getMajor).thenComparingInt(MinecraftVersion::getMinor).thenComparingInt(MinecraftVersion::getBuild).thenComparing(Comparator.nullsLast(Comparator.comparing((Function<? super Object, ? extends Comparable>)MinecraftVersion::getDevelopmentStage))).thenComparing(Comparator.nullsFirst(Comparator.comparing((Function<? super Object, ? extends Comparable>)MinecraftVersion::getSnapshot))));
    }
}
