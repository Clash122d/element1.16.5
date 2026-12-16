// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.github.benmanes.caffeine.jcache;

import ru.elementcraft.commons.__libraries__.javax.cache.Cache;
import java.util.AbstractMap;

public final class EntryProxy<K, V> extends AbstractMap.SimpleImmutableEntry<K, V> implements Cache.Entry<K, V>
{
    private static final long serialVersionUID = 1L;
    
    EntryProxy(final K key, final V value) {
        super(key, value);
    }
    
    @Override
    public <T> T unwrap(final Class<T> clazz) {
        if (!clazz.isInstance(this)) {
            throw new IllegalArgumentException("Class " + clazz + " is unknown to this implementation");
        }
        final T castedEntry = (T)this;
        return castedEntry;
    }
}
