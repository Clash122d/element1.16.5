// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jodd.util;

import java.util.IdentityHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.WeakHashMap;
import java.util.Collections;
import java.util.Set;
import java.util.AbstractMap;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.Map;

public class TypeCache<T>
{
    private final Map<Class<?>, T> map;
    
    public static <A> Builder<A> create() {
        return new Builder<A>();
    }
    
    public static <A> TypeCache<A> createDefault() {
        return create().get();
    }
    
    private TypeCache(final Map<Class<?>, T> backedMap) {
        this.map = backedMap;
    }
    
    public T put(final Class<?> type, final T value) {
        return this.map.put(type, value);
    }
    
    public T get(final Class<?> key) {
        return this.map.get(key);
    }
    
    public <K> T get(final Class<K> key, final Function<Class<K>, ? extends T> mappingFunction) {
        return this.map.computeIfAbsent((Class<?>)key, aClass -> mappingFunction.apply(aClass));
    }
    
    public T remove(final Class<?> type) {
        return this.map.remove(type);
    }
    
    public void clear() {
        this.map.clear();
    }
    
    public int size() {
        return this.map.size();
    }
    
    public boolean isEmpty() {
        return this.map.isEmpty();
    }
    
    public void forEachValue(final Consumer<? super T> valueConsumer) {
        this.map.values().forEach(valueConsumer);
    }
    
    public static class Builder<A>
    {
        private boolean threadsafe;
        private boolean weak;
        private boolean none;
        
        public Builder<A> noCache() {
            this.none = true;
            return this;
        }
        
        public Builder<A> weak(final boolean weak) {
            this.weak = weak;
            return this;
        }
        
        public Builder<A> threadsafe(final boolean threadsafe) {
            this.threadsafe = threadsafe;
            return this;
        }
        
        public TypeCache<A> get() {
            Map<Class<?>, A> map;
            if (this.none) {
                map = new AbstractMap<Class<?>, A>() {
                    @Override
                    public A put(final Class<?> key, final A value) {
                        return null;
                    }
                    
                    @Override
                    public A get(final Object key) {
                        return null;
                    }
                    
                    @Override
                    public Set<Map.Entry<Class<?>, A>> entrySet() {
                        return Collections.emptySet();
                    }
                };
            }
            else if (this.weak) {
                if (this.threadsafe) {
                    map = Collections.synchronizedMap(new WeakHashMap<Class<?>, A>());
                }
                else {
                    map = new WeakHashMap<Class<?>, A>();
                }
            }
            else if (this.threadsafe) {
                map = new ConcurrentHashMap<Class<?>, A>();
            }
            else {
                map = new IdentityHashMap<Class<?>, A>();
            }
            return new TypeCache<A>(map, null);
        }
    }
}
