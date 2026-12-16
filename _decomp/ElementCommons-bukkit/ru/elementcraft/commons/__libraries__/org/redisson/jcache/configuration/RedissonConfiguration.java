// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.jcache.configuration;

import ru.elementcraft.commons.__libraries__.javax.cache.configuration.MutableConfiguration;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RedissonClient;
import ru.elementcraft.commons.__libraries__.org.redisson.config.Config;
import ru.elementcraft.commons.__libraries__.javax.cache.configuration.Configuration;

public class RedissonConfiguration<K, V> implements Configuration<K, V>
{
    private static final long serialVersionUID = 5331107577281201157L;
    private Configuration<K, V> jcacheConfig;
    private Config config;
    private RedissonClient redisson;
    
    RedissonConfiguration(final Config config, final Configuration<K, V> jcacheConfig) {
        this.config = config;
        this.jcacheConfig = jcacheConfig;
    }
    
    RedissonConfiguration(final RedissonClient redisson, final Configuration<K, V> jcacheConfig) {
        this.redisson = redisson;
        this.jcacheConfig = jcacheConfig;
    }
    
    public static <K, V> Configuration<K, V> fromInstance(final RedissonClient redisson) {
        final MutableConfiguration<K, V> config = new MutableConfiguration<K, V>();
        return fromInstance(redisson, config);
    }
    
    public static <K, V> Configuration<K, V> fromInstance(final RedissonClient redisson, final Configuration<K, V> jcacheConfig) {
        return new RedissonConfiguration<K, V>(redisson, jcacheConfig);
    }
    
    public static <K, V> Configuration<K, V> fromConfig(final Config config) {
        final MutableConfiguration<K, V> jcacheConfig = new MutableConfiguration<K, V>();
        return new RedissonConfiguration<K, V>(config, jcacheConfig);
    }
    
    public static <K, V> Configuration<K, V> fromConfig(final Config config, final Configuration<K, V> jcacheConfig) {
        return new RedissonConfiguration<K, V>(config, jcacheConfig);
    }
    
    public Configuration<K, V> getJcacheConfig() {
        return this.jcacheConfig;
    }
    
    public RedissonClient getRedisson() {
        return this.redisson;
    }
    
    public Config getConfig() {
        return this.config;
    }
    
    @Override
    public Class<K> getKeyType() {
        return (Class<K>)Object.class;
    }
    
    @Override
    public Class<V> getValueType() {
        return (Class<V>)Object.class;
    }
    
    @Override
    public boolean isStoreByValue() {
        return true;
    }
}
