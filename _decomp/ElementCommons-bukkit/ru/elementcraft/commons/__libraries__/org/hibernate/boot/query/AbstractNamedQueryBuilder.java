// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.query;

import java.util.HashMap;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.FlushMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.CacheMode;

public abstract class AbstractNamedQueryBuilder<T extends AbstractNamedQueryBuilder<T>>
{
    private final String name;
    private Boolean cacheable;
    private String cacheRegion;
    private CacheMode cacheMode;
    private FlushMode flushMode;
    private Boolean readOnly;
    private LockOptions lockOptions;
    private Integer timeout;
    private Integer fetchSize;
    private String comment;
    private Map<String, Object> hints;
    
    public AbstractNamedQueryBuilder(final String name) {
        this.name = name;
    }
    
    public String getName() {
        return this.name;
    }
    
    protected abstract T getThis();
    
    public T setCacheable(final Boolean cacheable) {
        this.cacheable = cacheable;
        return this.getThis();
    }
    
    public T setCacheRegion(final String cacheRegion) {
        this.cacheRegion = cacheRegion;
        return this.getThis();
    }
    
    public T setCacheMode(final CacheMode cacheMode) {
        this.cacheMode = cacheMode;
        return this.getThis();
    }
    
    public T setLockOptions(final LockOptions lockOptions) {
        this.lockOptions = lockOptions;
        return this.getThis();
    }
    
    public T setTimeout(final Integer timeout) {
        this.timeout = timeout;
        return this.getThis();
    }
    
    public T setFlushMode(final FlushMode flushMode) {
        this.flushMode = flushMode;
        return this.getThis();
    }
    
    public T setReadOnly(final Boolean readOnly) {
        this.readOnly = readOnly;
        return this.getThis();
    }
    
    public T setFetchSize(final Integer fetchSize) {
        this.fetchSize = fetchSize;
        return this.getThis();
    }
    
    public T setComment(final String comment) {
        this.comment = comment;
        return this.getThis();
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
    
    public void addHint(final String name, final Object value) {
        if (this.hints == null) {
            this.hints = new HashMap<String, Object>();
        }
        this.hints.put(name, value);
    }
    
    public T addHints(final Map<String, Object> hintsMap) {
        if (this.hints == null) {
            this.hints = new HashMap<String, Object>();
        }
        this.hints.putAll(hintsMap);
        return this.getThis();
    }
    
    public Map<String, Object> getHints() {
        return this.hints;
    }
}
