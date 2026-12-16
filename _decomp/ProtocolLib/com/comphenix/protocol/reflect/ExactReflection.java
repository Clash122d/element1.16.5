// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.reflect;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.lang.reflect.Modifier;
import java.lang.reflect.Method;
import com.google.common.base.Preconditions;
import com.google.common.base.Joiner;

public class ExactReflection
{
    private static final Joiner COMMA_SEPERATED_JOINER;
    private final Class<?> source;
    private final boolean forceAccess;
    
    private ExactReflection(final Class<?> source, final boolean forceAccess) {
        this.source = (Class)Preconditions.checkNotNull((Object)source, (Object)"source class cannot be NULL");
        this.forceAccess = forceAccess;
    }
    
    public static ExactReflection fromClass(final Class<?> source, final boolean forceAccess) {
        return new ExactReflection(source, forceAccess);
    }
    
    public static ExactReflection fromObject(final Object reference, final boolean forceAccess) {
        return new ExactReflection(reference.getClass(), forceAccess);
    }
    
    public Method getMethod(final String methodName, final Class<?>... parameters) {
        final Method method = this.lookupMethod(this.source, methodName, parameters);
        if (method == null) {
            throw new IllegalArgumentException(String.format("Unable to find method %s(%s) in %s", methodName, ExactReflection.COMMA_SEPERATED_JOINER.join((Object[])parameters), this.source.getName()));
        }
        return method;
    }
    
    public Method findMethod(final String methodName, final Class<?>... parameters) {
        return this.lookupMethod(this.source, methodName, parameters);
    }
    
    private Method lookupMethod(final Class<?> instanceClass, final String methodName, final Class<?>... parameters) {
        for (final Method method : instanceClass.getDeclaredMethods()) {
            if ((this.forceAccess || Modifier.isPublic(method.getModifiers())) && (methodName == null || method.getName().equals(methodName)) && Arrays.equals(method.getParameterTypes(), parameters)) {
                return method;
            }
        }
        if (instanceClass.getSuperclass() != null) {
            return this.lookupMethod(instanceClass.getSuperclass(), methodName, parameters);
        }
        return null;
    }
    
    public Field getField(final String fieldName) {
        final Field field = this.lookupField(this.source, fieldName);
        if (field == null) {
            throw new IllegalArgumentException(String.format("Unable to find field with name %s in %s.", fieldName, this.source.getName()));
        }
        return field;
    }
    
    public Field findField(final String fieldName) {
        return this.lookupField(this.source, fieldName);
    }
    
    private Field lookupField(final Class<?> instanceClass, final String fieldName) {
        for (final Field field : instanceClass.getDeclaredFields()) {
            if ((this.forceAccess || Modifier.isPublic(field.getModifiers())) && field.getName().equals(fieldName)) {
                return field;
            }
        }
        if (instanceClass.getSuperclass() != null) {
            return this.lookupField(instanceClass.getSuperclass(), fieldName);
        }
        return null;
    }
    
    public Constructor<?> getConstructor(final Class<?>... parameters) {
        final Constructor<?> constructor = this.findConstructor(parameters);
        if (constructor == null) {
            throw new IllegalArgumentException(String.format("Unable to find constructor (%s) in %s", ExactReflection.COMMA_SEPERATED_JOINER.join((Object[])parameters), this.source.getName()));
        }
        return constructor;
    }
    
    public Constructor<?> findConstructor(final Class<?>... parameters) {
        try {
            final Constructor<?> constructor = this.source.getDeclaredConstructor(parameters);
            return (this.forceAccess || Modifier.isPublic(constructor.getModifiers())) ? constructor : null;
        }
        catch (final NoSuchMethodException exception) {
            return null;
        }
    }
    
    public ExactReflection forceAccess() {
        return new ExactReflection(this.source, true);
    }
    
    public boolean isForceAccess() {
        return this.forceAccess;
    }
    
    public Class<?> getSource() {
        return this.source;
    }
    
    static {
        COMMA_SEPERATED_JOINER = Joiner.on(", ");
    }
}
