// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.util.reflect;

import me.realized.duels.util.NumberUtil;
import org.bukkit.Bukkit;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import me.realized.duels.util.Log;
import java.lang.reflect.Method;

public final class ReflectionUtil
{
    private static final String PACKAGE_VERSION;
    private static final int MAJOR_VERSION;
    
    private ReflectionUtil() {
    }
    
    public static int getMajorVersion() {
        return ReflectionUtil.MAJOR_VERSION;
    }
    
    public static Class<?> getClassUnsafe(final String name) {
        try {
            return Class.forName(name);
        }
        catch (final ClassNotFoundException ex) {
            return null;
        }
    }
    
    public static Method getMethodUnsafe(final Class<?> clazz, final String name, final Class<?>... parameters) {
        try {
            return clazz.getMethod(name, parameters);
        }
        catch (final NoSuchMethodException ex) {
            return null;
        }
    }
    
    public static Class<?> getNMSClass(final String name, final boolean logError) {
        try {
            return Class.forName("net.minecraft" + ((getMajorVersion() < 17) ? (".server." + ReflectionUtil.PACKAGE_VERSION) : "") + "." + name);
        }
        catch (final ClassNotFoundException ex) {
            if (logError) {
                Log.error(ex.getMessage(), ex);
            }
            return null;
        }
    }
    
    public static Class<?> getNMSClass(final String name) {
        return getNMSClass(name, true);
    }
    
    public static Class<?> getCBClass(final String path, final boolean logError) {
        try {
            return Class.forName("org.bukkit.craftbukkit." + ReflectionUtil.PACKAGE_VERSION + "." + path);
        }
        catch (final ClassNotFoundException ex) {
            if (logError) {
                Log.error(ex.getMessage(), ex);
            }
            return null;
        }
    }
    
    public static Class<?> getCBClass(final String path) {
        return getCBClass(path, true);
    }
    
    public static Method getMethod(final Class<?> clazz, final String name, final Class<?>... parameters) {
        try {
            return clazz.getMethod(name, parameters);
        }
        catch (final NoSuchMethodException ex) {
            Log.error(ex.getMessage(), ex);
            return null;
        }
    }
    
    private static Method findDeclaredMethod(final Class<?> clazz, final String name, final Class<?>... parameters) throws NoSuchMethodException {
        final Method method = clazz.getDeclaredMethod(name, parameters);
        method.setAccessible(true);
        return method;
    }
    
    public static Method getDeclaredMethod(final Class<?> clazz, final String name, final Class<?>... parameters) {
        try {
            return findDeclaredMethod(clazz, name, parameters);
        }
        catch (final NoSuchMethodException ex) {
            Log.error(ex.getMessage(), ex);
            return null;
        }
    }
    
    public static Method getDeclaredMethodUnsafe(final Class<?> clazz, final String name, final Class<?>... parameters) {
        try {
            return findDeclaredMethod(clazz, name, parameters);
        }
        catch (final NoSuchMethodException ex) {
            return null;
        }
    }
    
    public static Field getField(final Class<?> clazz, final String name) {
        try {
            return clazz.getField(name);
        }
        catch (final NoSuchFieldException ex) {
            Log.error(ex.getMessage(), ex);
            return null;
        }
    }
    
    public static Field getDeclaredField(final Class<?> clazz, final String name) {
        try {
            final Field field = clazz.getDeclaredField(name);
            field.setAccessible(true);
            return field;
        }
        catch (final NoSuchFieldException ex) {
            Log.error(ex.getMessage(), ex);
            return null;
        }
    }
    
    public static Constructor<?> getConstructor(final Class<?> clazz, final Class<?>... parameters) {
        try {
            return clazz.getConstructor(parameters);
        }
        catch (final NoSuchMethodException ex) {
            Log.error(ex.getMessage(), ex);
            return null;
        }
    }
    
    static {
        final String packageName = Bukkit.getServer().getClass().getPackage().getName();
        PACKAGE_VERSION = packageName.substring(packageName.lastIndexOf(46) + 1);
        MAJOR_VERSION = NumberUtil.parseInt(ReflectionUtil.PACKAGE_VERSION.split("_")[1]).orElse(0);
    }
}
