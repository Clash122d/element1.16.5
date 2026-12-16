// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.github.benmanes.caffeine.jcache.configuration;

import java.util.Spliterator;
import java.util.Iterator;
import java.util.concurrent.ForkJoinPool;
import ru.elementcraft.commons.__libraries__.com.github.benmanes.caffeine.jcache.copy.JavaSerializationCopier;
import java.lang.invoke.SerializedLambda;
import java.util.Optional;
import java.util.OptionalLong;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.javax.cache.expiry.ExpiryPolicy;
import ru.elementcraft.commons.__libraries__.javax.cache.integration.CacheWriter;
import ru.elementcraft.commons.__libraries__.javax.cache.integration.CacheLoader;
import ru.elementcraft.commons.__libraries__.javax.cache.configuration.CacheEntryListenerConfiguration;
import ru.elementcraft.commons.__libraries__.com.google.errorprone.annotations.CanIgnoreReturnValue;
import ru.elementcraft.commons.__libraries__.com.github.benmanes.caffeine.cache.Expiry;
import ru.elementcraft.commons.__libraries__.com.github.benmanes.caffeine.cache.Weigher;
import ru.elementcraft.commons.__libraries__.javax.cache.configuration.MutableConfiguration;
import ru.elementcraft.commons.__libraries__.com.github.benmanes.caffeine.cache.Ticker;
import java.util.concurrent.Executor;
import ru.elementcraft.commons.__libraries__.com.github.benmanes.caffeine.jcache.copy.Copier;
import ru.elementcraft.commons.__libraries__.com.github.benmanes.caffeine.cache.Scheduler;
import ru.elementcraft.commons.__libraries__.javax.cache.configuration.Factory;
import ru.elementcraft.commons.__libraries__.javax.cache.configuration.CompleteConfiguration;

public final class CaffeineConfiguration<K, V> implements CompleteConfiguration<K, V>
{
    private static final Factory<Scheduler> DISABLED_SCHEDULER;
    private static final Factory<Copier> JAVA_COPIER;
    private static final Factory<Executor> COMMON_POOL;
    private static final Factory<Ticker> SYSTEM_TICKER;
    private static final long serialVersionUID = 1L;
    private final MutableConfiguration<K, V> delegate;
    private final boolean readOnly;
    private Factory<Weigher<K, V>> weigherFactory;
    private Factory<Expiry<K, V>> expiryFactory;
    private Factory<Scheduler> schedulerFactory;
    private Factory<Executor> executorFactory;
    private Factory<Copier> copierFactory;
    private Factory<Ticker> tickerFactory;
    private Long refreshAfterWriteNanos;
    private Long expireAfterAccessNanos;
    private Long expireAfterWriteNanos;
    private Long maximumWeight;
    private Long maximumSize;
    private boolean nativeStatistics;
    
    public CaffeineConfiguration() {
        (this.delegate = new MutableConfiguration<K, V>()).setStoreByValue(false);
        this.schedulerFactory = CaffeineConfiguration.DISABLED_SCHEDULER;
        this.tickerFactory = CaffeineConfiguration.SYSTEM_TICKER;
        this.executorFactory = CaffeineConfiguration.COMMON_POOL;
        this.copierFactory = CaffeineConfiguration.JAVA_COPIER;
        this.readOnly = false;
    }
    
    public CaffeineConfiguration(final CompleteConfiguration<K, V> configuration) {
        this(configuration, false);
    }
    
    private CaffeineConfiguration(final CompleteConfiguration<K, V> configuration, final boolean readOnly) {
        this.delegate = new MutableConfiguration<K, V>(configuration);
        if (configuration instanceof CaffeineConfiguration) {
            final CaffeineConfiguration<K, V> config = (CaffeineConfiguration)configuration;
            this.refreshAfterWriteNanos = config.refreshAfterWriteNanos;
            this.expireAfterAccessNanos = config.expireAfterAccessNanos;
            this.expireAfterWriteNanos = config.expireAfterWriteNanos;
            this.nativeStatistics = config.nativeStatistics;
            this.schedulerFactory = config.schedulerFactory;
            this.executorFactory = config.executorFactory;
            this.expiryFactory = config.expiryFactory;
            this.copierFactory = config.copierFactory;
            this.tickerFactory = config.tickerFactory;
            this.weigherFactory = config.weigherFactory;
            this.maximumWeight = config.maximumWeight;
            this.maximumSize = config.maximumSize;
        }
        else {
            this.schedulerFactory = CaffeineConfiguration.DISABLED_SCHEDULER;
            this.tickerFactory = CaffeineConfiguration.SYSTEM_TICKER;
            this.executorFactory = CaffeineConfiguration.COMMON_POOL;
            this.copierFactory = CaffeineConfiguration.JAVA_COPIER;
        }
        this.readOnly = readOnly;
    }
    
