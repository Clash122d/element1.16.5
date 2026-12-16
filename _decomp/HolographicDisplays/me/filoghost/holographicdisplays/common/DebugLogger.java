// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.common;

import me.filoghost.holographicdisplays.plugin.lib.fcommons.logging.Log;

public class DebugLogger
{
    private static boolean debug;
    private static final String PREFIX = "[Debug] ";
    
    public static void setDebugEnabled(final boolean enabled) {
        DebugLogger.debug = enabled;
    }
    
    public static void info(final String msg) {
        info(msg, null);
    }
    
    public static void info(final String msg, final Throwable thrown) {
        if (DebugLogger.debug) {
            Log.info("[Debug] " + msg, thrown);
        }
    }
    
    public static void warning(final String msg) {
        warning(msg, null);
    }
    
    public static void warning(final String msg, final Throwable thrown) {
        if (DebugLogger.debug) {
            Log.warning("[Debug] " + msg, thrown);
        }
    }
    
    public static void severe(final String msg) {
        severe(msg, null);
    }
    
    public static void severe(final String msg, final Throwable thrown) {
        if (DebugLogger.debug) {
            Log.severe("[Debug] " + msg, thrown);
        }
    }
}
