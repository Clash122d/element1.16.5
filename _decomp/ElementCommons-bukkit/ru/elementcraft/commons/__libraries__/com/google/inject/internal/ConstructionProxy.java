// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.internal;

import ru.elementcraft.commons.__libraries__.org.aopalliance.intercept.MethodInterceptor;
import java.util.List;
import java.lang.reflect.Method;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.ImmutableMap;
import java.lang.reflect.Constructor;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.InjectionPoint;
import java.lang.reflect.InvocationTargetException;

interface ConstructionProxy<T>
{
    T newInstance(final Object... arguments) throws InvocationTargetException;
    
    InjectionPoint getInjectionPoint();
    
    Constructor<T> getConstructor();
    
    ImmutableMap<Method, List<MethodInterceptor>> getMethodInterceptors();
}