    public CaffeineConfiguration<K, V> immutableCopy() {
        return new CaffeineConfiguration<K, V>(this, true);
    }
    
    private void checkIfReadOnly() {
        if (this.readOnly) {
            throw new UnsupportedOperationException();
        }
    }
    
    @Override
    public Class<K> getKeyType() {
        return this.delegate.getKeyType();
    }
    
    @Override
    public Class<V> getValueType() {
        return this.delegate.getValueType();
    }
    
    @CanIgnoreReturnValue
    public CaffeineConfiguration<K, V> setTypes(final Class<K> keyType, final Class<V> valueType) {
        this.checkIfReadOnly();
        this.delegate.setTypes(keyType, valueType);
        return this;
    }
    
    @Override
    public Iterable<CacheEntryListenerConfiguration<K, V>> getCacheEntryListenerConfigurations() {
        return new UnmodifiableIterable<CacheEntryListenerConfiguration<K, V>>(this.delegate.getCacheEntryListenerConfigurations());
    }
    
    @CanIgnoreReturnValue
    public CaffeineConfiguration<K, V> addCacheEntryListenerConfiguration(final CacheEntryListenerConfiguration<K, V> cacheEntryListenerConfiguration) {
        this.checkIfReadOnly();
        this.delegate.addCacheEntryListenerConfiguration(cacheEntryListenerConfiguration);
        return this;
    }
    
    @CanIgnoreReturnValue
    public CaffeineConfiguration<K, V> removeCacheEntryListenerConfiguration(final CacheEntryListenerConfiguration<K, V> cacheEntryListenerConfiguration) {
        this.checkIfReadOnly();
        this.delegate.removeCacheEntryListenerConfiguration(cacheEntryListenerConfiguration);
        return this;
    }
    
    @Override
    public Factory<CacheLoader<K, V>> getCacheLoaderFactory() {
        return this.delegate.getCacheLoaderFactory();
    }
    
    @CanIgnoreReturnValue
    public CaffeineConfiguration<K, V> setCacheLoaderFactory(final Factory<? extends CacheLoader<K, V>> factory) {
        this.checkIfReadOnly();
        this.delegate.setCacheLoaderFactory(factory);
        return this;
    }
    
    @Override
    public Factory<CacheWriter<? super K, ? super V>> getCacheWriterFactory() {
        return this.delegate.getCacheWriterFactory();
    }
    
    public CacheWriter<K, V> getCacheWriter() {
        final Factory<CacheWriter<? super K, ? super V>> factory = this.delegate.getCacheWriterFactory();
        if (factory != null) {
            final CacheWriter<K, V> writer = (CacheWriter<K, V>)factory.create();
            return writer;
        }
        return null;
    }
    
    public boolean hasCacheWriter() {
        return this.getCacheWriterFactory() != null;
    }
    
    @CanIgnoreReturnValue
    public CaffeineConfiguration<K, V> setCacheWriterFactory(final Factory<? extends CacheWriter<? super K, ? super V>> factory) {
        this.checkIfReadOnly();
        this.delegate.setCacheWriterFactory(factory);
        return this;
    }
    
    @Override
    public Factory<ExpiryPolicy> getExpiryPolicyFactory() {
        return this.delegate.getExpiryPolicyFactory();
    }
    
    @CanIgnoreReturnValue
    public CaffeineConfiguration<K, V> setExpiryPolicyFactory(final Factory<? extends ExpiryPolicy> factory) {
        this.checkIfReadOnly();
        this.delegate.setExpiryPolicyFactory(factory);
        return this;
    }
    
    @Override
    public boolean isReadThrough() {
        return this.delegate.isReadThrough();
    }
    
    @CanIgnoreReturnValue
    public CaffeineConfiguration<K, V> setReadThrough(final boolean isReadThrough) {
        this.checkIfReadOnly();
        this.delegate.setReadThrough(isReadThrough);
        return this;
    }
    
    @Override
    public boolean isWriteThrough() {
        return this.delegate.isWriteThrough();
    }
    
