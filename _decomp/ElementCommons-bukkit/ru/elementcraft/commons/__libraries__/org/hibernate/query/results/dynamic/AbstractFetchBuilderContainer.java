// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.results.dynamic;

import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.ArrayHelper;
import java.util.Objects;
import java.util.Iterator;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.FetchBuilder;
import java.util.Map;

public abstract class AbstractFetchBuilderContainer<T extends AbstractFetchBuilderContainer<T>> implements DynamicFetchBuilderContainer
{
    private Map<String, FetchBuilder> fetchBuilderMap;
    
    protected AbstractFetchBuilderContainer() {
    }
    
    protected AbstractFetchBuilderContainer(final AbstractFetchBuilderContainer<T> original) {
        if (original.fetchBuilderMap != null) {
            final Map<String, FetchBuilder> fetchBuilderMap = new HashMap<String, FetchBuilder>(original.fetchBuilderMap.size());
            for (final Map.Entry<String, FetchBuilder> entry : original.fetchBuilderMap.entrySet()) {
                FetchBuilder fetchBuilder;
                if (entry.getValue() instanceof DynamicFetchBuilderStandard) {
                    fetchBuilder = entry.getValue().cacheKeyInstance(this);
                }
                else {
                    fetchBuilder = entry.getValue().cacheKeyInstance();
                }
                fetchBuilderMap.put(entry.getKey(), fetchBuilder);
            }
            this.fetchBuilderMap = fetchBuilderMap;
        }
    }
    
    protected abstract String getPropertyBase();
    
    @Override
    public FetchBuilder findFetchBuilder(final String fetchableName) {
        return (this.fetchBuilderMap == null) ? null : this.fetchBuilderMap.get(fetchableName);
    }
    
    @Override
    public T addProperty(final String propertyName, final String columnAlias) {
        final DynamicFetchBuilder fetchBuilder = this.addProperty(propertyName);
        fetchBuilder.addColumnAlias(columnAlias);
        return (T)this;
    }
    
    @Override
    public T addProperty(final String propertyName, final String... columnAliases) {
        final DynamicFetchBuilder addProperty;
        final DynamicFetchBuilder fetchBuilder = addProperty = this.addProperty(propertyName);
        Objects.requireNonNull(addProperty);
        ArrayHelper.forEach(columnAliases, addProperty::addColumnAlias);
        return (T)this;
    }
    
    @Override
    public DynamicFetchBuilder addProperty(final String propertyName) {
        if (this.fetchBuilderMap == null) {
            this.fetchBuilderMap = new HashMap<String, FetchBuilder>();
        }
        else {
            final FetchBuilder existing = this.fetchBuilderMap.get(propertyName);
            if (existing != null) {
                throw new IllegalArgumentException(String.format(Locale.ROOT, "Fetch was already defined for %s.%s : %s", this.getPropertyBase(), propertyName, existing));
            }
        }
        final DynamicFetchBuilderStandard fetchBuilder = new DynamicFetchBuilderStandard(propertyName);
        this.fetchBuilderMap.put(propertyName, fetchBuilder);
        return fetchBuilder;
    }
    
    @Override
    public void addFetchBuilder(final String propertyName, final FetchBuilder fetchBuilder) {
        if (this.fetchBuilderMap == null) {
            this.fetchBuilderMap = new HashMap<String, FetchBuilder>();
        }
        this.fetchBuilderMap.put(propertyName, fetchBuilder);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final AbstractFetchBuilderContainer<?> that = (AbstractFetchBuilderContainer<?>)o;
        return Objects.equals(this.fetchBuilderMap, that.fetchBuilderMap);
    }
    
    @Override
    public int hashCode() {
        return (this.fetchBuilderMap != null) ? this.fetchBuilderMap.hashCode() : 0;
    }
}
