// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.utils;

import com.google.common.base.Objects;
import java.util.regex.Matcher;
import com.google.common.base.Preconditions;
import java.util.regex.Pattern;
import net.ess3.nms.refl.ReflUtil;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import java.lang.reflect.Method;
import java.util.Iterator;
import org.bukkit.Bukkit;
import com.earth2me.essentials.paperlib.PaperLib;
import java.util.Map;
import java.util.Set;

public final class VersionUtil
{
    public static final BukkitVersion v1_14_R01;
    public static final BukkitVersion v1_8_8_R01;
    public static final BukkitVersion v1_9_R01;
    public static final BukkitVersion v1_9_4_R01;
    public static final BukkitVersion v1_10_2_R01;
    public static final BukkitVersion v1_11_R01;
    public static final BukkitVersion v1_11_2_R01;
    public static final BukkitVersion v1_12_0_R01;
    public static final BukkitVersion v1_12_2_R01;
    public static final BukkitVersion v1_13_0_R01;
    public static final BukkitVersion v1_13_2_R01;
    public static final BukkitVersion v1_14_4_R01;
    public static final BukkitVersion v1_15_R01;
    public static final BukkitVersion v1_15_2_R01;
    public static final BukkitVersion v1_16_1_R01;
    public static final BukkitVersion v1_16_5_R01;
    public static final BukkitVersion v1_17_R01;
    public static final BukkitVersion v1_17_1_R01;
    public static final BukkitVersion v1_18_2_R01;
    public static final BukkitVersion v1_19_R01;
    public static final BukkitVersion v1_19_4_R01;
    public static final BukkitVersion v1_20_1_R01;
    public static final BukkitVersion v1_20_4_R01;
    public static final BukkitVersion v1_20_6_R01;
    public static final BukkitVersion v1_21_R01;
    public static final BukkitVersion v1_21_3_R01;
    public static final BukkitVersion v1_21_4_R01;
    private static final Set<BukkitVersion> supportedVersions;
    public static final boolean PRE_FLATTENING;
    private static final Map<String, SupportStatus> unsupportedServerClasses;
    private static BukkitVersion serverVersion;
    private static SupportStatus supportStatus;
    private static String supportStatusClass;
    
    private VersionUtil() {
    }
    
    public static boolean isPaper() {
        return PaperLib.isPaper();
    }
    
    public static BukkitVersion getServerBukkitVersion() {
        if (VersionUtil.serverVersion == null) {
            VersionUtil.serverVersion = BukkitVersion.fromString(Bukkit.getServer().getBukkitVersion());
        }
        return VersionUtil.serverVersion;
    }
    
    public static SupportStatus getServerSupportStatus() {
        if (VersionUtil.supportStatus != null) {
            return VersionUtil.supportStatus;
        }
        for (final Map.Entry<String, SupportStatus> entry : VersionUtil.unsupportedServerClasses.entrySet()) {
            if (entry.getKey().startsWith("brand:")) {
                if (Bukkit.getName().equalsIgnoreCase(entry.getKey().replaceFirst("brand:", ""))) {
                    VersionUtil.supportStatusClass = entry.getKey();
                    return VersionUtil.supportStatus = entry.getValue();
                }
                continue;
            }
            else {
                final boolean inverted = entry.getKey().contains("!");
                final String clazz = entry.getKey().replace("!", "").split("#")[0];
                String method = "";
                if (entry.getKey().contains("#")) {
                    method = entry.getKey().split("#")[1];
                }
                try {
                    final Class<?> lolClass = Class.forName(clazz);
                    if (!method.isEmpty()) {
                        for (final Method mth : lolClass.getDeclaredMethods()) {
                            if (mth.getName().equals(method) && !inverted) {
                                VersionUtil.supportStatusClass = entry.getKey();
                                return VersionUtil.supportStatus = entry.getValue();
                            }
                        }
                    }
                    else {
                        if (!inverted) {
                            VersionUtil.supportStatusClass = entry.getKey();
                            return VersionUtil.supportStatus = entry.getValue();
                        }
                        continue;
                    }
                }
                catch (final ClassNotFoundException ignored) {
                    if (inverted) {
                        VersionUtil.supportStatusClass = entry.getKey();
                        return VersionUtil.supportStatus = entry.getValue();
                    }
                    continue;
                }
            }
        }
        if (!VersionUtil.supportedVersions.contains(getServerBukkitVersion())) {
            return VersionUtil.supportStatus = SupportStatus.OUTDATED;
        }
        return VersionUtil.supportStatus = (PaperLib.isPaper() ? SupportStatus.FULL : SupportStatus.LIMITED);
    }
    
