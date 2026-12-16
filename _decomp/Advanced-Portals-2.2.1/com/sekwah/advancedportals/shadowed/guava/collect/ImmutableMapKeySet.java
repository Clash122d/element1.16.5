// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.guava.collect;

import java.io.Serializable;
import java.util.Iterator;
import com.sekwah.advancedportals.shadowed.guava.annotations.GwtIncompatible;
import com.sekwah.advancedportals.shadowed.guava.annotations.J2ktIncompatible;
import com.sekwah.advancedportals.shadowed.guava.base.Preconditions;
import java.util.function.Consumer;
import java.util.Map;
import com.sekwah.advancedportals.shadowed.javax.annotation.CheckForNull;
import java.util.Spliterator;
import com.sekwah.advancedportals.shadowed.guava.annotations.GwtCompatible;

@ElementTypesAreNonnullByDefault
@GwtCompatible(emulated = true)
final class ImmutableMapKeySet<K, V> extends IndexedImmutableSet<K>
{
    private final ImmutableMap<K, V> map;
    
    ImmutableMapKeySet(final ImmutableMap<K, V> map) {
        this.map = map;
    }
    
    @Override
    public int size() {
        return this.map.size();
    }
    
    @Override
    public UnmodifiableIterator<K> iterator() {
        return this.map.keyIterator();
    }
    
    @Override
    public Spliterator<K> spliterator() {
        return this.map.keySpliterator();
    }
    
    @Override
    public boolean contains(@CheckForNull final Object object) {
        return this.map.containsKey(object);
    }
    
    @Override
    K get(final int index) {
        return this.map.entrySet().asList().get(index).getKey();
    }
    
    @Override
    public void forEach(final Consumer<? super K> action) {
        Preconditions.checkNotNull(action);
        this.map.forEach((k, v) -> action.accept(k));
    }
    
    @Override
    boolean isPartialView() {
        return true;
    }
    
    @J2ktIncompatible
    @GwtIncompatible
    @Override
    Object writeReplace() {
        return super.writeReplace();
    }
    
    @GwtIncompatible
    @J2ktIncompatible
    private static class KeySetSerializedForm<K> implements Serializable
    {
        final ImmutableMap<K, ?> map;
        private static final long serialVersionUID = 0L;
        
        KeySetSerializedForm(final ImmutableMap<K, ?> map) {
            this.map = map;
        }
        
        Object readResolve() {
            return this.map.keySet();
        }
    }
}
