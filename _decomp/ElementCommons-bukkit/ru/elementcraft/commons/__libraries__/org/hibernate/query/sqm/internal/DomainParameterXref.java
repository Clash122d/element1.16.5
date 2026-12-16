// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal;

import java.util.Collections;
import java.util.Iterator;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicCollectionType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmTreeTransformationLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.internal.QueryParameterPositionalImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.internal.QueryParameterNamedImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmJpaCriteriaParameterWrapper;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.JpaCriteriaParameter;
import java.util.TreeMap;
import java.util.Map;
import java.util.IdentityHashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmParameter;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryParameterImplementor;
import java.util.LinkedHashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmStatement;

public class DomainParameterXref
{
    public static final DomainParameterXref EMPTY;
    private final SqmStatement.ParameterResolutions parameterResolutions;
    private final LinkedHashMap<QueryParameterImplementor<?>, List<SqmParameter<?>>> sqmParamsByQueryParam;
    private final IdentityHashMap<SqmParameter<?>, QueryParameterImplementor<?>> queryParamBySqmParam;
    private Map<SqmParameter<?>, List<SqmParameter<?>>> expansions;
    
    public static DomainParameterXref from(final SqmStatement<?> sqmStatement) {
        final Map<SqmParameter<?>, QueryParameterImplementor<?>> xrefMap = new TreeMap<SqmParameter<?>, QueryParameterImplementor<?>>();
        final SqmStatement.ParameterResolutions parameterResolutions = sqmStatement.resolveParameters();
        if (parameterResolutions.getSqmParameters().isEmpty()) {
            return DomainParameterXref.EMPTY;
        }
        final int sqmParamCount = parameterResolutions.getSqmParameters().size();
        final LinkedHashMap<QueryParameterImplementor<?>, List<SqmParameter<?>>> sqmParamsByQueryParam = new LinkedHashMap<QueryParameterImplementor<?>, List<SqmParameter<?>>>(sqmParamCount);
        final IdentityHashMap<SqmParameter<?>, QueryParameterImplementor<?>> queryParamBySqmParam = new IdentityHashMap<SqmParameter<?>, QueryParameterImplementor<?>>(sqmParamCount);
        for (final SqmParameter<?> sqmParameter : parameterResolutions.getSqmParameters()) {
            if (sqmParameter instanceof JpaCriteriaParameter) {
                throw new UnsupportedOperationException("Unexpected JpaCriteriaParameter in SqmStatement#getSqmParameters.  Criteria parameters should be represented as SqmJpaCriteriaParameterWrapper references in this collection");
            }
            final QueryParameterImplementor<?> queryParameter = xrefMap.computeIfAbsent(sqmParameter, p -> {
                if (sqmParameter instanceof SqmJpaCriteriaParameterWrapper) {
                    return (QueryParameterPositionalImpl<Object>)((SqmJpaCriteriaParameterWrapper)sqmParameter).getJpaCriteriaParameter();
                }
                else if (sqmParameter.getName() != null) {
                    return (QueryParameterPositionalImpl<Object>)QueryParameterNamedImpl.fromSqm(sqmParameter);
                }
                else if (sqmParameter.getPosition() != null) {
                    return QueryParameterPositionalImpl.fromSqm((SqmParameter<Object>)sqmParameter);
                }
                else {
                    throw new UnsupportedOperationException("Unexpected SqmParameter type : " + sqmParameter);
                }
            });
            if (!sqmParameter.allowMultiValuedBinding()) {
                if (queryParameter.allowsMultiValuedBinding()) {
                    SqmTreeTransformationLogger.LOGGER.debugf("SqmParameter [%s] does not allow multi-valued binding, but mapped to existing QueryParameter [%s] that does - disallowing multi-valued binding", sqmParameter, queryParameter);
                    queryParameter.disallowMultiValuedBinding();
                }
            }
            else if (sqmParameter.getExpressible() != null && sqmParameter.getExpressible().getSqmType() instanceof BasicCollectionType) {
                queryParameter.disallowMultiValuedBinding();
            }
            sqmParamsByQueryParam.computeIfAbsent(queryParameter, qp -> new ArrayList()).add(sqmParameter);
            queryParamBySqmParam.put(sqmParameter, queryParameter);
        }
        return new DomainParameterXref(sqmParamsByQueryParam, queryParamBySqmParam, parameterResolutions);
    }
    
