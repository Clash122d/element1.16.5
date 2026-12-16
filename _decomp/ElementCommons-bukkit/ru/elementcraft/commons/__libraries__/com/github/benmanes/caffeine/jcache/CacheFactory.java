// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.github.benmanes.caffeine.jcache;

import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.javax.cache.expiry.EternalExpiryPolicy;
import ru.elementcraft.commons.__libraries__.com.github.benmanes.caffeine.cache.Expiry;
import java.time.Duration;
import ru.elementcraft.commons.__libraries__.com.github.benmanes.caffeine.cache.Weigher;
import ru.elementcraft.commons.__libraries__.com.github.benmanes.caffeine.cache.LoadingCache;
import ru.elementcraft.commons.__libraries__.com.github.benmanes.caffeine.jcache.integration.JCacheLoaderAdapter;
import java.util.function.Function;
import java.util.Optional;
import ru.elementcraft.commons.__libraries__.javax.cache.Cache;
import ru.elementcraft.commons.__libraries__.com.github.benmanes.caffeine.cache.RemovalListener;
import ru.elementcraft.commons.__libraries__.com.github.benmanes.caffeine.jcache.event.JCacheEvictionListener;
import ru.elementcraft.commons.__libraries__.com.github.benmanes.caffeine.cache.Caffeine;
import ru.elementcraft.commons.__libraries__.com.github.benmanes.caffeine.jcache.management.JCacheStatisticsMXBean;
import ru.elementcraft.commons.__libraries__.com.github.benmanes.caffeine.jcache.event.EventDispatcher;
import ru.elementcraft.commons.__libraries__.com.github.benmanes.caffeine.cache.Scheduler;
import java.util.concurrent.Executor;
import ru.elementcraft.commons.__libraries__.com.github.benmanes.caffeine.cache.Ticker;
import ru.elementcraft.commons.__libraries__.javax.cache.expiry.ExpiryPolicy;
import ru.elementcraft.commons.__libraries__.javax.cache.integration.CacheWriter;
import ru.elementcraft.commons.__libraries__.javax.cache.integration.CacheLoader;
import ru.elementcraft.commons.__libraries__.javax.cache.configuration.Factory;
import ru.elementcraft.commons.__libraries__.javax.cache.configuration.CacheEntryListenerConfiguration;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.javax.cache.configuration.CompleteConfiguration;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.typesafe.config.Config;
import ru.elementcraft.commons.__libraries__.com.github.benmanes.caffeine.jcache.configuration.CaffeineConfiguration;
import ru.elementcraft.commons.__libraries__.javax.cache.configuration.Configuration;
import ru.elementcraft.commons.__libraries__.com.github.benmanes.caffeine.jcache.configuration.TypesafeConfigurator;
import ru.elementcraft.commons.__libraries__.javax.cache.CacheManager;

final class CacheFactory
{
    private CacheFactory() {
    }
    
    public static boolean isDefinedExternally(final CacheManager cacheManager, final String cacheName) {
        return TypesafeConfigurator.cacheNames(rootConfig(cacheManager)).contains(cacheName);
    }
    
    public static <K, V> CacheProxy<K, V> tryToCreateFromExternalSettings(final CacheManager cacheManager, final String cacheName) {
        return TypesafeConfigurator.from(rootConfig(cacheManager), cacheName).map(configuration -> createCache(cacheManager, cacheName, (Configuration<Object, Object>)configuration)).orElse(null);
    }
    
    public static <K, V> CacheProxy<K, V> createCache(final CacheManager cacheManager, final String cacheName, final Configuration<K, V> configuration) {
        final CaffeineConfiguration<K, V> config = resolveConfigurationFor(cacheManager, configuration);
        return new Builder<K, V>(cacheManager, cacheName, config).build();
    }
    
    private static Config rootConfig(final CacheManager cacheManager) {
        return Objects.requireNonNull(TypesafeConfigurator.configSource().get(cacheManager.getURI(), cacheManager.getClassLoader()));
    }
    
