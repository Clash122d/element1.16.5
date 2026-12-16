// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi;

import java.util.Set;
import java.util.HashMap;
import java.util.Collections;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.spi.ManagedBean;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import java.util.Map;
import java.io.Serializable;

public class FilterDefinition implements Serializable
{
    private final String filterName;
    private final String defaultFilterCondition;
    private final Map<String, JdbcMapping> explicitParamJaMappings;
    private final Map<String, ManagedBean<? extends Supplier<?>>> parameterResolverMap;
    private final boolean autoEnabled;
    private final boolean applyToLoadByKey;
    
    public FilterDefinition(final String name, final String defaultCondition, final Map<String, JdbcMapping> explicitParamJaMappings) {
        this(name, defaultCondition, explicitParamJaMappings, Collections.emptyMap(), false, false);
    }
    
    public FilterDefinition(final String name, final String defaultCondition, final Map<String, JdbcMapping> explicitParamJaMappings, final Map<String, ManagedBean<? extends Supplier<?>>> parameterResolverMap, final boolean autoEnabled, final boolean applyToLoadByKey) {
        this.explicitParamJaMappings = new HashMap<String, JdbcMapping>();
        this.parameterResolverMap = new HashMap<String, ManagedBean<? extends Supplier<?>>>();
        this.filterName = name;
        this.defaultFilterCondition = defaultCondition;
        if (explicitParamJaMappings != null) {
            this.explicitParamJaMappings.putAll(explicitParamJaMappings);
        }
        if (parameterResolverMap != null) {
            this.parameterResolverMap.putAll(parameterResolverMap);
        }
        this.autoEnabled = autoEnabled;
        this.applyToLoadByKey = applyToLoadByKey;
    }
    
    public String getFilterName() {
        return this.filterName;
    }
    
    public Set<String> getParameterNames() {
        final Set<String> keys = this.explicitParamJaMappings.keySet();
        return keys;
    }
    
    public JdbcMapping getParameterJdbcMapping(final String parameterName) {
        return this.explicitParamJaMappings.get(parameterName);
    }
    
    public Supplier<?> getParameterResolver(final String parameterName) {
        final ManagedBean<? extends Supplier<?>> resolver = this.parameterResolverMap.get(parameterName);
        return (resolver == null) ? null : ((Supplier)resolver.getBeanInstance());
    }
    
    public String getDefaultFilterCondition() {
        return this.defaultFilterCondition;
    }
    
    public boolean isAppliedToLoadByKey() {
        return this.applyToLoadByKey;
    }
    
    public Object processArgument(final Object value) {
        return value;
    }
    
    public boolean isAutoEnabled() {
        return this.autoEnabled;
    }
}
