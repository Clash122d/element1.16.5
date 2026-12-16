// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.jcache;

import java.lang.management.ManagementFactory;
import java.util.Iterator;
import javax.management.InstanceNotFoundException;
import javax.management.ObjectName;
import javax.management.NotCompliantMBeanException;
import javax.management.MBeanRegistrationException;
import javax.management.InstanceAlreadyExistsException;
import javax.management.MalformedObjectNameException;
import javax.management.QueryExp;
import java.util.Set;
import java.util.Collections;
import java.util.Collection;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.javax.cache.configuration.CompleteConfiguration;
import ru.elementcraft.commons.__libraries__.javax.cache.CacheException;
import ru.elementcraft.commons.__libraries__.org.redisson.jcache.configuration.JCacheConfiguration;
import ru.elementcraft.commons.__libraries__.org.redisson.jcache.configuration.RedissonConfiguration;
import ru.elementcraft.commons.__libraries__.javax.cache.configuration.Configuration;
import java.util.concurrent.ConcurrentHashMap;
import ru.elementcraft.commons.__libraries__.org.redisson.Redisson;
import java.util.concurrent.atomic.AtomicBoolean;
import ru.elementcraft.commons.__libraries__.org.redisson.jcache.bean.JCacheManagementMXBean;
import ru.elementcraft.commons.__libraries__.org.redisson.jcache.bean.JCacheStatisticsMXBean;
import ru.elementcraft.commons.__libraries__.javax.cache.Cache;
import java.util.concurrent.ConcurrentMap;
import java.net.URI;
import java.util.Properties;
import ru.elementcraft.commons.__libraries__.javax.cache.spi.CachingProvider;
import javax.management.MBeanServer;
import ru.elementcraft.commons.__libraries__.org.redisson.jcache.bean.EmptyStatisticsMXBean;
import ru.elementcraft.commons.__libraries__.javax.cache.CacheManager;

public class JCacheManager implements CacheManager
{
    private static final EmptyStatisticsMXBean EMPTY_INSTANCE;
    private static final MBeanServer MBEAN_SERVER;
    private final ClassLoader classLoader;
    private final CachingProvider cacheProvider;
    private final Properties properties;
    private final URI uri;
    private final ConcurrentMap<String, Cache<?, ?>> caches;
    private final ConcurrentMap<Cache<?, ?>, JCacheStatisticsMXBean> statBeans;
    private final ConcurrentMap<Cache<?, ?>, JCacheManagementMXBean> managementBeans;
    private final AtomicBoolean closed;
    private final Redisson redisson;
    
    JCacheManager(final Redisson redisson, final ClassLoader classLoader, final CachingProvider cacheProvider, final Properties properties, final URI uri) {
        this.caches = new ConcurrentHashMap<String, Cache<?, ?>>();
        this.statBeans = new ConcurrentHashMap<Cache<?, ?>, JCacheStatisticsMXBean>();
        this.managementBeans = new ConcurrentHashMap<Cache<?, ?>, JCacheManagementMXBean>();
        this.closed = new AtomicBoolean();
        this.classLoader = classLoader;
        this.cacheProvider = cacheProvider;
        this.properties = properties;
        this.uri = uri;
        this.redisson = redisson;
    }
    
    @Override
    public CachingProvider getCachingProvider() {
        return this.cacheProvider;
    }
    
    @Override
    public URI getURI() {
        return this.uri;
    }
    
    @Override
    public ClassLoader getClassLoader() {
        return this.classLoader;
    }
    
    @Override
    public Properties getProperties() {
        return this.properties;
    }
    
    private void checkNotClosed() {
        if (this.closed.get()) {
            throw new IllegalStateException();
        }
    }
    
    @Override
    public <K, V, C extends Configuration<K, V>> Cache<K, V> createCache(final String cacheName, final C configuration) throws IllegalArgumentException {
        this.checkNotClosed();
        Redisson cacheRedisson = this.redisson;
        if (cacheName == null) {
            throw new NullPointerException();
        }
        if (configuration == null) {
            throw new NullPointerException();
        }
        if (cacheRedisson == null && !(configuration instanceof RedissonConfiguration)) {
            throw new IllegalStateException("Default configuration hasn't been specified!");
        }
        boolean hasOwnRedisson = false;
        if (configuration instanceof RedissonConfiguration) {
            final RedissonConfiguration<K, V> rc = (RedissonConfiguration<K, V>)configuration;
            if (rc.getConfig() != null) {
                cacheRedisson = (Redisson)Redisson.create(rc.getConfig());
                hasOwnRedisson = true;
            }
            else {
                cacheRedisson = (Redisson)rc.getRedisson();
            }
        }
        final JCacheConfiguration<K, V> cfg = new JCacheConfiguration<K, V>(configuration);
        final JCache<K, V> cache = new JCache<K, V>(this, cacheRedisson, cacheName, cfg, hasOwnRedisson);
        final Cache<?, ?> oldCache = this.caches.putIfAbsent(cacheName, cache);
        if (oldCache != null) {
            throw new CacheException("Cache " + cacheName + " already exists");
        }
        if (cfg.isStatisticsEnabled()) {
            this.enableStatistics(cacheName, true);
        }
        if (cfg.isManagementEnabled()) {
            this.enableManagement(cacheName, true);
        }
        return cache;
    }
    
