// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.named.NamedQueryMemento;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sql.internal.NamedNativeQueryMementoImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoaderService;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sql.spi.NamedNativeQueryMemento;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockOptions;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.FlushMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.CacheMode;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.query.NamedNativeQueryDefinition;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.AbstractNamedQueryDefinition;

public class NamedNativeQueryDefinitionImpl extends AbstractNamedQueryDefinition implements NamedNativeQueryDefinition
{
    private final String sqlString;
    private final String resultSetMappingName;
    private final String resultSetMappingClassName;
    private final Set<String> querySpaces;
    private final Integer firstResult;
    private final Integer maxResults;
    
    public NamedNativeQueryDefinitionImpl(final String name, final String sqlString, final String resultSetMappingName, final String resultSetMappingClassName, final Set<String> querySpaces, final Boolean cacheable, final String cacheRegion, final CacheMode cacheMode, final FlushMode flushMode, final Boolean readOnly, final Integer timeout, final Integer fetchSize, final String comment, final Integer firstResult, final Integer maxResults, final Map<String, Object> hints) {
        super(name, cacheable, cacheRegion, cacheMode, flushMode, readOnly, null, timeout, fetchSize, comment, hints);
        this.sqlString = sqlString;
        this.resultSetMappingName = resultSetMappingName;
        this.resultSetMappingClassName = resultSetMappingClassName;
        this.querySpaces = querySpaces;
        this.firstResult = firstResult;
        this.maxResults = maxResults;
    }
    
    @Override
    public String getSqlQueryString() {
        return this.sqlString;
    }
    
    @Override
    public String getResultSetMappingName() {
        return this.resultSetMappingName;
    }
    
    @Override
    public String getResultSetMappingClassName() {
        return this.resultSetMappingClassName;
    }
    
    @Override
    public NamedNativeQueryMemento resolve(final SessionFactoryImplementor factory) {
        final Class<?> resultClass = StringHelper.isNotEmpty(this.resultSetMappingClassName) ? factory.getServiceRegistry().requireService(ClassLoaderService.class).classForName(this.resultSetMappingClassName) : null;
        return new NamedNativeQueryMementoImpl(this.getRegistrationName(), resultClass, this.sqlString, this.sqlString, this.resultSetMappingName, resultClass, this.querySpaces, this.getCacheable(), this.getCacheRegion(), this.getCacheMode(), this.getFlushMode(), this.getReadOnly(), this.getTimeout(), this.getFetchSize(), this.getComment(), this.firstResult, this.maxResults, this.getHints());
    }
}
