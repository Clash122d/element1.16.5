// 
// Decompiled by Procyon v0.6.0
// 

package com.loohp.imageframe.utils;

public class ModernEventsUtils
{
    private static boolean init;
    private static boolean modernEventsExist;
    
    public static boolean modernEventsExists() {
        if (ModernEventsUtils.init) {
            return ModernEventsUtils.modernEventsExist;
        }
        try {
            Class.forName("org.bukkit.event.world.EntitiesLoadEvent");
            return ModernEventsUtils.modernEventsExist = true;
        }
        catch (final ClassNotFoundException e) {
            return ModernEventsUtils.modernEventsExist = false;
        }
        finally {
            ModernEventsUtils.init = true;
        }
    }
    
    static {
        ModernEventsUtils.init = false;
        ModernEventsUtils.modernEventsExist = false;
    }
}
