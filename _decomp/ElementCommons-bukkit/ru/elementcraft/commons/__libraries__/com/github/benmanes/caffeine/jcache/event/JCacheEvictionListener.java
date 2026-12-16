// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.github.benmanes.caffeine.jcache.event;

import ru.elementcraft.commons.__libraries__.com.github.benmanes.caffeine.cache.RemovalCause;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.javax.cache.Cache;
import ru.elementcraft.commons.__libraries__.com.github.benmanes.caffeine.jcache.management.JCacheStatisticsMXBean;
import ru.elementcraft.commons.__libraries__.com.github.benmanes.caffeine.jcache.Expirable;
import ru.elementcraft.commons.__libraries__.com.github.benmanes.caffeine.cache.RemovalListener;

public final class JCacheEvictionListener<K, V> implements RemovalListener<K, Expirable<V>>
{
    private final JCacheStatisticsMXBean statistics;
    private final EventDispatcher<K, V> dispatcher;
    private Cache<K, V> cache;
    
    public JCacheEvictionListener(final EventDispatcher<K, V> dispatcher, final JCacheStatisticsMXBean statistics) {
        this.dispatcher = Objects.requireNonNull(dispatcher);
        this.statistics = Objects.requireNonNull(statistics);
    }
    
    public void setCache(final Cache<K, V> cache) {
        this.cache = Objects.requireNonNull(cache);
    }
    
    @Override
    public void onRemoval(final K key, final Expirable<V> expirable, final RemovalCause cause) {
        if (expirable != null) {
            final V value = expirable.get();
            if (cause == RemovalCause.EXPIRED) {
                this.dispatcher.publishExpiredQuietly(this.cache, key, value);
            }
            else {
                this.dispatcher.publishRemovedQuietly(this.cache, key, value);
            }
            this.statistics.recordEvictions(1L);
        }
    }
}
