// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.github.benmanes.caffeine.jcache;

import java.util.NoSuchElementException;
import ru.elementcraft.commons.__libraries__.com.github.benmanes.caffeine.cache.Policy;
import ru.elementcraft.commons.__libraries__.javax.cache.expiry.Duration;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.com.github.benmanes.caffeine.jcache.management.JmxRegistration;
import ru.elementcraft.commons.__libraries__.javax.cache.configuration.CacheEntryListenerConfiguration;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.ExecutorService;
import ru.elementcraft.commons.__libraries__.com.github.benmanes.caffeine.jcache.event.Registration;
import ru.elementcraft.commons.__libraries__.javax.cache.processor.EntryProcessorResult;
import java.util.function.BiFunction;
import ru.elementcraft.commons.__libraries__.javax.cache.processor.EntryProcessorException;
import ru.elementcraft.commons.__libraries__.javax.cache.processor.MutableEntry;
import ru.elementcraft.commons.__libraries__.com.github.benmanes.caffeine.jcache.processor.EntryProcessorEntry;
import ru.elementcraft.commons.__libraries__.javax.cache.processor.EntryProcessor;
import ru.elementcraft.commons.__libraries__.javax.cache.configuration.Configuration;
import java.util.LinkedHashSet;
import ru.elementcraft.commons.__libraries__.javax.cache.integration.CacheWriterException;
import java.util.function.Function;
import java.util.Collection;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.List;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.javax.cache.integration.CacheLoaderException;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.javax.cache.integration.CompletionListener;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.github.benmanes.caffeine.jcache.integration.DisabledCacheWriter;
import ru.elementcraft.commons.__libraries__.com.github.benmanes.caffeine.jcache.copy.Copier;
import ru.elementcraft.commons.__libraries__.javax.cache.expiry.ExpiryPolicy;
import ru.elementcraft.commons.__libraries__.com.github.benmanes.caffeine.jcache.management.JCacheMXBean;
import ru.elementcraft.commons.__libraries__.javax.cache.integration.CacheWriter;
import ru.elementcraft.commons.__libraries__.javax.cache.CacheManager;
import ru.elementcraft.commons.__libraries__.com.github.benmanes.caffeine.jcache.configuration.CaffeineConfiguration;
import ru.elementcraft.commons.__libraries__.com.github.benmanes.caffeine.cache.Ticker;
import java.util.concurrent.Executor;
import ru.elementcraft.commons.__libraries__.com.github.benmanes.caffeine.jcache.event.EventDispatcher;
import ru.elementcraft.commons.__libraries__.com.github.benmanes.caffeine.jcache.management.JCacheStatisticsMXBean;
import java.util.concurrent.CompletableFuture;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.javax.cache.integration.CacheLoader;
import java.util.Optional;
import ru.elementcraft.commons.__libraries__.javax.cache.Cache;

public class CacheProxy<K, V> implements Cache<K, V>
{
    private static final System.Logger logger;
    protected final ru.elementcraft.commons.__libraries__.com.github.benmanes.caffeine.cache.Cache<K, Expirable<V>> cache;
    protected final Optional<CacheLoader<K, V>> cacheLoader;
    protected final Set<CompletableFuture<?>> inFlight;
    protected final JCacheStatisticsMXBean statistics;
    protected final EventDispatcher<K, V> dispatcher;
    protected final Executor executor;
    protected final Ticker ticker;
    private final CaffeineConfiguration<K, V> configuration;
    private final CacheManager cacheManager;
    private final CacheWriter<K, V> writer;
    private final JCacheMXBean cacheMXBean;
    private final ExpiryPolicy expiry;
    private final Copier copier;
    private final String name;
    private volatile boolean closed;
    
    public CacheProxy(final String name, final Executor executor, final CacheManager cacheManager, final CaffeineConfiguration<K, V> configuration, final ru.elementcraft.commons.__libraries__.com.github.benmanes.caffeine.cache.Cache<K, Expirable<V>> cache, final EventDispatcher<K, V> dispatcher, final Optional<CacheLoader<K, V>> cacheLoader, final ExpiryPolicy expiry, final Ticker ticker, final JCacheStatisticsMXBean statistics) {
        this.writer = Objects.requireNonNullElse(configuration.getCacheWriter(), DisabledCacheWriter.get());
        this.configuration = Objects.requireNonNull(configuration);
        this.cacheManager = Objects.requireNonNull(cacheManager);
        this.cacheLoader = Objects.requireNonNull(cacheLoader);
        this.dispatcher = Objects.requireNonNull(dispatcher);
        this.statistics = Objects.requireNonNull(statistics);
        this.executor = Objects.requireNonNull(executor);
        this.expiry = Objects.requireNonNull(expiry);
        this.ticker = Objects.requireNonNull(ticker);
        this.cache = Objects.requireNonNull(cache);
        this.name = Objects.requireNonNull(name);
        this.copier = (configuration.isStoreByValue() ? configuration.getCopierFactory().create() : Copier.identity());
        this.cacheMXBean = new JCacheMXBean(this);
        this.inFlight = (Set<CompletableFuture<?>>)ConcurrentHashMap.newKeySet();
    }
    
