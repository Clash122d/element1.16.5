// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol;

import com.comphenix.protocol.error.BasicErrorReporter;
import org.apache.commons.lang.Validate;
import com.comphenix.protocol.error.ErrorReporter;
import com.comphenix.protocol.scheduler.ProtocolScheduler;
import org.bukkit.plugin.Plugin;

public class ProtocolLibrary
{
    public static final String MINIMUM_MINECRAFT_VERSION = "1.8";
    public static final String MAXIMUM_MINECRAFT_VERSION = "1.21.1";
    public static final String MINECRAFT_LAST_RELEASE_DATE = "2024-08-08";
    private static Plugin plugin;
    private static ProtocolConfig config;
    private static ProtocolManager manager;
    private static ProtocolScheduler scheduler;
    private static ErrorReporter reporter;
    private static boolean updatesDisabled;
    private static boolean initialized;
    
    protected static void init(final Plugin plugin, final ProtocolConfig config, final ProtocolManager manager, final ProtocolScheduler scheduler, final ErrorReporter reporter) {
        Validate.isTrue(!ProtocolLibrary.initialized, "ProtocolLib has already been initialized.");
        ProtocolLibrary.plugin = plugin;
        ProtocolLibrary.config = config;
        ProtocolLibrary.manager = manager;
        ProtocolLibrary.reporter = reporter;
        ProtocolLibrary.scheduler = scheduler;
        ProtocolLibrary.initialized = true;
    }
    
    public static Plugin getPlugin() {
        return ProtocolLibrary.plugin;
    }
    
    public static ProtocolConfig getConfig() {
        return ProtocolLibrary.config;
    }
    
    public static ProtocolManager getProtocolManager() {
        return ProtocolLibrary.manager;
    }
    
    public static ProtocolScheduler getScheduler() {
        return ProtocolLibrary.scheduler;
    }
    
    public static ErrorReporter getErrorReporter() {
        return ProtocolLibrary.reporter;
    }
    
    public static void disableUpdates() {
        ProtocolLibrary.updatesDisabled = true;
    }
    
    public static boolean updatesDisabled() {
        return ProtocolLibrary.updatesDisabled;
    }
    
    static {
        ProtocolLibrary.reporter = new BasicErrorReporter();
    }
}
