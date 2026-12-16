// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.util.invoke;

import java.lang.invoke.CallSite;
import java.util.function.BiConsumer;
import java.lang.invoke.LambdaMetafactory;
import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandle;
import java.util.function.Function;
import java.lang.reflect.Field;
import java.lang.invoke.MethodHandles;

public class LambdaMetafactoryUtil
{
    private static final MethodHandles.Lookup LOOKUP;
    
    public static <T, R> Function<T, R> getterOf(final Field field) throws Throwable {
        final MethodHandle handle = LambdaMetafactoryUtil.LOOKUP.unreflectGetter(field);
        final MethodType type = handle.type();
        return LambdaMetafactory.metafactory(LambdaMetafactoryUtil.LOOKUP, "apply", MethodType.methodType(Function.class, MethodHandle.class), type.generic(), MethodHandles.exactInvoker(type), type).getTarget().invokeExact(handle);
    }
    
    public static <T, R> BiConsumer<T, R> setterOf(final Field field) throws Throwable {
        final MethodHandle handle = LambdaMetafactoryUtil.LOOKUP.unreflectSetter(field);
        final MethodType type = handle.type();
        final Class<?> interfaceType = getSetterType(field);
        final CallSite callSite = LambdaMetafactory.metafactory(LambdaMetafactoryUtil.LOOKUP, (interfaceType == BiConsumer.class) ? "accept" : "accept0", MethodType.methodType(interfaceType, MethodHandle.class), (interfaceType == BiConsumer.class) ? type.generic().changeReturnType((Class<?>)Void.TYPE) : type.changeParameterType(0, (Class<?>)Object.class), MethodHandles.exactInvoker(type), type);
        return castSetter(callSite, field, handle);
    }
    
    private static <T, R> BiConsumer<T, R> castSetter(final CallSite callSite, final Field field, final MethodHandle handle) throws Throwable {
        if (field.getType() == Boolean.TYPE) {
            return callSite.getTarget().invokeExact(handle);
        }
        if (field.getType() == Character.TYPE) {
            return callSite.getTarget().invokeExact(handle);
        }
        if (field.getType() == Byte.TYPE) {
            return callSite.getTarget().invokeExact(handle);
        }
        if (field.getType() == Short.TYPE) {
            return callSite.getTarget().invokeExact(handle);
        }
        if (field.getType() == Integer.TYPE) {
            return callSite.getTarget().invokeExact(handle);
        }
        if (field.getType() == Long.TYPE) {
            return callSite.getTarget().invokeExact(handle);
        }
        if (field.getType() == Float.TYPE) {
            return callSite.getTarget().invokeExact(handle);
        }
        if (field.getType() == Double.TYPE) {
            return callSite.getTarget().invokeExact(handle);
        }
        return callSite.getTarget().invokeExact(handle);
    }
    
    private static Class<?> getSetterType(final Field field) {
        if (field.getType() == Boolean.TYPE) {
            return BooleanSetter.class;
        }
        if (field.getType() == Character.TYPE) {
            return CharSetter.class;
        }
        if (field.getType() == Byte.TYPE) {
            return ByteSetter.class;
        }
        if (field.getType() == Short.TYPE) {
            return ShortSetter.class;
        }
        if (field.getType() == Integer.TYPE) {
            return IntSetter.class;
        }
        if (field.getType() == Long.TYPE) {
            return LongSetter.class;
        }
        if (field.getType() == Float.TYPE) {
            return FloatSetter.class;
        }
        if (field.getType() == Double.TYPE) {
            return DoubleSetter.class;
        }
        return BiConsumer.class;
    }
    
    static {
        LOOKUP = MethodHandles.lookup();
    }
    
    public interface BooleanSetter<T, R extends Boolean> extends BiConsumer<T, R>
    {
        default void accept(final T t, final R r) {
            this.accept0(t, (boolean)r);
        }
        
        void accept0(final Object p0, final boolean p1);
    }
    
    public interface CharSetter<T, R extends Character> extends BiConsumer<T, R>
    {
        default void accept(final T t, final R r) {
            this.accept0(t, (char)r);
        }
        
        void accept0(final Object p0, final char p1);
    }
    
    public interface ByteSetter<T, R extends Number> extends BiConsumer<T, R>
    {
        default void accept(final T t, final R r) {
            this.accept0(t, r.byteValue());
        }
        
        void accept0(final Object p0, final byte p1);
    }
    
    public interface ShortSetter<T, R extends Number> extends BiConsumer<T, R>
    {
        default void accept(final T t, final R r) {
            this.accept0(t, r.shortValue());
        }
        
        void accept0(final Object p0, final short p1);
    }
    
    public interface IntSetter<T, R extends Number> extends BiConsumer<T, R>
    {
        default void accept(final T t, final R r) {
            this.accept0(t, r.intValue());
        }
        
        void accept0(final Object p0, final int p1);
    }
    
    public interface LongSetter<T, R extends Number> extends BiConsumer<T, R>
    {
        default void accept(final T t, final R r) {
            this.accept0(t, r.longValue());
        }
        
        void accept0(final Object p0, final long p1);
    }
    
    public interface FloatSetter<T, R extends Number> extends BiConsumer<T, R>
    {
        default void accept(final T t, final R r) {
            this.accept0(t, r.floatValue());
        }
        
        void accept0(final Object p0, final float p1);
    }
    
    public interface DoubleSetter<T, R extends Number> extends BiConsumer<T, R>
    {
        default void accept(final T t, final R r) {
            this.accept0(t, r.doubleValue());
        }
        
        void accept0(final Object p0, final double p1);
    }
}
