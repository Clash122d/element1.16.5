// 
// Decompiled by Procyon v0.6.0
// 

package com.froobworld.saml.utils;

import org.bukkit.Bukkit;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Field;

public class NmsUtils
{
    private static final String NAME;
    public static final String VERSION;
    private static Object serverInstance;
    private static Field tpsField;
    
    private static Class<?> getNMSClass(final String className) throws ClassNotFoundException {
        return Class.forName("net.minecraft.server." + NmsUtils.VERSION + "." + className);
    }
    
    public static Double getTPS() {
        try {
            if (NmsUtils.serverInstance == null || NmsUtils.tpsField == null) {
                NmsUtils.serverInstance = getNMSClass("MinecraftServer").getMethod("getServer", (Class<?>[])new Class[0]).invoke(null, new Object[0]);
                NmsUtils.tpsField = NmsUtils.serverInstance.getClass().getField("recentTps");
            }
            final double[] tps = (double[])NmsUtils.tpsField.get(NmsUtils.serverInstance);
            return tps[0];
        }
        catch (final IllegalAccessException | NoSuchMethodException | NoSuchFieldException | ClassNotFoundException | InvocationTargetException e) {
            return null;
        }
    }
    
    static {
        NAME = Bukkit.getServer().getClass().getPackage().getName();
        VERSION = NmsUtils.NAME.substring(NmsUtils.NAME.lastIndexOf(46) + 1);
        NmsUtils.serverInstance = null;
        NmsUtils.tpsField = null;
    }
}
