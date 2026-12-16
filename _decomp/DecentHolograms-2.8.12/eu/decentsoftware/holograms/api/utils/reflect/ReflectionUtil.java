// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.api.utils.reflect;

import lombok.Generated;
import eu.decentsoftware.holograms.api.utils.Log;
import org.bukkit.Bukkit;
import java.util.concurrent.ConcurrentHashMap;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import java.lang.reflect.Field;
import java.util.Map;

public final class ReflectionUtil
{
    private static final Map<Class<?>, Map<String, Field>> FIELD_CACHE;
    private static final String CRAFTBUKKIT_PACKAGE;
    private static String version;
    
    public static <T> boolean setFieldValue(@NotNull final Object object, @NotNull final String fieldName, @Nullable final T value) {
        final Class<?> clazz = object.getClass();
        final Field field = getCachedField(clazz, fieldName);
        if (field != null) {
            try {
                field.set(object, value);
                return true;
            }
            catch (final IllegalAccessException ex) {}
        }
        return false;
    }
    
    @Nullable
    public static <T> T getFieldValue(@NotNull final Object object, @NotNull final String fieldName) {
        final Class<?> clazz = (object instanceof Class) ? ((Class)object) : object.getClass();
        final Field field = getCachedField(clazz, fieldName);
        if (field != null) {
            try {
                return (T)field.get(object);
            }
            catch (final IllegalAccessException ex) {}
        }
        return null;
    }
    
    public static Field findField(final Class<?> clazz, final Class<?> type) {
        if (clazz == null) {
            return null;
        }
        final Field[] declaredFields;
        final Field[] methods = declaredFields = clazz.getDeclaredFields();
        for (final Field method : declaredFields) {
            if (method.getType().equals(type)) {
                method.setAccessible(true);
                return method;
            }
        }
        return null;
    }
    
    @Nullable
    private static Field getCachedField(@NotNull final Class<?> clazz, @NotNull final String fieldName) {
        Map<String, Field> classFields = ReflectionUtil.FIELD_CACHE.get(clazz);
        if (classFields == null) {
            classFields = new ConcurrentHashMap<String, Field>();
            final Map<String, Field> existingFields = ReflectionUtil.FIELD_CACHE.putIfAbsent(clazz, classFields);
            if (existingFields != null) {
                classFields = existingFields;
            }
        }
        Field field = classFields.get(fieldName);
        if (field == null) {
            try {
                field = clazz.getDeclaredField(fieldName);
                field.setAccessible(true);
                classFields.put(fieldName, field);
            }
            catch (final NoSuchFieldException ex) {}
        }
        return field;
    }
    
    public static String getVersion() {
        if (ReflectionUtil.version == null) {
            ReflectionUtil.version = Bukkit.getServer().getClass().getPackage().getName().split("\\.")[3];
        }
        return ReflectionUtil.version;
    }
    
    @Nullable
    public static Class<?> getClass(@NotNull final String classPath) {
        try {
            return Class.forName(classPath);
        }
        catch (final ClassNotFoundException e) {
            Log.error("Failed to get class: %s", e, classPath);
            return null;
        }
    }
    
    @Nullable
    public static Class<?> getNMClass(@NotNull final String classPath) {
        try {
            return Class.forName("net.minecraft." + classPath);
        }
        catch (final ClassNotFoundException e) {
            Log.error("Failed to get net.minecraft class: %s", e, classPath);
            return null;
        }
    }
    
    @Nullable
    public static Class<?> getNMSClass(@NotNull final String classPath) {
        try {
            return Class.forName("net.minecraft.server." + getVersion() + "." + classPath);
        }
        catch (final ClassNotFoundException e) {
            Log.error("Failed to get net.minecraft.server class: %s", e, classPath);
            return null;
        }
    }
    
    @Nullable
    public static Class<?> getObcClass(@NotNull final String classPath) {
        try {
            return Class.forName(ReflectionUtil.CRAFTBUKKIT_PACKAGE + "." + classPath);
        }
        catch (final ClassNotFoundException e) {
            Log.error("Failed to get org.bukkit.craftbukkit class: %s", e, classPath);
            return null;
        }
    }
    
    @Generated
    private ReflectionUtil() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
    
    static {
        FIELD_CACHE = new ConcurrentHashMap<Class<?>, Map<String, Field>>();
        CRAFTBUKKIT_PACKAGE = Bukkit.getServer().getClass().getPackage().getName();
    }
}
