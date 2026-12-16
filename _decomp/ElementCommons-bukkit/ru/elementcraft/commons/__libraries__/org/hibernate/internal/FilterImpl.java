// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.internal;

import java.util.Iterator;
import java.util.function.Supplier;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import java.util.Collections;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import java.util.TreeMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.FilterDefinition;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.Filter;

public class FilterImpl implements Filter, Serializable
{
    public static final String MARKER = "$FILTER_PLACEHOLDER$";
    private transient FilterDefinition definition;
    private final String filterName;
    private TreeMap<String, Object> parameters;
    private final boolean autoEnabled;
    private final boolean applyToLoadByKey;
    
    void afterDeserialize(final SessionFactoryImplementor factory) {
        this.definition = factory.getFilterDefinition(this.filterName);
        this.validate();
    }
    
    public FilterImpl(final FilterDefinition configuration) {
        this.definition = configuration;
        this.filterName = this.definition.getFilterName();
        this.autoEnabled = this.definition.isAutoEnabled();
        this.applyToLoadByKey = this.definition.isAppliedToLoadByKey();
    }
    
    @Override
    public FilterDefinition getFilterDefinition() {
        return this.definition;
    }
    
    @Override
    public String getName() {
        return this.definition.getFilterName();
    }
    
    @Override
    public boolean isAutoEnabled() {
        return this.autoEnabled;
    }
    
    @Override
    public boolean isAppliedToLoadByKey() {
        return this.applyToLoadByKey;
    }
    
    public Map<String, ?> getParameters() {
        return (this.parameters == null) ? Collections.emptyMap() : Collections.unmodifiableMap((Map<? extends String, ?>)this.parameters);
    }
    
    @Override
    public Filter setParameter(final String name, final Object value) throws IllegalArgumentException {
        final Object argument = this.definition.processArgument(value);
        final JdbcMapping type = this.definition.getParameterJdbcMapping(name);
        if (type == null) {
            throw new IllegalArgumentException("Undefined filter parameter [" + name);
        }
        if (argument != null && !type.getJavaTypeDescriptor().isInstance(argument)) {
            throw new IllegalArgumentException("Incorrect type for parameter [" + name);
        }
        if (this.parameters == null) {
            this.parameters = new TreeMap<String, Object>();
        }
        this.parameters.put(name, argument);
        return this;
    }
    
    @Override
    public Filter setParameterList(final String name, final Collection<?> values) throws HibernateException {
        if (values == null) {
            throw new IllegalArgumentException("Collection must be not null");
        }
        final JdbcMapping type = this.definition.getParameterJdbcMapping(name);
        if (type == null) {
            throw new HibernateException("Undefined filter parameter [" + name);
        }
        if (!values.isEmpty()) {
            final Object element = values.iterator().next();
            if (!type.getJavaTypeDescriptor().isInstance(element)) {
                throw new HibernateException("Incorrect type for parameter [" + name);
            }
        }
        if (this.parameters == null) {
            this.parameters = new TreeMap<String, Object>();
        }
        this.parameters.put(name, values);
        return this;
    }
    
    @Override
    public Filter setParameterList(final String name, final Object[] values) throws IllegalArgumentException {
        return this.setParameterList(name, Arrays.asList(values));
    }
    
    public Object getParameter(final String name) {
        return (this.parameters == null) ? null : this.parameters.get(name);
    }
    
    public Supplier<?> getParameterResolver(final String name) {
        return this.definition.getParameterResolver(name);
    }
    
    @Override
    public void validate() throws HibernateException {
        for (final String parameterName : this.definition.getParameterNames()) {
            if (!this.hasArgument(parameterName) && !this.hasResolver(parameterName)) {
                throw new HibernateException("Filter parameter '" + this.getName() + "' has neither an argument nor a resolver");
            }
        }
    }
    
    private boolean hasResolver(final String parameterName) {
        final Supplier<?> resolver = this.getParameterResolver(parameterName);
        return resolver != null && !resolver.getClass().isInterface();
    }
    
    private boolean hasArgument(final String parameterName) {
        return this.parameters != null && this.parameters.containsKey(parameterName);
    }
}