    @Override
    public boolean containsKey(final K key) {
        this.requireNotClosed();
        final Expirable<V> expirable = this.cache.getIfPresent(key);
        if (expirable == null) {
            return false;
        }
        if (!expirable.isEternal() && expirable.hasExpired(this.currentTimeMillis())) {
            this.cache.asMap().computeIfPresent(key, (k, e) -> {
                if (e == expirable) {
                    this.dispatcher.publishExpired(this, (K)key, expirable.get());
                    this.statistics.recordEvictions(1L);
                    return null;
                }
                else {
                    return (Expirable<V>)(Expirable<V>)e;
                }
            });
            this.dispatcher.awaitSynchronous();
            return false;
        }
        return true;
    }
    
    @Override
    public V get(final K key) {
        this.requireNotClosed();
        final Expirable<V> expirable = this.cache.getIfPresent(key);
        if (expirable == null) {
            this.statistics.recordMisses(1L);
            return null;
        }
        final boolean statsEnabled = this.statistics.isEnabled();
        long start;
        long millis;
        if (!expirable.isEternal()) {
            start = this.ticker.read();
            millis = nanosToMillis(start);
            if (expirable.hasExpired(millis)) {
                this.cache.asMap().computeIfPresent(key, (k, e) -> {
                    if (e == expirable) {
                        this.dispatcher.publishExpired(this, (K)key, expirable.get());
                        this.statistics.recordEvictions(1L);
                        return null;
                    }
                    else {
                        return (Expirable<V>)(Expirable<V>)e;
                    }
                });
                this.dispatcher.awaitSynchronous();
                this.statistics.recordMisses(1L);
                return null;
            }
        }
        else if (statsEnabled) {
            start = this.ticker.read();
            millis = nanosToMillis(start);
        }
        else {
            millis = (start = 0L);
        }
        this.setAccessExpireTime(key, expirable, millis);
        final V value = this.copyValue(expirable);
        if (statsEnabled) {
            this.statistics.recordHits(1L);
            this.statistics.recordGetTime(this.ticker.read() - start);
        }
        return value;
    }
    
    @Override
    public Map<K, V> getAll(final Set<? extends K> keys) {
        this.requireNotClosed();
        final boolean statsEnabled = this.statistics.isEnabled();
        final long now = statsEnabled ? this.ticker.read() : 0L;
        final Map<K, Expirable<V>> result = this.getAndFilterExpiredEntries(keys, true);
        if (statsEnabled) {
            this.statistics.recordGetTime(this.ticker.read() - now);
        }
        return this.copyMap(result);
    }
    
    protected Map<K, Expirable<V>> getAndFilterExpiredEntries(final Set<? extends K> keys, final boolean updateAccessTime) {
        final HashMap<K, Expirable<V>> result = new HashMap<K, Expirable<V>>((Map<? extends K, ? extends Expirable<V>>)this.cache.getAllPresent(keys));
        final int[] expired = { 0 };
        final long[] millis = { 0L };
        result.entrySet().removeIf(entry -> {
            if (!entry.getValue().isEternal() && millis[0] == 0L) {
                millis[0] = this.currentTimeMillis();
            }
            if (entry.getValue().hasExpired(millis[0])) {
                this.cache.asMap().computeIfPresent(entry.getKey(), (k, expirable) -> {
                    if (expirable == entry.getValue()) {
                        this.dispatcher.publishExpired(this, entry.getKey(), entry.getValue().get());
                        final int n;
                        ++expired[n];
                        return null;
                    }
                    else {
                        return (Expirable<V>)(Expirable<V>)expirable;
                    }
                });
                return true;
            }
            else {
                if (updateAccessTime) {
                    this.setAccessExpireTime(entry.getKey(), entry.getValue(), millis[0]);
                }
                return false;
            }
        });
        this.statistics.recordHits(result.size());
        this.statistics.recordMisses(keys.size() - result.size());
        this.statistics.recordEvictions(expired[0]);
        return result;
    }
    
    @Override
    public void loadAll(final Set<? extends K> keys, final boolean replaceExistingValues, final CompletionListener completionListener) {
        this.requireNotClosed();
        keys.forEach(Objects::requireNonNull);
        final CompletionListener listener = (completionListener == null) ? NullCompletionListener.INSTANCE : completionListener;
        if (this.cacheLoader.isEmpty()) {
            listener.onCompletion();
            return;
        }
        final CompletableFuture<Void> future = CompletableFuture.runAsync(() -> {
            try {
                if (replaceExistingValues) {
                    this.loadAllAndReplaceExisting(keys);
                }
                else {
                    this.loadAllAndKeepExisting(keys);
                }
                listener.onCompletion();
            }
            catch (final CacheLoaderException e) {
                listener.onException(e);
            }
            catch (final RuntimeException e2) {
                listener.onException(new CacheLoaderException(e2));
            }
            finally {
                this.dispatcher.ignoreSynchronous();
            }
            return;
        }, this.executor);
        this.inFlight.add(future);
        future.whenComplete((r, e) -> this.inFlight.remove(future));
    }
    
    private void loadAllAndReplaceExisting(final Set<? extends K> keys) {
        final Map<K, V> loaded = this.cacheLoader.orElseThrow().loadAll(keys);
        for (final Map.Entry<K, V> entry : loaded.entrySet()) {
            this.putNoCopyOrAwait(entry.getKey(), entry.getValue(), false);
        }
    }
    
    private void loadAllAndKeepExisting(final Set<? extends K> keys) {
        final List<K> keysToLoad = keys.stream().filter(key -> !this.cache.asMap().containsKey(key)).collect((Collector<? super Object, ?, List<K>>)Collectors.toUnmodifiableList());
        final Map<K, V> result = this.cacheLoader.orElseThrow().loadAll((Iterable<? extends K>)keysToLoad);
        for (final Map.Entry<K, V> entry : result.entrySet()) {
            if (entry.getKey() != null && entry.getValue() != null) {
                this.putIfAbsentNoAwait(entry.getKey(), entry.getValue(), false);
            }
        }
    }
    
