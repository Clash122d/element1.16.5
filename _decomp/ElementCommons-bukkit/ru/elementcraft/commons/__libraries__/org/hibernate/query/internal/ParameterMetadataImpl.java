// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.UnknownParameterException;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Parameter;
import java.util.function.Predicate;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.BindableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.QueryParameter;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryParameterBindings;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ParameterLabelException;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.compare.ComparableComparator;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Set;
import java.util.LinkedHashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import java.util.HashMap;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmParameter;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryParameterImplementor;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.ParameterMetadataImplementor;

public class ParameterMetadataImpl implements ParameterMetadataImplementor
{
    public static final ParameterMetadataImpl EMPTY;
    private final Map<QueryParameterImplementor<?>, List<SqmParameter<?>>> queryParameters;
    private final Map<String, QueryParameterImplementor<?>> queryParametersByName;
    private final Map<Integer, QueryParameterImplementor<?>> queryParametersByPosition;
    private final QueryParameterBindingsImpl queryParameterBindingsTemplate;
    
    private ParameterMetadataImpl() {
        this.queryParameters = Collections.emptyMap();
        this.queryParametersByName = null;
        this.queryParametersByPosition = null;
        this.queryParameterBindingsTemplate = null;
    }
    
    public ParameterMetadataImpl(final Map<QueryParameterImplementor<?>, List<SqmParameter<?>>> queryParameters) {
        assert !queryParameters.isEmpty();
        this.queryParameters = queryParameters;
        Map<String, QueryParameterImplementor<?>> tempQueryParametersByName = null;
        Map<Integer, QueryParameterImplementor<?>> tempQueryParametersByPosition = null;
        for (final QueryParameterImplementor<?> queryParameter : queryParameters.keySet()) {
            if (queryParameter.getPosition() != null) {
                if (tempQueryParametersByPosition == null) {
                    tempQueryParametersByPosition = new HashMap<Integer, QueryParameterImplementor<?>>();
                }
                tempQueryParametersByPosition.put(queryParameter.getPosition(), queryParameter);
            }
            else {
                if (queryParameter.getName() == null) {
                    continue;
                }
                if (tempQueryParametersByName == null) {
                    tempQueryParametersByName = new HashMap<String, QueryParameterImplementor<?>>();
                }
                tempQueryParametersByName.put(queryParameter.getName(), queryParameter);
            }
        }
        if (tempQueryParametersByPosition != null) {
            verifyOrdinalParamLabels(tempQueryParametersByPosition.keySet());
        }
        this.queryParametersByPosition = tempQueryParametersByPosition;
        this.queryParametersByName = tempQueryParametersByName;
        this.queryParameterBindingsTemplate = QueryParameterBindingsImpl.from(this, null);
    }
    
    public ParameterMetadataImpl(final Map<Integer, QueryParameterImplementor<?>> positionalQueryParameters, final Map<String, QueryParameterImplementor<?>> namedQueryParameters) {
        assert !CollectionHelper.isEmpty(namedQueryParameters);
        this.queryParameters = new LinkedHashMap<QueryParameterImplementor<?>, List<SqmParameter<?>>>();
        Map<String, QueryParameterImplementor<?>> tempQueryParametersByName = null;
        Map<Integer, QueryParameterImplementor<?>> tempQueryParametersByPosition = null;
        if (positionalQueryParameters != null) {
            for (final QueryParameterImplementor<?> value : positionalQueryParameters.values()) {
                this.queryParameters.put(value, Collections.emptyList());
                if (tempQueryParametersByPosition == null) {
                    tempQueryParametersByPosition = new HashMap<Integer, QueryParameterImplementor<?>>();
                }
                tempQueryParametersByPosition.put(value.getPosition(), value);
            }
            if (tempQueryParametersByPosition != null) {
                verifyOrdinalParamLabels(tempQueryParametersByPosition.keySet());
            }
        }
        if (namedQueryParameters != null) {
            for (final QueryParameterImplementor<?> value : namedQueryParameters.values()) {
                if (tempQueryParametersByName == null) {
                    tempQueryParametersByName = new HashMap<String, QueryParameterImplementor<?>>();
                }
                this.queryParameters.put(value, Collections.emptyList());
                tempQueryParametersByName.put(value.getName(), value);
            }
        }
        this.queryParametersByPosition = tempQueryParametersByPosition;
        this.queryParametersByName = tempQueryParametersByName;
        this.queryParameterBindingsTemplate = QueryParameterBindingsImpl.from(this, null);
    }
    
