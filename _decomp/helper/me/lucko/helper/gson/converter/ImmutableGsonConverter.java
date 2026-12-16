// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.gson.converter;

import java.util.Set;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;
import me.lucko.helper.utils.annotation.NonnullByDefault;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;

@NonnullByDefault
class ImmutableGsonConverter extends AbstractGsonConverter<ImmutableMap<String, Object>, ImmutableList<Object>, ImmutableSet<Object>>
{
    public static final ImmutableGsonConverter INSTANCE;
    
    private ImmutableGsonConverter() {
    }
    
    @Override
    protected MapBuilder<ImmutableMap<String, Object>, String, Object> newMapBuilder() {
        return new ImmutableMapBuilder<String, Object>();
    }
    
    @Override
    protected ListBuilder<ImmutableList<Object>, Object> newListBuilder() {
        return new ImmutableListBuilder<Object>();
    }
    
    @Override
    protected SetBuilder<ImmutableSet<Object>, Object> newSetBuilder() {
        return new ImmutableSetBuilder<Object>();
    }
    
    static {
        INSTANCE = new ImmutableGsonConverter();
    }
    
    private static final class ImmutableMapBuilder<K, V> implements MapBuilder<ImmutableMap<K, V>, K, V>
    {
        private final ImmutableMap.Builder<K, V> builder;
        
        private ImmutableMapBuilder() {
            this.builder = (ImmutableMap.Builder<K, V>)ImmutableMap.builder();
        }
        
        @Override
        public void put(@Nullable final K key, @Nullable final V value) {
            if (key == null || value == null) {
                return;
            }
            this.builder.put((Object)key, (Object)value);
        }
        
        @Override
        public ImmutableMap<K, V> build() {
            return (ImmutableMap<K, V>)this.builder.build();
        }
    }
    
    private static final class ImmutableListBuilder<E> implements ListBuilder<ImmutableList<E>, E>
    {
        private final ImmutableList.Builder<E> builder;
        
        private ImmutableListBuilder() {
            this.builder = (ImmutableList.Builder<E>)ImmutableList.builder();
        }
        
        @Override
        public void add(@Nullable final E element) {
            if (element == null) {
                return;
            }
            this.builder.add((Object)element);
        }
        
        @Override
        public ImmutableList<E> build() {
            return (ImmutableList<E>)this.builder.build();
        }
    }
    
    private static final class ImmutableSetBuilder<E> implements SetBuilder<ImmutableSet<E>, E>
    {
        private final ImmutableSet.Builder<E> builder;
        
        private ImmutableSetBuilder() {
            this.builder = (ImmutableSet.Builder<E>)ImmutableSet.builder();
        }
        
        @Override
        public void add(@Nullable final E element) {
            if (element == null) {
                return;
            }
            this.builder.add((Object)element);
        }
        
        @Override
        public ImmutableSet<E> build() {
            return (ImmutableSet<E>)this.builder.build();
        }
    }
}
