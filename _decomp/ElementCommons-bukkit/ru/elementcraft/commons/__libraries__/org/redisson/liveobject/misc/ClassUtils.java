// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.liveobject.misc;

import ru.elementcraft.commons.__libraries__.org.redisson.cache.LRUCacheMap;
import java.lang.reflect.Method;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RLiveObject;
import java.util.Arrays;
import java.util.Iterator;
import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.util.Map;

public class ClassUtils
{
    private static final Object NO_FIELD;
    private static final Map<String, Object> FIELD_CACHE;
    private static final Map<Class<?>, Boolean> ANNOTATED_CLASSES;
    
    public static void setField(final Object obj, final String fieldName, final Object value) {
        try {
            final Field field = getDeclaredField(obj.getClass(), fieldName);
            if (!field.isAccessible()) {
                field.setAccessible(true);
            }
            field.set(obj, value);
        }
        catch (final Exception e) {
            throw new IllegalArgumentException(e);
        }
    }
    
    public static <T extends Annotation> T getAnnotation(final Class<?> clazz, final String fieldName, final Class<T> annotationClass) {
        try {
            final Field field = getDeclaredField(clazz, fieldName);
            if (!field.isAccessible()) {
                field.setAccessible(true);
            }
            return field.getAnnotation(annotationClass);
        }
        catch (final NoSuchFieldException e) {
            return null;
        }
    }
    
    public static <T extends Annotation> T getAnnotation(final Class<?> clazz, final Class<T> annotationClass) {
        for (final Class<?> c : getClassHierarchy(clazz)) {
            if (c.getAnnotation(annotationClass) != null) {
                return c.getAnnotation(annotationClass);
            }
        }
        return null;
    }
    
    public static <T> T getField(final Object obj, final String fieldName) {
        try {
            final Field field = getDeclaredField(obj.getClass(), fieldName);
            if (!field.isAccessible()) {
                field.setAccessible(true);
            }
            return (T)field.get(obj);
        }
        catch (final Exception e) {
            throw new IllegalArgumentException(e);
        }
    }
    
    public static Field getDeclaredField(final Class<?> clazz, final String fieldName) throws NoSuchFieldException {
        final Object field = ClassUtils.FIELD_CACHE.get(clazz.getName() + ":" + fieldName);
        if (field == null) {
            for (final Class<?> c : getClassHierarchy(clazz)) {
                for (final Field f : c.getDeclaredFields()) {
                    if (f.getName().equals(fieldName)) {
                        ClassUtils.FIELD_CACHE.put(clazz.getName() + ":" + fieldName, f);
                        return f;
                    }
                }
            }
        }
        if (field instanceof Field) {
            return (Field)field;
        }
        if (field == null) {
            ClassUtils.FIELD_CACHE.put(clazz.getName() + ":" + fieldName, ClassUtils.NO_FIELD);
        }
        throw new NoSuchFieldException("No such field: " + fieldName);
    }
    
    public static boolean isAnnotationPresent(final Class<?> clazz, final Class<? extends Annotation> annotation) {
        if (clazz.getName().startsWith("java.")) {
            return false;
        }
        final Boolean isAnnotated = ClassUtils.ANNOTATED_CLASSES.get(clazz);
        if (isAnnotated == null) {
            for (final Class<?> c : getClassHierarchy(clazz)) {
                if (c.isAnnotationPresent(annotation)) {
                    ClassUtils.ANNOTATED_CLASSES.put(clazz, true);
                    return true;
                }
            }
            ClassUtils.ANNOTATED_CLASSES.put(clazz, false);
            return false;
        }
        return isAnnotated;
    }
    
    private static Iterable<Class<?>> getClassHierarchy(final Class<?> clazz) {
        if (Arrays.asList(clazz.getInterfaces()).contains(RLiveObject.class)) {
            return Collections.singleton(clazz);
        }
        final List<Class<?>> classes = new ArrayList<Class<?>>();
        for (Class<?> c = clazz; c != null; c = c.getSuperclass()) {
            classes.add(c);
        }
        return classes;
    }
    
    public static Method searchForMethod(final Class<?> type, final String name, final Class<?>[] parms) {
        try {
            return type.getMethod(name, parms);
        }
        catch (final NoSuchMethodException ex) {
            final Method[] methods = type.getMethods();
            for (int i = 0; i < methods.length; ++i) {
                if (methods[i].getName().equals(name)) {
                    final Class<?>[] types = methods[i].getParameterTypes();
                    if (types.length == parms.length) {
                        if (areTypesCompatible(types, parms)) {
                            return methods[i];
                        }
                    }
                }
            }
            return null;
        }
    }
    
    private static boolean areTypesCompatible(final Class<?>[] targets, final Class<?>[] sources) {
        if (targets.length != sources.length) {
            return false;
        }
        for (int i = 0; i < targets.length; ++i) {
            if (sources[i] != null) {
                if (!translateFromPrimitive(targets[i]).isAssignableFrom(sources[i])) {
                    return false;
                }
            }
        }
        return true;
    }
    
    private static Class<?> translateFromPrimitive(final Class<?> primitive) {
        if (!primitive.isPrimitive()) {
            return primitive;
        }
        if (Boolean.TYPE.equals(primitive)) {
            return Boolean.class;
        }
        if (Character.TYPE.equals(primitive)) {
            return Character.class;
        }
        if (Byte.TYPE.equals(primitive)) {
            return Byte.class;
        }
        if (Short.TYPE.equals(primitive)) {
            return Short.class;
        }
        if (Integer.TYPE.equals(primitive)) {
            return Integer.class;
        }
        if (Long.TYPE.equals(primitive)) {
            return Long.class;
        }
        if (Float.TYPE.equals(primitive)) {
            return Float.class;
        }
        if (Double.TYPE.equals(primitive)) {
            return Double.class;
        }
        throw new RuntimeException("Error translating type:" + primitive);
    }
    
    static {
        NO_FIELD = new Object();
        FIELD_CACHE = new LRUCacheMap<String, Object>(1000, 0L, 0L);
        ANNOTATED_CLASSES = new LRUCacheMap<Class<?>, Boolean>(500, 0L, 0L);
    }
}
