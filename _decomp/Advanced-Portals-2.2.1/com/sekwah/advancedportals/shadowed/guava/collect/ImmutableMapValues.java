// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.guava.collect;

import java.io.Serializable;
import com.sekwah.advancedportals.shadowed.guava.base.Preconditions;
import java.util.function.Consumer;
import com.sekwah.advancedportals.shadowed.guava.annotations.GwtIncompatible;
import com.sekwah.advancedportals.shadowed.guava.annotations.J2ktIncompatible;
import java.util.Iterator;
import com.sekwah.advancedportals.shadowed.javax.annotation.CheckForNull;
import java.util.function.Function;
import java.util.Spliterator;
import java.util.Map;
import com.sekwah.advancedportals.shadowed.guava.annotations.GwtCompatible;

@ElementTypesAreNonnullByDefault
@GwtCompatible(emulated = true)
final class ImmutableMapValues<K, V> extends ImmutableCollection<V>
{
    private final ImmutableMap<K, V> map;
    
    ImmutableMapValues(final ImmutableMap<K, V> map) {
        this.map = map;
    }
    
    @Override
    public int size() {
        return this.map.size();
    }
    
    @Override
    public UnmodifiableIterator<V> iterator() {
        return new UnmodifiableIterator<V>() {
            final UnmodifiableIterator<Map.Entry<K, V>> entryItr = ImmutableMapValues.this.map.entrySet().iterator();
            
            @Override
            public boolean hasNext() {
                return this.entryItr.hasNext();
            }
            
            @Override
            public V next() {
                return (V)this.entryItr.next().getValue();
            }
        };
    }
    
    @Override
    public Spliterator<V> spliterator() {
        return CollectSpliterators.map(this.map.entrySet().spliterator(), (Function<? super Map.Entry<K, V>, ? extends V>)Map.Entry::getValue);
    }
    
    @Override
    public boolean contains(@CheckForNull final Object object) {
        return object != null && Iterators.contains(this.iterator(), object);
    }
    
    @Override
    boolean isPartialView() {
        return true;
    }
    
    @Override
    public ImmutableList<V> asList() {
        final ImmutableList<Map.Entry<K, V>> entryList = this.map.entrySet().asList();
        return new ImmutableAsList<V>() {
            @Override
            public V get(final int index) {
                return ((Map.Entry)entryList.get(index)).getValue();
            }
            
            @Override
            ImmutableCollection<V> delegateCollection() {
                return ImmutableMapValues.this;
            }
            
            @J2ktIncompatible
            @GwtIncompatible
            @Override
            Object writeReplace() {
                return super.writeReplace();
            }
        };
    }
    
    @GwtIncompatible
    @Override
    public void forEach(final Consumer<? super V> action) {
        Preconditions.checkNotNull(action);
        this.map.forEach((k, v) -> action.accept(v));
    }
    
    @J2ktIncompatible
    @GwtIncompatible
    @Override
    Object writeReplace() {
        return super.writeReplace();
    }
    
    @GwtIncompatible
    @J2ktIncompatible
    private static class SerializedForm<V> implements Serializable
    {
        final ImmutableMap<?, V> map;
        private static final long serialVersionUID = 0L;
        
        SerializedForm(final ImmutableMap<?, V> map) {
            this.map = map;
        }
        
        Object readResolve() {
            return this.map.values();
        }
    }
}
