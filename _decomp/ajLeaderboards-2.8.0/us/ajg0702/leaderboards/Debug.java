// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards;

import java.util.logging.Logger;

public class Debug
{
    private static boolean debug;
    private static Logger logger;
    private static boolean particles;
    
    public static void setLogger(final Logger logger) {
        Debug.logger = logger;
    }
    
    public static void setDebug(final boolean debug) {
        Debug.debug = debug;
        info("Debug mode " + (debug ? "enabled" : "disabled"));
    }
    
    public static void info(final String message) {
        if (!Debug.debug) {
            return;
        }
        Debug.logger.info("[DEBUG] " + message);
    }
    
    public static void setParticles(final boolean particles) {
        Debug.particles = particles;
    }
    
    public static boolean particles() {
        return Debug.particles;
    }
    
    static {
        Debug.debug = false;
        Debug.particles = false;
    }
}
