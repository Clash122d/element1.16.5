// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.utils;

import java.util.Map;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Supplier;

public interface Ref<T>
{
    void set(final T p0);
    
    T get();
    
    default <T> Ref<T> empty(final T empty) {
        return new Ref<T>() {
            @Override
            public T get() {
                return empty;
            }
            
            @Override
            public void set(final T item) {
            }
        };
    }
    
    default <T> Ref<T> of(final Supplier<? extends T> get, final Consumer<? super T> set) {
        return new Ref<T>() {
            @Override
            public T get() {
                return get.get();
            }
            
            @Override
            public void set(final T item) {
                set.accept(item);
            }
        };
    }
    
    default <T> Ref<T> ofArray(final int index, final T[] array) {
        return new Ref<T>() {
            @Override
            public T get() {
                return array[index];
            }
            
            @Override
            public void set(final T item) {
                array[index] = item;
            }
        };
    }
    
    default <T> Ref<T> ofList(final int index, final List<T> list) {
        return new Ref<T>() {
            @Override
            public T get() {
                return list.get(index);
            }
            
            @Override
            public void set(final T item) {
                list.set(index, item);
            }
        };
    }
    
    default <K, V> Ref<V> ofMap(final K key, final Map<K, V> map) {
        return new Ref<V>() {
            @Override
            public V get() {
                return map.get(key);
            }
            
            @Override
            public void set(final V value) {
                map.put(key, value);
            }
        };
    }
}