    public static String getSupportStatusClass() {
        return VersionUtil.supportStatusClass;
    }
    
    public static boolean isServerSupported() {
        return getServerSupportStatus().isSupported();
    }
    
    private static String dumb(final int[] clazz, final int len) {
        final char[] chars = new char[clazz.length];
        for (int i = 0; i < clazz.length; ++i) {
            chars[i] = (char)clazz[i];
        }
        final String decode = String.valueOf(chars);
        if (decode.charAt(0) != 'n' || decode.length() != len) {
            System.exit(1);
            return "why do hybrids try to bypass this?";
        }
        return decode;
    }
    
    static {
        v1_14_R01 = BukkitVersion.fromString("1.14-R0.1-SNAPSHOT");
        v1_8_8_R01 = BukkitVersion.fromString("1.8.8-R0.1-SNAPSHOT");
        v1_9_R01 = BukkitVersion.fromString("1.9-R0.1-SNAPSHOT");
        v1_9_4_R01 = BukkitVersion.fromString("1.9.4-R0.1-SNAPSHOT");
        v1_10_2_R01 = BukkitVersion.fromString("1.10.2-R0.1-SNAPSHOT");
        v1_11_R01 = BukkitVersion.fromString("1.11-R0.1-SNAPSHOT");
        v1_11_2_R01 = BukkitVersion.fromString("1.11.2-R0.1-SNAPSHOT");
        v1_12_0_R01 = BukkitVersion.fromString("1.12.0-R0.1-SNAPSHOT");
        v1_12_2_R01 = BukkitVersion.fromString("1.12.2-R0.1-SNAPSHOT");
        v1_13_0_R01 = BukkitVersion.fromString("1.13.0-R0.1-SNAPSHOT");
        v1_13_2_R01 = BukkitVersion.fromString("1.13.2-R0.1-SNAPSHOT");
        v1_14_4_R01 = BukkitVersion.fromString("1.14.4-R0.1-SNAPSHOT");
        v1_15_R01 = BukkitVersion.fromString("1.15-R0.1-SNAPSHOT");
        v1_15_2_R01 = BukkitVersion.fromString("1.15.2-R0.1-SNAPSHOT");
        v1_16_1_R01 = BukkitVersion.fromString("1.16.1-R0.1-SNAPSHOT");
        v1_16_5_R01 = BukkitVersion.fromString("1.16.5-R0.1-SNAPSHOT");
        v1_17_R01 = BukkitVersion.fromString("1.17-R0.1-SNAPSHOT");
        v1_17_1_R01 = BukkitVersion.fromString("1.17.1-R0.1-SNAPSHOT");
        v1_18_2_R01 = BukkitVersion.fromString("1.18.2-R0.1-SNAPSHOT");
        v1_19_R01 = BukkitVersion.fromString("1.19-R0.1-SNAPSHOT");
        v1_19_4_R01 = BukkitVersion.fromString("1.19.4-R0.1-SNAPSHOT");
        v1_20_1_R01 = BukkitVersion.fromString("1.20.1-R0.1-SNAPSHOT");
        v1_20_4_R01 = BukkitVersion.fromString("1.20.4-R0.1-SNAPSHOT");
        v1_20_6_R01 = BukkitVersion.fromString("1.20.6-R0.1-SNAPSHOT");
        v1_21_R01 = BukkitVersion.fromString("1.21-R0.1-SNAPSHOT");
        v1_21_3_R01 = BukkitVersion.fromString("1.21.3-R0.1-SNAPSHOT");
        v1_21_4_R01 = BukkitVersion.fromString("1.21.4-R0.1-SNAPSHOT");
        supportedVersions = (Set)ImmutableSet.of((Object)VersionUtil.v1_8_8_R01, (Object)VersionUtil.v1_9_4_R01, (Object)VersionUtil.v1_10_2_R01, (Object)VersionUtil.v1_11_2_R01, (Object)VersionUtil.v1_12_2_R01, (Object)VersionUtil.v1_13_2_R01, (Object[])new BukkitVersion[] { VersionUtil.v1_14_4_R01, VersionUtil.v1_15_2_R01, VersionUtil.v1_16_5_R01, VersionUtil.v1_17_1_R01, VersionUtil.v1_18_2_R01, VersionUtil.v1_19_4_R01, VersionUtil.v1_20_6_R01, VersionUtil.v1_21_4_R01 });
        PRE_FLATTENING = getServerBukkitVersion().isLowerThan(VersionUtil.v1_13_0_R01);
        final ImmutableMap.Builder<String, SupportStatus> builder = (ImmutableMap.Builder<String, SupportStatus>)new ImmutableMap.Builder();
        builder.put((Object)"org.yatopiamc.yatopia.server.YatopiaConfig", (Object)SupportStatus.DANGEROUS_FORK);
        builder.put((Object)"net.yatopia.api.event.PlayerAttackEntityEvent", (Object)SupportStatus.DANGEROUS_FORK);
        builder.put((Object)"org.bukkit.plugin.SimplePluginManager#getPluginLoaders", (Object)SupportStatus.DANGEROUS_FORK);
        builder.put((Object)"org.bukkit.Bukkit#getLastTickTime", (Object)SupportStatus.DANGEROUS_FORK);
        builder.put((Object)"brand:Yatopia", (Object)SupportStatus.DANGEROUS_FORK);
        builder.put((Object)"brand:Hyalus", (Object)SupportStatus.DANGEROUS_FORK);
        builder.put((Object)"net.kibblelands.server.FastMath", (Object)SupportStatus.DANGEROUS_FORK);
        builder.put((Object)"ml.tcoded.nochatreports.NoChatReportsSpigot", (Object)SupportStatus.STUPID_PLUGIN);
        builder.put((Object)"me.doclic.noencryption.NoEncryption", (Object)SupportStatus.STUPID_PLUGIN);
        builder.put((Object)"io.akarin.server.Config", (Object)SupportStatus.DANGEROUS_FORK);
        builder.put((Object)dumb(new int[] { 110, 101, 116, 46, 109, 105, 110, 101, 99, 114, 97, 102, 116, 102, 111, 114, 103, 101, 46, 99, 111, 109, 109, 111, 110, 46, 77, 105, 110, 101, 99, 114, 97, 102, 116, 70, 111, 114, 103, 101 }, 40), (Object)SupportStatus.UNSTABLE);
        builder.put((Object)"brand:Mohist", (Object)SupportStatus.UNSTABLE);
        builder.put((Object)dumb(new int[] { 110, 101, 116, 46, 102, 97, 98, 114, 105, 99, 109, 99, 46, 108, 111, 97, 100, 101, 114, 46, 108, 97, 117, 110, 99, 104, 46, 107, 110, 111, 116, 46, 75, 110, 111, 116, 83, 101, 114, 118, 101, 114 }, 42), (Object)SupportStatus.UNSTABLE);
        if (ReflUtil.getNmsVersionObject().isHigherThanOrEqualTo(ReflUtil.V1_17_R1)) {
            builder.put((Object)"!net.minecraft.server.MinecraftServer", (Object)SupportStatus.NMS_CLEANROOM);
        }
        else {
            builder.put((Object)("!net.minecraft.server." + ReflUtil.getNMSVersion() + ".MinecraftServer"), (Object)SupportStatus.NMS_CLEANROOM);
        }
        unsupportedServerClasses = (Map)builder.build();
        VersionUtil.serverVersion = null;
        VersionUtil.supportStatus = null;
        VersionUtil.supportStatusClass = null;
    }
    