    @Override
    public void put(final K key, final V value) {
        this.requireNotClosed();
        final boolean statsEnabled = this.statistics.isEnabled();
        final long start = statsEnabled ? this.ticker.read() : 0L;
        final PutResult<V> result = this.putNoCopyOrAwait(key, value, true);
        this.dispatcher.awaitSynchronous();
        if (statsEnabled) {
            if (result.written) {
                this.statistics.recordPuts(1L);
            }
            this.statistics.recordPutTime(this.ticker.read() - start);
        }
    }
    
    @Override
    public V getAndPut(final K key, final V value) {
        this.requireNotClosed();
        final boolean statsEnabled = this.statistics.isEnabled();
        final long start = statsEnabled ? this.ticker.read() : 0L;
        final PutResult<V> result = this.putNoCopyOrAwait(key, value, true);
        this.dispatcher.awaitSynchronous();
        if (statsEnabled) {
            if (result.oldValue == null) {
                this.statistics.recordMisses(1L);
            }
            else {
                this.statistics.recordHits(1L);
            }
            if (result.written) {
                this.statistics.recordPuts(1L);
            }
            final long duration = this.ticker.read() - start;
            this.statistics.recordGetTime(duration);
            this.statistics.recordPutTime(duration);
        }
        return this.copyOf(result.oldValue);
    }
    
    @CanIgnoreReturnValue
    protected PutResult<V> putNoCopyOrAwait(final K key, final V value, final boolean publishToWriter) {
        Objects.requireNonNull(key);
        Objects.requireNonNull(value);
        final PutResult<V> result = new PutResult<V>();
        this.cache.asMap().compute(this.copyOf(key), (k, expirable) -> {
            final V newValue = this.copyOf(value);
            if (publishToWriter) {
                final CacheWriter<K, V> writer = this.writer;
                Objects.requireNonNull(writer);
                this.publishToCacheWriter(writer::write, () -> new EntryProxy(key, value));
            }
            if (expirable != null && !expirable.isEternal() && expirable.hasExpired(this.currentTimeMillis())) {
                this.dispatcher.publishExpired(this, (K)key, expirable.get());
                this.statistics.recordEvictions(1L);
                expirable = null;
            }
            long expireTimeMS = this.getWriteExpireTimeMS(expirable == null);
            if (expirable != null && expireTimeMS == Long.MIN_VALUE) {
                expireTimeMS = expirable.getExpireTimeMS();
            }
            if (expireTimeMS == 0L) {
                result.written = false;
                result.oldValue = ((expirable == null) ? null : expirable.get());
                this.dispatcher.publishExpired(this, (K)key, (V)value);
                return null;
            }
            else {
                if (expirable == null) {
                    this.dispatcher.publishCreated(this, (K)key, newValue);
                }
                else {
                    result.oldValue = expirable.get();
                    this.dispatcher.publishUpdated(this, (K)key, expirable.get(), newValue);
                }
                result.written = true;
                return (Expirable<V>)(Expirable<V>)new Expirable(newValue, expireTimeMS);
            }
        });
        return result;
    }
    
    @Override
    public void putAll(final Map<? extends K, ? extends V> map) {
        this.requireNotClosed();
        for (final Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            Objects.requireNonNull(entry.getKey());
            Objects.requireNonNull(entry.getValue());
        }
        CacheWriterException error = null;
        Set<? extends K> failedKeys = Set.of();
        final boolean statsEnabled = this.statistics.isEnabled();
        final long start = statsEnabled ? this.ticker.read() : 0L;
        if (this.configuration.isWriteThrough() && !map.isEmpty()) {
            final ArrayList<Entry<? extends K, ? extends V>> entries = new ArrayList<Entry<? extends K, ? extends V>>(map.size());
            for (final Map.Entry<? extends K, ? extends V> entry2 : map.entrySet()) {
                entries.add((Entry<? extends K, ? extends V>)new EntryProxy<K, V>(entry2.getKey(), entry2.getValue()));
            }
            try {
                this.writer.writeAll(entries);
            }
            catch (final CacheWriterException e) {
                failedKeys = entries.stream().map((Function<? super Object, ?>)Entry::getKey).collect((Collector<? super Object, ?, Set<? extends K>>)Collectors.toSet());
                error = e;
            }
            catch (final RuntimeException e2) {
                failedKeys = entries.stream().map((Function<? super Object, ?>)Entry::getKey).collect((Collector<? super Object, ?, Set<? extends K>>)Collectors.toSet());
                error = new CacheWriterException("Exception in CacheWriter", e2);
            }
        }
        int puts = 0;
        for (final Map.Entry<? extends K, ? extends V> entry2 : map.entrySet()) {
            if (!failedKeys.contains(entry2.getKey())) {
                final PutResult<V> result = (PutResult<V>)this.putNoCopyOrAwait(entry2.getKey(), entry2.getValue(), false);
                if (!result.written) {
                    continue;
                }
                ++puts;
            }
        }
        this.dispatcher.awaitSynchronous();
        if (statsEnabled) {
            this.statistics.recordPuts(puts);
            this.statistics.recordPutTime(this.ticker.read() - start);
        }
        if (error != null) {
            throw error;
        }
    }
    