    @CanIgnoreReturnValue
    public CaffeineConfiguration<K, V> setWriteThrough(final boolean isWriteThrough) {
        this.checkIfReadOnly();
        this.delegate.setWriteThrough(isWriteThrough);
        return this;
    }
    
    @Override
    public boolean isStoreByValue() {
        return this.delegate.isStoreByValue();
    }
    
    @CanIgnoreReturnValue
    public CaffeineConfiguration<K, V> setStoreByValue(final boolean isStoreByValue) {
        this.checkIfReadOnly();
        this.delegate.setStoreByValue(isStoreByValue);
        return this;
    }
    
    public boolean isNativeStatisticsEnabled() {
        return this.nativeStatistics;
    }
    
    @CanIgnoreReturnValue
    public CaffeineConfiguration<K, V> setNativeStatisticsEnabled(final boolean enabled) {
        this.checkIfReadOnly();
        this.nativeStatistics = enabled;
        return this;
    }
    
    @Override
    public boolean isStatisticsEnabled() {
        return this.delegate.isStatisticsEnabled();
    }
    
    @CanIgnoreReturnValue
    public CaffeineConfiguration<K, V> setStatisticsEnabled(final boolean enabled) {
        this.checkIfReadOnly();
        this.delegate.setStatisticsEnabled(enabled);
        return this;
    }
    
    @Override
    public boolean isManagementEnabled() {
        return this.delegate.isManagementEnabled();
    }
    
    @CanIgnoreReturnValue
    public CaffeineConfiguration<K, V> setManagementEnabled(final boolean enabled) {
        this.checkIfReadOnly();
        this.delegate.setManagementEnabled(enabled);
        return this;
    }
    
    public Factory<Copier> getCopierFactory() {
        return this.copierFactory;
    }
    
    @CanIgnoreReturnValue
    public CaffeineConfiguration<K, V> setCopierFactory(final Factory<Copier> factory) {
        this.checkIfReadOnly();
        this.copierFactory = Objects.requireNonNull(factory);
        return this;
    }
    
    public Factory<Scheduler> getSchedulerFactory() {
        return this.schedulerFactory;
    }
    
    @CanIgnoreReturnValue
    public CaffeineConfiguration<K, V> setSchedulerFactory(final Factory<Scheduler> factory) {
        this.checkIfReadOnly();
        this.schedulerFactory = Objects.requireNonNull(factory);
        return this;
    }
    
    public Factory<Ticker> getTickerFactory() {
        return this.tickerFactory;
    }
    
    @CanIgnoreReturnValue
    public CaffeineConfiguration<K, V> setTickerFactory(final Factory<Ticker> factory) {
        this.checkIfReadOnly();
        this.tickerFactory = Objects.requireNonNull(factory);
        return this;
    }
    
    public Factory<Executor> getExecutorFactory() {
        return this.executorFactory;
    }
    
    @CanIgnoreReturnValue
    public CaffeineConfiguration<K, V> setExecutorFactory(final Factory<Executor> factory) {
        this.checkIfReadOnly();
        this.executorFactory = Objects.requireNonNull(factory);
        return this;
    }
    
    public OptionalLong getRefreshAfterWrite() {
        return (this.refreshAfterWriteNanos == null) ? OptionalLong.empty() : OptionalLong.of(this.refreshAfterWriteNanos);
    }
    
    @CanIgnoreReturnValue
    public CaffeineConfiguration<K, V> setRefreshAfterWrite(final OptionalLong refreshAfterWriteNanos) {
        this.checkIfReadOnly();
        this.refreshAfterWriteNanos = (refreshAfterWriteNanos.isPresent() ? Long.valueOf(refreshAfterWriteNanos.getAsLong()) : null);
        return this;
    }
    
    public OptionalLong getExpireAfterWrite() {
        return (this.expireAfterWriteNanos == null) ? OptionalLong.empty() : OptionalLong.of(this.expireAfterWriteNanos);
    }
    
    @CanIgnoreReturnValue
    public CaffeineConfiguration<K, V> setExpireAfterWrite(final OptionalLong expireAfterWriteNanos) {
        this.checkIfReadOnly();
        this.expireAfterWriteNanos = (expireAfterWriteNanos.isPresent() ? Long.valueOf(expireAfterWriteNanos.getAsLong()) : null);
        return this;
    }
    