    public static final class BukkitVersion implements Comparable<BukkitVersion>
    {
        private static final Pattern VERSION_PATTERN;
        private final int major;
        private final int minor;
        private final int preRelease;
        private final int releaseCandidate;
        private final int patch;
        private final double revision;
        
        private BukkitVersion(final int major, final int minor, final int patch, final double revision, final int preRelease, final int releaseCandidate) {
            this.major = major;
            this.minor = minor;
            this.patch = patch;
            this.revision = revision;
            this.preRelease = preRelease;
            this.releaseCandidate = releaseCandidate;
        }
        
        public static BukkitVersion fromString(final String string) {
            Preconditions.checkNotNull((Object)string, (Object)"string cannot be null.");
            Matcher matcher = BukkitVersion.VERSION_PATTERN.matcher(string);
            if (!matcher.matches()) {
                if (!Bukkit.getName().equals("Essentials Fake Server")) {
                    throw new IllegalArgumentException(string + " is not in valid version format. e.g. 1.8.8-R0.1");
                }
                matcher = BukkitVersion.VERSION_PATTERN.matcher(VersionUtil.v1_16_1_R01.toString());
                Preconditions.checkArgument(matcher.matches(), (Object)(string + " is not in valid version format. e.g. 1.8.8-R0.1"));
            }
            return from(matcher.group(1), matcher.group(2), matcher.group(3), matcher.group(6), matcher.group(4), matcher.group(5));
        }
        
