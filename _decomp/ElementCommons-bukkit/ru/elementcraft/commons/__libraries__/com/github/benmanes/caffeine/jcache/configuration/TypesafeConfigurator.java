// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.github.benmanes.caffeine.jcache.configuration;

import java.util.Map;
import java.util.OptionalLong;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.javax.cache.expiry.ExpiryPolicy;
import ru.elementcraft.commons.__libraries__.com.github.benmanes.caffeine.jcache.expiry.JCacheExpiryPolicy;
import ru.elementcraft.commons.__libraries__.javax.cache.expiry.EternalExpiryPolicy;
import ru.elementcraft.commons.__libraries__.javax.cache.expiry.Duration;
import ru.elementcraft.commons.__libraries__.javax.cache.event.CacheEntryEventFilter;
import ru.elementcraft.commons.__libraries__.javax.cache.event.CacheEntryListener;
import ru.elementcraft.commons.__libraries__.javax.cache.configuration.Factory;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.javax.cache.configuration.CacheEntryListenerConfiguration;
import ru.elementcraft.commons.__libraries__.javax.cache.configuration.MutableCacheEntryListenerConfiguration;
import ru.elementcraft.commons.__libraries__.javax.cache.configuration.FactoryBuilder;
import ru.elementcraft.commons.__libraries__.com.typesafe.config.ConfigSyntax;
import ru.elementcraft.commons.__libraries__.com.typesafe.config.ConfigMergeable;
import java.io.File;
import ru.elementcraft.commons.__libraries__.com.typesafe.config.ConfigFactory;
import ru.elementcraft.commons.__libraries__.com.typesafe.config.ConfigParseOptions;
import java.net.URI;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.jakarta.inject.Inject;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.typesafe.config.ConfigException;
import java.util.Optional;
import java.util.Collections;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.com.typesafe.config.Config;

public final class TypesafeConfigurator
{
    static final System.Logger logger;
    static ConfigSource configSource;
    static FactoryCreator factoryCreator;
    
    private TypesafeConfigurator() {
    }
    
    public static Set<String> cacheNames(final Config config) {
        return config.hasPath("caffeine.jcache") ? Collections.unmodifiableSet(((Map<? extends String, V>)config.getObject("caffeine.jcache")).keySet()) : Collections.emptySet();
    }
    
    public static <K, V> CaffeineConfiguration<K, V> defaults(final Config config) {
        return new Configurator<K, V>(config, "default").configure();
    }
    
    public static <K, V> Optional<CaffeineConfiguration<K, V>> from(final Config config, final String cacheName) {
        CaffeineConfiguration<K, V> configuration = null;
        try {
            if (config.hasPath("caffeine.jcache." + cacheName)) {
                configuration = new Configurator<K, V>(config, cacheName).configure();
            }
        }
        catch (final ConfigException.BadPath e) {
            TypesafeConfigurator.logger.log(System.Logger.Level.WARNING, "Failed to load cache configuration", e);
        }
        return Optional.ofNullable(configuration);
    }
    
    @Inject
    public static void setFactoryCreator(final FactoryCreator factoryCreator) {
        TypesafeConfigurator.factoryCreator = Objects.requireNonNull(factoryCreator);
    }
    
    public static void setConfigSource(final Supplier<Config> configSource) {
        Objects.requireNonNull(configSource);
        setConfigSource((uri, classloader) -> configSource.get());
    }
    
    public static void setConfigSource(final ConfigSource configSource) {
        TypesafeConfigurator.configSource = Objects.requireNonNull(configSource);
    }
    
    public static ConfigSource configSource() {
        return TypesafeConfigurator.configSource;
    }
    
    private static Config resolveConfig(final URI uri, final ClassLoader classloader) {
        Objects.requireNonNull(uri);
        Objects.requireNonNull(classloader);
        final ConfigParseOptions options = ConfigParseOptions.defaults().setAllowMissing(false);
        if (uri.getScheme() != null && uri.getScheme().equalsIgnoreCase("file")) {
            return ConfigFactory.defaultOverrides(classloader).withFallback((ConfigMergeable)ConfigFactory.parseFile(new File(uri), options)).withFallback((ConfigMergeable)ConfigFactory.defaultReferenceUnresolved(classloader));
        }
        if (isResource(uri)) {
            return ConfigFactory.defaultOverrides(classloader).withFallback((ConfigMergeable)ConfigFactory.parseResources(uri.getSchemeSpecificPart(), options)).withFallback((ConfigMergeable)ConfigFactory.defaultReferenceUnresolved(classloader));
        }
        return ConfigFactory.load(classloader);
    }
    