    @Override
    public <K, V> Cache<K, V> getCache(final String cacheName, final Class<K> keyType, final Class<V> valueType) {
        this.checkNotClosed();
        if (cacheName == null) {
            throw new NullPointerException();
        }
        if (keyType == null) {
            throw new NullPointerException();
        }
        if (valueType == null) {
            throw new NullPointerException();
        }
        final Cache<?, ?> cache = this.caches.get(cacheName);
        if (cache == null) {
            return null;
        }
        if (!keyType.isAssignableFrom(cache.getConfiguration(CompleteConfiguration.class).getKeyType())) {
            throw new ClassCastException("Wrong type of key for " + cacheName);
        }
        if (!valueType.isAssignableFrom(cache.getConfiguration(CompleteConfiguration.class).getValueType())) {
            throw new ClassCastException("Wrong type of value for " + cacheName);
        }
        return (Cache<K, V>)cache;
    }
    
    @Override
    public <K, V> Cache<K, V> getCache(final String cacheName) {
        this.checkNotClosed();
        final Cache<K, V> cache = this.getCache(cacheName, (Class<K>)Object.class, (Class<V>)Object.class);
        if (cache != null) {
            if (!cache.getConfiguration(CompleteConfiguration.class).getKeyType().isAssignableFrom(Object.class)) {
                throw new IllegalArgumentException("Wrong type of key for " + cacheName);
            }
            if (!cache.getConfiguration(CompleteConfiguration.class).getValueType().isAssignableFrom(Object.class)) {
                throw new IllegalArgumentException("Wrong type of value for " + cacheName);
            }
        }
        return cache;
    }
    
    @Override
    public Iterable<String> getCacheNames() {
        return (Iterable<String>)Collections.unmodifiableSet((Set<?>)new HashSet<Object>(this.caches.keySet()));
    }
    
    @Override
    public void destroyCache(final String cacheName) {
        this.checkNotClosed();
        if (cacheName == null) {
            throw new NullPointerException();
        }
        final Cache<?, ?> cache = this.caches.get(cacheName);
        if (cache != null) {
            cache.clear();
            cache.close();
        }
    }
    
    public void closeCache(final JCache<?, ?> cache) {
        this.caches.remove(cache.getRawName());
        this.unregisterStatisticsBean(cache);
        this.unregisterManagementBean(cache);
    }
    
    @Override
    public void enableManagement(final String cacheName, final boolean enabled) {
        this.checkNotClosed();
        if (cacheName == null) {
            throw new NullPointerException();
        }
        final Cache<?, ?> cache = this.caches.get(cacheName);
        if (cache == null) {
            throw new NullPointerException();
        }
        if (enabled) {
            JCacheManagementMXBean statBean = this.managementBeans.get(cache);
            if (statBean == null) {
                statBean = new JCacheManagementMXBean(cache);
                final JCacheManagementMXBean oldBean = this.managementBeans.putIfAbsent(cache, statBean);
                if (oldBean != null) {
                    statBean = oldBean;
                }
            }
            try {
                final ObjectName objectName = this.queryNames("Configuration", cache);
                if (JCacheManager.MBEAN_SERVER.queryNames(objectName, null).isEmpty()) {
                    JCacheManager.MBEAN_SERVER.registerMBean(statBean, objectName);
                }
            }
            catch (final MalformedObjectNameException e) {
                throw new CacheException(e);
            }
            catch (final InstanceAlreadyExistsException e2) {
                throw new CacheException(e2);
            }
            catch (final MBeanRegistrationException e3) {
                throw new CacheException(e3);
            }
            catch (final NotCompliantMBeanException e4) {
                throw new CacheException(e4);
            }
        }
        else {
            this.unregisterManagementBean(cache);
        }
        cache.getConfiguration(JCacheConfiguration.class).setManagementEnabled(enabled);
    }
    
    private ObjectName queryNames(final String baseName, final Cache<?, ?> cache) throws MalformedObjectNameException {
        final String name = this.getName(baseName, cache);
        return new ObjectName(name);
    }
    
