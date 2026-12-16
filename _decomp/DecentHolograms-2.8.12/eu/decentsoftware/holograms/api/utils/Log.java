// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.api.utils;

import eu.decentsoftware.holograms.api.DecentHologramsAPI;
import lombok.Generated;
import java.util.logging.Level;
import java.util.logging.Logger;

public final class Log
{
    private static final Logger LOGGER;
    
    public static void info(final String message) {
        Log.LOGGER.info(message);
    }
    
    public static void info(final String message, final Object... args) {
        Log.LOGGER.info(() -> String.format(message, args));
    }
    
    public static void info(final String message, final Throwable throwable) {
        Log.LOGGER.log(Level.INFO, message, throwable);
    }
    
    public static void info(final String message, final Throwable throwable, final Object... args) {
        Log.LOGGER.log(Level.INFO, throwable, () -> String.format(message, args));
    }
    
    public static void warn(final String message) {
        Log.LOGGER.warning(message);
    }
    
    public static void warn(final String message, final Object... args) {
        Log.LOGGER.warning(() -> String.format(message, args));
    }
    
    public static void warn(final String message, final Throwable throwable) {
        Log.LOGGER.log(Level.WARNING, message, throwable);
    }
    
    public static void warn(final String message, final Throwable throwable, final Object... args) {
        Log.LOGGER.log(Level.WARNING, throwable, () -> String.format(message, args));
    }
    
    public static void error(final String message) {
        Log.LOGGER.severe(message);
    }
    
    public static void error(final String message, final Object... args) {
        Log.LOGGER.severe(() -> String.format(message, args));
    }
    
    public static void error(final String message, final Throwable throwable) {
        Log.LOGGER.log(Level.SEVERE, message, throwable);
    }
    
    public static void error(final String message, final Throwable throwable, final Object... args) {
        Log.LOGGER.log(Level.SEVERE, throwable, () -> String.format(message, args));
    }
    
    @Generated
    private Log() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
    
    static {
        LOGGER = DecentHologramsAPI.get().getLogger();
    }
}
