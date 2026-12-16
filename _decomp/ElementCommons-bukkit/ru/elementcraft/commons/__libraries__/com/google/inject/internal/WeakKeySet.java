// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.internal;

import ru.elementcraft.commons.__libraries__.com.google.common.base.Objects;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.Sets;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.LinkedHashMultiset;
import ru.elementcraft.commons.__libraries__.com.google.inject.internal.util.SourceProvider;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.Maps;
import ru.elementcraft.commons.__libraries__.com.google.common.cache.CacheBuilder;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.com.google.common.base.Preconditions;
import ru.elementcraft.commons.__libraries__.com.google.common.cache.RemovalCause;
import ru.elementcraft.commons.__libraries__.com.google.common.cache.RemovalNotification;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.com.google.common.cache.Cache;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.Multiset;
import ru.elementcraft.commons.__libraries__.com.google.inject.Key;
import java.util.Map;

final class WeakKeySet
{
    private Map<Key<?>, Multiset<Object>> backingMap;
    private final Object lock;
    private final Cache<InjectorBindingData, Set<KeyAndSource>> evictionCache;
    
    private void cleanupOnRemoval(final RemovalNotification<InjectorBindingData, Set<KeyAndSource>> notification) {
        Preconditions.checkState(RemovalCause.COLLECTED.equals(notification.getCause()));
        synchronized (this.lock) {
            for (final KeyAndSource keyAndSource : notification.getValue()) {
                final Multiset<Object> set = this.backingMap.get(keyAndSource.key);
                if (set != null) {
                    set.remove(keyAndSource.source);
                    if (!set.isEmpty()) {
                        continue;
                    }
                    this.backingMap.remove(keyAndSource.key);
                }
            }
        }
    }
    
    WeakKeySet(final Object lock) {
        this.evictionCache = CacheBuilder.newBuilder().weakKeys().removalListener(this::cleanupOnRemoval).build();
        this.lock = lock;
    }
    
    public void add(final Key<?> key, final InjectorBindingData state, Object source) {
        if (this.backingMap == null) {
            this.backingMap = (Map<Key<?>, Multiset<Object>>)Maps.newHashMap();
        }
        if (source instanceof Class || source == SourceProvider.UNKNOWN_SOURCE) {
            source = null;
        }
        final Object convertedSource = Errors.convert(source);
        this.backingMap.computeIfAbsent(key, k -> LinkedHashMultiset.create()).add(convertedSource);
        if (state.parent().isPresent()) {
            Set<KeyAndSource> keyAndSources = this.evictionCache.getIfPresent(state);
            if (keyAndSources == null) {
                this.evictionCache.put(state, (Set<Object>)(keyAndSources = (Set<KeyAndSource>)Sets.newHashSet()));
            }
            keyAndSources.add(new KeyAndSource(key, convertedSource));
        }
    }
    
    public boolean contains(final Key<?> key) {
        this.evictionCache.cleanUp();
        return this.backingMap != null && this.backingMap.containsKey(key);
    }
    
    public Set<Object> getSources(final Key<?> key) {
        this.evictionCache.cleanUp();
        final Multiset<Object> sources = (this.backingMap == null) ? null : this.backingMap.get(key);
        return (sources == null) ? null : sources.elementSet();
    }
    
    private static final class KeyAndSource
    {
        final Key<?> key;
        final Object source;
        
        KeyAndSource(final Key<?> key, final Object source) {
            this.key = key;
            this.source = source;
        }
        
        @Override
        public int hashCode() {
            return Objects.hashCode(this.key, this.source);
        }
        
        @Override
        public boolean equals(final Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof KeyAndSource)) {
                return false;
            }
            final KeyAndSource other = (KeyAndSource)obj;
            return Objects.equal(this.key, other.key) && Objects.equal(this.source, other.source);
        }
    }
}
