// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.github.benmanes.caffeine.jcache.management;

import ru.elementcraft.commons.__libraries__.javax.cache.configuration.CompleteConfiguration;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.javax.cache.Cache;
import ru.elementcraft.commons.__libraries__.javax.cache.management.CacheMXBean;

public final class JCacheMXBean implements CacheMXBean
{
    private final Cache<?, ?> cache;
    
    public JCacheMXBean(final Cache<?, ?> cache) {
        this.cache = Objects.requireNonNull(cache);
    }
    
    @Override
    public String getKeyType() {
        return this.configuration().getKeyType().getName();
    }
    
    @Override
    public String getValueType() {
        return this.configuration().getValueType().getName();
    }
    
    @Override
    public boolean isReadThrough() {
        return this.configuration().isReadThrough();
    }
    
    @Override
    public boolean isWriteThrough() {
        return this.configuration().isWriteThrough();
    }
    
    @Override
    public boolean isStoreByValue() {
        return this.configuration().isStoreByValue();
    }
    
    @Override
    public boolean isStatisticsEnabled() {
        return this.configuration().isStatisticsEnabled();
    }
    
    @Override
    public boolean isManagementEnabled() {
        return this.configuration().isManagementEnabled();
    }
    
    private CompleteConfiguration<?, ?> configuration() {
        return this.cache.getConfiguration(CompleteConfiguration.class);
    }
}
