// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.internal;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Constructor;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.Multimap;
import java.util.Iterator;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.ImmutableSet;
import java.util.logging.Level;
import java.util.BitSet;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.ArrayListMultimap;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.Lists;
import java.lang.reflect.InvocationHandler;
import ru.elementcraft.commons.__libraries__.org.aopalliance.intercept.MethodInterceptor;
import java.util.List;
import java.lang.reflect.Method;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.ImmutableMap;
import java.util.function.BiFunction;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.InjectionPoint;
import java.util.logging.Logger;

final class ProxyFactory<T> implements ConstructionProxyFactory<T>
{
    private static final Logger logger;
    private final InjectionPoint injectionPoint;
    private final Function<String, BiFunction<Object, Object[], Object>> enhancer;
    private final ImmutableMap<Method, List<MethodInterceptor>> interceptors;
    private final InvocationHandler[] callbacks;
    
    ProxyFactory(final InjectionPoint injectionPoint, final Iterable<MethodAspect> methodAspects) throws ErrorsException {
        this.injectionPoint = injectionPoint;
        final Class<?> hostClass = injectionPoint.getMember().getDeclaringClass();
        final List<MethodAspect> applicableAspects = (List<MethodAspect>)Lists.newArrayList();
        for (final MethodAspect methodAspect : methodAspects) {
            if (methodAspect.matches(hostClass)) {
                applicableAspects.add(methodAspect);
            }
        }
        if (applicableAspects.isEmpty()) {
            this.enhancer = null;
            this.interceptors = ImmutableMap.of();
            this.callbacks = null;
            return;
        }
        final BytecodeGen.EnhancerBuilder enhancerBuilder = BytecodeGen.enhancerBuilder(hostClass);
        final Method[] methods = enhancerBuilder.getEnhanceableMethods();
        final int numMethods = methods.length;
        final Multimap<Method, MethodInterceptor> matchedInterceptors = (Multimap<Method, MethodInterceptor>)ArrayListMultimap.create();
        final BitSet matchedMethodIndices = new BitSet();
        for (final MethodAspect methodAspect2 : applicableAspects) {
            for (int methodIndex = 0; methodIndex < numMethods; ++methodIndex) {
                final Method method = methods[methodIndex];
                if (methodAspect2.matches(method)) {
                    if (method.isSynthetic()) {
                        ProxyFactory.logger.log(Level.WARNING, "Method [{0}] is synthetic and is being intercepted by {1}. This could indicate a bug.  The method may be intercepted twice, or may not be intercepted at all.", new Object[] { method, methodAspect2.interceptors() });
                    }
                    matchedInterceptors.putAll(method, methodAspect2.interceptors());
                    matchedMethodIndices.set(methodIndex);
                }
            }
        }
        if (matchedMethodIndices.isEmpty()) {
            this.enhancer = null;
            this.interceptors = ImmutableMap.of();
            this.callbacks = null;
            return;
        }
        try {
            this.enhancer = enhancerBuilder.buildEnhancer(matchedMethodIndices);
        }
        catch (final Throwable e) {
            throw new Errors().errorEnhancingClass(hostClass, e).toException();
        }
        this.callbacks = new InvocationHandler[matchedMethodIndices.cardinality()];
        final ImmutableMap.Builder<Method, List<MethodInterceptor>> interceptorsMapBuilder = ImmutableMap.builder();
        int callbackIndex = 0;
        for (int methodIndex = matchedMethodIndices.nextSetBit(0); methodIndex >= 0; methodIndex = matchedMethodIndices.nextSetBit(methodIndex + 1)) {
            final Method method = methods[methodIndex];
            final List<MethodInterceptor> deDuplicated = (List<MethodInterceptor>)ImmutableSet.copyOf((Collection<?>)matchedInterceptors.get(method)).asList();
            interceptorsMapBuilder.put(method, deDuplicated);
            final BiFunction<Object, Object[], Object> superInvoker = BytecodeGen.superMethod(this.enhancer, method);
            this.callbacks[callbackIndex++] = new InterceptorStackCallback(method, deDuplicated, superInvoker);
        }
        this.interceptors = interceptorsMapBuilder.buildOrThrow();
    }
    
    public ImmutableMap<Method, List<MethodInterceptor>> getInterceptors() {
        return this.interceptors;
    }
    
    @Override
    public ConstructionProxy<T> create() throws ErrorsException {
        if (this.interceptors.isEmpty()) {
            return new DefaultConstructionProxyFactory<T>(this.injectionPoint).create();
        }
        try {
            return new ProxyConstructor<T>(this.injectionPoint, this.enhancer, this.interceptors, this.callbacks);
        }
        catch (final Throwable e) {
            throw new Errors().errorEnhancingClass(this.injectionPoint.getMember().getDeclaringClass(), e).toException();
        }
    }
    
    static {
        logger = Logger.getLogger(ProxyFactory.class.getName());
    }
    
    private static class ProxyConstructor<T> implements ConstructionProxy<T>
    {
        final InjectionPoint injectionPoint;
        final Constructor<T> constructor;
        final BiFunction<Object, Object[], Object> enhancedConstructor;
        final ImmutableMap<Method, List<MethodInterceptor>> interceptors;
        final InvocationHandler[] callbacks;
        
        ProxyConstructor(final InjectionPoint injectionPoint, final Function<String, BiFunction<Object, Object[], Object>> enhancer, final ImmutableMap<Method, List<MethodInterceptor>> interceptors, final InvocationHandler[] callbacks) {
            this.injectionPoint = injectionPoint;
            this.constructor = (Constructor)injectionPoint.getMember();
            this.enhancedConstructor = BytecodeGen.enhancedConstructor(enhancer, this.constructor);
            this.interceptors = interceptors;
            this.callbacks = callbacks;
        }
        
        @Override
        public T newInstance(final Object... arguments) throws InvocationTargetException {
            return (T)this.enhancedConstructor.apply(this.callbacks, arguments);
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
            return this.interceptors;
        }
    }
}
