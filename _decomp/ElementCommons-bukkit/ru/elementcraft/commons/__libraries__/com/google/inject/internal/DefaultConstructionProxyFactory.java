// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.internal;

import java.lang.reflect.Modifier;
import ru.elementcraft.commons.__libraries__.org.aopalliance.intercept.MethodInterceptor;
import java.util.List;
import java.lang.reflect.Method;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.ImmutableMap;
import java.lang.reflect.InvocationTargetException;
import java.util.function.BiFunction;
import java.lang.reflect.Constructor;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.InjectionPoint;

final class DefaultConstructionProxyFactory<T> implements ConstructionProxyFactory<T>
{
    private final InjectionPoint injectionPoint;
    
    DefaultConstructionProxyFactory(final InjectionPoint injectionPoint) {
        this.injectionPoint = injectionPoint;
    }
    
    @Override
    public ConstructionProxy<T> create() {
        final Constructor<T> constructor = (Constructor<T>)this.injectionPoint.getMember();
        if (InternalFlags.isBytecodeGenEnabled()) {
            try {
                final BiFunction<Object, Object[], Object> fastConstructor = BytecodeGen.fastConstructor(constructor);
                if (fastConstructor != null) {
                    return new FastClassProxy<T>(this.injectionPoint, constructor, fastConstructor);
                }
            }
            catch (final Exception | LinkageError exception | LinkageError) {}
        }
        return new ReflectiveProxy<T>(this.injectionPoint, constructor);
    }
    
    private static final class FastClassProxy<T> implements ConstructionProxy<T>
    {
        final InjectionPoint injectionPoint;
        final Constructor<T> constructor;
        final BiFunction<Object, Object[], Object> fastConstructor;
        
        FastClassProxy(final InjectionPoint injectionPoint, final Constructor<T> constructor, final BiFunction<Object, Object[], Object> fastConstructor) {
            this.injectionPoint = injectionPoint;
            this.constructor = constructor;
            this.fastConstructor = fastConstructor;
        }
        
        @Override
        public T newInstance(final Object... arguments) throws InvocationTargetException {
            try {
                return (T)this.fastConstructor.apply(null, arguments);
            }
            catch (final Throwable e) {
                throw new InvocationTargetException(e);
            }
        }
        
        @Override
        public InjectionPoint getInjectionPoint() {
            return this.injectionPoint;
        }
        
        @Override
        public Constructor<T> getConstructor() {
            return this.constructor;
        }
        
        @Override
        public ImmutableMap<Method, List<MethodInterceptor>> getMethodInterceptors() {
            return ImmutableMap.of();
        }
    }
    
    private static final class ReflectiveProxy<T> implements ConstructionProxy<T>
    {
        final Constructor<T> constructor;
        final InjectionPoint injectionPoint;
        
        ReflectiveProxy(final InjectionPoint injectionPoint, final Constructor<T> constructor) {
            if (!Modifier.isPublic(constructor.getDeclaringClass().getModifiers()) || !Modifier.isPublic(constructor.getModifiers())) {
                constructor.setAccessible(true);
            }
            this.injectionPoint = injectionPoint;
            this.constructor = constructor;
        }
        
        @Override
        public T newInstance(final Object... arguments) throws InvocationTargetException {
            try {
                return this.constructor.newInstance(arguments);
            }
            catch (final InstantiationException e) {
                throw new AssertionError((Object)e);
            }
            catch (final IllegalAccessException e2) {
                throw new AssertionError((Object)e2);
            }
        }
        
        @Override
        public InjectionPoint getInjectionPoint() {
            return this.injectionPoint;
        }
        
        @Override
        public Constructor<T> getConstructor() {
            return this.constructor;
        }
        
        @Override
        public ImmutableMap<Method, List<MethodInterceptor>> getMethodInterceptors() {
            return ImmutableMap.of();
        }
    }
}
