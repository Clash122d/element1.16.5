// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi;

import java.util.HashMap;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.FlushMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.CacheMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.query.NamedQueryDefinition;

public abstract class AbstractNamedQueryDefinition implements NamedQueryDefinition
{
    private final String name;
    private final Boolean cacheable;
    private final String cacheRegion;
    private final CacheMode cacheMode;
    private final FlushMode flushMode;
    private final Boolean readOnly;
    private final LockOptions lockOptions;
    private final Integer timeout;
    private final Integer fetchSize;
    private final String comment;
    private final Map<String, Object> hints;
    
    public AbstractNamedQueryDefinition(final String name, final Boolean cacheable, final String cacheRegion, final CacheMode cacheMode, final FlushMode flushMode, final Boolean readOnly, final LockOptions lockOptions, final Integer timeout, final Integer fetchSize, final String comment, final Map<String, Object> hints) {
        this.name = name;
        this.cacheable = cacheable;
        this.cacheRegion = cacheRegion;
        this.cacheMode = cacheMode;
        this.flushMode = flushMode;
        this.readOnly = readOnly;
        this.lockOptions = lockOptions;
        this.timeout = timeout;
        this.fetchSize = fetchSize;
        this.comment = comment;
        this.hints = ((hints == null) ? new HashMap<String, Object>() : new HashMap<String, Object>(hints));
    }
    
    @Override
    public String getRegistrationName() {
        return this.name;
    }
    
    public Boolean getCacheable() {
        return this.cacheable;
    }
    
    public String getCacheRegion() {
        return this.cacheRegion;
    }
    
    public CacheMode getCacheMode() {
        return this.cacheMode;
    }
    
    public FlushMode getFlushMode() {
        return this.flushMode;
    }
    
    public Boolean getReadOnly() {
        return this.readOnly;
    }
    
    public LockOptions getLockOptions() {
        return this.lockOptions;
    }
    
    public Integer getTimeout() {
        return this.timeout;
    }
    
    public Integer getFetchSize() {
        return this.fetchSize;
    }
    
    public String getComment() {
        return this.comment;
    }
    
    public Map<String, Object> getHints() {
        return this.hints;
    }
}
