// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.reflect.accessors;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import com.comphenix.protocol.reflect.ExactReflection;
import java.lang.reflect.Field;
import java.util.function.Function;
import com.comphenix.protocol.reflect.FuzzyReflection;

public final class Accessors
{
    private Accessors() {
    }
    
    public static FieldAccessor[] getFieldAccessorArray(final Class<?> clazz, final Class<?> fieldClass, final boolean forceAccess) {
        return FuzzyReflection.fromClass(clazz, forceAccess).getFieldListByType(fieldClass).stream().map((Function<? super Object, ?>)Accessors::getFieldAccessor).toArray(FieldAccessor[]::new);
    }
    
    public static FieldAccessor getFieldAccessor(final Class<?> instanceClass, final Class<?> fieldClass, final boolean forceAccess) {
        final Field field = FuzzyReflection.fromClass(instanceClass, forceAccess).getFieldByType(null, fieldClass);
        return getFieldAccessor(field);
    }
    
    public static FieldAccessor getFieldAccessorOrNull(final Class<?> clazz, final String fieldName, final Class<?> fieldType) {
        final Field field = ExactReflection.fromClass(clazz, true).findField(fieldName);
        if (field != null && (fieldType == null || fieldType.isAssignableFrom(field.getType()))) {
            return getFieldAccessor(field);
        }
        return null;
    }
    
    public static FieldAccessor getFieldAccessor(final Field field) {
        return MethodHandleHelper.getFieldAccessor(field);
    }
    
    public static FieldAccessor getMemorizing(final FieldAccessor inner) {
        return new MemorizingFieldAccessor(inner);
    }
    
    public static MethodAccessor getMethodAccessor(final Class<?> instanceClass, final String methodName, final Class<?>... parameters) {
        final Method method = ExactReflection.fromClass(instanceClass, true).getMethod(methodName, parameters);
        return getMethodAccessor(method);
    }
    
    public static MethodAccessor getMethodAccessorOrNull(final Class<?> clazz, final String methodName, final Class<?>... parameters) {
        final Method method = ExactReflection.fromClass(clazz, true).findMethod(methodName, parameters);
        return (method == null) ? null : getMethodAccessor(method);
    }
    
    public static MethodAccessor getMethodAccessor(final Method method) {
        return MethodHandleHelper.getMethodAccessor(method);
    }
    
    public static ConstructorAccessor getConstructorAccessor(final Class<?> instanceClass, final Class<?>... parameters) {
        final Constructor<?> constructor = ExactReflection.fromClass(instanceClass, true).findConstructor(parameters);
        return getConstructorAccessor(constructor);
    }
    
    public static ConstructorAccessor getConstructorAccessorOrNull(final Class<?> clazz, final Class<?>... parameters) {
        final Constructor<?> constructor = ExactReflection.fromClass(clazz, true).findConstructor(parameters);
        return (constructor == null) ? null : getConstructorAccessor(constructor);
    }
    
    public static ConstructorAccessor getConstructorAccessor(final Constructor<?> constructor) {
        return MethodHandleHelper.getConstructorAccessor(constructor);
    }
}