    private static boolean isResource(final URI uri) {
        if (uri.getScheme() != null && !uri.getScheme().equalsIgnoreCase("classpath")) {
            return false;
        }
        final String path = uri.getSchemeSpecificPart();
        final int dotIndex = path.lastIndexOf(46);
        if (dotIndex != -1) {
            final String extension = path.substring(dotIndex + 1);
            for (final ConfigSyntax format : ConfigSyntax.values()) {
                if (format.toString().equalsIgnoreCase(extension)) {
                    return true;
                }
            }
        }
        return false;
    }
    
    static {
        logger = System.getLogger(TypesafeConfigurator.class.getName());
        TypesafeConfigurator.configSource = TypesafeConfigurator::resolveConfig;
        TypesafeConfigurator.factoryCreator = FactoryBuilder::factoryOf;
    }
    
    private static final class Configurator<K, V>
    {
        final CaffeineConfiguration<K, V> configuration;
        final Config customized;
        final Config merged;
        final Config root;
        
        Configurator(final Config config, final String cacheName) {
            this.root = Objects.requireNonNull(config);
            this.configuration = new CaffeineConfiguration<K, V>();
            this.customized = this.root.getConfig("caffeine.jcache." + cacheName);
            this.merged = this.customized.withFallback((ConfigMergeable)this.root.getConfig("caffeine.jcache.default"));
        }
        
        CaffeineConfiguration<K, V> configure() {
            this.addKeyValueTypes();
            this.addStoreByValue();
            this.addExecutor();
            this.addScheduler();
            this.addListeners();
            this.addReadThrough();
            this.addWriteThrough();
            this.addMonitoring();
            this.addLazyExpiration();
            this.addEagerExpiration();
            this.addRefresh();
            this.addMaximum();
            return this.configuration;
        }
        
        private void addKeyValueTypes() {
            try {
                final Class<K> keyType = (Class<K>)Class.forName(this.merged.getString("key-type"));
                final Class<V> valueType = (Class<V>)Class.forName(this.merged.getString("value-type"));
                this.configuration.setTypes(keyType, valueType);
            }
            catch (final ClassNotFoundException e) {
                throw new IllegalStateException(e);
            }
        }
        
        private void addStoreByValue() {
            this.configuration.setStoreByValue(this.merged.getBoolean("store-by-value.enabled"));
            if (this.isSet("store-by-value.strategy")) {
                this.configuration.setCopierFactory(TypesafeConfigurator.factoryCreator.factoryOf(this.merged.getString("store-by-value.strategy")));
            }
        }
        
        public void addExecutor() {
            if (this.isSet("executor")) {
                this.configuration.setExecutorFactory(TypesafeConfigurator.factoryCreator.factoryOf(this.merged.getString("executor")));
            }
        }
        
        public void addScheduler() {
            if (this.isSet("scheduler")) {
                this.configuration.setSchedulerFactory(TypesafeConfigurator.factoryCreator.factoryOf(this.merged.getString("scheduler")));
            }
        }
        
        private void addListeners() {
            for (final String path : this.merged.getStringList("listeners")) {
                final Config listener = this.root.getConfig(path);
                final Factory<? extends CacheEntryListener<? super K, ? super V>> listenerFactory = TypesafeConfigurator.factoryCreator.factoryOf(listener.getString("class"));
                Factory<? extends CacheEntryEventFilter<? super K, ? super V>> filterFactory = null;
                if (listener.hasPath("filter")) {
                    filterFactory = TypesafeConfigurator.factoryCreator.factoryOf(listener.getString("filter"));
                }
                final boolean oldValueRequired = listener.getBoolean("old-value-required");
                final boolean synchronous = listener.getBoolean("synchronous");
                this.configuration.addCacheEntryListenerConfiguration(new MutableCacheEntryListenerConfiguration<K, V>(listenerFactory, filterFactory, oldValueRequired, synchronous));
            }
        }
        