    private static <K, V> CaffeineConfiguration<K, V> resolveConfigurationFor(final CacheManager cacheManager, final Configuration<K, V> configuration) {
        if (configuration instanceof CaffeineConfiguration) {
            return new CaffeineConfiguration<K, V>((CaffeineConfiguration)configuration);
        }
        final CaffeineConfiguration<K, V> template = TypesafeConfigurator.defaults(rootConfig(cacheManager));
        if (configuration instanceof CompleteConfiguration) {
            final CompleteConfiguration<K, V> complete = (CompleteConfiguration)configuration;
            template.setReadThrough(complete.isReadThrough());
            template.setWriteThrough(complete.isWriteThrough());
            template.setManagementEnabled(complete.isManagementEnabled());
            template.setStatisticsEnabled(complete.isStatisticsEnabled());
            final Iterable<CacheEntryListenerConfiguration<K, V>> cacheEntryListenerConfigurations = template.getCacheEntryListenerConfigurations();
            final CaffeineConfiguration<K, V> obj = template;
            Objects.requireNonNull(obj);
            cacheEntryListenerConfigurations.forEach(obj::removeCacheEntryListenerConfiguration);
            final Iterable<CacheEntryListenerConfiguration<K, V>> cacheEntryListenerConfigurations2 = complete.getCacheEntryListenerConfigurations();
            final CaffeineConfiguration<K, V> obj2 = template;
            Objects.requireNonNull(obj2);
            cacheEntryListenerConfigurations2.forEach(obj2::addCacheEntryListenerConfiguration);
            template.setCacheLoaderFactory(complete.getCacheLoaderFactory());
            template.setCacheWriterFactory(complete.getCacheWriterFactory());
            template.setExpiryPolicyFactory(complete.getExpiryPolicyFactory());
        }
        template.setTypes(configuration.getKeyType(), configuration.getValueType());
        template.setStoreByValue(configuration.isStoreByValue());
        return template;
    }
    
    private static final class Builder<K, V>
    {
        final Ticker ticker;
        final String cacheName;
        final Executor executor;
        final Scheduler scheduler;
        final CacheManager cacheManager;
        final ExpiryPolicy expiryPolicy;
        final EventDispatcher<K, V> dispatcher;
        final JCacheStatisticsMXBean statistics;
        final Caffeine<Object, Object> caffeine;
        final CaffeineConfiguration<K, V> config;
        
        Builder(final CacheManager cacheManager, final String cacheName, final CaffeineConfiguration<K, V> config) {
            this.config = config;
            this.cacheName = cacheName;
            this.cacheManager = cacheManager;
            this.caffeine = Caffeine.newBuilder();
            this.statistics = new JCacheStatisticsMXBean();
            this.ticker = config.getTickerFactory().create();
            this.executor = config.getExecutorFactory().create();
            this.scheduler = config.getSchedulerFactory().create();
            this.expiryPolicy = config.getExpiryPolicyFactory().create();
            this.dispatcher = new EventDispatcher<K, V>(this.executor);
            this.caffeine.ticker(this.ticker);
            this.caffeine.executor(this.executor);
            this.caffeine.scheduler(this.scheduler);
            final Iterable<CacheEntryListenerConfiguration<K, V>> cacheEntryListenerConfigurations = config.getCacheEntryListenerConfigurations();
            final EventDispatcher<K, V> dispatcher = this.dispatcher;
            Objects.requireNonNull(dispatcher);
            cacheEntryListenerConfigurations.forEach(dispatcher::register);
        }
        
        public CacheProxy<K, V> build() {
            boolean evicts = false;
            evicts |= this.configureMaximumSize();
            evicts |= this.configureMaximumWeight();
            boolean expires = false;
            expires |= this.configureExpireAfterWrite();
            expires |= this.configureExpireAfterAccess();
            expires |= this.configureExpireVariably();
            if (!expires) {
                expires = this.configureJCacheExpiry();
            }
            if (this.config.isNativeStatisticsEnabled()) {
                this.caffeine.recordStats();
            }
            JCacheEvictionListener<K, V> evictionListener = null;
            if (evicts || expires) {
                evictionListener = new JCacheEvictionListener<K, V>(this.dispatcher, this.statistics);
                this.caffeine.evictionListener((RemovalListener<? super Object, ? super Object>)evictionListener);
            }
            CacheProxy<K, V> cache;
            if (this.isReadThrough()) {
                this.configureRefreshAfterWrite();
                cache = this.newLoadingCacheProxy();
            }
            else {
                cache = this.newCacheProxy();
            }
            if (evictionListener != null) {
                evictionListener.setCache(cache);
            }
            return cache;
        }
        
        private boolean isReadThrough() {
            return this.config.isReadThrough() && this.config.getCacheLoaderFactory() != null;
        }
        
        private CacheProxy<K, V> newCacheProxy() {
            final Optional<CacheLoader<K, V>> cacheLoader = Optional.ofNullable(this.config.getCacheLoaderFactory()).map((Function<? super Factory<CacheLoader<K, V>>, ? extends CacheLoader<K, V>>)Factory::create);
            return new CacheProxy<K, V>(this.cacheName, this.executor, this.cacheManager, this.config, this.caffeine.build(), this.dispatcher, cacheLoader, this.expiryPolicy, this.ticker, this.statistics);
        }
        
        private CacheProxy<K, V> newLoadingCacheProxy() {
            final Factory<CacheLoader<K, V>> factory = this.config.getCacheLoaderFactory();
            if (factory == null) {
                throw new IllegalStateException();
            }
            final CacheLoader<K, V> cacheLoader = factory.create();
            final JCacheLoaderAdapter<K, V> adapter = new JCacheLoaderAdapter<K, V>(cacheLoader, this.dispatcher, this.expiryPolicy, this.ticker, this.statistics);
            final CacheProxy<K, V> cache = new LoadingCacheProxy<K, V>(this.cacheName, this.executor, this.cacheManager, this.config, (LoadingCache<K, Expirable<V>>)this.caffeine.build((ru.elementcraft.commons.__libraries__.com.github.benmanes.caffeine.cache.CacheLoader<? super K, ?>)adapter), this.dispatcher, cacheLoader, this.expiryPolicy, this.ticker, this.statistics);
            adapter.setCache(cache);
            return cache;
        }
        
