// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.wrappers;

import java.lang.reflect.Type;
import java.util.Iterator;
import java.util.Set;
import com.comphenix.protocol.utility.MinecraftVersion;
import com.comphenix.protocol.reflect.accessors.Accessors;
import com.comphenix.protocol.reflect.MethodInfo;
import java.util.Optional;
import com.comphenix.protocol.reflect.fuzzy.FuzzyMatchers;
import com.comphenix.protocol.reflect.fuzzy.AbstractFuzzyMatcher;
import com.comphenix.protocol.reflect.fuzzy.FuzzyMethodContract;
import com.google.common.collect.ImmutableMap;
import java.lang.reflect.WildcardType;
import java.lang.reflect.ParameterizedType;
import com.comphenix.protocol.reflect.FuzzyReflection;
import java.lang.reflect.Field;
import java.util.HashMap;
import com.comphenix.protocol.utility.MinecraftReflection;
import com.comphenix.protocol.reflect.accessors.MethodAccessor;
import java.util.Map;

public class WrappedRegistry
{
    private static final Map<Class<?>, WrappedRegistry> REGISTRY;
    private static final MethodAccessor GET;
    private static final MethodAccessor GET_ID;
    private static final MethodAccessor GET_KEY;
    private static final MethodAccessor GET_HOLDER;
    private final Object handle;
    
    private WrappedRegistry(final Object handle) {
        this.handle = handle;
    }
    
    public Object get(final MinecraftKey key) {
        return WrappedRegistry.GET.invoke(this.handle, MinecraftKey.getConverter().getGeneric(key));
    }
    
    public Object get(final String key) {
        return this.get(new MinecraftKey(key));
    }
    
    public MinecraftKey getKey(final Object generic) {
        return MinecraftKey.getConverter().getSpecific(WrappedRegistry.GET_KEY.invoke(this.handle, generic));
    }
    
    public int getId(final MinecraftKey key) {
        return this.getId(this.get(key));
    }
    
    public int getId(final String key) {
        return this.getId(new MinecraftKey(key));
    }
    
    public int getId(final Object entry) {
        return (int)WrappedRegistry.GET_ID.invoke(this.handle, entry);
    }
    
    public Object getHolder(final Object generic) {
        return WrappedRegistry.GET_HOLDER.invoke(this.handle, generic);
    }
    
    public static WrappedRegistry getAttributeRegistry() {
        return getRegistry(MinecraftReflection.getAttributeBase());
    }
    
    public static WrappedRegistry getDimensionRegistry() {
        return getRegistry(MinecraftReflection.getDimensionManager());
    }
    
    public static WrappedRegistry getSoundRegistry() {
        return getRegistry(MinecraftReflection.getSoundEffectClass());
    }
    
    public static WrappedRegistry getRegistry(final Class<?> type) {
        return WrappedRegistry.REGISTRY.get(type);
    }
    
    static {
        final Map<Class<?>, WrappedRegistry> regMap = new HashMap<Class<?>, WrappedRegistry>();
        final Class<?> iRegistry = MinecraftReflection.getIRegistry();
        final Class<?> builtInRegistries = MinecraftReflection.getBuiltInRegistries();
        final Set<Field> registries = FuzzyReflection.combineArrays(new Field[][] { (iRegistry == null) ? null : iRegistry.getFields(), (builtInRegistries == null) ? null : builtInRegistries.getFields() });
        if (iRegistry != null && !registries.isEmpty()) {
            for (final Field field : registries) {
                try {
                    if (!iRegistry.isAssignableFrom(field.getType())) {
                        continue;
                    }
                    final Type genType = field.getGenericType();
                    if (!(genType instanceof ParameterizedType)) {
                        continue;
                    }
                    ParameterizedType par = (ParameterizedType)genType;
                    Type paramType = par.getActualTypeArguments()[0];
                    if (paramType instanceof Class) {
                        regMap.put((Class)paramType, new WrappedRegistry(field.get(null)));
                    }
                    else {
                        if (!(paramType instanceof ParameterizedType)) {
                            continue;
                        }
                        par = (ParameterizedType)paramType;
                        paramType = par.getActualTypeArguments()[0];
                        if (paramType instanceof WildcardType) {
                            final WildcardType wildcard = (WildcardType)paramType;
                            if (wildcard.getUpperBounds().length != 1 || wildcard.getLowerBounds().length > 0) {
                                continue;
                            }
                            if (wildcard.getUpperBounds()[0] != Object.class) {
                                continue;
                            }
                        }
                        paramType = par.getRawType();
                        if (!(paramType instanceof Class)) {
                            continue;
                        }
                        regMap.put((Class)paramType, new WrappedRegistry(field.get(null)));
                    }
                }
                catch (final ReflectiveOperationException ex) {}
            }
        }
        REGISTRY = (Map)ImmutableMap.copyOf((Map)regMap);
        final FuzzyReflection fuzzy = FuzzyReflection.fromClass(iRegistry, false);
        GET = Accessors.getMethodAccessor(fuzzy.getMethod(FuzzyMethodContract.newBuilder().parameterCount(1).returnTypeMatches(FuzzyMatchers.and(FuzzyMatchers.assignable(Object.class), FuzzyMatchers.except(Optional.class))).requireModifier(1024).parameterExactType(MinecraftReflection.getMinecraftKeyClass()).build()));
        GET_ID = Accessors.getMethodAccessor(fuzzy.getMethod(FuzzyMethodContract.newBuilder().parameterCount(1).returnTypeExact(Integer.TYPE).requireModifier(1024).parameterDerivedOf(Object.class).build()));
        GET_KEY = Accessors.getMethodAccessor(fuzzy.getMethod(FuzzyMethodContract.newBuilder().parameterCount(1).returnTypeExact(MinecraftReflection.getMinecraftKeyClass()).build()));
        MethodAccessor getHolder = null;
        if (MinecraftVersion.FEATURE_PREVIEW_UPDATE.atOrAbove()) {
            try {
                getHolder = Accessors.getMethodAccessor(fuzzy.getMethod(FuzzyMethodContract.newBuilder().parameterCount(1).banModifier(8).returnTypeExact(MinecraftReflection.getHolderClass()).requireModifier(1).build()));
            }
            catch (final IllegalArgumentException ex2) {}
        }
        GET_HOLDER = getHolder;
    }
}
