// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.inject.internal.aop;

import java.util.HashMap;
import java.util.NavigableMap;
import java.lang.reflect.Constructor;
import java.lang.reflect.Executable;
import java.util.TreeMap;
import com.sekwah.advancedportals.shadowed.guava.collect.ImmutableMap;
import java.util.Collection;
import java.lang.reflect.Method;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.BitSet;
import java.util.Map;
import com.sekwah.advancedportals.shadowed.inject.internal.BytecodeGen;

final class EnhancerBuilderImpl implements BytecodeGen.EnhancerBuilder
{
    private static final ClassValue<Map<BitSet, Function<String, BiFunction<Object, Object[], Object>>>> ENHANCERS;
    private final Class<?> hostClass;
    private final Method[] enhanceableMethods;
    private final Map<Method, Method> bridgeDelegates;
    
    EnhancerBuilderImpl(final Class<?> hostClass, final Collection<Method> enhanceableMethods, final Map<Method, Method> bridgeDelegates) {
        this.hostClass = hostClass;
        this.enhanceableMethods = enhanceableMethods.toArray(new Method[0]);
        this.bridgeDelegates = (Map<Method, Method>)ImmutableMap.copyOf((Map<?, ?>)bridgeDelegates);
    }
    
    @Override
    public Method[] getEnhanceableMethods() {
        return this.enhanceableMethods;
    }
    
    @Override
    public Function<String, BiFunction<Object, Object[], Object>> buildEnhancer(final BitSet methodIndices) {
        if ((this.hostClass.getModifiers() & 0x10) != 0x0) {
            final String value = String.valueOf(this.hostClass);
            throw new IllegalArgumentException(new StringBuilder(22 + String.valueOf(value).length()).append("Cannot subclass final ").append(value).toString());
        }
        final Map<BitSet, Function<String, BiFunction<Object, Object[], Object>>> enhancers = EnhancerBuilderImpl.ENHANCERS.get(this.hostClass);
        synchronized (enhancers) {
            return enhancers.computeIfAbsent(methodIndices, this::doBuildEnhancer);
        }
    }
    
    private Function<String, BiFunction<Object, Object[], Object>> doBuildEnhancer(final BitSet methodIndices) {
        final NavigableMap<String, Executable> glueMap = new TreeMap<String, Executable>();
        ClassBuilding.visitMembers(this.hostClass.getDeclaredConstructors(), ClassDefining.hasPackageAccess(), ctor -> glueMap.put(ClassBuilding.signature(ctor), ctor));
        for (int methodIndex = methodIndices.nextSetBit(0); methodIndex >= 0; methodIndex = methodIndices.nextSetBit(methodIndex + 1)) {
            final Method method = this.enhanceableMethods[methodIndex];
            glueMap.put(ClassBuilding.signature(method), method);
        }
        return new Enhancer(this.hostClass, this.bridgeDelegates).glue(glueMap);
    }
    
    static {
        ENHANCERS = new ClassValue<Map<BitSet, Function<String, BiFunction<Object, Object[], Object>>>>() {
            @Override
            protected Map<BitSet, Function<String, BiFunction<Object, Object[], Object>>> computeValue(final Class<?> hostClass) {
                return new HashMap<BitSet, Function<String, BiFunction<Object, Object[], Object>>>();
            }
        };
    }
}
