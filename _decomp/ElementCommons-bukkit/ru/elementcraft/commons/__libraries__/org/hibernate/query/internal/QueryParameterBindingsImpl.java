// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.internal;

import java.util.Arrays;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaTypedExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.FilterDefinition;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.LoadQueryInfluencers;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingModelExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal.CacheHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.FilterImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.Filter;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.MutableCacheKeyBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.SharedSessionContract;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.QueryKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import java.util.function.BiConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryParameterImplementor;
import java.util.Iterator;
import java.util.Set;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.BindableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.QueryParameterException;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryParameterBinding;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.QueryParameter;
import java.util.LinkedHashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.ParameterMetadataImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryParameterBindings;

@Incubating
public class QueryParameterBindingsImpl implements QueryParameterBindings
{
    public static final QueryParameterBindings EMPTY;
    private final SessionFactoryImplementor sessionFactory;
    private final ParameterMetadataImplementor parameterMetadata;
    private final LinkedHashMap<QueryParameter<?>, QueryParameterBinding<?>> parameterBindingMap;
    private final HashMap<Object, QueryParameterBinding<?>> parameterBindingMapByNameOrPosition;
    
    public static QueryParameterBindingsImpl from(final ParameterMetadataImplementor parameterMetadata, final SessionFactoryImplementor sessionFactory) {
        if (parameterMetadata == null) {
            throw new QueryParameterException("Query parameter metadata cannot be null");
        }
        return new QueryParameterBindingsImpl(sessionFactory, parameterMetadata);
    }
    
    private QueryParameterBindingsImpl(final SessionFactoryImplementor sessionFactory, final ParameterMetadataImplementor parameterMetadata) {
        this.sessionFactory = sessionFactory;
        this.parameterMetadata = parameterMetadata;
        final Set<? extends QueryParameter<?>> queryParameters = parameterMetadata.getRegistrations();
        this.parameterBindingMap = CollectionHelper.linkedMapOfSize(queryParameters.size());
        this.parameterBindingMapByNameOrPosition = CollectionHelper.mapOfSize(queryParameters.size());
        for (final QueryParameter<?> queryParameter : queryParameters) {
            final QueryParameterBindingImpl<Object> binding = new QueryParameterBindingImpl<Object>((QueryParameter<Object>)queryParameter, sessionFactory, (BindableType<Object>)parameterMetadata.getInferredParameterType(queryParameter));
            this.parameterBindingMap.put(queryParameter, binding);
        }
        for (final Map.Entry<QueryParameter<?>, QueryParameterBinding<?>> entry : this.parameterBindingMap.entrySet()) {
            final QueryParameter<?> queryParameter2 = entry.getKey();
            if (queryParameter2.getName() != null) {
                this.parameterBindingMapByNameOrPosition.put(queryParameter2.getName(), entry.getValue());
            }
            else {
                if (queryParameter2.getPosition() == null) {
                    continue;
                }
                this.parameterBindingMapByNameOrPosition.put(queryParameter2.getPosition(), entry.getValue());
            }
        }
    }
    
    private QueryParameterBindingsImpl(final QueryParameterBindingsImpl original, final SessionFactoryImplementor sessionFactory) {
        this.sessionFactory = sessionFactory;
        this.parameterMetadata = original.parameterMetadata;
        this.parameterBindingMap = CollectionHelper.linkedMapOfSize(original.parameterBindingMap.size());
        this.parameterBindingMapByNameOrPosition = CollectionHelper.mapOfSize(original.parameterBindingMapByNameOrPosition.size());
        for (final Map.Entry<QueryParameter<?>, QueryParameterBinding<?>> entry : original.parameterBindingMap.entrySet()) {
            final QueryParameterBinding<?> binding = entry.getValue();
            this.parameterBindingMap.put(entry.getKey(), new QueryParameterBindingImpl<Object>((QueryParameter<Object>)binding.getQueryParameter(), sessionFactory, (BindableType<Object>)binding.getBindType()));
        }
        for (final Map.Entry<QueryParameter<?>, QueryParameterBinding<?>> entry : this.parameterBindingMap.entrySet()) {
            final QueryParameter<?> queryParameter = entry.getKey();
            if (queryParameter.getName() != null) {
                this.parameterBindingMapByNameOrPosition.put(queryParameter.getName(), entry.getValue());
            }
            else {
                if (queryParameter.getPosition() == null) {
                    continue;
                }
                this.parameterBindingMapByNameOrPosition.put(queryParameter.getPosition(), entry.getValue());
            }
        }
    }
    
