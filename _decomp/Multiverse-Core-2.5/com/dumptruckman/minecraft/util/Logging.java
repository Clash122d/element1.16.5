// 
// Decompiled by Procyon v0.6.0
// 

package com.dumptruckman.minecraft.util;

import java.util.logging.LogRecord;
import java.util.IllegalFormatException;
import java.util.logging.Level;
import java.io.File;
import java.util.logging.Logger;
import org.bukkit.plugin.Plugin;

public class Logging
{
    static final String ORIGINAL_NAME;
    static final String ORIGINAL_VERSION = "v.???";
    static final String ORIGINAL_DEBUG = "-Debug";
    static final boolean SHOW_CONFIG = true;
    static final InterceptedLogger LOG;
    static String name;
    static String version;
    static String debug;
    static DebugLog debugLog;
    static Plugin plugin;
    static volatile boolean showConfig;
    
    static {
        ORIGINAL_NAME = Logging.class.getSimpleName();
        LOG = new InterceptedLogger(Logger.getLogger("Minecraft"));
        Logging.name = Logging.ORIGINAL_NAME;
        Logging.version = "v.???";
        Logging.debug = "-Debug";
        Logging.debugLog = null;
        Logging.plugin = null;
        Logging.showConfig = true;
    }
    
    protected Logging() {
        throw new AssertionError();
    }
    
    public static synchronized void init(final Plugin plugin) {
        if (Logging.plugin != null) {
            shutdown();
        }
        Logging.name = plugin.getName();
        Logging.version = plugin.getDescription().getVersion();
        DebugLog.init(Logging.name, getDebugFileName(plugin));
        setDebugLevel(0);
        Logging.plugin = plugin;
    }
    
    static synchronized String getDebugFileName(final Plugin plugin) {
        return plugin.getDataFolder() + File.separator + "debug.log";
    }
    
    public static synchronized void shutdown() {
        closeDebugLog();
        DebugLog.shutdown();
        Logging.plugin = null;
        Logging.name = Logging.ORIGINAL_NAME;
        Logging.version = "v.???";
        Logging.debug = "-Debug";
        Logging.showConfig = true;
    }
    
    static synchronized void closeDebugLog() {
        if (Logging.debugLog != null) {
            Logging.debugLog.close();
            Logging.debugLog = null;
        }
    }
    
    public static synchronized void setDebugLevel(final int debugLevel) {
        if (debugLevel > 3 || debugLevel < 0) {
            throw new IllegalArgumentException("debugLevel must be between 0 and 3!");
        }
        if (debugLevel > 0) {
            Logging.debugLog = DebugLog.getDebugLogger();
        }
        else {
            closeDebugLog();
        }
        DebugLog.setDebugLevel(debugLevel);
    }
    
    public static synchronized int getDebugLevel() {
        return DebugLog.getDebugLevel();
    }
    
    public static void setShowingConfig(final boolean showConfig) {
        Logging.showConfig = showConfig;
    }
    
    public static boolean isShowingConfig() {
        return Logging.showConfig;
    }
    
    public static synchronized String getPrefixedMessage(final String message, final boolean showVersion) {
        final StringBuilder builder = new StringBuilder("[").append(Logging.name);
        if (showVersion) {
            builder.append(" ").append(Logging.version);
        }
        builder.append("] ").append(message);
        return builder.toString();
    }
    
    public static synchronized void setDebugPrefix(final String debugPrefix) {
        Logging.debug = debugPrefix;
    }
    
    public static synchronized String getDebugString(final String message) {
        return "[" + Logging.name + Logging.debug + "] " + message;
    }
    
    public static Logger getLogger() {
        return Logging.LOG;
    }
    
    public static synchronized void log(final boolean showVersion, final Level level, final String message, final Object... args) {
        final int debugLevel = getDebugLevel();
        if ((level == Level.FINE && debugLevel >= 1) || (level == Level.FINER && debugLevel >= 2) || (level == Level.FINEST && debugLevel >= 3)) {
            debug(Level.INFO, message, args);
        }
        else if (level != Level.FINE && level != Level.FINER && level != Level.FINEST && (level != Level.CONFIG || Logging.showConfig)) {
            if (level == Level.CONFIG) {
                Logging.LOG._log(Level.INFO, getPrefixedMessage(format(message, args), showVersion));
            }
            else {
                Logging.LOG._log(level, getPrefixedMessage(format(message, args), showVersion));
            }
        }
    }
    
    private static String format(final String message, final Object[] args) {
        try {
            return String.format(message, args);
        }
        catch (final IllegalFormatException e) {
            getLogger().fine("Illegal format in the following message:");
            return message;
        }
    }
    
    public static void log(final Level level, final String message, final Object... args) {
        log(false, level, message, args);
    }
    
    static void debug(final Level level, final String message, final Object... args) {
        Logging.LOG._log(level, getDebugString(format(message, args)));
    }
    
    public static void fine(final String message, final Object... args) {
        log(false, Level.FINE, message, args);
    }
    
    public static void finer(final String message, final Object... args) {
        log(false, Level.FINER, message, args);
    }
    
    public static void finest(final String message, final Object... args) {
        log(false, Level.FINEST, message, args);
    }
    
    public static void config(final String message, final Object... args) {
        log(false, Level.CONFIG, message, args);
    }
    
    public static void info(final String message, final Object... args) {
        log(false, Level.INFO, message, args);
    }
    
    public static void warning(final String message, final Object... args) {
        log(false, Level.WARNING, message, args);
    }
    
    public static void severe(final String message, final Object... args) {
        log(false, Level.SEVERE, message, args);
    }
    
    static class InterceptedLogger extends Logger
    {
        final Logger logger;
        
        InterceptedLogger(final Logger logger) {
            super(logger.getName(), logger.getResourceBundleName());
            this.logger = logger;
        }
        
        synchronized void _log(final Level level, final String message) {
            final LogRecord record = new LogRecord(level, message);
            record.setLoggerName(this.getName());
            record.setResourceBundle(this.getResourceBundle());
            this._log(record);
        }
        
        synchronized void _log(final LogRecord record) {
            this.logger.log(record);
            if (Logging.debugLog != null) {
                Logging.debugLog.log(record);
            }
        }
        
        @Override
        public synchronized void log(final LogRecord record) {
            final Level level = record.getLevel();
            final String message = record.getMessage();
            final int debugLevel = Logging.getDebugLevel();
            if ((level == Level.FINE && debugLevel >= 1) || (level == Level.FINER && debugLevel >= 2) || (level == Level.FINEST && debugLevel >= 3)) {
                record.setLevel(Level.INFO);
                record.setMessage(Logging.getDebugString(message));
                Logging.LOG._log(record);
            }
            else if (level != Level.FINE && level != Level.FINER && level != Level.FINEST && (level != Level.CONFIG || Logging.showConfig)) {
                if (level == Level.CONFIG) {
                    record.setLevel(Level.INFO);
                }
                record.setMessage(Logging.getPrefixedMessage(message, false));
                Logging.LOG._log(record);
            }
        }
    }
}