    private DomainParameterXref(final LinkedHashMap<QueryParameterImplementor<?>, List<SqmParameter<?>>> sqmParamsByQueryParam, final IdentityHashMap<SqmParameter<?>, QueryParameterImplementor<?>> queryParamBySqmParam, final SqmStatement.ParameterResolutions parameterResolutions) {
        this.sqmParamsByQueryParam = sqmParamsByQueryParam;
        this.queryParamBySqmParam = queryParamBySqmParam;
        this.parameterResolutions = parameterResolutions;
    }
    
    public DomainParameterXref copy() {
        return new DomainParameterXref(this.sqmParamsByQueryParam, (IdentityHashMap<SqmParameter<?>, QueryParameterImplementor<?>>)this.queryParamBySqmParam.clone(), this.parameterResolutions);
    }
    
    public boolean hasParameters() {
        return this.sqmParamsByQueryParam != null && !this.sqmParamsByQueryParam.isEmpty();
    }
    
    public Map<QueryParameterImplementor<?>, List<SqmParameter<?>>> getQueryParameters() {
        return this.sqmParamsByQueryParam;
    }
    
    public int getQueryParameterCount() {
        return this.sqmParamsByQueryParam.size();
    }
    
    public int getSqmParameterCount() {
        return this.queryParamBySqmParam.size();
    }
    
    public int getNumberOfSqmParameters(final QueryParameterImplementor<?> queryParameter) {
        final List<SqmParameter<?>> sqmParameters = this.sqmParamsByQueryParam.get(queryParameter);
        if (sqmParameters == null) {
            return 0;
        }
        return sqmParameters.size();
    }
    
    public SqmStatement.ParameterResolutions getParameterResolutions() {
        return this.parameterResolutions;
    }
    
    public List<SqmParameter<?>> getSqmParameters(final QueryParameterImplementor<?> queryParameter) {
        return this.sqmParamsByQueryParam.get(queryParameter);
    }
    
    public QueryParameterImplementor<?> getQueryParameter(final SqmParameter<?> sqmParameter) {
        if (sqmParameter instanceof SqmJpaCriteriaParameterWrapper) {
            return ((SqmJpaCriteriaParameterWrapper)sqmParameter).getJpaCriteriaParameter();
        }
        if (sqmParameter instanceof QueryParameterImplementor) {
            return (QueryParameterImplementor)sqmParameter;
        }
        return this.queryParamBySqmParam.get(sqmParameter);
    }
    
    public void addExpansion(final QueryParameterImplementor<?> domainParam, final SqmParameter originalSqmParameter, final SqmParameter expansion) {
        assert !this.queryParamBySqmParam.isEmpty();
        this.queryParamBySqmParam.put(expansion, domainParam);
        if (this.expansions == null) {
            this.expansions = new IdentityHashMap<SqmParameter<?>, List<SqmParameter<?>>>();
        }
        this.expansions.computeIfAbsent(originalSqmParameter, p -> new ArrayList()).add((Object)expansion);
    }
    
    public List<SqmParameter<?>> getExpansions(final SqmParameter<?> sqmParameter) {
        if (this.expansions == null) {
            return Collections.emptyList();
        }
        final List<SqmParameter<?>> sqmParameters = this.expansions.get(sqmParameter);
        return (sqmParameters == null) ? Collections.emptyList() : sqmParameters;
    }
    
    public void clearExpansions() {
        if (this.expansions == null) {
            return;
        }
        for (final List<SqmParameter<?>> expansionList : this.expansions.values()) {
            for (final SqmParameter<?> expansion : expansionList) {
                this.queryParamBySqmParam.remove(expansion);
            }
        }
        this.expansions.clear();
    }
    
    static {
        EMPTY = new DomainParameterXref(new LinkedHashMap<QueryParameterImplementor<?>, List<SqmParameter<?>>>(0), new IdentityHashMap<SqmParameter<?>, QueryParameterImplementor<?>>(0), SqmStatement.ParameterResolutions.empty());
    }
}
