// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.reflect.accessors;

import com.comphenix.protocol.ProtocolLogger;
import java.util.logging.Level;
import sun.misc.Unsafe;
import java.lang.reflect.Field;
import java.lang.reflect.Constructor;
import java.lang.invoke.MethodHandle;
import java.lang.reflect.Modifier;
import com.google.common.base.Preconditions;
import java.lang.reflect.Method;
import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandles;

final class MethodHandleHelper
{
    private static final MethodHandles.Lookup LOOKUP;
    private static final MethodType STATIC_FIELD_GETTER;
    private static final MethodType STATIC_FIELD_SETTER;
    private static final MethodType VIRTUAL_FIELD_GETTER;
    private static final MethodType VIRTUAL_FIELD_SETTER;
    
    private MethodHandleHelper() {
    }
    
    public static MethodAccessor getMethodAccessor(final Method method) {
        Preconditions.checkNotNull((Object)method, (Object)"method");
        try {
            final MethodHandle unreflected = MethodHandleHelper.LOOKUP.unreflect(method);
            final boolean staticMethod = Modifier.isStatic(method.getModifiers());
            final MethodHandle generified = convertToGeneric(unreflected, staticMethod, false);
            return new DefaultMethodAccessor(method, generified, staticMethod);
        }
        catch (final IllegalAccessException ex) {
            throw new IllegalStateException("Unable to access method " + method, ex);
        }
    }
    
    public static ConstructorAccessor getConstructorAccessor(final Constructor<?> constructor) {
        Preconditions.checkNotNull((Object)constructor, (Object)"constructor");
        try {
            final MethodHandle unreflected = MethodHandleHelper.LOOKUP.unreflectConstructor(constructor);
            final MethodHandle generified = convertToGeneric(unreflected, false, true);
            return new DefaultConstrutorAccessor(constructor, generified);
        }
        catch (final IllegalAccessException ex) {
            throw new IllegalStateException("Unable to access constructor " + constructor, ex);
        }
    }
    
    public static FieldAccessor getFieldAccessor(final Field field) {
        Preconditions.checkNotNull((Object)field, (Object)"field");
        try {
            final boolean staticField = Modifier.isStatic(field.getModifiers());
            MethodHandle getter;
            MethodHandle setter;
            if (staticField) {
                getter = MethodHandleHelper.LOOKUP.findStaticGetter(field.getDeclaringClass(), field.getName(), field.getType());
                setter = MethodHandleHelper.LOOKUP.findStaticSetter(field.getDeclaringClass(), field.getName(), field.getType());
            }
            else {
                getter = MethodHandleHelper.LOOKUP.findGetter(field.getDeclaringClass(), field.getName(), field.getType());
                setter = MethodHandleHelper.LOOKUP.findSetter(field.getDeclaringClass(), field.getName(), field.getType());
            }
            if (staticField) {
                getter = getter.asType(MethodHandleHelper.STATIC_FIELD_GETTER);
                setter = setter.asType(MethodHandleHelper.STATIC_FIELD_SETTER);
            }
            else {
                getter = getter.asType(MethodHandleHelper.VIRTUAL_FIELD_GETTER);
                setter = setter.asType(MethodHandleHelper.VIRTUAL_FIELD_SETTER);
            }
            if (getter == null) {
                throw new IllegalStateException("Unable to access field " + field + ". Could not find getter");
            }
            if (setter == null) {
                throw new IllegalStateException("Unable to access field " + field + ". Could not find setter");
            }
            return new DefaultFieldAccessor(field, setter, getter, staticField);
        }
        catch (final IllegalAccessException | NoSuchFieldException ex) {
            throw new IllegalStateException("Unable to access field " + field, ex);
        }
    }
    
    private static MethodHandle convertToGeneric(final MethodHandle handle, final boolean staticMethod, final boolean ctor) {
        MethodHandle target = handle.asFixedArity();
        final int paramCount = handle.type().parameterCount() - ((!ctor && !staticMethod) ? 1 : 0);
        final MethodType methodType = MethodType.genericMethodType(ctor ? 0 : 1, true);
        target = target.asSpreader(Object[].class, paramCount);
        if (staticMethod) {
            target = MethodHandles.dropArguments(target, 0, (Class<?>[])new Class[] { Object.class });
        }
        return target.asType(methodType);
    }
    
    static {
        STATIC_FIELD_GETTER = MethodType.methodType(Object.class);
        STATIC_FIELD_SETTER = MethodType.methodType(Void.TYPE, Object.class);
        VIRTUAL_FIELD_GETTER = MethodType.methodType(Object.class, Object.class);
        VIRTUAL_FIELD_SETTER = MethodType.methodType(Void.TYPE, Object.class, Object.class);
        MethodHandles.Lookup lookup;
        try {
            final Class<?> unsafeClass = Class.forName("sun.misc.Unsafe");
            final Field theUnsafe = unsafeClass.getDeclaredField("theUnsafe");
            theUnsafe.setAccessible(true);
            final Unsafe unsafe = (Unsafe)theUnsafe.get(null);
            final Field trustedLookup = MethodHandles.Lookup.class.getDeclaredField("IMPL_LOOKUP");
            final long offset = unsafe.staticFieldOffset(trustedLookup);
            final Object baseValue = unsafe.staticFieldBase(trustedLookup);
            lookup = (MethodHandles.Lookup)unsafe.getObject(baseValue, offset);
        }
        catch (final Exception exception) {
            ProtocolLogger.log(Level.SEVERE, "Unable to retrieve trusted lookup", exception);
            lookup = MethodHandles.lookup();
        }
        LOOKUP = lookup;
    }
}
