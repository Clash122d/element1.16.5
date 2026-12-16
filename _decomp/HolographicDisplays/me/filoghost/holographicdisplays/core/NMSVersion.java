// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.core;

import me.filoghost.holographicdisplays.nms.v1_19_R3.VersionNMSManager;
import java.util.regex.Matcher;
import org.bukkit.Bukkit;
import java.util.regex.Pattern;
import me.filoghost.holographicdisplays.nms.common.NMSManager;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.logging.ErrorCollector;

public enum NMSVersion
{
    v1_8_R1(NMSManagerFactory.outdatedVersion("1.8.4")), 
    v1_8_R2(NMSManagerFactory.outdatedVersion("1.8.4")), 
    v1_8_R3(errorCollector -> new me.filoghost.holographicdisplays.nms.v1_8_R3.VersionNMSManager(errorCollector)), 
    v1_9_R1(NMSManagerFactory.outdatedVersion("1.9.4")), 
    v1_9_R2(errorCollector -> new me.filoghost.holographicdisplays.nms.v1_9_R2.VersionNMSManager(errorCollector)), 
    v1_10_R1(errorCollector -> new me.filoghost.holographicdisplays.nms.v1_10_R1.VersionNMSManager(errorCollector)), 
    v1_11_R1(errorCollector -> new me.filoghost.holographicdisplays.nms.v1_11_R1.VersionNMSManager(errorCollector)), 
    v1_12_R1(errorCollector -> new me.filoghost.holographicdisplays.nms.v1_12_R1.VersionNMSManager(errorCollector)), 
    v1_13_R1(NMSManagerFactory.outdatedVersion("1.13.1")), 
    v1_13_R2(errorCollector -> new me.filoghost.holographicdisplays.nms.v1_13_R2.VersionNMSManager(errorCollector)), 
    v1_14_R1(errorCollector -> new me.filoghost.holographicdisplays.nms.v1_14_R1.VersionNMSManager(errorCollector)), 
    v1_15_R1(errorCollector -> new me.filoghost.holographicdisplays.nms.v1_15_R1.VersionNMSManager(errorCollector)), 
    v1_16_R1(NMSManagerFactory.outdatedVersion("1.16.4")), 
    v1_16_R2(NMSManagerFactory.outdatedVersion("1.16.4")), 
    v1_16_R3(errorCollector -> new me.filoghost.holographicdisplays.nms.v1_16_R3.VersionNMSManager(errorCollector)), 
    v1_17_R1(errorCollector -> new me.filoghost.holographicdisplays.nms.v1_17_R1.VersionNMSManager(errorCollector)), 
    v1_18_R1(errorCollector -> new me.filoghost.holographicdisplays.nms.v1_18_R1.VersionNMSManager(errorCollector)), 
    v1_18_R2(errorCollector -> new me.filoghost.holographicdisplays.nms.v1_18_R2.VersionNMSManager(errorCollector)), 
    v1_19_R1(errorCollector -> new me.filoghost.holographicdisplays.nms.v1_19_R1.VersionNMSManager(errorCollector)), 
    v1_19_R2(errorCollector -> new me.filoghost.holographicdisplays.nms.v1_19_R2.VersionNMSManager(errorCollector)), 
    v1_19_R3(errorCollector -> new VersionNMSManager(errorCollector)), 
    UNKNOWN(NMSManagerFactory.unknownVersion());
    
    private static final NMSVersion CURRENT_VERSION;
    private final NMSManagerFactory nmsManagerFactory;
    
    private NMSVersion(final NMSManagerFactory nmsManagerFactory) {
        this.nmsManagerFactory = nmsManagerFactory;
    }
    
    public NMSManager createNMSManager(final ErrorCollector errorCollector) throws OutdatedVersionException, UnknownVersionException {
        return this.nmsManagerFactory.create(errorCollector);
    }
    
    public static NMSVersion getCurrent() {
        return NMSVersion.CURRENT_VERSION;
    }
    
    private static NMSVersion detectCurrentVersion() {
        final Matcher matcher = Pattern.compile("v\\d+_\\d+_R\\d+").matcher(Bukkit.getServer().getClass().getPackage().getName());
        if (!matcher.find()) {
            return NMSVersion.UNKNOWN;
        }
        final String nmsVersionName = matcher.group();
        try {
            return valueOf(nmsVersionName);
        }
        catch (final IllegalArgumentException e) {
            return NMSVersion.UNKNOWN;
        }
    }
    
    static {
        CURRENT_VERSION = detectCurrentVersion();
    }
    
    @FunctionalInterface
    private interface NMSManagerFactory
    {
        NMSManager create(final ErrorCollector p0) throws UnknownVersionException, OutdatedVersionException;
        
        default NMSManagerFactory unknownVersion() {
            return errorCollector -> {
                throw new UnknownVersionException();
            };
        }
        
        default NMSManagerFactory outdatedVersion(final String minimumSupportedVersion) {
            return errorCollector -> {
                throw new OutdatedVersionException(minimumSupportedVersion);
            };
        }
    }
    
    public static class UnknownVersionException extends Exception
    {
    }
    
    public static class OutdatedVersionException extends Exception
    {
        private final String minimumSupportedVersion;
        
        public OutdatedVersionException(final String minimumSupportedVersion) {
            this.minimumSupportedVersion = minimumSupportedVersion;
        }
        
        public String getMinimumSupportedVersion() {
            return this.minimumSupportedVersion;
        }
    }
}