    @CanIgnoreReturnValue
    @Override
    public boolean putIfAbsent(final K key, final V value) {
        this.requireNotClosed();
        Objects.requireNonNull(value);
        final boolean statsEnabled = this.statistics.isEnabled();
        final long start = statsEnabled ? this.ticker.read() : 0L;
        final boolean added = this.putIfAbsentNoAwait(key, value, true);
        this.dispatcher.awaitSynchronous();
        if (statsEnabled) {
            if (added) {
                this.statistics.recordPuts(1L);
                this.statistics.recordMisses(1L);
            }
            else {
                this.statistics.recordHits(1L);
            }
            this.statistics.recordPutTime(this.ticker.read() - start);
        }
        return added;
    }
    
    @CanIgnoreReturnValue
    private boolean putIfAbsentNoAwait(final K key, final V value, final boolean publishToWriter) {
        final boolean[] absent = { false };
        this.cache.asMap().compute(this.copyOf(key), (k, expirable) -> {
            if (expirable != null && !expirable.isEternal() && expirable.hasExpired(this.currentTimeMillis())) {
                this.dispatcher.publishExpired(this, (K)key, expirable.get());
                this.statistics.recordEvictions(1L);
                expirable = null;
            }
            if (expirable != null) {
                return expirable;
            }
            else {
                if (publishToWriter) {
                    final CacheWriter<K, V> writer = this.writer;
                    Objects.requireNonNull(writer);
                    this.publishToCacheWriter(writer::write, () -> new EntryProxy((K)key, (V)value));
                }
                absent[0] = true;
                final V copy = this.copyOf(value);
                final long expireTimeMS = this.getWriteExpireTimeMS(true);
                if (expireTimeMS == 0L) {
                    this.dispatcher.publishExpired(this, (K)key, copy);
                    return null;
                }
                else {
                    this.dispatcher.publishCreated(this, (K)key, copy);
                    return new Expirable((V)copy, expireTimeMS);
                }
            }
        });
        return absent[0];
    }
    
    @CanIgnoreReturnValue
    @Override
    public boolean remove(final K key) {
        this.requireNotClosed();
        Objects.requireNonNull(key);
        final boolean statsEnabled = this.statistics.isEnabled();
        final long start = statsEnabled ? this.ticker.read() : 0L;
        final CacheWriter<K, V> writer = this.writer;
        Objects.requireNonNull(writer);
        this.publishToCacheWriter(writer::delete, () -> key);
        final V value = this.removeNoCopyOrAwait(key);
        this.dispatcher.awaitSynchronous();
        if (statsEnabled) {
            this.statistics.recordRemoveTime(this.ticker.read() - start);
        }
        if (value != null) {
            this.statistics.recordRemovals(1L);
            return true;
        }
        return false;
    }
    
    private V removeNoCopyOrAwait(final K key) {
        final V[] removed = (V[])new Object[] { null };
        this.cache.asMap().computeIfPresent(key, (k, expirable) -> {
            if (!expirable.isEternal() && expirable.hasExpired(this.currentTimeMillis())) {
                this.dispatcher.publishExpired(this, (K)key, expirable.get());
                this.statistics.recordEvictions(1L);
                return null;
            }
            else {
                this.dispatcher.publishRemoved(this, (K)key, expirable.get());
                removed[0] = expirable.get();
                return null;
            }
        });
        return removed[0];
    }
    
    @CanIgnoreReturnValue
    @Override
    public boolean remove(final K key, final V oldValue) {
        this.requireNotClosed();
        Objects.requireNonNull(key);
        Objects.requireNonNull(oldValue);
        final boolean statsEnabled = this.statistics.isEnabled();
        final long start = statsEnabled ? this.ticker.read() : 0L;
        final boolean[] removed = { false };
        this.cache.asMap().computeIfPresent(key, (k, expirable) -> {
            long nanosToMillis;
            if (expirable.isEternal()) {
                nanosToMillis = 0L;
            }
            else {
                nanosToMillis = nanosToMillis((start == 0L) ? this.ticker.read() : start);
            }
            final long millis = nanosToMillis;
            if (expirable.hasExpired(millis)) {
                this.dispatcher.publishExpired(this, (K)key, expirable.get());
                this.statistics.recordEvictions(1L);
                return null;
            }
            else if (oldValue.equals(expirable.get())) {
                final CacheWriter<K, V> writer = this.writer;
                Objects.requireNonNull(writer);
                this.publishToCacheWriter(writer::delete, () -> key);
                this.dispatcher.publishRemoved(this, (K)key, expirable.get());
                removed[0] = true;
                return null;
            }
            else {
                this.setAccessExpireTime(key, expirable, millis);
                return (Expirable<V>)(Expirable<V>)expirable;
            }
        });
        this.dispatcher.awaitSynchronous();
        if (statsEnabled) {
            if (removed[0]) {
                this.statistics.recordRemovals(1L);
                this.statistics.recordHits(1L);
            }
            else {
                this.statistics.recordMisses(1L);
            }
            this.statistics.recordRemoveTime(this.ticker.read() - start);
        }
        return removed[0];
    }
    
    @Override
    public V getAndRemove(final K key) {
        this.requireNotClosed();
        Objects.requireNonNull(key);
        final boolean statsEnabled = this.statistics.isEnabled();
        final long start = statsEnabled ? this.ticker.read() : 0L;
        final CacheWriter<K, V> writer = this.writer;
        Objects.requireNonNull(writer);
        this.publishToCacheWriter(writer::delete, () -> key);
        final V value = this.removeNoCopyOrAwait(key);
        this.dispatcher.awaitSynchronous();
        final V copy = this.copyOf(value);
        if (statsEnabled) {
            if (value == null) {
                this.statistics.recordMisses(1L);
            }
            else {
                this.statistics.recordHits(1L);
                this.statistics.recordRemovals(1L);
            }
            final long duration = this.ticker.read() - start;
            this.statistics.recordRemoveTime(duration);
            this.statistics.recordGetTime(duration);
        }
        return copy;
    }
    
