// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.xyz.jpenilla.pluginbase.legacy;

import org.bukkit.Bukkit;
import java.util.Objects;
import java.lang.reflect.Field;
import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandle;
import org.checkerframework.common.reflection.qual.ForName;
import java.util.Arrays;
import java.lang.invoke.MethodHandles;

public final class Crafty
{
    private static final MethodHandles.Lookup LOOKUP;
    private static final String PREFIX_NMS = "net.minecraft.server";
    private static final String PREFIX_CRAFTBUKKIT = "org.bukkit.craftbukkit";
    private static final String CRAFT_SERVER = "CraftServer";
    private static final String VERSION;
    
    private Crafty() {
    }
    
    public static Class<?> needNMSClassOrElse(final String nms, final String... classNames) throws RuntimeException {
        final Class<?> nmsClass = findNmsClass(nms);
        if (nmsClass != null) {
            return nmsClass;
        }
        for (final String name : classNames) {
            final Class<?> maybe = findClass(name);
            if (maybe != null) {
                return maybe;
            }
        }
        throw new IllegalStateException(String.format("Couldn't find a class! NMS: '%s' or '%s'.", nms, Arrays.toString(classNames)));
    }
    
    @ForName
    public static Class<?> findClass(final String className) {
        try {
            return Class.forName(className);
        }
        catch (final ClassNotFoundException e) {
            return null;
        }
    }
    
    public static boolean hasClass(final String className) {
        return findClass(className) != null;
    }
    
    public static MethodHandle findMethod(final Class<?> holderClass, final String methodName, final Class<?> returnClass, final Class<?>... parameterClasses) {
        if (holderClass == null || returnClass == null) {
            return null;
        }
        for (final Class<?> parameterClass : parameterClasses) {
            if (parameterClass == null) {
                return null;
            }
        }
        try {
            return Crafty.LOOKUP.findVirtual(holderClass, methodName, MethodType.methodType(returnClass, parameterClasses));
        }
        catch (final NoSuchMethodException | IllegalAccessException e) {
            return null;
        }
    }
    
    public static MethodHandle findStaticMethod(final Class<?> holderClass, final String methodName, final Class<?> returnClass, final Class<?>... parameterClasses) {
        if (holderClass == null || returnClass == null) {
            return null;
        }
        for (final Class<?> parameterClass : parameterClasses) {
            if (parameterClass == null) {
                return null;
            }
        }
        try {
            return Crafty.LOOKUP.findStatic(holderClass, methodName, MethodType.methodType(returnClass, parameterClasses));
        }
        catch (final NoSuchMethodException | IllegalAccessException e) {
            return null;
        }
    }
    
    public static boolean hasField(final Class<?> holderClass, final String name, final Class<?> type) {
        if (holderClass == null) {
            return false;
        }
        try {
            final Field field = holderClass.getDeclaredField(name);
            return field.getType() == type;
        }
        catch (final NoSuchFieldException e) {
            return false;
        }
    }
    
    public static boolean hasMethod(final Class<?> holderClass, final String methodName, final Class<?>... parameterClasses) {
        if (holderClass == null) {
            return false;
        }
        for (final Class<?> parameterClass : parameterClasses) {
            if (parameterClass == null) {
                return false;
            }
        }
        try {
            holderClass.getMethod(methodName, parameterClasses);
            return true;
        }
        catch (final NoSuchMethodException e) {
            return false;
        }
    }
    
    public static MethodHandle findConstructor(final Class<?> holderClass, final Class<?>... parameterClasses) {
        if (holderClass == null) {
            return null;
        }
        for (final Class<?> parameterClass : parameterClasses) {
            if (parameterClass == null) {
                return null;
            }
        }
        try {
            return Crafty.LOOKUP.findConstructor(holderClass, MethodType.methodType(Void.TYPE, parameterClasses));
        }
        catch (final NoSuchMethodException | IllegalAccessException e) {
            return null;
        }
    }
    
    public static Field needField(final Class<?> holderClass, final String fieldName) throws NoSuchFieldException {
        final Field field = holderClass.getDeclaredField(fieldName);
        field.setAccessible(true);
        return field;
    }
    