    public QueryParameterBindingsImpl copyWithoutValues(final SessionFactoryImplementor sessionFactory) {
        return new QueryParameterBindingsImpl(this, sessionFactory);
    }
    
    @Override
    public boolean isBound(final QueryParameterImplementor<?> parameter) {
        return this.getBinding(parameter).isBound();
    }
    
    @Override
    public <P> QueryParameterBinding<P> getBinding(final QueryParameterImplementor<P> parameter) {
        final QueryParameterBinding<?> binding = this.parameterBindingMap.get(parameter);
        if (binding == null) {
            throw new IllegalArgumentException("Cannot create binding for parameter reference [" + parameter + "] - reference is not a parameter of this query");
        }
        return (QueryParameterBinding<P>)binding;
    }
    
    @Override
    public <P> QueryParameterBinding<P> getBinding(final int position) {
        final QueryParameterBinding<?> binding = this.parameterBindingMapByNameOrPosition.get(position);
        if (binding == null) {
            this.parameterMetadata.getQueryParameter(position);
        }
        return (QueryParameterBinding<P>)binding;
    }
    
    @Override
    public <P> QueryParameterBinding<P> getBinding(final String name) {
        final QueryParameterBinding<?> binding = this.parameterBindingMapByNameOrPosition.get(name);
        if (binding == null) {
            this.parameterMetadata.getQueryParameter(name);
        }
        return (QueryParameterBinding<P>)binding;
    }
    
    @Override
    public void validate() {
        for (final Map.Entry<QueryParameter<?>, QueryParameterBinding<?>> entry : this.parameterBindingMap.entrySet()) {
            if (!entry.getValue().isBound()) {
                final QueryParameter<?> queryParameter = entry.getKey();
                if (queryParameter.getName() != null) {
                    throw new QueryParameterException("No argument for named parameter ':" + queryParameter.getName());
                }
                throw new QueryParameterException("No argument for ordinal parameter '?" + queryParameter.getPosition());
            }
        }
    }
    
