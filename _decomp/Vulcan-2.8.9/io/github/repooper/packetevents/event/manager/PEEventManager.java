// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.event.manager;

public class PEEventManager implements EventManager
{
    public static final EventManagerLegacy EVENT_MANAGER_LEGACY;
    public static final EventManagerModern EVENT_MANAGER_MODERN;
    private static boolean Vulcan_g;
    
    static {
        EVENT_MANAGER_LEGACY = new EventManagerLegacy();
        final boolean b = true;
        EVENT_MANAGER_MODERN = new EventManagerModern();
        Vulcan_r(b);
    }
    
    public static void Vulcan_r(final boolean vulcan_g) {
        PEEventManager.Vulcan_g = vulcan_g;
    }
    
    public static boolean Vulcan_G() {
        return PEEventManager.Vulcan_g;
    }
    
    public static boolean Vulcan_F() {
        final boolean vulcan_G = Vulcan_G();
        try {
            if (!vulcan_G) {
                return true;
            }
        }
        catch (final RuntimeException ex) {
            throw b(ex);
        }
        return false;
    }
    
    private static RuntimeException b(final RuntimeException ex) {
        return ex;
    }
}
