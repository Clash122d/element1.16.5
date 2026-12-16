// 
// Decompiled by Procyon v0.6.0
// 

package net.diecode.killermoney;

public class Logger
{
    private static final java.util.logging.Logger logger;
    private static final String consolePrefix = "[KillerMoney] ";
    
    public static void info(final String message) {
        Logger.logger.info("[KillerMoney] " + message);
    }
    
    public static void debug(final String message) {
        Logger.logger.info("[KillerMoney] [DEBUG] " + message);
    }
    
    public static void warning(final String message) {
        Logger.logger.warning("[KillerMoney] " + message);
    }
    
    static {
        logger = java.util.logging.Logger.getLogger("[Minecraft]");
    }
}