    @CanIgnoreReturnValue
    @Override
    public boolean replace(final K key, final V oldValue, final V newValue) {
        this.requireNotClosed();
        Objects.requireNonNull(oldValue);
        Objects.requireNonNull(newValue);
        final boolean statsEnabled = this.statistics.isEnabled();
        final long start = statsEnabled ? this.ticker.read() : 0L;
        final boolean[] found = { false };
        final boolean[] replaced = { false };
        this.cache.asMap().computeIfPresent(key, (k, expirable) -> {
            long nanosToMillis;
            if (expirable.isEternal()) {
                nanosToMillis = 0L;
            }
            else {
                nanosToMillis = nanosToMillis((start == 0L) ? this.ticker.read() : start);
            }
            final long millis = nanosToMillis;
            if (expirable.hasExpired(millis)) {
                this.dispatcher.publishExpired(this, (K)key, expirable.get());
                this.statistics.recordEvictions(1L);
                return null;
            }
            else {
                found[0] = true;
                Expirable<V> result;
                if (oldValue.equals(expirable.get())) {
                    final CacheWriter<K, V> writer = this.writer;
                    Objects.requireNonNull(writer);
                    this.publishToCacheWriter(writer::write, () -> new EntryProxy(key, expirable.get()));
                    this.dispatcher.publishUpdated(this, (K)key, expirable.get(), this.copyOf(newValue));
                    long expireTimeMS = this.getWriteExpireTimeMS(false);
                    if (expireTimeMS == Long.MIN_VALUE) {
                        expireTimeMS = expirable.getExpireTimeMS();
                    }
                    result = new Expirable<V>((V)newValue, expireTimeMS);
                    replaced[0] = true;
                }
                else {
                    result = expirable;
                    this.setAccessExpireTime(key, expirable, millis);
                }
                return (Expirable<V>)(Expirable<V>)result;
            }
        });
        this.dispatcher.awaitSynchronous();
        if (statsEnabled) {
            this.statistics.recordPuts(replaced[0] ? 1 : 0);
            this.statistics.recordMisses(found[0] ? 0 : 1);
            this.statistics.recordHits(found[0] ? 1 : 0);
            final long duration = this.ticker.read() - start;
            this.statistics.recordGetTime(duration);
            this.statistics.recordPutTime(duration);
        }
        return replaced[0];
    }
    
    @CanIgnoreReturnValue
    @Override
    public boolean replace(final K key, final V value) {
        this.requireNotClosed();
        final boolean statsEnabled = this.statistics.isEnabled();
        final long start = statsEnabled ? this.ticker.read() : 0L;
        final V oldValue = this.replaceNoCopyOrAwait(key, value);
        this.dispatcher.awaitSynchronous();
        if (oldValue == null) {
            this.statistics.recordMisses(1L);
            return false;
        }
        if (statsEnabled) {
            this.statistics.recordHits(1L);
            this.statistics.recordPuts(1L);
            this.statistics.recordPutTime(this.ticker.read() - start);
        }
        return true;
    }
    
    @Override
    public V getAndReplace(final K key, final V value) {
        this.requireNotClosed();
        final boolean statsEnabled = this.statistics.isEnabled();
        final long start = statsEnabled ? this.ticker.read() : 0L;
        final V oldValue = this.replaceNoCopyOrAwait(key, value);
        this.dispatcher.awaitSynchronous();
        final V copy = this.copyOf(oldValue);
        if (statsEnabled) {
            if (oldValue == null) {
                this.statistics.recordMisses(1L);
            }
            else {
                this.statistics.recordHits(1L);
                this.statistics.recordPuts(1L);
            }
            final long duration = this.ticker.read() - start;
            this.statistics.recordGetTime(duration);
            this.statistics.recordPutTime(duration);
        }
        return copy;
    }
    
    private V replaceNoCopyOrAwait(final K key, final V value) {
        Objects.requireNonNull(value);
        final V copy = this.copyOf(value);
        final V[] replaced = (V[])new Object[] { null };
        this.cache.asMap().computeIfPresent(key, (k, expirable) -> {
            if (!expirable.isEternal() && expirable.hasExpired(this.currentTimeMillis())) {
                this.dispatcher.publishExpired(this, (K)key, expirable.get());
                this.statistics.recordEvictions(1L);
                return null;
            }
            else {
                final CacheWriter<K, V> writer = this.writer;
                Objects.requireNonNull(writer);
                this.publishToCacheWriter(writer::write, () -> new EntryProxy(key, value));
                long expireTimeMS = this.getWriteExpireTimeMS(false);
                if (expireTimeMS == Long.MIN_VALUE) {
                    expireTimeMS = expirable.getExpireTimeMS();
                }
                this.dispatcher.publishUpdated(this, (K)key, expirable.get(), (V)copy);
                replaced[0] = expirable.get();
                return (Expirable<V>)(Expirable<V>)new Expirable(copy, expireTimeMS);
            }
        });
        return replaced[0];
    }
    
