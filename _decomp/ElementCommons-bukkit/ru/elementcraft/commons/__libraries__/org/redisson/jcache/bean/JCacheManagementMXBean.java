// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.jcache.bean;

import ru.elementcraft.commons.__libraries__.javax.cache.configuration.CompleteConfiguration;
import ru.elementcraft.commons.__libraries__.javax.cache.Cache;
import ru.elementcraft.commons.__libraries__.javax.cache.management.CacheMXBean;

public class JCacheManagementMXBean implements CacheMXBean
{
    private final Cache<?, ?> cache;
    
    public JCacheManagementMXBean(final Cache<?, ?> cache) {
        this.cache = cache;
    }
    
    @Override
    public String getKeyType() {
        return this.cache.getConfiguration(CompleteConfiguration.class).getKeyType().getName();
    }
    
    @Override
    public String getValueType() {
        return this.cache.getConfiguration(CompleteConfiguration.class).getValueType().getName();
    }
    
    @Override
    public boolean isReadThrough() {
        return this.cache.getConfiguration(CompleteConfiguration.class).isReadThrough();
    }
    
    @Override
    public boolean isWriteThrough() {
        return this.cache.getConfiguration(CompleteConfiguration.class).isWriteThrough();
    }
    
    @Override
    public boolean isStoreByValue() {
        return this.cache.getConfiguration(CompleteConfiguration.class).isStoreByValue();
    }
    
    @Override
    public boolean isStatisticsEnabled() {
        return this.cache.getConfiguration(CompleteConfiguration.class).isStatisticsEnabled();
    }
    
    @Override
    public boolean isManagementEnabled() {
        return this.cache.getConfiguration(CompleteConfiguration.class).isManagementEnabled();
    }
}
