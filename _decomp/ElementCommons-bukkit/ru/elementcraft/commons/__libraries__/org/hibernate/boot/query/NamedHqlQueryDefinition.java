// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.query;

import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.internal.NamedHqlQueryDefinitionImpl;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.named.NamedQueryMemento;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.spi.NamedSqmQueryMemento;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;

public interface NamedHqlQueryDefinition extends NamedQueryDefinition
{
    String getHqlString();
    
    NamedSqmQueryMemento resolve(final SessionFactoryImplementor p0);
    
    public static class Builder extends AbstractNamedQueryBuilder<Builder>
    {
        private String hqlString;
        private Integer firstResult;
        private Integer maxResults;
        private Map<String, String> parameterTypes;
        
        public Builder(final String name) {
            super(name);
        }
        
        @Override
        protected Builder getThis() {
            return this;
        }
        
        public String getHqlString() {
            return this.hqlString;
        }
        
        public Builder setHqlString(final String hqlString) {
            this.hqlString = hqlString;
            return this;
        }
        
        public Builder setFirstResult(final Integer firstResult) {
            this.firstResult = firstResult;
            return this.getThis();
        }
        
        public Builder setMaxResults(final Integer maxResults) {
            this.maxResults = maxResults;
            return this.getThis();
        }
        
        public NamedHqlQueryDefinitionImpl build() {
            return new NamedHqlQueryDefinitionImpl(this.getName(), this.hqlString, this.firstResult, this.maxResults, this.getCacheable(), this.getCacheRegion(), this.getCacheMode(), this.getFlushMode(), this.getReadOnly(), this.getLockOptions(), this.getTimeout(), this.getFetchSize(), this.getComment(), this.parameterTypes, this.getHints());
        }
        
        public void addParameterTypeHint(final String name, final String type) {
            if (this.parameterTypes == null) {
                this.parameterTypes = new HashMap<String, String>();
            }
            this.parameterTypes.put(name, type);
        }
    }
}
