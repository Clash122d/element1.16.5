// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.named.NamedQueryMemento;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.internal.NamedHqlQueryMementoImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.spi.NamedSqmQueryMemento;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.FlushMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.CacheMode;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.query.NamedHqlQueryDefinition;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.AbstractNamedQueryDefinition;

public class NamedHqlQueryDefinitionImpl extends AbstractNamedQueryDefinition implements NamedHqlQueryDefinition
{
    private final String hqlString;
    private final Integer firstResult;
    private final Integer maxResults;
    private final Map<String, String> parameterTypes;
    
    public NamedHqlQueryDefinitionImpl(final String name, final String hqlString, final Integer firstResult, final Integer maxResults, final Boolean cacheable, final String cacheRegion, final CacheMode cacheMode, final FlushMode flushMode, final Boolean readOnly, final LockOptions lockOptions, final Integer timeout, final Integer fetchSize, final String comment, final Map<String, String> parameterTypes, final Map<String, Object> hints) {
        super(name, cacheable, cacheRegion, cacheMode, flushMode, readOnly, lockOptions, timeout, fetchSize, comment, hints);
        this.hqlString = hqlString;
        this.firstResult = firstResult;
        this.maxResults = maxResults;
        this.parameterTypes = parameterTypes;
    }
    
    @Override
    public String getHqlString() {
        return this.hqlString;
    }
    
    @Override
    public NamedSqmQueryMemento resolve(final SessionFactoryImplementor factory) {
        return new NamedHqlQueryMementoImpl(this.getRegistrationName(), null, this.hqlString, this.firstResult, this.maxResults, this.getCacheable(), this.getCacheRegion(), this.getCacheMode(), this.getFlushMode(), this.getReadOnly(), this.getLockOptions(), this.getTimeout(), this.getFetchSize(), this.getComment(), this.parameterTypes, this.getHints());
    }
}
