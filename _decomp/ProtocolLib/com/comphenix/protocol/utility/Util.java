// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.utility;

public final class Util
{
    private static final boolean SPIGOT;
    private static final boolean FOLIA;
    
    public static boolean classExists(final String className) {
        try {
            Class.forName(className);
            return true;
        }
        catch (final ClassNotFoundException ex) {
            return false;
        }
    }
    
    public static boolean isUsingSpigot() {
        return Util.SPIGOT;
    }
    
    public static boolean isUsingFolia() {
        return Util.FOLIA;
    }
    
    public static boolean isCurrentlyReloading() {
        final StackTraceElement[] stackTrace2;
        final StackTraceElement[] stackTrace = stackTrace2 = Thread.currentThread().getStackTrace();
        for (final StackTraceElement element : stackTrace2) {
            final String clazz = element.getClassName();
            if (clazz.startsWith("org.bukkit.craftbukkit.") && clazz.endsWith(".CraftServer") && element.getMethodName().equals("reload")) {
                return true;
            }
        }
        return false;
    }
    
    static {
        SPIGOT = classExists("org.spigotmc.SpigotConfig");
        FOLIA = classExists("io.papermc.paper.threadedregions.RegionizedServer");
    }
}