    private static void verifyOrdinalParamLabels(final Set<Integer> labels) {
        if (CollectionHelper.isEmpty(labels)) {
            return;
        }
        final List<Integer> sortedLabels = new ArrayList<Integer>(labels);
        sortedLabels.sort(ComparableComparator.instance());
        int lastPosition = -1;
        for (final Integer sortedPosition : sortedLabels) {
            if (lastPosition == -1) {
                if (sortedPosition != 1) {
                    throw new ParameterLabelException(String.format(Locale.ROOT, "Ordinal parameter labels start from '?%s' (ordinal parameters must be labelled from '?1')", sortedPosition));
                }
                lastPosition = sortedPosition;
            }
            else {
                if (sortedPosition != lastPosition + 1) {
                    throw new ParameterLabelException(String.format(Locale.ROOT, "Gap between '?%s' and '?%s' in ordinal parameter labels [%s] (ordinal parameters must be labelled sequentially)", lastPosition, sortedPosition, StringHelper.join(",", sortedLabels.iterator())));
                }
                lastPosition = sortedPosition;
            }
        }
    }
    
    @Override
    public QueryParameterBindings createBindings(final SessionFactoryImplementor sessionFactory) {
        return (this.queryParameterBindingsTemplate == null) ? QueryParameterBindingsImpl.EMPTY : this.queryParameterBindingsTemplate.copyWithoutValues(sessionFactory);
    }
    
    @Override
    public int getParameterCount() {
        return this.queryParameters.size();
    }
    
    @Override
    public <T> BindableType<T> getInferredParameterType(final QueryParameter<T> parameter) {
        final List<SqmParameter<?>> sqmParameters = this.queryParameters.get(parameter);
        if (sqmParameters == null || sqmParameters.isEmpty()) {
            return null;
        }
        for (final SqmParameter<?> sqmParameter : sqmParameters) {
            final BindableType<T> nodeType = (BindableType<T>)sqmParameter.getNodeType();
            if (nodeType != null) {
                return nodeType;
            }
        }
        return null;
    }
    
    @Override
    public boolean containsReference(final QueryParameter<?> parameter) {
        return this.queryParameters.containsKey(parameter);
    }
    
    @Override
    public void visitParameters(final Consumer<QueryParameterImplementor<?>> consumer) {
        this.queryParameters.keySet().forEach(consumer);
    }
    
    @Override
    public Set<QueryParameterImplementor<?>> getRegistrations() {
        return Collections.unmodifiableSet((Set<? extends QueryParameterImplementor<?>>)this.queryParameters.keySet());
    }
    
    @Override
    public boolean hasAnyMatching(final Predicate<QueryParameterImplementor<?>> filter) {
        for (final QueryParameterImplementor<?> queryParameter : this.queryParameters.keySet()) {
            if (filter.test(queryParameter)) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public <P> QueryParameterImplementor<P> resolve(final Parameter<P> param) {
        if (param instanceof QueryParameterImplementor) {
            return (QueryParameterImplementor)param;
        }
        final String errorMessage = "Could not resolve jakarta.persistence.Parameter '" + param + "' to org.hibernate.query.QueryParameter";
        throw new IllegalArgumentException(errorMessage, new UnknownParameterException(errorMessage));
    }
    
    @Override
    public boolean hasNamedParameters() {
        return this.queryParametersByName != null && !this.queryParametersByName.isEmpty();
    }
    
    @Override
    public Set<String> getNamedParameterNames() {
        if (this.queryParametersByName == null) {
            return Collections.EMPTY_SET;
        }
        return this.queryParametersByName.keySet();
    }
    
    @Override
    public QueryParameterImplementor<?> findQueryParameter(final String name) {
        if (this.queryParametersByName == null) {
            return null;
        }
        return this.queryParametersByName.get(name);
    }
    
    @Override
    public QueryParameterImplementor<?> getQueryParameter(final String name) {
        final QueryParameterImplementor<?> parameter = this.findQueryParameter(name);
        if (parameter != null) {
            return parameter;
        }
        final String errorMessage = String.format(Locale.ROOT, "No parameter named ':%s' in query with named parameters [%s]", name, String.join(", ", this.getNamedParameterNames()));
        throw new IllegalArgumentException(errorMessage, new UnknownParameterException(errorMessage));
    }
    
    @Override
    public boolean hasPositionalParameters() {
        return this.queryParametersByPosition != null && !this.queryParametersByPosition.isEmpty();
    }
    
    @Override
    public Set<Integer> getOrdinalParameterLabels() {
        if (this.queryParametersByPosition == null) {
            return Collections.EMPTY_SET;
        }
        return this.queryParametersByPosition.keySet();
    }
    
    @Override
    public QueryParameterImplementor<?> findQueryParameter(final int positionLabel) {
        if (this.queryParametersByPosition == null) {
            return null;
        }
        return this.queryParametersByPosition.get(positionLabel);
    }
    
    @Override
    public QueryParameterImplementor<?> getQueryParameter(final int positionLabel) {
        final QueryParameterImplementor<?> queryParameter = this.findQueryParameter(positionLabel);
        if (queryParameter != null) {
            return queryParameter;
        }
        final String errorMessage = String.format(Locale.ROOT, "No parameter labelled '?%s' in query with ordinal parameters [%s]", positionLabel, StringHelper.join(", ", this.getOrdinalParameterLabels()));
        throw new IllegalArgumentException(errorMessage, new UnknownParameterException(errorMessage));
    }
    
    static {
        EMPTY = new ParameterMetadataImpl();
    }
}
