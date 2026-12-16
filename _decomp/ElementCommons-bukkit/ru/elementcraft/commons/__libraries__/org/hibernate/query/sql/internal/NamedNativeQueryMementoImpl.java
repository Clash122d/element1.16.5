// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sql.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.named.NamedQueryMemento;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sql.spi.NativeQueryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryEngine;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.FlushMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.CacheMode;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sql.spi.NamedNativeQueryMemento;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.named.AbstractNamedQueryMemento;

public class NamedNativeQueryMementoImpl extends AbstractNamedQueryMemento implements NamedNativeQueryMemento
{
    private final String sqlString;
    private final String originalSqlString;
    private final String resultSetMappingName;
    private final Class<?> resultSetMappingClass;
    private final Set<String> querySpaces;
    private final Integer firstResult;
    private final Integer maxResults;
    
    public NamedNativeQueryMementoImpl(final String name, final Class<?> resultClass, final String sqlString, final String originalSqlString, final String resultSetMappingName, final Class<?> resultSetMappingClass, final Set<String> querySpaces, final Boolean cacheable, final String cacheRegion, final CacheMode cacheMode, final FlushMode flushMode, final Boolean readOnly, final Integer timeout, final Integer fetchSize, final String comment, final Integer firstResult, final Integer maxResults, final Map<String, Object> hints) {
        super(name, resultClass, cacheable, cacheRegion, cacheMode, flushMode, readOnly, timeout, fetchSize, comment, hints);
        this.sqlString = sqlString;
        this.originalSqlString = originalSqlString;
        this.resultSetMappingName = ((resultSetMappingName == null || resultSetMappingName.isEmpty()) ? null : resultSetMappingName);
        this.resultSetMappingClass = resultSetMappingClass;
        this.querySpaces = querySpaces;
        this.firstResult = firstResult;
        this.maxResults = maxResults;
    }
    
    public String getResultSetMappingName() {
        return this.resultSetMappingName;
    }
    
    public Class<?> getResultSetMappingClass() {
        return this.resultSetMappingClass;
    }
    
    @Override
    public Set<String> getQuerySpaces() {
        return this.querySpaces;
    }
    
    @Override
    public String getSqlString() {
        return this.sqlString;
    }
    
    @Override
    public String getOriginalSqlString() {
        return this.originalSqlString;
    }
    
    @Override
    public String getResultMappingName() {
        return this.resultSetMappingName;
    }
    
    @Override
    public Class<?> getResultMappingClass() {
        return this.resultSetMappingClass;
    }
    
    @Override
    public Integer getFirstResult() {
        return this.firstResult;
    }
    
    @Override
    public Integer getMaxResults() {
        return this.maxResults;
    }
    
    @Override
    public NamedNativeQueryMemento makeCopy(final String name) {
        return new NamedNativeQueryMementoImpl(name, this.getResultType(), this.sqlString, this.originalSqlString, this.resultSetMappingName, this.resultSetMappingClass, this.querySpaces, this.getCacheable(), this.getCacheRegion(), this.getCacheMode(), this.getFlushMode(), this.getReadOnly(), this.getTimeout(), this.getFetchSize(), this.getComment(), this.getFirstResult(), this.getMaxResults(), this.getHints());
    }
    
    @Override
    public void validate(final QueryEngine queryEngine) {
    }
    
    @Override
    public <T> NativeQueryImplementor<T> toQuery(final SharedSessionContractImplementor session) {
        return new NativeQueryImpl<T>(this, (Class<T>)this.getResultType(), session);
    }
    
    @Override
    public <T> NativeQueryImplementor<T> toQuery(final SharedSessionContractImplementor session, final Class<T> resultType) {
        return new NativeQueryImpl<T>(this, resultType, session);
    }
    
    @Override
    public <T> NativeQueryImplementor<T> toQuery(final SharedSessionContractImplementor session, final String resultSetMappingName) {
        return new NativeQueryImpl<T>(this, resultSetMappingName, session);
    }
}