        private boolean configureMaximumSize() {
            if (this.config.getMaximumSize().isPresent()) {
                this.caffeine.maximumSize(this.config.getMaximumSize().getAsLong());
            }
            return this.config.getMaximumSize().isPresent();
        }
        
        private boolean configureMaximumWeight() {
            if (this.config.getMaximumWeight().isPresent()) {
                this.caffeine.maximumWeight(this.config.getMaximumWeight().getAsLong());
                final Weigher<K, V> weigher = this.config.getWeigherFactory().map((Function<? super Factory<Weigher<K, V>>, ? extends Weigher<K, V>>)Factory::create).orElseThrow(() -> new IllegalStateException("Weigher not configured"));
                this.caffeine.weigher((key, expirable) -> weigher.weigh(key, expirable.get()));
            }
            return this.config.getMaximumWeight().isPresent();
        }
        
        private boolean configureExpireAfterWrite() {
            if (this.config.getExpireAfterWrite().isEmpty()) {
                return false;
            }
            this.caffeine.expireAfterWrite(Duration.ofNanos(this.config.getExpireAfterWrite().getAsLong()));
            return true;
        }
        
        private boolean configureExpireAfterAccess() {
            if (this.config.getExpireAfterAccess().isEmpty()) {
                return false;
            }
            this.caffeine.expireAfterAccess(Duration.ofNanos(this.config.getExpireAfterAccess().getAsLong()));
            return true;
        }
        
        private boolean configureExpireVariably() {
            if (this.config.getExpiryFactory().isEmpty()) {
                return false;
            }
            this.caffeine.expireAfter((Expiry<? super Object, ? super Object>)new ExpiryAdapter((Expiry<Object, Object>)this.config.getExpiryFactory().orElseThrow().create()));
            return true;
        }
        
        private boolean configureJCacheExpiry() {
            if (this.expiryPolicy instanceof EternalExpiryPolicy) {
                return false;
            }
            this.caffeine.expireAfter((Expiry<? super Object, ? super Object>)new ExpirableToExpiry(this.ticker));
            return true;
        }
        
        private void configureRefreshAfterWrite() {
            if (this.config.getRefreshAfterWrite().isPresent()) {
                this.caffeine.refreshAfterWrite(Duration.ofNanos(this.config.getRefreshAfterWrite().getAsLong()));
            }
        }
    }
    
    private static final class ExpiryAdapter<K, V> implements Expiry<K, Expirable<V>>
    {
        private final Expiry<K, V> expiry;
        
        public ExpiryAdapter(final Expiry<K, V> expiry) {
            this.expiry = Objects.requireNonNull(expiry);
        }
        
        @Override
        public long expireAfterCreate(final K key, final Expirable<V> expirable, final long currentTime) {
            return this.expiry.expireAfterCreate(key, expirable.get(), currentTime);
        }
        
        @Override
        public long expireAfterUpdate(final K key, final Expirable<V> expirable, final long currentTime, final long currentDuration) {
            return this.expiry.expireAfterUpdate(key, expirable.get(), currentTime, currentDuration);
        }
        
        @Override
        public long expireAfterRead(final K key, final Expirable<V> expirable, final long currentTime, final long currentDuration) {
            return this.expiry.expireAfterRead(key, expirable.get(), currentTime, currentDuration);
        }
    }
    
    private static final class ExpirableToExpiry<K, V> implements Expiry<K, Expirable<V>>
    {
        private final Ticker ticker;
        
        public ExpirableToExpiry(final Ticker ticker) {
            this.ticker = Objects.requireNonNull(ticker);
        }
        
        @Override
        public long expireAfterCreate(final K key, final Expirable<V> expirable, final long currentTime) {
            return this.toNanos(expirable);
        }
        
        @Override
        public long expireAfterUpdate(final K key, final Expirable<V> expirable, final long currentTime, final long currentDuration) {
            return this.toNanos(expirable);
        }
        
        @Override
        public long expireAfterRead(final K key, final Expirable<V> expirable, final long currentTime, final long currentDuration) {
            return this.toNanos(expirable);
        }
        
        private long toNanos(final Expirable<V> expirable) {
            if (expirable.getExpireTimeMS() == 0L) {
                return -1L;
            }
            if (expirable.isEternal()) {
                return Long.MAX_VALUE;
            }
            return TimeUnit.MILLISECONDS.toNanos(expirable.getExpireTimeMS()) - this.ticker.read();
        }
    }
}