    @Override
    public void removeAll(final Set<? extends K> keys) {
        this.requireNotClosed();
        keys.forEach(Objects::requireNonNull);
        CacheWriterException error = null;
        Set<? extends K> failedKeys = Set.of();
        final boolean statsEnabled = this.statistics.isEnabled();
        final long start = statsEnabled ? this.ticker.read() : 0L;
        if (this.configuration.isWriteThrough() && !keys.isEmpty()) {
            final LinkedHashSet<? extends K> keysToWrite = (LinkedHashSet<? extends K>)new LinkedHashSet<K>(keys);
            try {
                this.writer.deleteAll(keysToWrite);
            }
            catch (final CacheWriterException e) {
                error = e;
                failedKeys = keysToWrite;
            }
            catch (final RuntimeException e2) {
                error = new CacheWriterException("Exception in CacheWriter", e2);
                failedKeys = keysToWrite;
            }
        }
        int removed = 0;
        for (final K key : keys) {
            if (!failedKeys.contains(key) && this.removeNoCopyOrAwait(key) != null) {
                ++removed;
            }
        }
        this.dispatcher.awaitSynchronous();
        if (statsEnabled) {
            this.statistics.recordRemovals(removed);
            this.statistics.recordRemoveTime(this.ticker.read() - start);
        }
        if (error != null) {
            throw error;
        }
    }
    
    @Override
    public void removeAll() {
        this.removeAll(this.cache.asMap().keySet());
    }
    
    @Override
    public void clear() {
        this.requireNotClosed();
        this.cache.invalidateAll();
    }
    
    @Override
    public <C extends Configuration<K, V>> C getConfiguration(final Class<C> clazz) {
        if (clazz.isInstance(this.configuration)) {
            synchronized (this.configuration) {
                return clazz.cast(this.configuration.immutableCopy());
            }
        }
        throw new IllegalArgumentException("The configuration class " + clazz + " is not supported by this implementation");
    }
    
    @Override
    public <T> T invoke(final K key, final EntryProcessor<K, V, T> entryProcessor, final Object... arguments) {
        Objects.requireNonNull(entryProcessor);
        Objects.requireNonNull(arguments);
        this.requireNotClosed();
        final Object[] result = { null };
        final BiFunction<K, Expirable<V>, Expirable<V>> remappingFunction = (BiFunction<K, Expirable<V>, Expirable<V>>)((k, expirable) -> {
            long millis = 0L;
            V value = null;
            Label_0061_1: {
                Label_0031_1: {
                    if (expirable != null) {
                        if (!expirable.isEternal()) {
                            millis = this.currentTimeMillis();
                            final long currentTimeMS;
                            if (expirable.hasExpired(currentTimeMS)) {
                                break Label_0031_1;
                            }
                        }
                        value = this.copyValue(expirable);
                        this.statistics.recordHits(1L);
                        break Label_0061_1;
                    }
                }
                this.statistics.recordMisses(1L);
                value = null;
            }
            new EntryProcessorEntry((K)key, value, this.configuration.isReadThrough() ? this.cacheLoader : Optional.empty());
            final EntryProcessorEntry entryProcessorEntry;
            final EntryProcessorEntry<K, V> entry = entryProcessorEntry;
            try {
                result[0] = entryProcessor.process(entry, arguments);
                return this.postProcess(expirable, entry, millis);
            }
            catch (final EntryProcessorException e) {
                throw e;
            }
            catch (final RuntimeException e2) {
                throw new EntryProcessorException(e2);
            }
        });
        try {
            this.cache.asMap().compute(this.copyOf(key), remappingFunction);
            this.dispatcher.awaitSynchronous();
        }
        catch (final Throwable thr) {
            this.dispatcher.ignoreSynchronous();
            throw thr;
        }
        final T castedResult = (T)result[0];
        return castedResult;
    }
    
    private Expirable<V> postProcess(final Expirable<V> expirable, final EntryProcessorEntry<K, V> entry, long currentTimeMS) {
        switch (entry.getAction()) {
            case NONE: {
                if (expirable == null) {
                    return null;
                }
                if (expirable.isEternal()) {
                    return expirable;
                }
                if (currentTimeMS == 0L) {
                    currentTimeMS = this.currentTimeMillis();
                }
                if (expirable.hasExpired(currentTimeMS)) {
                    this.dispatcher.publishExpired(this, entry.getKey(), expirable.get());
                    this.statistics.recordEvictions(1L);
                    return null;
                }
                return expirable;
            }
            case READ: {
                this.setAccessExpireTime(entry.getKey(), expirable, 0L);
                return expirable;
            }
            case CREATED: {
                final CacheWriter<K, V> writer = this.writer;
                Objects.requireNonNull(writer);
                this.publishToCacheWriter(writer::write, () -> entry);
            }
            case LOADED: {
                this.statistics.recordPuts(1L);
                this.dispatcher.publishCreated(this, entry.getKey(), entry.getValue());
                return new Expirable<V>(entry.getValue(), this.getWriteExpireTimeMS(true));
            }
            case UPDATED: {
                this.statistics.recordPuts(1L);
                final CacheWriter<K, V> writer2 = this.writer;
                Objects.requireNonNull(writer2);
                this.publishToCacheWriter(writer2::write, () -> entry);
                Objects.requireNonNull(expirable, "Expected a previous value but was null");
                this.dispatcher.publishUpdated(this, entry.getKey(), expirable.get(), entry.getValue());
                long expireTimeMS = this.getWriteExpireTimeMS(false);
                if (expireTimeMS == Long.MIN_VALUE) {
                    expireTimeMS = expirable.getExpireTimeMS();
                }
                return new Expirable<V>(entry.getValue(), expireTimeMS);
            }
            case DELETED: {
                this.statistics.recordRemovals(1L);
                final CacheWriter<K, V> writer3 = this.writer;
                Objects.requireNonNull(writer3);
                final Consumer<Object> action = (Consumer<Object>)writer3::delete;
                Objects.requireNonNull(entry);
                this.publishToCacheWriter(action, entry::getKey);
                if (expirable != null) {
                    this.dispatcher.publishRemoved(this, entry.getKey(), expirable.get());
                }
                return null;
            }
            default: {
                throw new IllegalStateException("Unknown state: " + entry.getAction());
            }
        }
    }
    
