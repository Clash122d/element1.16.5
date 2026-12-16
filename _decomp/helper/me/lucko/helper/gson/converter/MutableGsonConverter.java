// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.gson.converter;

import java.util.Set;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;
import me.lucko.helper.utils.annotation.NonnullByDefault;
import java.util.HashSet;
import java.util.ArrayList;
import java.util.HashMap;

@NonnullByDefault
class MutableGsonConverter extends AbstractGsonConverter<HashMap<String, Object>, ArrayList<Object>, HashSet<Object>>
{
    public static final MutableGsonConverter INSTANCE;
    
    private MutableGsonConverter() {
    }
    
    @Override
    protected MapBuilder<HashMap<String, Object>, String, Object> newMapBuilder() {
        return new MutableMapBuilder<String, Object>();
    }
    
    @Override
    protected ListBuilder<ArrayList<Object>, Object> newListBuilder() {
        return new MutableListBuilder<Object>();
    }
    
    @Override
    protected SetBuilder<HashSet<Object>, Object> newSetBuilder() {
        return new MutableSetBuilder<Object>();
    }
    
    static {
        INSTANCE = new MutableGsonConverter();
    }
    
    private static final class MutableMapBuilder<K, V> implements MapBuilder<HashMap<K, V>, K, V>
    {
        private final HashMap<K, V> builder;
        
        private MutableMapBuilder() {
            this.builder = new HashMap<K, V>();
        }
        
        @Override
        public void put(@Nullable final K key, @Nullable final V value) {
            this.builder.put(key, value);
        }
        
        @Override
        public HashMap<K, V> build() {
            return this.builder;
        }
    }
    
    private static final class MutableListBuilder<E> implements ListBuilder<ArrayList<E>, E>
    {
        private final ArrayList<E> builder;
        
        private MutableListBuilder() {
            this.builder = new ArrayList<E>();
        }
        
        @Override
        public void add(@Nullable final E element) {
            this.builder.add(element);
        }
        
        @Override
        public ArrayList<E> build() {
            return this.builder;
        }
    }
    
    private static final class MutableSetBuilder<E> implements SetBuilder<HashSet<E>, E>
    {
        private final HashSet<E> builder;
        
        private MutableSetBuilder() {
            this.builder = new HashSet<E>();
        }
        
        @Override
        public void add(@Nullable final E element) {
            this.builder.add(element);
        }
        
        @Override
        public HashSet<E> build() {
            return this.builder;
        }
    }
}
