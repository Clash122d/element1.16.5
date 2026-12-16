// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.internal;

import java.util.BitSet;
import ru.elementcraft.commons.__libraries__.com.google.common.cache.CacheLoader;
import ru.elementcraft.commons.__libraries__.com.google.common.cache.CacheBuilder;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.MapMaker;
import java.lang.reflect.Method;
import ru.elementcraft.commons.__libraries__.com.google.common.base.Preconditions;
import java.lang.reflect.Executable;
import ru.elementcraft.commons.__libraries__.com.google.inject.internal.aop.ClassBuilding;
import java.lang.reflect.Constructor;
import java.lang.reflect.Proxy;
import java.lang.reflect.InvocationHandler;
import java.util.function.BiFunction;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.com.google.common.cache.LoadingCache;
import java.util.Map;

public final class BytecodeGen
{
    private static final Map<Class<?>, Boolean> circularProxyTypeCache;
    public static final String ENHANCER_BY_GUICE_MARKER = "$$EnhancerByGuice$$";
    public static final String FASTCLASS_BY_GUICE_MARKER = "$$FastClassByGuice$$";
    private static final LoadingCache<Class<?>, EnhancerBuilder> ENHANCER_BUILDERS;
    private static final ClassValue<Function<String, BiFunction<Object, Object[], Object>>> FAST_CLASSES;
    
    public static boolean isCircularProxy(final Object object) {
        return object != null && BytecodeGen.circularProxyTypeCache.containsKey(object.getClass());
    }
    
    static <T> T newCircularProxy(final Class<T> type, final InvocationHandler handler) {
        final Object proxy = Proxy.newProxyInstance(type.getClassLoader(), new Class[] { type }, handler);
        BytecodeGen.circularProxyTypeCache.put(proxy.getClass(), Boolean.TRUE);
        return type.cast(proxy);
    }
    
    static EnhancerBuilder enhancerBuilder(final Class<?> hostClass) {
        return BytecodeGen.ENHANCER_BUILDERS.getUnchecked(hostClass);
    }
    
    static BiFunction<Object, Object[], Object> enhancedConstructor(final Function<String, BiFunction<Object, Object[], Object>> enhancer, final Constructor<?> constructor) {
        Preconditions.checkArgument(ClassBuilding.canEnhance(constructor), (Object)"Constructor is not visible");
        return enhancer.apply(ClassBuilding.signature(constructor));
    }
    
    static BiFunction<Object, Object[], Object> superMethod(final Function<String, BiFunction<Object, Object[], Object>> enhancer, final Method method) {
        return enhancer.apply(ClassBuilding.signature(method));
    }
    
    static BiFunction<Object, Object[], Object> fastConstructor(final Constructor<?> constructor) {
        if (ClassBuilding.canFastInvoke(constructor)) {
            return fastClass(constructor).apply(ClassBuilding.signature(constructor));
        }
        return null;
    }
    
    static BiFunction<Object, Object[], Object> fastMethod(final Method method) {
        if (ClassBuilding.canFastInvoke(method)) {
            return fastClass(method).apply(ClassBuilding.signature(method));
        }
        return null;
    }
    
    private static Function<String, BiFunction<Object, Object[], Object>> fastClass(final Executable member) {
        return BytecodeGen.FAST_CLASSES.get(member.getDeclaringClass());
    }
    
    static {
        circularProxyTypeCache = new MapMaker().weakKeys().makeMap();
        ENHANCER_BUILDERS = CacheBuilder.newBuilder().weakKeys().weakValues().build((CacheLoader<? super Class<?>, EnhancerBuilder>)CacheLoader.from((ru.elementcraft.commons.__libraries__.com.google.common.base.Function<? super K1, V1>)ClassBuilding::buildEnhancerBuilder));
        FAST_CLASSES = new ClassValue<Function<String, BiFunction<Object, Object[], Object>>>() {
            @Override
            protected Function<String, BiFunction<Object, Object[], Object>> computeValue(final Class<?> hostClass) {
                return ClassBuilding.buildFastClass(hostClass);
            }
        };
    }
    
    public interface EnhancerBuilder
    {
        Method[] getEnhanceableMethods();
        
        Function<String, BiFunction<Object, Object[], Object>> buildEnhancer(final BitSet methodIndices);
    }
}
