// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.injector.utils;

import net.skinsrestorer.shadow.injector.annotations.NoFieldScan;
import java.lang.annotation.Annotation;
import net.skinsrestorer.shadow.injector.annotations.NoMethodScan;
import net.skinsrestorer.shadow.injector.exceptions.InjectorException;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import java.util.Arrays;
import java.util.Set;
import java.lang.reflect.ParameterizedType;
import net.skinsrestorer.shadow.javax.annotation.Nullable;
import java.lang.reflect.Type;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import net.skinsrestorer.shadow.injector.exceptions.InjectorReflectionException;
import java.lang.reflect.Field;

public final class ReflectionUtils
{
    private ReflectionUtils() {
    }
    
    public static Object getFieldValue(final Field field, final Object instance) {
        field.setAccessible(true);
        try {
            return field.get(instance);
        }
        catch (final IllegalAccessException | IllegalArgumentException e) {
            throw new InjectorReflectionException("Could not get value of field '" + field.getName() + "' for " + instance, e);
        }
    }
    
    public static void setField(final Field field, final Object instance, final Object value) {
        field.setAccessible(true);
        try {
            field.set(instance, value);
        }
        catch (final IllegalAccessException | IllegalArgumentException e) {
            throw new InjectorReflectionException("Could not set field '" + field.getName() + "' for " + instance, e);
        }
    }
    
    public static Object invokeMethod(final Method method, final Object instance, final Object... parameters) {
        method.setAccessible(true);
        try {
            return method.invoke(instance, parameters);
        }
        catch (final InvocationTargetException | IllegalAccessException e) {
            throw new InjectorReflectionException("Could not invoke method '" + method.getName() + "' for " + instance, e);
        }
    }
    
    public static <T> T newInstance(final Constructor<T> constructor, final Object... parameters) {
        constructor.setAccessible(true);
        try {
            return constructor.newInstance(parameters);
        }
        catch (final IllegalAccessException | InstantiationException | InvocationTargetException e) {
            throw new InjectorReflectionException("Could not invoke constructor of class '" + constructor.getDeclaringClass() + "'", e);
        }
    }
    
    @Nullable
    public static Class<?> getGenericType(@Nullable final Type genericType) {
        if (genericType != null && genericType instanceof ParameterizedType) {
            final Type[] types = ((ParameterizedType)genericType).getActualTypeArguments();
            if (types.length > 0 && types[0] instanceof Class) {
                return (Class)types[0];
            }
        }
        return null;
    }
    
    @Nullable
    public static Class<?> getCollectionType(final Class<?> mainType, @Nullable final Type genericType) {
        if (mainType.isArray()) {
            return mainType.getComponentType();
        }
        if (Iterable.class.isAssignableFrom(mainType)) {
            return getGenericType(genericType);
        }
        return null;
    }
    
    public static <T> Object toSuitableCollectionType(final Class<?> rawType, final Set<T> result) {
        if (rawType.isArray()) {
            final Class<T[]> arrayClass = (Class<T[]>)rawType;
            return Arrays.copyOf(result.toArray(), result.size(), (Class<? extends Object[]>)arrayClass);
        }
        if (rawType.isAssignableFrom(Set.class)) {
            return result;
        }
        if (rawType.isAssignableFrom(List.class)) {
            return new ArrayList(result);
        }
        throw new InjectorException("Cannot convert @AllTypes result to '" + rawType + "'. Supported: Set, List, or any supertype thereof, and array");
    }
    
    public static Method[] safeGetDeclaredMethods(final Class<?> clazz) {
        return clazz.isAnnotationPresent(NoMethodScan.class) ? new Method[0] : clazz.getDeclaredMethods();
    }
    
    public static Field[] safeGetDeclaredFields(final Class<?> clazz) {
        return clazz.isAnnotationPresent(NoFieldScan.class) ? new Field[0] : clazz.getDeclaredFields();
    }
}
