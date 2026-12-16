// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.query;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.internal.NamedNativeQueryDefinitionImpl;
import java.util.Map;
import java.util.Set;

public class NamedNativeQueryDefinitionBuilder extends AbstractNamedQueryBuilder<NamedNativeQueryDefinitionBuilder>
{
    private String sqlString;
    private String resultSetMappingName;
    private String resultSetMappingClassName;
    private Set<String> querySpaces;
    private Map<String, String> parameterTypes;
    private Integer firstResult;
    private Integer maxResults;
    
    public NamedNativeQueryDefinitionBuilder(final String name) {
        super(name);
    }
    
    public NamedNativeQueryDefinitionBuilder setSqlString(final String sqlString) {
        this.sqlString = sqlString;
        return this.getThis();
    }
    
    public NamedNativeQueryDefinitionBuilder setFirstResult(final Integer firstResult) {
        this.firstResult = firstResult;
        return this.getThis();
    }
    
    public NamedNativeQueryDefinitionBuilder setMaxResults(final Integer maxResults) {
        this.maxResults = maxResults;
        return this.getThis();
    }
    
    public NamedNativeQueryDefinition build() {
        return new NamedNativeQueryDefinitionImpl(this.getName(), this.sqlString, this.resultSetMappingName, this.resultSetMappingClassName, this.getQuerySpaces(), this.getCacheable(), this.getCacheRegion(), this.getCacheMode(), this.getFlushMode(), this.getReadOnly(), this.getTimeout(), this.getFetchSize(), this.getComment(), this.firstResult, this.maxResults, this.getHints());
    }
    
    @Override
    protected NamedNativeQueryDefinitionBuilder getThis() {
        return this;
    }
    
    public String getSqlString() {
        return this.sqlString;
    }
    
    public Set<String> getQuerySpaces() {
        return this.querySpaces;
    }
    
    public Map<String, String> getParameterTypes() {
        return (this.parameterTypes == null) ? Collections.emptyMap() : this.parameterTypes;
    }
    
    public String getResultSetMappingName() {
        return this.resultSetMappingName;
    }
    
    public String getResultSetMappingClassName() {
        return this.resultSetMappingClassName;
    }
    
    public NamedNativeQueryDefinitionBuilder addSynchronizedQuerySpace(final String space) {
        if (this.querySpaces == null) {
            this.querySpaces = new HashSet<String>();
        }
        this.querySpaces.add(space);
        return this.getThis();
    }
    
    public NamedNativeQueryDefinitionBuilder setQuerySpaces(final Set<String> spaces) {
        this.querySpaces = spaces;
        return this;
    }
    
    public NamedNativeQueryDefinitionBuilder setResultSetMappingName(final String resultSetMappingName) {
        this.resultSetMappingName = resultSetMappingName;
        return this;
    }
    
    public NamedNativeQueryDefinitionBuilder setResultSetMappingClassName(final String resultSetMappingClassName) {
        this.resultSetMappingClassName = resultSetMappingClassName;
        return this;
    }
    
    public void addParameterTypeHint(final String name, final String type) {
        if (this.parameterTypes == null) {
            this.parameterTypes = new HashMap<String, String>();
        }
        this.parameterTypes.put(name, type);
    }
}
