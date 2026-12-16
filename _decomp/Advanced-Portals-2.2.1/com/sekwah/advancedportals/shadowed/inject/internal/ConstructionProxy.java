// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.inject.internal;

import com.sekwah.advancedportals.shadowed.aopalliance.intercept.MethodInterceptor;
import java.util.List;
import java.lang.reflect.Method;
import com.sekwah.advancedportals.shadowed.guava.collect.ImmutableMap;
import java.lang.reflect.Constructor;
import com.sekwah.advancedportals.shadowed.inject.spi.InjectionPoint;
import java.lang.reflect.InvocationTargetException;

interface ConstructionProxy<T>
{
    T newInstance(final Object... p0) throws InvocationTargetException;
    
    InjectionPoint getInjectionPoint();
    
    Constructor<T> getConstructor();
    
    ImmutableMap<Method, List<MethodInterceptor>> getMethodInterceptors();
}