    public OptionalLong getExpireAfterAccess() {
        return (this.expireAfterAccessNanos == null) ? OptionalLong.empty() : OptionalLong.of(this.expireAfterAccessNanos);
    }
    
    @CanIgnoreReturnValue
    public CaffeineConfiguration<K, V> setExpireAfterAccess(final OptionalLong expireAfterAccessNanos) {
        this.checkIfReadOnly();
        this.expireAfterAccessNanos = (expireAfterAccessNanos.isPresent() ? Long.valueOf(expireAfterAccessNanos.getAsLong()) : null);
        return this;
    }
    
    public Optional<Factory<Expiry<K, V>>> getExpiryFactory() {
        return Optional.ofNullable(this.expiryFactory);
    }
    
    @CanIgnoreReturnValue
    public CaffeineConfiguration<K, V> setExpiryFactory(final Optional<Factory<? extends Expiry<K, V>>> factory) {
        this.checkIfReadOnly();
        this.expiryFactory = factory.orElse(null);
        return this;
    }
    
    public OptionalLong getMaximumSize() {
        return (this.maximumSize == null) ? OptionalLong.empty() : OptionalLong.of(this.maximumSize);
    }
    
    @CanIgnoreReturnValue
    public CaffeineConfiguration<K, V> setMaximumSize(final OptionalLong maximumSize) {
        this.checkIfReadOnly();
        this.maximumSize = (maximumSize.isPresent() ? Long.valueOf(maximumSize.getAsLong()) : null);
        return this;
    }
    
    public OptionalLong getMaximumWeight() {
        return (this.maximumWeight == null) ? OptionalLong.empty() : OptionalLong.of(this.maximumWeight);
    }
    
    @CanIgnoreReturnValue
    public CaffeineConfiguration<K, V> setMaximumWeight(final OptionalLong maximumWeight) {
        this.checkIfReadOnly();
        this.maximumWeight = (maximumWeight.isPresent() ? Long.valueOf(maximumWeight.getAsLong()) : null);
        return this;
    }
    
    public Optional<Factory<Weigher<K, V>>> getWeigherFactory() {
        return Optional.ofNullable(this.weigherFactory);
    }
    
    @CanIgnoreReturnValue
    public CaffeineConfiguration<K, V> setWeigherFactory(final Optional<Factory<? extends Weigher<K, V>>> factory) {
        this.checkIfReadOnly();
        this.weigherFactory = factory.orElse(null);
        return this;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof CaffeineConfiguration)) {
            return false;
        }
        final CaffeineConfiguration<?, ?> config = (CaffeineConfiguration<?, ?>)o;
        return Objects.equals(this.refreshAfterWriteNanos, config.refreshAfterWriteNanos) && Objects.equals(this.expireAfterAccessNanos, config.expireAfterAccessNanos) && Objects.equals(this.expireAfterWriteNanos, config.expireAfterWriteNanos) && Objects.equals(this.executorFactory, config.executorFactory) && Objects.equals(this.copierFactory, config.copierFactory) && Objects.equals(this.tickerFactory, config.tickerFactory) && Objects.equals(this.weigherFactory, config.weigherFactory) && Objects.equals(this.maximumWeight, config.maximumWeight) && Objects.equals(this.maximumSize, config.maximumSize) && this.delegate.equals(config.delegate);
    }
    
    @Override
    public int hashCode() {
        return this.delegate.hashCode();
    }
    
    static {
        DISABLED_SCHEDULER = Scheduler::disabledScheduler;
        JAVA_COPIER = JavaSerializationCopier::new;
        COMMON_POOL = ForkJoinPool::commonPool;
        SYSTEM_TICKER = Ticker::systemTicker;
    }
    
    private static final class UnmodifiableIterable<E> implements Iterable<E>
    {
        private final Iterable<E> delegate;
        
        private UnmodifiableIterable(final Iterable<E> delegate) {
            this.delegate = delegate;
        }
        
        @Override
        public Iterator<E> iterator() {
            final Iterator<E> iterator = this.delegate.iterator();
            return new Iterator<E>() {
                @Override
                public boolean hasNext() {
                    return iterator.hasNext();
                }
                
                @Override
                public E next() {
                    return iterator.next();
                }
            };
        }
        
        @Override
        public Spliterator<E> spliterator() {
            return this.delegate.spliterator();
        }
        
        @Override
        public String toString() {
            return this.delegate.toString();
        }
    }
}