    @Override
    public <T> Map<K, EntryProcessorResult<T>> invokeAll(final Set<? extends K> keys, final EntryProcessor<K, V, T> entryProcessor, final Object... arguments) {
        final Map<K, EntryProcessorResult<T>> results = new HashMap<K, EntryProcessorResult<T>>(keys.size(), 1.0f);
        for (final K key : keys) {
            try {
                final T result = this.invoke(key, entryProcessor, arguments);
                if (result == null) {
                    continue;
                }
                results.put(key, () -> result);
            }
            catch (final EntryProcessorException e) {
                results.put(key, () -> {
                    throw e;
                });
            }
        }
        return results;
    }
    
    @Override
    public String getName() {
        return this.name;
    }
    
    @Override
    public CacheManager getCacheManager() {
        return this.cacheManager;
    }
    
    @Override
    public boolean isClosed() {
        return this.closed;
    }
    
    @Override
    public void close() {
        if (this.isClosed()) {
            return;
        }
        synchronized (this.configuration) {
            if (!this.isClosed()) {
                this.enableManagement(false);
                this.enableStatistics(false);
                this.cacheManager.destroyCache(this.name);
                this.closed = true;
                Throwable thrown = this.shutdownExecutor();
                thrown = tryClose(this.expiry, thrown);
                thrown = tryClose(this.writer, thrown);
                thrown = tryClose(this.executor, thrown);
                thrown = tryClose(this.cacheLoader.orElse(null), thrown);
                for (final Registration<K, V> registration : this.dispatcher.registrations()) {
                    thrown = tryClose(registration.getCacheEntryListener(), thrown);
                }
                if (thrown != null) {
                    CacheProxy.logger.log(System.Logger.Level.WARNING, "Failure when closing cache resources", thrown);
                }
            }
        }
        this.cache.invalidateAll();
    }
    
    private Throwable shutdownExecutor() {
        if (this.executor instanceof ExecutorService) {
            final ExecutorService es = (ExecutorService)this.executor;
            es.shutdown();
        }
        Throwable thrown = null;
        try {
            CompletableFuture.allOf((CompletableFuture<?>[])this.inFlight.toArray(CompletableFuture[]::new)).get(10L, TimeUnit.SECONDS);
        }
        catch (final InterruptedException | ExecutionException | TimeoutException e) {
            thrown = e;
        }
        this.inFlight.clear();
        return thrown;
    }
    
    private static Throwable tryClose(final Object o, final Throwable outer) {
        if (o instanceof AutoCloseable) {
            try {
                ((AutoCloseable)o).close();
            }
            catch (final Throwable t) {
                if (outer == null) {
                    return t;
                }
                outer.addSuppressed(t);
                return outer;
            }
        }
        return null;
    }
    
    @Override
    public <T> T unwrap(final Class<T> clazz) {
        if (clazz.isAssignableFrom(this.cache.getClass())) {
            return clazz.cast(this.cache);
        }
        if (clazz.isAssignableFrom(this.getClass())) {
            return clazz.cast(this);
        }
        throw new IllegalArgumentException("Unwrapping to " + clazz + " is not supported by this implementation");
    }
    
    @Override
    public void registerCacheEntryListener(final CacheEntryListenerConfiguration<K, V> cacheEntryListenerConfiguration) {
        this.requireNotClosed();
        synchronized (this.configuration) {
            this.configuration.addCacheEntryListenerConfiguration(cacheEntryListenerConfiguration);
            this.dispatcher.register(cacheEntryListenerConfiguration);
        }
    }
    
    @Override
    public void deregisterCacheEntryListener(final CacheEntryListenerConfiguration<K, V> cacheEntryListenerConfiguration) {
        this.requireNotClosed();
        synchronized (this.configuration) {
            this.configuration.removeCacheEntryListenerConfiguration(cacheEntryListenerConfiguration);
            this.dispatcher.deregister(cacheEntryListenerConfiguration);
        }
    }
    
    @Override
    public Iterator<Entry<K, V>> iterator() {
        this.requireNotClosed();
        return new EntryIterator();
    }
    
    void enableManagement(final boolean enabled) {
        this.requireNotClosed();
        synchronized (this.configuration) {
            if (enabled) {
                JmxRegistration.registerMXBean(this, this.cacheMXBean, JmxRegistration.MBeanType.Configuration);
            }
            else {
                JmxRegistration.unregisterMXBean(this, JmxRegistration.MBeanType.Configuration);
            }
            this.configuration.setManagementEnabled(enabled);
        }
    }
    
    void enableStatistics(final boolean enabled) {
        this.requireNotClosed();
        synchronized (this.configuration) {
            if (enabled) {
                JmxRegistration.registerMXBean(this, this.statistics, JmxRegistration.MBeanType.Statistics);
            }
            else {
                JmxRegistration.unregisterMXBean(this, JmxRegistration.MBeanType.Statistics);
            }
            this.statistics.enable(enabled);
            this.configuration.setStatisticsEnabled(enabled);
        }
    }
    