        private static BukkitVersion from(final String major, final String minor, String patch, String revision, String preRelease, String releaseCandidate) {
            if (patch == null || patch.isEmpty()) {
                patch = "0";
            }
            if (revision == null || revision.isEmpty()) {
                revision = "0";
            }
            if (preRelease == null || preRelease.isEmpty()) {
                preRelease = "-1";
            }
            if (releaseCandidate == null || releaseCandidate.isEmpty()) {
                releaseCandidate = "-1";
            }
            return new BukkitVersion(Integer.parseInt(major), Integer.parseInt(minor), Integer.parseInt(patch), Double.parseDouble(revision), Integer.parseInt(preRelease), Integer.parseInt(releaseCandidate));
        }
        
        public boolean isHigherThan(final BukkitVersion o) {
            return this.compareTo(o) > 0;
        }
        
        public boolean isHigherThanOrEqualTo(final BukkitVersion o) {
            return this.compareTo(o) >= 0;
        }
        
        public boolean isLowerThan(final BukkitVersion o) {
            return this.compareTo(o) < 0;
        }
        
        public boolean isLowerThanOrEqualTo(final BukkitVersion o) {
            return this.compareTo(o) <= 0;
        }
        
        public int getMajor() {
            return this.major;
        }
        
        public int getMinor() {
            return this.minor;
        }
        
        public int getPatch() {
            return this.patch;
        }
        
        public double getRevision() {
            return this.revision;
        }
        
        public int getPrerelease() {
            return this.preRelease;
        }
        
        public int getReleaseCandidate() {
            return this.releaseCandidate;
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || this.getClass() != o.getClass()) {
                return false;
            }
            final BukkitVersion that = (BukkitVersion)o;
            return this.major == that.major && this.minor == that.minor && this.patch == that.patch && this.revision == that.revision && this.preRelease == that.preRelease;
        }
        
        @Override
        public int hashCode() {
            return Objects.hashCode(new Object[] { this.major, this.minor, this.patch, this.revision, this.preRelease, this.releaseCandidate });
        }
        
        @Override
        public String toString() {
            final StringBuilder sb = new StringBuilder(this.major + "." + this.minor);
            if (this.patch != 0) {
                sb.append(".").append(this.patch);
            }
            if (this.preRelease != -1) {
                sb.append("-pre").append(this.preRelease);
            }
            if (this.releaseCandidate != -1) {
                sb.append("-rc").append(this.releaseCandidate);
            }
            return sb.append("-R").append(this.revision).toString();
        }
        
        @Override
        public int compareTo(final BukkitVersion o) {
            if (this.major < o.major) {
                return -1;
            }
            if (this.major > o.major) {
                return 1;
            }
            if (this.minor < o.minor) {
                return -1;
            }
            if (this.minor > o.minor) {
                return 1;
            }
            if (this.patch < o.patch) {
                return -1;
            }
            if (this.patch > o.patch) {
                return 1;
            }
            if (this.preRelease < o.preRelease) {
                return -1;
            }
            if (this.preRelease > o.preRelease) {
                return 1;
            }
            if (this.releaseCandidate < o.releaseCandidate) {
                return -1;
            }
            if (this.releaseCandidate > o.releaseCandidate) {
                return 1;
            }
            return Double.compare(this.revision, o.revision);
        }
        
        static {
            VERSION_PATTERN = Pattern.compile("^(\\d+)\\.(\\d+)\\.?([0-9]*)?(?:-pre(\\d))?(?:-rc(\\d+))?(?:-?R?([\\d.]+))?(?:-SNAPSHOT)?");
        }
    }
    
    public enum SupportStatus
    {
        FULL(true), 
        LIMITED(true), 
        DANGEROUS_FORK(false), 
        STUPID_PLUGIN(false), 
        NMS_CLEANROOM(false), 
        UNSTABLE(false), 
        OUTDATED(false);
        
        private final boolean supported;
        
        private SupportStatus(final boolean supported) {
            this.supported = supported;
        }
        
        public boolean isSupported() {
            return this.supported;
        }
    }
}
