// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.internal;

import org.bukkit.Bukkit;
import java.util.stream.Stream;
import java.lang.reflect.Method;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.util.function.Function;
import java.util.Arrays;
import java.util.function.Supplier;
import org.apiguardian.api.API;

@API(status = API.Status.INTERNAL, consumers = { "xyz.jpenilla.announcerplus.lib.org.incendo.cloud.*" })
public final class CraftBukkitReflection
{
    private static final String PREFIX_NMS = "net.minecraft.server";
    private static final String PREFIX_MC = "net.minecraft.";
    private static final String PREFIX_CRAFTBUKKIT = "org.bukkit.craftbukkit";
    private static final String CRAFT_SERVER = "CraftServer";
    private static final String CB_PKG_VERSION;
    public static final int MAJOR_REVISION;
    
    @SafeVarargs
    public static <T> T firstNonNullOrNull(final T... elements) {
        for (final T element : elements) {
            if (element != null) {
                return element;
            }
        }
        return null;
    }
    
    @SafeVarargs
    public static <T> T firstNonNullOrThrow(final Supplier<String> errorMessage, final T... elements) {
        final T t = firstNonNullOrNull(elements);
        if (t == null) {
            throw new IllegalArgumentException(errorMessage.get());
        }
        return t;
    }
    
    public static Class<?> needNMSClassOrElse(final String nms, final String... classNames) throws RuntimeException {
        final Class<?> nmsClass = findNMSClass(nms);
        if (nmsClass != null) {
            return nmsClass;
        }
        return firstNonNullOrThrow(() -> String.format("Cound't find the NMS class '%s', or any of the following fallbacks: %s", nms, Arrays.toString(classNames)), (Class<?>[])Arrays.stream(classNames).map((Function<? super String, ?>)CraftBukkitReflection::findClass).toArray(Class[]::new));
    }
    
    public static Class<?> needMCClass(final String name) throws RuntimeException {
        return needClass("net.minecraft." + name);
    }
    
    public static Class<?> needNMSClass(final String className) throws RuntimeException {
        return needClass("net.minecraft.server" + CraftBukkitReflection.CB_PKG_VERSION + className);
    }
    
    public static Class<?> needOBCClass(final String className) throws RuntimeException {
        return needClass("org.bukkit.craftbukkit" + CraftBukkitReflection.CB_PKG_VERSION + className);
    }
    
    public static Class<?> findMCClass(final String name) throws RuntimeException {
        return findClass("net.minecraft." + name);
    }
    
    public static Class<?> findNMSClass(final String className) throws RuntimeException {
        return findClass("net.minecraft.server" + CraftBukkitReflection.CB_PKG_VERSION + className);
    }
    
    public static Class<?> findOBCClass(final String className) throws RuntimeException {
        return findClass("org.bukkit.craftbukkit" + CraftBukkitReflection.CB_PKG_VERSION + className);
    }
    
    public static Class<?> needClass(final String className) throws RuntimeException {
        try {
            return Class.forName(className);
        }
        catch (final ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }
    
    public static Class<?> findClass(final String className) {
        try {
            return Class.forName(className);
        }
        catch (final ClassNotFoundException e) {
            return null;
        }
    }
    
    public static Field needField(final Class<?> holder, final String name) throws RuntimeException {
        try {
            final Field field = holder.getDeclaredField(name);
            field.setAccessible(true);
            return field;
        }
        catch (final ReflectiveOperationException e) {
            throw new RuntimeException(e);
        }
    }
    
    public static Field findField(final Class<?> holder, final String name) throws RuntimeException {
        try {
            return needField(holder, name);
        }
        catch (final RuntimeException e) {
            return null;
        }
    }
    
    public static Constructor<?> needConstructor(final Class<?> holder, final Class<?>... parameters) {
        try {
            return holder.getDeclaredConstructor(parameters);
        }
        catch (final NoSuchMethodException ex) {
            throw new RuntimeException(ex);
        }
    }
    
    public static boolean classExists(final String className) {
        return findClass(className) != null;
    }
    
    public static Method findMethod(final Class<?> holder, final String name, final Class<?>... params) throws RuntimeException {
        try {
            return holder.getMethod(name, params);
        }
        catch (final NoSuchMethodException e) {
            return null;
        }
    }
    
    public static Method needMethod(final Class<?> holder, final String name, final Class<?>... params) throws RuntimeException {
        try {
            return holder.getMethod(name, params);
        }
        catch (final NoSuchMethodException e) {
            throw new RuntimeException(e);
        }
    }
    
    public static Stream<Method> streamMethods(final Class<?> clazz) {
        return Arrays.stream(clazz.getDeclaredMethods());
    }
    
    private CraftBukkitReflection() {
    }
    
    static {
        Class<?> serverClass;
        if (Bukkit.getServer() == null) {
            serverClass = needClass("org.bukkit.craftbukkit.CraftServer");
        }
        else {
            serverClass = Bukkit.getServer().getClass();
        }
        final String pkg = serverClass.getPackage().getName();
        final String nmsVersion = pkg.substring(pkg.lastIndexOf(".") + 1);
        if (!nmsVersion.contains("_")) {
            int fallbackVersion = -1;
            if (Bukkit.getServer() != null) {
                try {
                    final Method getMinecraftVersion = serverClass.getDeclaredMethod("getMinecraftVersion", (Class<?>[])new Class[0]);
                    fallbackVersion = Integer.parseInt(getMinecraftVersion.invoke(Bukkit.getServer(), new Object[0]).toString().split("\\.")[1]);
                }
                catch (final Exception ex) {}
            }
            else {
                try {
                    final Class<?> sharedConstants = needClass("net.minecraft.SharedConstants");
                    final Method getCurrentVersion = sharedConstants.getDeclaredMethod("getCurrentVersion", (Class<?>[])new Class[0]);
                    final Object currentVersion = getCurrentVersion.invoke(null, new Object[0]);
                    final Method getName = currentVersion.getClass().getDeclaredMethod("getName", (Class<?>[])new Class[0]);
                    final String versionName = (String)getName.invoke(currentVersion, new Object[0]);
                    try {
                        fallbackVersion = Integer.parseInt(versionName.split("\\.")[1]);
                    }
                    catch (final Exception ex2) {}
                }
                catch (final ReflectiveOperationException e) {
                    throw new RuntimeException(e);
                }
            }
            MAJOR_REVISION = fallbackVersion;
        }
        else {
            MAJOR_REVISION = Integer.parseInt(nmsVersion.split("_")[1]);
        }
        String name = serverClass.getName();
        name = name.substring("org.bukkit.craftbukkit".length());
        name = (CB_PKG_VERSION = name.substring(0, name.length() - "CraftServer".length()));
    }
}