    private <T> void publishToCacheWriter(final Consumer<T> action, final Supplier<T> data) {
        if (!this.configuration.isWriteThrough()) {
            return;
        }
        try {
            action.accept(data.get());
        }
        catch (final CacheWriterException e) {
            throw e;
        }
        catch (final RuntimeException e2) {
            throw new CacheWriterException("Exception in CacheWriter", e2);
        }
    }
    
    protected final void requireNotClosed() {
        if (this.isClosed()) {
            throw new IllegalStateException();
        }
    }
    
    protected final <T> T copyOf(final T object) {
        if (object == null) {
            return null;
        }
        final T copy = this.copier.copy(object, this.cacheManager.getClassLoader());
        return Objects.requireNonNull(copy);
    }
    
    protected final V copyValue(final Expirable<V> expirable) {
        if (expirable == null) {
            return null;
        }
        final V copy = this.copier.copy(expirable.get(), this.cacheManager.getClassLoader());
        return Objects.requireNonNull(copy);
    }
    
    protected final Map<K, V> copyMap(final Map<K, Expirable<V>> map) {
        final ClassLoader classLoader = this.cacheManager.getClassLoader();
        return map.entrySet().stream().collect(Collectors.toMap(entry -> this.copier.copy(entry.getKey(), classLoader), entry -> this.copier.copy((Object)entry.getValue().get(), classLoader)));
    }
    
    protected final long currentTimeMillis() {
        return nanosToMillis(this.ticker.read());
    }
    
    protected static long nanosToMillis(final long nanos) {
        return TimeUnit.NANOSECONDS.toMillis(nanos);
    }
    
    protected final void setAccessExpireTime(final K key, final Expirable<?> expirable, long currentTimeMS) {
        try {
            final Duration duration = this.expiry.getExpiryForAccess();
            if (duration == null) {
                return;
            }
            if (duration.isZero()) {
                expirable.setExpireTimeMS(0L);
            }
            else if (duration.isEternal()) {
                expirable.setExpireTimeMS(Long.MAX_VALUE);
            }
            else {
                if (currentTimeMS == 0L) {
                    currentTimeMS = this.currentTimeMillis();
                }
                final long expireTimeMS = duration.getAdjustedTime(currentTimeMS);
                expirable.setExpireTimeMS(expireTimeMS);
            }
            this.cache.policy().expireVariably().ifPresent(policy -> policy.setExpiresAfter(key, duration.getDurationAmount(), duration.getTimeUnit()));
        }
        catch (final RuntimeException e) {
            CacheProxy.logger.log(System.Logger.Level.WARNING, "Failed to set the entry's expiration time", e);
        }
    }
    
    protected final long getWriteExpireTimeMS(final boolean created) {
        try {
            final Duration duration = created ? this.expiry.getExpiryForCreation() : this.expiry.getExpiryForUpdate();
            if (duration == null) {
                return Long.MIN_VALUE;
            }
            if (duration.isZero()) {
                return 0L;
            }
            if (duration.isEternal()) {
                return Long.MAX_VALUE;
            }
            return duration.getAdjustedTime(this.currentTimeMillis());
        }
        catch (final RuntimeException e) {
            CacheProxy.logger.log(System.Logger.Level.WARNING, "Failed to get the policy's expiration time", e);
            return Long.MIN_VALUE;
        }
    }
    
    static {
        logger = System.getLogger(CacheProxy.class.getName());
    }
    
    final class EntryIterator implements Iterator<Entry<K, V>>
    {
        final Iterator<Map.Entry<K, Expirable<V>>> delegate;
        Map.Entry<K, Expirable<V>> current;
        Map.Entry<K, Expirable<V>> cursor;
        
        EntryIterator() {
            this.delegate = (Iterator<Map.Entry<K, Expirable<V>>>)CacheProxy.this.cache.asMap().entrySet().iterator();
        }
        
        @Override
        public boolean hasNext() {
            while (this.cursor == null && this.delegate.hasNext()) {
                final Map.Entry<K, Expirable<V>> entry = this.delegate.next();
                final long millis = entry.getValue().isEternal() ? 0L : CacheProxy.this.currentTimeMillis();
                if (!entry.getValue().hasExpired(millis)) {
                    CacheProxy.this.setAccessExpireTime(entry.getKey(), entry.getValue(), millis);
                    this.cursor = entry;
                }
            }
            return this.cursor != null;
        }
        
        @Override
        public Entry<K, V> next() {
            if (!this.hasNext()) {
                throw new NoSuchElementException();
            }
            this.current = this.cursor;
            this.cursor = null;
            final EntryProxy<K, V> entry = new EntryProxy<K, V>(CacheProxy.this.copyOf(this.current.getKey()), (V)CacheProxy.this.copyValue(this.current.getValue()));
            return entry;
        }
        
        @Override
        public void remove() {
            if (this.current == null) {
                throw new IllegalStateException();
            }
            CacheProxy.this.remove(this.current.getKey(), this.current.getValue().get());
            this.current = null;
        }
    }
    
    private static final class PutResult<V>
    {
        V oldValue;
        boolean written;
    }
    
    protected enum NullCompletionListener implements CompletionListener
    {
        INSTANCE;
        
        @Override
        public void onCompletion() {
        }
        
        @Override
        public void onException(final Exception e) {
        }
    }
}