    @Override
    public boolean hasAnyMultiValuedBindings() {
        for (final QueryParameterBinding<?> binding : this.parameterBindingMap.values()) {
            if (binding.isMultiValued()) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public void visitBindings(final BiConsumer action) {
        this.parameterBindingMap.forEach(action);
    }
    
    @Override
    public QueryKey.ParameterBindingsMemento generateQueryKeyMemento(final SharedSessionContractImplementor session) {
        final MutableCacheKeyImpl mutableCacheKey = new MutableCacheKeyImpl(this.parameterBindingMap.size());
        final JavaType<Object> tenantIdentifierJavaType = session.getFactory().getTenantIdentifierJavaType();
        final Object tenantId = session.getTenantIdentifierValue();
        mutableCacheKey.addValue(tenantIdentifierJavaType.getMutabilityPlan().disassemble(tenantId, session));
        mutableCacheKey.addHashCode((tenantId == null) ? 0 : tenantIdentifierJavaType.extractHashCode(tenantId));
        final TypeConfiguration typeConfiguration = session.getFactory().getTypeConfiguration();
        for (final Map.Entry<QueryParameter<?>, QueryParameterBinding<?>> entry : this.parameterBindingMap.entrySet()) {
            final QueryParameter<?> queryParameter = entry.getKey();
            final QueryParameterBinding<?> binding = entry.getValue();
            assert binding.isBound() : "Found unbound query parameter while generating cache key";
            final MappingModelExpressible<?> mappingType = determineMappingType(binding, queryParameter, typeConfiguration);
            if (binding.isMultiValued()) {
                for (final Object bindValue : binding.getBindValues()) {
                    assert bindValue != null;
                    mappingType.addToCacheKey(mutableCacheKey, bindValue, session);
                }
            }
            else {
                final Object bindValue2 = binding.getBindValue();
                mappingType.addToCacheKey(mutableCacheKey, bindValue2, session);
            }
        }
        final LoadQueryInfluencers loadQueryInfluencers = session.getLoadQueryInfluencers();
        for (final Map.Entry<String, Filter> entry2 : loadQueryInfluencers.getEnabledFilters().entrySet()) {
            final FilterImpl filter = entry2.getValue();
            final FilterDefinition filterDefinition = filter.getFilterDefinition();
            for (final Map.Entry<String, ?> paramEntry : filter.getParameters().entrySet()) {
                final JdbcMapping jdbcMapping = filterDefinition.getParameterJdbcMapping(paramEntry.getKey());
                final Object paramValue = paramEntry.getValue();
                CacheHelper.addBasicValueToCacheKey(mutableCacheKey, paramValue, jdbcMapping, session);
            }
        }
        return mutableCacheKey.build();
    }
    
    private static MappingModelExpressible<?> determineMappingType(final QueryParameterBinding<?> binding, final QueryParameter<?> queryParameter, final TypeConfiguration typeConfiguration) {
        final BindableType<?> bindType = binding.getBindType();
        if (bindType != null && bindType instanceof MappingModelExpressible) {
            return (MappingModelExpressible)bindType;
        }
        final MappingModelExpressible<?> type = binding.getType();
        if (type != null) {
            return type;
        }
        if (bindType instanceof JavaTypedExpressible) {
            final JavaTypedExpressible<?> javaTypedExpressible = (JavaTypedExpressible)bindType;
            final JavaType<?> jtd = javaTypedExpressible.getExpressibleJavaType();
            if (jtd.getJavaTypeClass() != null) {
                return typeConfiguration.getBasicTypeForJavaType(jtd.getJavaTypeClass());
            }
        }
        if (binding.isMultiValued()) {
            final Iterator<?> iterator = binding.getBindValues().iterator();
            Object firstNonNullBindValue = null;
            if (iterator.hasNext()) {
                firstNonNullBindValue = iterator.next();
            }
            if (firstNonNullBindValue != null) {
                return typeConfiguration.getBasicTypeForJavaType(firstNonNullBindValue.getClass());
            }
        }
        else if (binding.getBindValue() != null) {
            return typeConfiguration.getBasicTypeForJavaType(binding.getBindValue().getClass());
        }
        if (bindType != null) {
            return typeConfiguration.getBasicTypeForJavaType(bindType.getBindableJavaType());
        }
        if (queryParameter.getName() != null) {
            throw new QueryParameterException("Could not determine mapping type for named parameter ':" + queryParameter.getName());
        }
        throw new QueryParameterException("Could not determine mapping type for ordinal parameter '?" + queryParameter.getPosition());
    }
    
    static {
        EMPTY = from(ParameterMetadataImpl.EMPTY, null);
    }
    
    private static class MutableCacheKeyImpl implements MutableCacheKeyBuilder
    {
        final List<Object> values;
        int hashCode;
        
        public MutableCacheKeyImpl(final int parameterBindingMapSize) {
            this.values = new ArrayList<Object>(parameterBindingMapSize);
        }
        
        @Override
        public void addValue(final Object value) {
            this.values.add(value);
        }
        
        @Override
        public void addHashCode(final int hashCode) {
            this.hashCode = 37 * this.hashCode + hashCode;
        }
        
        @Override
        public QueryKey.ParameterBindingsMemento build() {
            return new ParameterBindingsMementoImpl(this.values.toArray(new Object[0]), this.hashCode);
        }
    }
    
    private static class ParameterBindingsMementoImpl implements QueryKey.ParameterBindingsMemento
    {
        final Object[] values;
        final int hashCode;
        
        private ParameterBindingsMementoImpl(final Object[] values, final int hashCode) {
            this.values = values;
            this.hashCode = hashCode;
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || this.getClass() != o.getClass()) {
                return false;
            }
            final ParameterBindingsMementoImpl queryKey = (ParameterBindingsMementoImpl)o;
            return this.hashCode == queryKey.hashCode && Arrays.deepEquals(this.values, queryKey.values);
        }
        
        @Override
        public int hashCode() {
            return this.hashCode;
        }
    }
}
