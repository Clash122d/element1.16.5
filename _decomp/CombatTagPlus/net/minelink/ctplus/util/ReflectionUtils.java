// 
// Decompiled by Procyon v0.6.0
// 

package net.minelink.ctplus.util;

import org.bukkit.Bukkit;

public final class ReflectionUtils
{
    public static final String API_VERSION;
    
    public static Class<?> getClass(final String className) {
        try {
            return Class.forName(className);
        }
        catch (final ClassNotFoundException e) {
            return null;
        }
    }
    
    public static Class<?> getCompatClass(final String className) {
        return getClass("net.minelink.ctplus.compat." + ReflectionUtils.API_VERSION + "." + className);
    }
    
    public static Class<?> getNmsClass(final String className) throws Exception {
        return getClass("net.minecraft.server." + ReflectionUtils.API_VERSION + "." + className);
    }
    
    public static Class<?> getObcClass(final String className) throws Exception {
        return getClass("org.bukkit.craftbukkit." + ReflectionUtils.API_VERSION + "." + className);
    }
    
    static {
        API_VERSION = Bukkit.getServer().getClass().getPackage().getName().split("\\.")[3];
    }
}
