// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sql.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sql.internal.NamedNativeQueryMementoImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoaderService;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.named.AbstractNamedQueryMemento;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.named.NamedQueryMemento;

public interface NamedNativeQueryMemento extends NamedQueryMemento
{
    String getSqlString();
    
    default String getOriginalSqlString() {
        return this.getSqlString();
    }
    
    Set<String> getQuerySpaces();
    
    String getResultMappingName();
    
    Class<?> getResultMappingClass();
    
    Class<?> getResultType();
    
    Integer getFirstResult();
    
    Integer getMaxResults();
    
     <T> NativeQueryImplementor<T> toQuery(final SharedSessionContractImplementor p0);
    
     <T> NativeQueryImplementor<T> toQuery(final SharedSessionContractImplementor p0, final Class<T> p1);
    
     <T> NativeQueryImplementor<T> toQuery(final SharedSessionContractImplementor p0, final String p1);
    
    NamedNativeQueryMemento makeCopy(final String p0);
    
    public static class Builder extends AbstractNamedQueryMemento.AbstractBuilder<Builder>
    {
        protected String queryString;
        protected Integer firstResult;
        protected Integer maxResults;
        protected Set<String> querySpaces;
        protected String resultSetMappingName;
        protected String resultSetMappingClassName;
        
        public Builder(final String name) {
            super(name);
        }
        
        @Override
        protected Builder getThis() {
            return this;
        }
        
        public Builder setQuery(final String queryString) {
            this.queryString = queryString;
            return this;
        }
        
        public Builder setCacheable(final boolean cacheable) {
            this.cacheable = cacheable;
            return this;
        }
        
        public Builder setFirstResult(final Integer firstResult) {
            this.firstResult = firstResult;
            return this;
        }
        
        public Builder setMaxResults(final Integer maxResults) {
            this.maxResults = maxResults;
            return this;
        }
        
        public void setQuerySpaces(final Set<String> querySpaces) {
            this.querySpaces = querySpaces;
        }
        
        public void setResultSetMappingName(final String resultSetMappingName) {
            this.resultSetMappingName = resultSetMappingName;
        }
        
        public void setResultSetMappingClassName(final String resultSetMappingClassName) {
            this.resultSetMappingClassName = resultSetMappingClassName;
        }
        
        public NamedNativeQueryMemento build(final SessionFactoryImplementor sessionFactory) {
            return new NamedNativeQueryMementoImpl(this.name, null, this.queryString, this.queryString, this.resultSetMappingName, sessionFactory.getServiceRegistry().requireService(ClassLoaderService.class).classForName(this.resultSetMappingClassName), this.querySpaces, this.cacheable, this.cacheRegion, this.cacheMode, this.flushMode, this.readOnly, this.timeout, this.fetchSize, this.comment, this.firstResult, this.maxResults, this.hints);
        }
    }
}