    private void unregisterManagementBean(final Cache<?, ?> cache) {
        final JCacheManagementMXBean statBean = this.managementBeans.remove(cache);
        if (statBean != null) {
            try {
                final ObjectName name = this.queryNames("Configuration", cache);
                for (final ObjectName objectName : JCacheManager.MBEAN_SERVER.queryNames(name, null)) {
                    JCacheManager.MBEAN_SERVER.unregisterMBean(objectName);
                }
            }
            catch (final MalformedObjectNameException e) {
                throw new CacheException(e);
            }
            catch (final MBeanRegistrationException e2) {
                throw new CacheException(e2);
            }
            catch (final InstanceNotFoundException e3) {
                throw new CacheException(e3);
            }
        }
    }
    
    public JCacheStatisticsMXBean getStatBean(final JCache<?, ?> cache) {
        final JCacheStatisticsMXBean bean = this.statBeans.get(cache);
        if (bean != null) {
            return bean;
        }
        return JCacheManager.EMPTY_INSTANCE;
    }
    
    private String getName(final String name, final Cache<?, ?> cache) {
        return "ru.elementcraft.commons.__libraries__.javax.cache:type=Cache" + name + ",CacheManager=" + this.getURI().toString().replaceAll(",|:|=|\n", ".") + ",Cache=" + cache.getName().replaceAll(",|:|=|\n", ".");
    }
    
    @Override
    public void enableStatistics(final String cacheName, final boolean enabled) {
        this.checkNotClosed();
        if (cacheName == null) {
            throw new NullPointerException();
        }
        final Cache<?, ?> cache = this.caches.get(cacheName);
        if (cache == null) {
            throw new NullPointerException();
        }
        if (enabled) {
            JCacheStatisticsMXBean statBean = this.statBeans.get(cache);
            if (statBean == null) {
                statBean = new JCacheStatisticsMXBean();
                final JCacheStatisticsMXBean oldBean = this.statBeans.putIfAbsent(cache, statBean);
                if (oldBean != null) {
                    statBean = oldBean;
                }
            }
            try {
                final ObjectName objectName = this.queryNames("Statistics", cache);
                if (!JCacheManager.MBEAN_SERVER.isRegistered(objectName)) {
                    JCacheManager.MBEAN_SERVER.registerMBean(statBean, objectName);
                }
            }
            catch (final MalformedObjectNameException e) {
                throw new CacheException(e);
            }
            catch (final InstanceAlreadyExistsException e2) {
                throw new CacheException(e2);
            }
            catch (final MBeanRegistrationException e3) {
                throw new CacheException(e3);
            }
            catch (final NotCompliantMBeanException e4) {
                throw new CacheException(e4);
            }
        }
        else {
            this.unregisterStatisticsBean(cache);
        }
        cache.getConfiguration(JCacheConfiguration.class).setStatisticsEnabled(enabled);
    }
    
    private void unregisterStatisticsBean(final Cache<?, ?> cache) {
        final JCacheStatisticsMXBean statBean = this.statBeans.remove(cache);
        if (statBean != null) {
            try {
                final ObjectName name = this.queryNames("Statistics", cache);
                for (final ObjectName objectName : JCacheManager.MBEAN_SERVER.queryNames(name, null)) {
                    JCacheManager.MBEAN_SERVER.unregisterMBean(objectName);
                }
            }
            catch (final MalformedObjectNameException e) {
                throw new CacheException(e);
            }
            catch (final MBeanRegistrationException e2) {
                throw new CacheException(e2);
            }
            catch (final InstanceNotFoundException e3) {
                throw new CacheException(e3);
            }
        }
    }
    
    @Override
    public void close() {
        if (this.closed.compareAndSet(false, true)) {
            if (this.cacheProvider != null) {
                this.cacheProvider.close(this.uri, this.classLoader);
            }
            for (final Cache<?, ?> cache : this.caches.values()) {
                try {
                    cache.close();
                }
                catch (final Exception ex) {}
            }
            if (this.redisson != null) {
                this.redisson.shutdown();
            }
        }
    }
    
    @Override
    public boolean isClosed() {
        return this.closed.get();
    }
    
    @Override
    public <T> T unwrap(final Class<T> clazz) {
        if (clazz.isAssignableFrom(this.getClass())) {
            return clazz.cast(this);
        }
        throw new IllegalArgumentException();
    }
    
    static {
        EMPTY_INSTANCE = new EmptyStatisticsMXBean();
        MBEAN_SERVER = ManagementFactory.getPlatformMBeanServer();
    }
}
