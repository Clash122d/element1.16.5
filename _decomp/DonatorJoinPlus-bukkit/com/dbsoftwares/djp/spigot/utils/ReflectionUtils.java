// 
// Decompiled by Procyon v0.6.0
// 

package com.dbsoftwares.djp.spigot.utils;

import java.util.HashMap;
import java.lang.reflect.InvocationTargetException;
import org.bukkit.entity.Player;
import org.bukkit.Bukkit;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Map;

public class ReflectionUtils
{
    private static final Map<Class<?>, Class<?>> TYPES;
    
    public static Object getHandle(final Class<?> clazz, final Object o) {
        try {
            return clazz.getMethod("getHandle", (Class<?>[])new Class[0]).invoke(o, new Object[0]);
        }
        catch (final Exception e) {
            return null;
        }
    }
    
    public static Object getHandle(final Object o) {
        try {
            return getMethod("getHandle", o.getClass(), (Class<?>[])new Class[0]).invoke(o, new Object[0]);
        }
        catch (final Exception e) {
            return null;
        }
    }
    
    public static Object getConnection(final Object handle) {
        try {
            return getField(handle.getClass(), "playerConnection").get(handle);
        }
        catch (final Exception e) {
            return null;
        }
    }
    
    public static Class<?> getClass(final String name) {
        try {
            return Class.forName(name);
        }
        catch (final Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public static Class<?> getNMS(final String name) {
        final String cname = "net.minecraft.server." + getVersionName() + "." + name;
        Class<?> clazz = null;
        try {
            clazz = Class.forName(cname);
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        return clazz;
    }
    
    public static Class<?> getCraftBukkitClass(final String path) {
        final String cname = "org.bukkit.craftbukkit." + getVersionName() + "." + path;
        Class<?> clazz = null;
        try {
            clazz = Class.forName(cname);
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        return clazz;
    }
    
    public static Method getMethod(final String name, final Class<?> clazz, final Class<?>... paramTypes) {
        final Class<?>[] t = toPrimitiveTypeArray(paramTypes);
        for (final Method m : clazz.getMethods()) {
            final Class<?>[] types = toPrimitiveTypeArray(m.getParameterTypes());
            if (m.getName().equals(name) && equalsTypeArray(types, t)) {
                return m;
            }
        }
        return null;
    }
    
    public static Method getMethod(final Class<?> clazz, final String name, final Class<?>... args) {
        for (final Method m : clazz.getMethods()) {
            if (m.getName().equals(name) && (args.length == 0 || classList(args, m.getParameterTypes()))) {
                m.setAccessible(true);
                return m;
            }
        }
        return null;
    }
    
    public static Method getMethod(final String className, final PackageType packageType, final String methodName, final Class<?>... parameterTypes) {
        return getMethod(packageType.getClass(className), methodName, parameterTypes);
    }
    
    public static Field getField(final Class<?> clazz, final String name) {
        try {
            final Field field = clazz.getDeclaredField(name);
            field.setAccessible(true);
            return field;
        }
        catch (final Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public static Field getField(final String className, final PackageType packageType, final String fieldName) throws SecurityException {
        return getField(packageType.getClass(className), fieldName);
    }
    
    public static Object getValue(final Object instance, final Class<?> clazz, final String fieldName) throws IllegalArgumentException, IllegalAccessException, SecurityException {
        return getField(clazz, fieldName).get(instance);
    }
    
    public static Object getValue(final Object instance, final String className, final PackageType packageType, final String fieldName) throws IllegalArgumentException, IllegalAccessException, SecurityException {
        return getValue(instance, packageType.getClass(className), fieldName);
    }
    
    public static Object getValue(final Object instance, final String fieldName) throws IllegalArgumentException, IllegalAccessException, SecurityException {
        return getValue(instance, instance.getClass(), fieldName);
    }
    
    public static void setValue(final Object instance, final Class<?> clazz, final String fieldName, final Object value) throws IllegalArgumentException, IllegalAccessException, SecurityException {
        getField(clazz, fieldName).set(instance, value);
    }
    
    public static void setValue(final Object instance, final String className, final PackageType packageType, final String fieldName, final Object value) throws IllegalArgumentException, IllegalAccessException, SecurityException {
        setValue(instance, packageType.getClass(className), fieldName, value);
    }
    
    public static void setValue(final Object instance, final String fieldName, final Object value) throws IllegalArgumentException, IllegalAccessException, SecurityException {
        setValue(instance, instance.getClass(), fieldName, value);
    }
    
    public static Constructor<?> getConstructor(final Class<?> clazz, final Class<?>... parameterTypes) {
        try {
            final Constructor<?> constructor = clazz.getConstructor(parameterTypes);
            constructor.setAccessible(true);
            return constructor;
        }
        catch (final Exception e) {
            return null;
        }
    }
    
    public static Constructor<?> getConstructor(final String className, final PackageType packageType, final Class<?>... parameterTypes) {
        return getConstructor(packageType.getClass(className), parameterTypes);
    }
    
    public static String getVersionName() {
        return Bukkit.getServer().getClass().getPackage().getName().substring(23);
    }
    
    private static Class<?> getPrimitiveType(final Class<?> clazz) {
        return ReflectionUtils.TYPES.getOrDefault(clazz, clazz);
    }
    
    private static Class<?>[] toPrimitiveTypeArray(final Class<?>[] classes) {
        final int a = (classes != null) ? classes.length : 0;
        final Class<?>[] types = new Class[a];
        for (int i = 0; i < a; ++i) {
            types[i] = getPrimitiveType(classes[i]);
        }
        return types;
    }
    
    private static boolean equalsTypeArray(final Class<?>[] a, final Class<?>[] o) {
        if (a.length != o.length) {
            return false;
        }
        for (int i = 0; i < a.length; ++i) {
            if (!a[i].equals(o[i]) && !a[i].isAssignableFrom(o[i])) {
                return false;
            }
        }
        return true;
    }
    
    private static boolean classList(final Class<?>[] l1, final Class<?>[] l2) {
        boolean equal = true;
        if (l1.length != l2.length) {
            return false;
        }
        for (int i = 0; i < l1.length; ++i) {
            if (l1[i] != l2[i]) {
                equal = false;
                break;
            }
        }
        return equal;
    }
    
    public static int getNumericVersion() {
        return Integer.parseInt(getVersionName().replaceAll("[^0-9]", ""));
    }
    
    public static void sendPacket(final Player player, final Object packet) {
        try {
            final Object handle = getHandle(player);
            final Object connection = getField(handle.getClass(), "playerConnection").get(handle);
            final Method sendPacket = getMethod(connection.getClass(), "sendPacket", (Class<?>[])new Class[0]);
            sendPacket.invoke(connection, packet);
        }
        catch (final IllegalAccessException | InvocationTargetException e) {
            e.printStackTrace();
        }
    }
    
    static {
        TYPES = new HashMap<Class<?>, Class<?>>();
    }
    
    public enum PackageType
    {
        MINECRAFT_SERVER("net.minecraft.server." + ReflectionUtils.getVersionName()), 
        CRAFTBUKKIT("org.bukkit.craftbukkit." + ReflectionUtils.getVersionName()), 
        CRAFTBUKKIT_BLOCK(PackageType.CRAFTBUKKIT, "block"), 
        CRAFTBUKKIT_CHUNKIO(PackageType.CRAFTBUKKIT, "chunkio"), 
        CRAFTBUKKIT_COMMAND(PackageType.CRAFTBUKKIT, "command"), 
        CRAFTBUKKIT_CONVERSATIONS(PackageType.CRAFTBUKKIT, "conversations"), 
        CRAFTBUKKIT_ENCHANTMENS(PackageType.CRAFTBUKKIT, "enchantments"), 
        CRAFTBUKKIT_ENTITY(PackageType.CRAFTBUKKIT, "entity"), 
        CRAFTBUKKIT_EVENT(PackageType.CRAFTBUKKIT, "event"), 
        CRAFTBUKKIT_GENERATOR(PackageType.CRAFTBUKKIT, "generator"), 
        CRAFTBUKKIT_HELP(PackageType.CRAFTBUKKIT, "help"), 
        CRAFTBUKKIT_INVENTORY(PackageType.CRAFTBUKKIT, "inventory"), 
        CRAFTBUKKIT_MAP(PackageType.CRAFTBUKKIT, "map"), 
        CRAFTBUKKIT_METADATA(PackageType.CRAFTBUKKIT, "metadata"), 
        CRAFTBUKKIT_POTION(PackageType.CRAFTBUKKIT, "potion"), 
        CRAFTBUKKIT_PROJECTILES(PackageType.CRAFTBUKKIT, "projectiles"), 
        CRAFTBUKKIT_SCHEDULER(PackageType.CRAFTBUKKIT, "scheduler"), 
        CRAFTBUKKIT_SCOREBOARD(PackageType.CRAFTBUKKIT, "scoreboard"), 
        CRAFTBUKKIT_UPDATER(PackageType.CRAFTBUKKIT, "updater"), 
        CRAFTBUKKIT_UTIL(PackageType.CRAFTBUKKIT, "util");
        
        private final String path;
        
        private PackageType(final String path) {
            this.path = path;
        }
        
        private PackageType(final PackageType parent, final String path) {
            this(parent + "." + path);
        }
        
        public String getPath() {
            return this.path;
        }
        
        public Class<?> getClass(final String className) {
            try {
                return Class.forName(this + "." + className);
            }
            catch (final ClassNotFoundException e) {
                return null;
            }
        }
        
        @Override
        public String toString() {
            return this.path;
        }
    }
}
