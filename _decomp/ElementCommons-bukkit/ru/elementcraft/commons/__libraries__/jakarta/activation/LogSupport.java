// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jakarta.activation;

import java.util.logging.Level;
import java.util.logging.Logger;

class LogSupport
{
    private static boolean debug;
    private static Logger logger;
    private static final Level level;
    
    private LogSupport() {
    }
    
    public static void log(final String msg) {
        if (LogSupport.debug) {
            System.out.println(msg);
        }
        LogSupport.logger.log(LogSupport.level, msg);
    }
    
    public static void log(final String msg, final Throwable t) {
        if (LogSupport.debug) {
            System.out.println(msg + "; Exception: " + t);
        }
        LogSupport.logger.log(LogSupport.level, msg, t);
    }
    
    public static boolean isLoggable() {
        return LogSupport.debug || LogSupport.logger.isLoggable(LogSupport.level);
    }
    
    static {
        LogSupport.debug = false;
        level = Level.FINE;
        try {
            LogSupport.debug = (Boolean.getBoolean("ru.elementcraft.commons.__libraries__.jakarta.activation.debug") || Boolean.getBoolean("ru.elementcraft.commons.__libraries__.javax.activation.debug"));
        }
        catch (final Throwable t) {}
        LogSupport.logger = Logger.getLogger("ru.elementcraft.commons.__libraries__.jakarta.activation");
    }
}
