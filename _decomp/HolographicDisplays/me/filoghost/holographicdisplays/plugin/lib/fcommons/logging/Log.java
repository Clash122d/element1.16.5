// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.lib.fcommons.logging;

import me.filoghost.holographicdisplays.plugin.lib.fcommons.FCommons;
import java.util.logging.Level;

public class Log
{
    public static void info(final String msg) {
        info(msg, null);
    }
    
    public static void info(final String msg, final Throwable thrown) {
        log(Level.INFO, msg, thrown);
    }
    
    public static void warning(final String msg) {
        warning(msg, null);
    }
    
    public static void warning(final String msg, final Throwable thrown) {
        log(Level.WARNING, msg, thrown);
    }
    
    public static void severe(final String msg) {
        severe(msg, null);
    }
    
    public static void severe(final String msg, final Throwable thrown) {
        log(Level.SEVERE, msg, thrown);
    }
    
    private static void log(final Level level, final String msg, final Throwable thrown) {
        FCommons.getPluginInstance().getLogger().log(level, msg, thrown);
    }
}
