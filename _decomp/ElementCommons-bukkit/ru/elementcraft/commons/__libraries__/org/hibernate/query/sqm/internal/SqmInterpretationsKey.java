// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal;

import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.LoadQueryInfluencers;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmStatement;
import java.util.Objects;
import java.util.Iterator;
import java.util.Set;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ResultListTransformer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.TupleTransformer;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryInterpretationCache;

public final class SqmInterpretationsKey implements QueryInterpretationCache.Key
{
    private final Object query;
    private final Class<?> resultType;
    private final LockOptions lockOptions;
    private final TupleTransformer<?> tupleTransformer;
    private final ResultListTransformer<?> resultListTransformer;
    private final Collection<String> enabledFetchProfiles;
    private final int hashcode;
    
    public static SqmInterpretationsKey createInterpretationsKey(final InterpretationsKeySource keySource) {
        if (isCacheable(keySource)) {
            final Object query = "<criteria>".equals(keySource.getQueryString()) ? keySource.getSqmStatement() : keySource.getQueryString();
            return new SqmInterpretationsKey(query, query.hashCode(), keySource.getResultType(), keySource.getQueryOptions().getLockOptions(), keySource.getQueryOptions().getTupleTransformer(), keySource.getQueryOptions().getResultListTransformer(), memoryEfficientDefensiveSetCopy(keySource.getLoadQueryInfluencers().getEnabledFetchProfileNames()));
        }
        return null;
    }
    
    private static Collection<String> memoryEfficientDefensiveSetCopy(final Set<String> set) {
        if (set == null) {
            return null;
        }
        switch (set.size()) {
            case 0: {
                return null;
            }
            case 1: {
                return Set.of(set.iterator().next());
            }
            case 2: {
                final Iterator<String> iterator = set.iterator();
                return Set.of(iterator.next(), iterator.next());
            }
            default: {
                return (Collection<String>)Set.copyOf((Collection<?>)set);
            }
        }
    }
    
    private static boolean isCacheable(final InterpretationsKeySource keySource) {
        assert keySource.getQueryOptions().getAppliedGraph() != null;
        return keySource.isQueryPlanCacheable() && !keySource.getLoadQueryInfluencers().hasEnabledFilters() && keySource.getQueryOptions().getAppliedGraph().getSemantic() == null && !keySource.hasMultiValuedParameterBindingsChecker().get() == (boolean)Boolean.TRUE;
    }
    
    public static QueryInterpretationCache.Key generateNonSelectKey(final InterpretationsKeySource keyDetails) {
        return null;
    }
    
    private SqmInterpretationsKey(final Object query, final int hash, final Class<?> resultType, final LockOptions lockOptions, final TupleTransformer<?> tupleTransformer, final ResultListTransformer<?> resultListTransformer, final Collection<String> enabledFetchProfiles) {
        this.query = query;
        this.hashcode = hash;
        this.resultType = resultType;
        this.lockOptions = lockOptions;
        this.tupleTransformer = tupleTransformer;
        this.resultListTransformer = resultListTransformer;
        this.enabledFetchProfiles = enabledFetchProfiles;
    }
    
    @Override
    public QueryInterpretationCache.Key prepareForStore() {
        return new SqmInterpretationsKey(this.query, this.hashcode, this.resultType, this.lockOptions.makeDefensiveCopy(), this.tupleTransformer, this.resultListTransformer, this.enabledFetchProfiles);
    }
    
    @Override
    public String getQueryString() {
        return (this.query instanceof String) ? ((String)this.query) : null;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || SqmInterpretationsKey.class != o.getClass()) {
            return false;
        }
        final SqmInterpretationsKey that = (SqmInterpretationsKey)o;
        return this.hashcode == o.hashCode() && this.query.equals(that.query) && Objects.equals(this.resultType, that.resultType) && Objects.equals(this.lockOptions, that.lockOptions) && Objects.equals(this.tupleTransformer, that.tupleTransformer) && Objects.equals(this.resultListTransformer, that.resultListTransformer) && Objects.equals(this.enabledFetchProfiles, that.enabledFetchProfiles);
    }
    
    @Override
    public int hashCode() {
        return this.hashcode;
    }
    
    public interface InterpretationsKeySource extends CacheabilityInfluencers
    {
        Class<?> getResultType();
    }
    
    public interface CacheabilityInfluencers
    {
        boolean isQueryPlanCacheable();
        
        String getQueryString();
        
        SqmStatement<?> getSqmStatement();
        
        QueryOptions getQueryOptions();
        
        LoadQueryInfluencers getLoadQueryInfluencers();
        
        Supplier<Boolean> hasMultiValuedParameterBindingsChecker();
    }
}