    public static Field findField(final Class<?> holderClass, final String fieldName) {
        return findField(holderClass, fieldName, null);
    }
    
    public static Field findField(final Class<?> holderClass, final String fieldName, final Class<?> expectedType) {
        if (holderClass == null) {
            return null;
        }
        Field field;
        try {
            field = holderClass.getDeclaredField(fieldName);
        }
        catch (final NoSuchFieldException ex) {
            return null;
        }
        field.setAccessible(true);
        if (expectedType != null && !expectedType.isAssignableFrom(field.getType())) {
            return null;
        }
        return field;
    }
    
    public static MethodHandle findSetterOf(final Field field) {
        if (field == null) {
            return null;
        }
        try {
            return Crafty.LOOKUP.unreflectSetter(field);
        }
        catch (final IllegalAccessException e) {
            return null;
        }
    }
    
    public static MethodHandle findGetterOf(final Field field) {
        if (field == null) {
            return null;
        }
        try {
            return Crafty.LOOKUP.unreflectGetter(field);
        }
        catch (final IllegalAccessException e) {
            return null;
        }
    }
    
    public static Object findEnum(final Class<?> enumClass, final String enumName) {
        return findEnum(enumClass, enumName, Integer.MAX_VALUE);
    }
    
    public static Object findEnum(final Class<?> enumClass, final String enumName, final int enumFallbackOrdinal) {
        if (enumClass == null || !Enum.class.isAssignableFrom(enumClass)) {
            return null;
        }
        try {
            return Enum.valueOf((Class<Object>)enumClass.asSubclass(Enum.class), enumName);
        }
        catch (final IllegalArgumentException e) {
            final Object[] constants = (Object[])enumClass.getEnumConstants();
            if (constants.length > enumFallbackOrdinal) {
                return constants[enumFallbackOrdinal];
            }
            return null;
        }
    }
    
    public static boolean isCraftBukkit() {
        return Crafty.VERSION != null;
    }
    
    public static String findCraftClassName(final String className) {
        return isCraftBukkit() ? ("org.bukkit.craftbukkit" + Crafty.VERSION + className) : null;
    }
    
    @ForName
    public static Class<?> findCraftClass(final String className) {
        final String craftClassName = findCraftClassName(className);
        if (craftClassName == null) {
            return null;
        }
        return findClass(craftClassName);
    }
    
    @ForName
    public static <T> Class<? extends T> findCraftClass(final String className, final Class<T> superClass) {
        final Class<?> craftClass = findCraftClass(className);
        if (craftClass == null || !Objects.requireNonNull(superClass, "superClass").isAssignableFrom(craftClass)) {
            return null;
        }
        return craftClass.asSubclass(superClass);
    }
    
    @ForName
    public static Class<?> needCraftClass(final String className) {
        return Objects.requireNonNull(findCraftClass(className), "Could not find org.bukkit.craftbukkit class " + className);
    }
    
    public static String findNmsClassName(final String className) {
        return isCraftBukkit() ? ("net.minecraft.server" + Crafty.VERSION + className) : null;
    }
    
    @ForName
    public static Class<?> findNmsClass(final String className) {
        final String nmsClassName = findNmsClassName(className);
        if (nmsClassName == null) {
            return null;
        }
        return findClass(nmsClassName);
    }
    
    @ForName
    public static Class<?> needNmsClass(final String className) {
        return Objects.requireNonNull(findNmsClass(className), "Could not find net.minecraft.server class " + className);
    }
    
    public static MethodHandles.Lookup lookup() {
        return Crafty.LOOKUP;
    }
    
    static {
        LOOKUP = MethodHandles.lookup();
        final Class<?> serverClass = Bukkit.getServer().getClass();
        if (!serverClass.getSimpleName().equals("CraftServer")) {
            VERSION = null;
        }
        else if (serverClass.getName().equals("org.bukkit.craftbukkit.CraftServer")) {
            VERSION = ".";
        }
        else {
            String name = serverClass.getName();
            name = name.substring("org.bukkit.craftbukkit".length());
            name = (VERSION = name.substring(0, name.length() - "CraftServer".length()));
        }
    }
}