        private void addReadThrough() {
            this.configuration.setReadThrough(this.merged.getBoolean("read-through.enabled"));
            if (this.isSet("read-through.loader")) {
                this.configuration.setCacheLoaderFactory(TypesafeConfigurator.factoryCreator.factoryOf(this.merged.getString("read-through.loader")));
            }
        }
        
        private void addWriteThrough() {
            this.configuration.setWriteThrough(this.merged.getBoolean("write-through.enabled"));
            if (this.isSet("write-through.writer")) {
                this.configuration.setCacheWriterFactory(TypesafeConfigurator.factoryCreator.factoryOf(this.merged.getString("write-through.writer")));
            }
        }
        
        private void addMonitoring() {
            this.configuration.setNativeStatisticsEnabled(this.merged.getBoolean("monitoring.native-statistics"));
            this.configuration.setStatisticsEnabled(this.merged.getBoolean("monitoring.statistics"));
            this.configuration.setManagementEnabled(this.merged.getBoolean("monitoring.management"));
        }
        
        public void addLazyExpiration() {
            final Duration creation = this.getDurationFor("policy.lazy-expiration.creation");
            final Duration update = this.getDurationFor("policy.lazy-expiration.update");
            final Duration access = this.getDurationFor("policy.lazy-expiration.access");
            Objects.requireNonNull(creation, "policy.lazy-expiration.creation may not be null");
            final boolean eternal = Objects.equals(creation, Duration.ETERNAL) && Objects.equals(update, Duration.ETERNAL) && Objects.equals(access, Duration.ETERNAL);
            final Factory<? extends ExpiryPolicy> factory = eternal ? EternalExpiryPolicy.factoryOf() : FactoryBuilder.factoryOf(new JCacheExpiryPolicy(creation, update, access));
            this.configuration.setExpiryPolicyFactory(factory);
        }
        
        private Duration getDurationFor(final String path) {
            if (!this.isSet(path)) {
                return null;
            }
            if (this.merged.getString(path).equalsIgnoreCase("eternal")) {
                return Duration.ETERNAL;
            }
            final long millis = this.merged.getDuration(path, TimeUnit.MILLISECONDS);
            return new Duration(TimeUnit.MILLISECONDS, millis);
        }
        
        public void addEagerExpiration() {
            if (this.isSet("policy.eager-expiration.after-write")) {
                final long nanos = this.merged.getDuration("policy.eager-expiration.after-write", TimeUnit.NANOSECONDS);
                this.configuration.setExpireAfterWrite(OptionalLong.of(nanos));
            }
            if (this.isSet("policy.eager-expiration.after-access")) {
                final long nanos = this.merged.getDuration("policy.eager-expiration.after-access", TimeUnit.NANOSECONDS);
                this.configuration.setExpireAfterAccess(OptionalLong.of(nanos));
            }
            if (this.isSet("policy.eager-expiration.variable")) {
                this.configuration.setExpiryFactory(Optional.of(FactoryBuilder.factoryOf(this.merged.getString("policy.eager-expiration.variable"))));
            }
        }
        
        public void addRefresh() {
            if (this.isSet("policy.refresh.after-write")) {
                final long nanos = this.merged.getDuration("policy.refresh.after-write", TimeUnit.NANOSECONDS);
                this.configuration.setRefreshAfterWrite(OptionalLong.of(nanos));
            }
        }
        
        private void addMaximum() {
            if (this.isSet("policy.maximum.size")) {
                this.configuration.setMaximumSize(OptionalLong.of(this.merged.getLong("policy.maximum.size")));
            }
            if (this.isSet("policy.maximum.weight")) {
                this.configuration.setMaximumWeight(OptionalLong.of(this.merged.getLong("policy.maximum.weight")));
            }
            if (this.isSet("policy.maximum.weigher")) {
                this.configuration.setWeigherFactory(Optional.of(FactoryBuilder.factoryOf(this.merged.getString("policy.maximum.weigher"))));
            }
        }
        
        private boolean isSet(final String path) {
            return this.merged.hasPath(path) && (!this.customized.hasPathOrNull(path) || !this.customized.getIsNull(path));
        }
    }
}
