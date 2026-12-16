// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.bukkit.util;

import com.fastasyncworldedit.core.util.ReflectionUtils;
import java.lang.reflect.Method;
import org.bukkit.Server;
import org.bukkit.Bukkit;

public class BukkitReflectionUtils
{
    private static volatile String preClassB;
    private static volatile String preClassM;
    
    public static void init() {
        final Server server = Bukkit.getServer();
        final Class<?> bukkitServerClass = server.getClass();
        String[] pas = bukkitServerClass.getName().split("\\.");
        if (pas.length == 5) {
            final String verB = pas[3];
            BukkitReflectionUtils.preClassB = "org.bukkit.craftbukkit." + verB;
        }
        try {
            final Method getHandle = bukkitServerClass.getDeclaredMethod("getHandle", (Class<?>[])new Class[0]);
            final Object handle = getHandle.invoke(server, new Object[0]);
            final Class<?> handleServerClass = handle.getClass();
            pas = handleServerClass.getName().split("\\.");
            if (pas.length == 5) {
                final String verM = pas[3];
                BukkitReflectionUtils.preClassM = "net.minecraft.server." + verM;
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    public static Class<?> getNmsClass(final String name) {
        final String className = "net.minecraft.server." + getVersion() + "." + name;
        return ReflectionUtils.getClass(className);
    }
    
    public static Class<?> getCbClass(final String name) {
        final String className = "org.bukkit.craftbukkit." + getVersion() + "." + name;
        return ReflectionUtils.getClass(className);
    }
    
    public static String getVersion() {
        final String packageName = Bukkit.getServer().getClass().getPackage().getName();
        return packageName.substring(packageName.lastIndexOf(46) + 1);
    }
    
    static {
        BukkitReflectionUtils.preClassB = null;
        BukkitReflectionUtils.preClassM = null;
    }
}
