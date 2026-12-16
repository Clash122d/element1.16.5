// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.eventbus;

import java.util.List;
import java.util.Collection;
import java.util.Collections;
import com.google.common.collect.Sets;
import com.google.common.collect.Lists;
import com.google.common.cache.CacheLoader;
import com.google.common.cache.CacheBuilder;
import java.util.Set;
import com.google.common.cache.LoadingCache;

class HierarchyCache
{
    private final LoadingCache<Class<?>, Set<Class<?>>> cache;
    
    HierarchyCache() {
        this.cache = (LoadingCache<Class<?>, Set<Class<?>>>)CacheBuilder.newBuilder().weakKeys().build(CacheLoader.from(this::build));
    }
    
    public Set<Class<?>> get(final Class<?> concreteClass) {
        return (Set)this.cache.getUnchecked((Object)concreteClass);
    }
    
    protected Set<Class<?>> build(final Class<?> concreteClass) {
        final List<Class<?>> parents = Lists.newLinkedList();
        final Set<Class<?>> classes = Sets.newHashSet();
        parents.add(concreteClass);
        while (!parents.isEmpty()) {
            final Class<?> clazz = parents.remove(0);
            classes.add(clazz);
            final Class<?> parent = clazz.getSuperclass();
            if (parent != null) {
                parents.add(parent);
            }
            Collections.addAll(parents, clazz.getInterfaces());
        }
        return classes;
    }
}
