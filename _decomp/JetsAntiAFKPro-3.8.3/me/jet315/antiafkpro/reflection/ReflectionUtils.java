// 
// Decompiled by Procyon v0.6.0
// 

package me.jet315.antiafkpro.reflection;

import org.bukkit.Bukkit;
import java.lang.reflect.Method;

public class ReflectionUtils
{
    public static String nmsVersion;
    public static String serverVersion;
    public static String fullServerVersion;
    public static MinecraftVersion mcVersion;
    public static boolean isNewVersion;
    public static boolean paper;
    
    public static Method getMethod(final Class clazz, final String anotherString) {
        for (final Method method : clazz.getDeclaredMethods()) {
            if (method.getName().equalsIgnoreCase(anotherString)) {
                return method;
            }
        }
        return null;
    }
    
    public static Method getMethod(final Class<?> clazz, final String anotherString, final Class<?>[] array) {
        for (final Method method : clazz.getDeclaredMethods()) {
            Label_0098: {
                if (method.getName().equalsIgnoreCase(anotherString)) {
                    final Class<?>[] parameterTypes = method.getParameterTypes();
                    if (parameterTypes.length == array.length) {
                        for (int j = 0; j < parameterTypes.length; ++j) {
                            if (parameterTypes[j] != array[j]) {
                                break Label_0098;
                            }
                        }
                        return method;
                    }
                }
            }
        }
        return null;
    }
    
    public static Class getClass(final String className) {
        try {
            return Class.forName(className);
        }
        catch (final ClassNotFoundException ex) {
            ex.printStackTrace();
            return null;
        }
    }
    
    static {
        ReflectionUtils.mcVersion = MinecraftVersion.MC1_8;
        ReflectionUtils.isNewVersion = false;
        ReflectionUtils.paper = false;
        if (Bukkit.getServer().getClass().getPackage().getName().equalsIgnoreCase("org.bukkit.craftbukkit")) {
            if (Bukkit.getVersion().contains("v1_20") || Bukkit.getVersion().contains("1.20")) {
                ReflectionUtils.nmsVersion = "v1_20_R4";
                ReflectionUtils.serverVersion = "v1_20_R4";
            }
            else if (Bukkit.getVersion().contains("1.21")) {
                ReflectionUtils.nmsVersion = "v1_21_R1";
                ReflectionUtils.serverVersion = "v1_21_R1";
            }
            ReflectionUtils.fullServerVersion = Bukkit.getVersion();
            ReflectionUtils.paper = true;
        }
        else {
            ReflectionUtils.nmsVersion = Bukkit.getServer().getClass().getPackage().getName().substring(23);
            ReflectionUtils.serverVersion = Bukkit.getServer().getClass().getPackage().getName().substring(Bukkit.getServer().getClass().getPackage().getName().lastIndexOf(46) + 1);
            ReflectionUtils.fullServerVersion = Bukkit.getVersion();
        }
        if (ReflectionUtils.serverVersion.startsWith("v1_8")) {
            ReflectionUtils.mcVersion = MinecraftVersion.MC1_8;
        }
        else if (ReflectionUtils.serverVersion.startsWith("v1_9")) {
            ReflectionUtils.mcVersion = MinecraftVersion.MC1_9;
        }
        else if (ReflectionUtils.serverVersion.startsWith("v1_10")) {
            ReflectionUtils.mcVersion = MinecraftVersion.MC1_10;
        }
        else if (ReflectionUtils.serverVersion.startsWith("v1_11")) {
            ReflectionUtils.mcVersion = MinecraftVersion.MC1_11;
        }
        else if (ReflectionUtils.serverVersion.startsWith("v1_12")) {
            ReflectionUtils.mcVersion = MinecraftVersion.MC1_12;
        }
        else if (ReflectionUtils.serverVersion.startsWith("v1_13")) {
            ReflectionUtils.mcVersion = MinecraftVersion.MC1_13;
            ReflectionUtils.isNewVersion = true;
        }
        else if (ReflectionUtils.serverVersion.startsWith("v1_14")) {
            ReflectionUtils.mcVersion = MinecraftVersion.MC1_14;
            ReflectionUtils.isNewVersion = true;
        }
        else if (ReflectionUtils.serverVersion.startsWith("v1_15")) {
            ReflectionUtils.mcVersion = MinecraftVersion.MC1_15;
            ReflectionUtils.isNewVersion = true;
        }
        else if (ReflectionUtils.serverVersion.startsWith("v1_16")) {
            ReflectionUtils.mcVersion = MinecraftVersion.MC1_16;
            ReflectionUtils.isNewVersion = true;
        }
        else if (ReflectionUtils.serverVersion.startsWith("v1_17")) {
            ReflectionUtils.mcVersion = MinecraftVersion.MC1_17;
            ReflectionUtils.isNewVersion = true;
        }
        else if (ReflectionUtils.serverVersion.startsWith("v1_18")) {
            ReflectionUtils.mcVersion = MinecraftVersion.MC1_18;
            ReflectionUtils.isNewVersion = true;
        }
        else if (ReflectionUtils.serverVersion.startsWith("v1_19")) {
            ReflectionUtils.mcVersion = MinecraftVersion.MC1_19;
            ReflectionUtils.isNewVersion = true;
        }
        else if (ReflectionUtils.serverVersion.startsWith("v1_20")) {
            ReflectionUtils.mcVersion = MinecraftVersion.MC1_20;
            ReflectionUtils.isNewVersion = true;
        }
        else if (ReflectionUtils.serverVersion.startsWith("v1_21")) {
            ReflectionUtils.mcVersion = MinecraftVersion.MC1_20;
            ReflectionUtils.isNewVersion = true;
        }
    }
}
