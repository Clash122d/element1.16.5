// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.github.benmanes.caffeine.jcache.integration;

import ru.elementcraft.commons.__libraries__.javax.cache.expiry.Duration;
import java.util.concurrent.TimeUnit;
import java.util.Iterator;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.Map;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.javax.cache.integration.CacheLoaderException;
import ru.elementcraft.commons.__libraries__.javax.cache.Cache;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.github.benmanes.caffeine.jcache.CacheProxy;
import ru.elementcraft.commons.__libraries__.com.github.benmanes.caffeine.cache.Ticker;
import ru.elementcraft.commons.__libraries__.javax.cache.expiry.ExpiryPolicy;
import ru.elementcraft.commons.__libraries__.com.github.benmanes.caffeine.jcache.event.EventDispatcher;
import ru.elementcraft.commons.__libraries__.com.github.benmanes.caffeine.jcache.management.JCacheStatisticsMXBean;
import ru.elementcraft.commons.__libraries__.com.github.benmanes.caffeine.jcache.Expirable;
import ru.elementcraft.commons.__libraries__.com.github.benmanes.caffeine.cache.CacheLoader;

public final class JCacheLoaderAdapter<K, V> implements CacheLoader<K, Expirable<V>>
{
    private static final System.Logger logger;
    private final JCacheStatisticsMXBean statistics;
    private final EventDispatcher<K, V> dispatcher;
    private final ru.elementcraft.commons.__libraries__.javax.cache.integration.CacheLoader<K, V> delegate;
    private final ExpiryPolicy expiry;
    private final Ticker ticker;
    private CacheProxy<K, V> cache;
    
    public JCacheLoaderAdapter(final ru.elementcraft.commons.__libraries__.javax.cache.integration.CacheLoader<K, V> delegate, final EventDispatcher<K, V> dispatcher, final ExpiryPolicy expiry, final Ticker ticker, final JCacheStatisticsMXBean statistics) {
        this.dispatcher = Objects.requireNonNull(dispatcher);
        this.statistics = Objects.requireNonNull(statistics);
        this.delegate = Objects.requireNonNull(delegate);
        this.expiry = Objects.requireNonNull(expiry);
        this.ticker = Objects.requireNonNull(ticker);
    }
    
    public void setCache(final CacheProxy<K, V> cache) {
        this.cache = Objects.requireNonNull(cache);
    }
    
    @Override
    public Expirable<V> load(final K key) {
        try {
            final boolean statsEnabled = this.statistics.isEnabled();
            final long start = statsEnabled ? this.ticker.read() : 0L;
            final V value = this.delegate.load(key);
            if (value == null) {
                return null;
            }
            this.dispatcher.publishCreated(this.cache, key, value);
            if (statsEnabled) {
                this.statistics.recordGetTime(start - this.ticker.read());
            }
            return new Expirable<V>(value, this.expireTimeMS());
        }
        catch (final CacheLoaderException e) {
            throw e;
        }
        catch (final RuntimeException e2) {
            throw new CacheLoaderException(e2);
        }
    }
    
    @Override
    public Map<K, Expirable<V>> loadAll(final Set<? extends K> keys) {
        try {
            final boolean statsEnabled = this.statistics.isEnabled();
            final long start = statsEnabled ? this.ticker.read() : 0L;
            Map.Entry<K, Expirable<V>> entry = null;
            final Map<K, Expirable<V>> result = this.delegate.loadAll(keys).entrySet().stream().filter(entry -> entry.getKey() != null && entry.getValue() != null).collect(Collectors.toUnmodifiableMap((Function<? super Object, ? extends K>)Map.Entry::getKey, entry -> new Expirable(entry.getValue(), this.expireTimeMS())));
            final Iterator<Map.Entry<K, Expirable<V>>> iterator = result.entrySet().iterator();
            while (iterator.hasNext()) {
                entry = iterator.next();
                this.dispatcher.publishCreated(this.cache, entry.getKey(), entry.getValue().get());
            }
            if (statsEnabled) {
                this.statistics.recordGetTime(start - this.ticker.read());
            }
            return result;
        }
        catch (final CacheLoaderException e) {
            throw e;
        }
        catch (final RuntimeException e2) {
            throw new CacheLoaderException(e2);
        }
    }
    
    private long expireTimeMS() {
        try {
            final Duration duration = this.expiry.getExpiryForCreation();
            if (duration.isZero()) {
                return 0L;
            }
            if (duration.isEternal()) {
                return Long.MAX_VALUE;
            }
            final long millis = TimeUnit.NANOSECONDS.toMillis(this.ticker.read());
            return duration.getAdjustedTime(millis);
        }
        catch (final RuntimeException e) {
            JCacheLoaderAdapter.logger.log(System.Logger.Level.WARNING, "Exception thrown by expiry policy", e);
            throw e;
        }
    }
    
    static {
        logger = System.getLogger(JCacheLoaderAdapter.class.getName());
    }
}
