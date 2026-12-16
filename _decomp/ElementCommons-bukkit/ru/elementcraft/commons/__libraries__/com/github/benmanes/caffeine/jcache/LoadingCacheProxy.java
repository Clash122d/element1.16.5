// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.github.benmanes.caffeine.jcache;

import java.util.Iterator;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.javax.cache.integration.CompletionListener;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.List;
import java.util.Map;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.javax.cache.CacheException;
import ru.elementcraft.commons.__libraries__.com.github.benmanes.caffeine.cache.Cache;
import java.util.Optional;
import ru.elementcraft.commons.__libraries__.com.github.benmanes.caffeine.jcache.management.JCacheStatisticsMXBean;
import ru.elementcraft.commons.__libraries__.com.github.benmanes.caffeine.cache.Ticker;
import ru.elementcraft.commons.__libraries__.javax.cache.expiry.ExpiryPolicy;
import ru.elementcraft.commons.__libraries__.javax.cache.integration.CacheLoader;
import ru.elementcraft.commons.__libraries__.com.github.benmanes.caffeine.jcache.event.EventDispatcher;
import ru.elementcraft.commons.__libraries__.com.github.benmanes.caffeine.jcache.configuration.CaffeineConfiguration;
import ru.elementcraft.commons.__libraries__.javax.cache.CacheManager;
import java.util.concurrent.Executor;
import ru.elementcraft.commons.__libraries__.com.github.benmanes.caffeine.cache.LoadingCache;

public final class LoadingCacheProxy<K, V> extends CacheProxy<K, V>
{
    private final LoadingCache<K, Expirable<V>> cache;
    
    public LoadingCacheProxy(final String name, final Executor executor, final CacheManager cacheManager, final CaffeineConfiguration<K, V> configuration, final LoadingCache<K, Expirable<V>> cache, final EventDispatcher<K, V> dispatcher, final CacheLoader<K, V> cacheLoader, final ExpiryPolicy expiry, final Ticker ticker, final JCacheStatisticsMXBean statistics) {
        super(name, executor, cacheManager, configuration, cache, dispatcher, (Optional<CacheLoader<K, V>>)Optional.of((CacheLoader<K, V>)cacheLoader), expiry, ticker, statistics);
        this.cache = cache;
    }
    
    @Override
    public V get(final K key) {
        this.requireNotClosed();
        try {
            return this.getOrLoad(key);
        }
        catch (final NullPointerException | IllegalStateException | ClassCastException | CacheException e) {
            throw e;
        }
        catch (final RuntimeException e) {
            throw new CacheException(e);
        }
        finally {
            this.dispatcher.awaitSynchronous();
        }
    }
    
    private V getOrLoad(final K key) {
        final boolean statsEnabled = this.statistics.isEnabled();
        final long start = statsEnabled ? this.ticker.read() : 0L;
        long millis = 0L;
        Expirable<V> expirable = this.cache.getIfPresent(key);
        if (expirable != null && !expirable.isEternal()) {
            millis = CacheProxy.nanosToMillis((start == 0L) ? this.ticker.read() : start);
            if (expirable.hasExpired(millis)) {
                final Expirable<V> expired = expirable;
                this.cache.asMap().computeIfPresent(key, (k, e) -> {
                    if (e == expired) {
                        this.dispatcher.publishExpired(this, (K)key, expired.get());
                        this.statistics.recordEvictions(1L);
                        return null;
                    }
                    else {
                        return e;
                    }
                });
                expirable = null;
            }
        }
        if (expirable == null) {
            expirable = this.cache.get(key);
            this.statistics.recordMisses(1L);
        }
        else {
            this.statistics.recordHits(1L);
        }
        V value = null;
        if (expirable != null) {
            this.setAccessExpireTime(key, expirable, millis);
            value = this.copyValue(expirable);
        }
        if (statsEnabled) {
            this.statistics.recordGetTime(this.ticker.read() - start);
        }
        return value;
    }
    
    @Override
    public Map<K, V> getAll(final Set<? extends K> keys) {
        return this.getAll(keys, true);
    }
    
    private Map<K, V> getAll(final Set<? extends K> keys, final boolean updateAccessTime) {
        this.requireNotClosed();
        final boolean statsEnabled = this.statistics.isEnabled();
        final long start = statsEnabled ? this.ticker.read() : 0L;
        try {
            final Map<K, Expirable<V>> entries = this.getAndFilterExpiredEntries(keys, updateAccessTime);
            if (entries.size() != keys.size()) {
                final List<K> keysToLoad = keys.stream().filter(key -> !entries.containsKey(key)).collect((Collector<? super Object, ?, List<K>>)Collectors.toUnmodifiableList());
                entries.putAll((Map<? extends K, ? extends Expirable<V>>)this.cache.getAll((Iterable<? extends K>)keysToLoad));
            }
            final Map<K, V> result = this.copyMap(entries);
            if (statsEnabled) {
                this.statistics.recordGetTime(this.ticker.read() - start);
            }
            return result;
        }
        catch (final NullPointerException | IllegalStateException | ClassCastException | CacheException e) {
            throw e;
        }
        catch (final RuntimeException e) {
            throw new CacheException(e);
        }
        finally {
            this.dispatcher.awaitSynchronous();
        }
    }
    
    @Override
    public void loadAll(final Set<? extends K> keys, final boolean replaceExistingValues, final CompletionListener completionListener) {
        this.requireNotClosed();
        keys.forEach(Objects::requireNonNull);
        final CompletionListener listener = (completionListener == null) ? NullCompletionListener.INSTANCE : completionListener;
        final CompletableFuture<Void> future = CompletableFuture.runAsync(() -> {
            try {
                if (replaceExistingValues) {
                    final Map<K, V> loaded = this.cacheLoader.orElseThrow().loadAll(keys);
                    loaded.entrySet().iterator();
                    final Iterator iterator;
                    while (iterator.hasNext()) {
                        final Map.Entry<K, V> entry = iterator.next();
                        this.putNoCopyOrAwait(entry.getKey(), entry.getValue(), false);
                    }
                }
                else {
                    this.getAll(keys, false);
                }
                listener.onCompletion();
            }
            catch (final RuntimeException e) {
                listener.onException(e);
            }
            finally {
                this.dispatcher.ignoreSynchronous();
            }
            return;
        }, this.executor);
        this.inFlight.add(future);
        future.whenComplete((r, e) -> this.inFlight.remove(future));
    }
}
