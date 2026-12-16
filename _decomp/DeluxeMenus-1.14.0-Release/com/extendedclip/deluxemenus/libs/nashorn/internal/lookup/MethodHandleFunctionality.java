// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.internal.lookup;

import java.lang.invoke.SwitchPoint;
import java.lang.reflect.Method;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.util.List;
import java.lang.invoke.MethodHandle;

public interface MethodHandleFunctionality
{
    MethodHandle filterArguments(final MethodHandle target, final int pos, final MethodHandle... filters);
    
    MethodHandle filterReturnValue(final MethodHandle target, final MethodHandle filter);
    
    MethodHandle guardWithTest(final MethodHandle test, final MethodHandle target, final MethodHandle fallback);
    
    MethodHandle insertArguments(final MethodHandle target, final int pos, final Object... values);
    
    MethodHandle dropArguments(final MethodHandle target, final int pos, final Class<?>... valueTypes);
    
    MethodHandle dropArguments(final MethodHandle target, final int pos, final List<Class<?>> valueTypes);
    
    MethodHandle foldArguments(final MethodHandle target, final MethodHandle combiner);
    
    MethodHandle explicitCastArguments(final MethodHandle target, final MethodType type);
    
    MethodHandle arrayElementGetter(final Class<?> arrayClass);
    
    MethodHandle arrayElementSetter(final Class<?> arrayClass);
    
    MethodHandle throwException(final Class<?> returnType, final Class<? extends Throwable> exType);
    
    MethodHandle catchException(final MethodHandle target, final Class<? extends Throwable> exType, final MethodHandle handler);
    
    MethodHandle constant(final Class<?> type, final Object value);
    
    MethodHandle identity(final Class<?> type);
    
    MethodHandle asType(final MethodHandle handle, final MethodType type);
    
    MethodHandle asCollector(final MethodHandle handle, final Class<?> arrayType, final int arrayLength);
    
    MethodHandle asSpreader(final MethodHandle handle, final Class<?> arrayType, final int arrayLength);
    
    MethodHandle bindTo(final MethodHandle handle, final Object x);
    
    MethodHandle getter(final MethodHandles.Lookup explicitLookup, final Class<?> clazz, final String name, final Class<?> type);
    
    MethodHandle staticGetter(final MethodHandles.Lookup explicitLookup, final Class<?> clazz, final String name, final Class<?> type);
    
    MethodHandle setter(final MethodHandles.Lookup explicitLookup, final Class<?> clazz, final String name, final Class<?> type);
    
    MethodHandle staticSetter(final MethodHandles.Lookup explicitLookup, final Class<?> clazz, final String name, final Class<?> type);
    
    MethodHandle find(final Method method);
    
    MethodHandle findStatic(final MethodHandles.Lookup explicitLookup, final Class<?> clazz, final String name, final MethodType type);
    
    MethodHandle findVirtual(final MethodHandles.Lookup explicitLookup, final Class<?> clazz, final String name, final MethodType type);
    
    MethodHandle findSpecial(final MethodHandles.Lookup explicitLookup, final Class<?> clazz, final String name, final MethodType type, final Class<?> thisClass);
    
    SwitchPoint createSwitchPoint();
    
    MethodHandle guardWithTest(final SwitchPoint sp, final MethodHandle before, final MethodHandle after);
    
    MethodType type(final Class<?> returnType, final Class<?>... paramTypes);
}
