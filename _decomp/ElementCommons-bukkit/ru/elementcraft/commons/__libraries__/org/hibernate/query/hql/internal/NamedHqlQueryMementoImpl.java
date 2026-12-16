// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.named.NamedQueryMemento;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal.QuerySqmImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal.SqmSelectionQueryImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmSelectionQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SqmQueryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryEngine;
import ru.elementcraft.commons.__libraries__.org.hibernate.FlushMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.CacheMode;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockOptions;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.spi.NamedSqmQueryMemento;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.named.AbstractNamedQueryMemento;

public class NamedHqlQueryMementoImpl extends AbstractNamedQueryMemento implements NamedSqmQueryMemento, Serializable
{
    private final String hqlString;
    private final Integer firstResult;
    private final Integer maxResults;
    private final LockOptions lockOptions;
    private final Map<String, String> parameterTypes;
    
    public NamedHqlQueryMementoImpl(final String name, final Class<?> resultType, final String hqlString, final Integer firstResult, final Integer maxResults, final Boolean cacheable, final String cacheRegion, final CacheMode cacheMode, final FlushMode flushMode, final Boolean readOnly, final LockOptions lockOptions, final Integer timeout, final Integer fetchSize, final String comment, final Map<String, String> parameterTypes, final Map<String, Object> hints) {
        super(name, resultType, cacheable, cacheRegion, cacheMode, flushMode, readOnly, timeout, fetchSize, comment, hints);
        this.hqlString = hqlString;
        this.firstResult = firstResult;
        this.maxResults = maxResults;
        this.lockOptions = lockOptions;
        this.parameterTypes = parameterTypes;
    }
    
    @Override
    public String getHqlString() {
        return this.hqlString;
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
    public LockOptions getLockOptions() {
        return this.lockOptions;
    }
    
    @Override
    public Map<String, String> getParameterTypes() {
        return this.parameterTypes;
    }
    
    @Override
    public NamedSqmQueryMemento makeCopy(final String name) {
        return new NamedHqlQueryMementoImpl(name, this.getResultType(), this.hqlString, this.firstResult, this.maxResults, this.getCacheable(), this.getCacheRegion(), this.getCacheMode(), this.getFlushMode(), this.getReadOnly(), this.lockOptions, this.getTimeout(), this.getFetchSize(), this.getComment(), this.parameterTypes, this.getHints());
    }
    
    @Override
    public void validate(final QueryEngine queryEngine) {
        queryEngine.getHqlTranslator().translate(this.hqlString, (Class<Object>)null);
    }
    
    @Override
    public <T> SqmQueryImplementor<T> toQuery(final SharedSessionContractImplementor session) {
        return this.toQuery(session, (Class<T>)null);
    }
    
    @Override
    public <T> SqmSelectionQuery<T> toSelectionQuery(final Class<T> resultType, final SharedSessionContractImplementor session) {
        return new SqmSelectionQueryImpl<T>(this, resultType, session);
    }
    
    @Override
    public SqmStatement<?> getSqmStatement() {
        return null;
    }
    
    @Override
    public <T> SqmQueryImplementor<T> toQuery(final SharedSessionContractImplementor session, final Class<T> resultType) {
        return new QuerySqmImpl<T>(this, resultType, session);
    }
}
