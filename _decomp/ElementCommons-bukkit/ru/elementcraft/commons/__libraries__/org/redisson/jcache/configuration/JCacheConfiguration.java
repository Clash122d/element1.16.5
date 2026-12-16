// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.jcache.configuration;

import ru.elementcraft.commons.__libraries__.javax.cache.integration.CacheWriter;
import ru.elementcraft.commons.__libraries__.javax.cache.integration.CacheLoader;
import ru.elementcraft.commons.__libraries__.javax.cache.configuration.Factory;
import ru.elementcraft.commons.__libraries__.javax.cache.configuration.CacheEntryListenerConfiguration;
import ru.elementcraft.commons.__libraries__.javax.cache.configuration.Configuration;
import ru.elementcraft.commons.__libraries__.javax.cache.configuration.MutableConfiguration;
import ru.elementcraft.commons.__libraries__.javax.cache.expiry.ExpiryPolicy;
import ru.elementcraft.commons.__libraries__.javax.cache.configuration.CompleteConfiguration;

public class JCacheConfiguration<K, V> implements CompleteConfiguration<K, V>
{
    private static final long serialVersionUID = -7861479608049089078L;
    private final ExpiryPolicy expiryPolicy;
    private final MutableConfiguration<K, V> delegate;
    
    public JCacheConfiguration(Configuration<K, V> configuration) {
        if (configuration != null) {
            if (configuration instanceof RedissonConfiguration) {
                configuration = ((RedissonConfiguration)configuration).getJcacheConfig();
            }
            if (configuration instanceof CompleteConfiguration) {
                this.delegate = new MutableConfiguration<K, V>((CompleteConfiguration)configuration);
            }
            else {
                (this.delegate = new MutableConfiguration<K, V>()).setStoreByValue(configuration.isStoreByValue());
                this.delegate.setTypes(configuration.getKeyType(), configuration.getValueType());
            }
        }
        else {
            this.delegate = new MutableConfiguration<K, V>();
        }
        this.expiryPolicy = this.delegate.getExpiryPolicyFactory().create();
    }
    
    @Override
    public Class<K> getKeyType() {
        if (this.delegate.getKeyType() == null) {
            return (Class<K>)Object.class;
        }
        return this.delegate.getKeyType();
    }
    
    @Override
    public Class<V> getValueType() {
        if (this.delegate.getValueType() == null) {
            return (Class<V>)Object.class;
        }
        return this.delegate.getValueType();
    }
    
    @Override
    public boolean isStoreByValue() {
        return this.delegate.isStoreByValue();
    }
    
    @Override
    public boolean isReadThrough() {
        return this.delegate.isReadThrough();
    }
    
    @Override
    public boolean isWriteThrough() {
        return this.delegate.isWriteThrough();
    }
    
    @Override
    public boolean isStatisticsEnabled() {
        return this.delegate.isStatisticsEnabled();
    }
    
    public void setStatisticsEnabled(final boolean enabled) {
        this.delegate.setStatisticsEnabled(enabled);
    }
    
    public void setManagementEnabled(final boolean enabled) {
        this.delegate.setManagementEnabled(enabled);
    }
    
    @Override
    public boolean isManagementEnabled() {
        return this.delegate.isManagementEnabled();
    }
    
    @Override
    public Iterable<CacheEntryListenerConfiguration<K, V>> getCacheEntryListenerConfigurations() {
        return this.delegate.getCacheEntryListenerConfigurations();
    }
    
    public void addCacheEntryListenerConfiguration(final CacheEntryListenerConfiguration<K, V> cacheEntryListenerConfiguration) {
        this.delegate.addCacheEntryListenerConfiguration(cacheEntryListenerConfiguration);
    }
    
    public void removeCacheEntryListenerConfiguration(final CacheEntryListenerConfiguration<K, V> cacheEntryListenerConfiguration) {
        this.delegate.removeCacheEntryListenerConfiguration(cacheEntryListenerConfiguration);
    }
    
    @Override
    public Factory<CacheLoader<K, V>> getCacheLoaderFactory() {
        return this.delegate.getCacheLoaderFactory();
    }
    
    @Override
    public Factory<CacheWriter<? super K, ? super V>> getCacheWriterFactory() {
        return this.delegate.getCacheWriterFactory();
    }
    
    @Override
    public Factory<ExpiryPolicy> getExpiryPolicyFactory() {
        return this.delegate.getExpiryPolicyFactory();
    }
    
    public ExpiryPolicy getExpiryPolicy() {
        return this.expiryPolicy;
    }
}
