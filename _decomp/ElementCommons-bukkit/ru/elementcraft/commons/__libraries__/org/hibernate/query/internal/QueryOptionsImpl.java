// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.internal;

import java.util.HashSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.GraphSemantic;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.spi.RootGraphImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ResultListTransformer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.TupleTransformer;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.CacheStoreMode;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.CacheRetrieveMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.Limit;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.FlushMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.spi.AppliedGraph;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.MutableQueryOptions;

public class QueryOptionsImpl implements MutableQueryOptions, AppliedGraph
{
    private Integer timeout;
    private FlushMode flushMode;
    private String comment;
    private List<String> databaseHints;
    private final Limit limit;
    private final LockOptions lockOptions;
    private Integer fetchSize;
    private CacheRetrieveMode cacheRetrieveMode;
    private CacheStoreMode cacheStoreMode;
    private Boolean resultCachingEnabled;
    private String resultCacheRegionName;
    private Boolean readOnlyEnabled;
    private Boolean queryPlanCachingEnabled;
    private TupleTransformer<?> tupleTransformer;
    private ResultListTransformer<?> resultListTransformer;
    private RootGraphImplementor<?> rootGraph;
    private GraphSemantic graphSemantic;
    private Set<String> enabledFetchProfiles;
    private Set<String> disabledFetchProfiles;
    
    public QueryOptionsImpl() {
        this.limit = new Limit();
        this.lockOptions = new LockOptions();
    }
    
    @Override
    public Integer getTimeout() {
        return this.timeout;
    }
    
    public void setTimeout(final Integer timeout) {
        this.timeout = timeout;
    }
    
    @Override
    public FlushMode getFlushMode() {
        return this.flushMode;
    }
    
    @Override
    public void setFlushMode(final FlushMode flushMode) {
        this.flushMode = flushMode;
    }
    
    @Override
    public String getComment() {
        return this.comment;
    }
    
    @Override
    public void setComment(final String comment) {
        this.comment = comment;
    }
    
    @Override
    public List<String> getDatabaseHints() {
        return (this.databaseHints == null) ? Collections.emptyList() : this.databaseHints;
    }
    
    @Override
    public void addDatabaseHint(final String hint) {
        if (this.databaseHints == null) {
            this.databaseHints = new ArrayList<String>();
        }
        this.databaseHints.add(hint);
    }
    
    @Override
    public void setTupleTransformer(final TupleTransformer<?> transformer) {
        this.tupleTransformer = transformer;
    }
    
    @Override
    public void setResultListTransformer(final ResultListTransformer<?> transformer) {
        this.resultListTransformer = transformer;
    }
    
    @Override
    public Limit getLimit() {
        return this.limit;
    }
    
    @Override
    public LockOptions getLockOptions() {
        return this.lockOptions;
    }
    
    @Override
    public Integer getFetchSize() {
        return this.fetchSize;
    }
    
    public void setFetchSize(final Integer fetchSize) {
        this.fetchSize = fetchSize;
    }
    
    @Override
    public CacheRetrieveMode getCacheRetrieveMode() {
        return this.cacheRetrieveMode;
    }
    
    @Override
    public CacheStoreMode getCacheStoreMode() {
        return this.cacheStoreMode;
    }
    
    @Override
    public void setCacheRetrieveMode(final CacheRetrieveMode retrieveMode) {
        this.cacheRetrieveMode = retrieveMode;
    }
    
    @Override
    public void setCacheStoreMode(final CacheStoreMode storeMode) {
        this.cacheStoreMode = storeMode;
    }
    
    @Override
    public Boolean isResultCachingEnabled() {
        return this.resultCachingEnabled;
    }
    
    @Override
    public void setResultCachingEnabled(final boolean resultCachingEnabled) {
        this.resultCachingEnabled = resultCachingEnabled;
    }
    
    @Override
    public String getResultCacheRegionName() {
        return this.resultCacheRegionName;
    }
    
    @Override
    public Boolean getQueryPlanCachingEnabled() {
        return this.queryPlanCachingEnabled;
    }
    
    @Override
    public void setQueryPlanCachingEnabled(final Boolean queryPlanCachingEnabled) {
        this.queryPlanCachingEnabled = queryPlanCachingEnabled;
    }
    
    @Override
    public TupleTransformer<?> getTupleTransformer() {
        return this.tupleTransformer;
    }
    
    @Override
    public ResultListTransformer<?> getResultListTransformer() {
        return this.resultListTransformer;
    }
    
    @Override
    public void setResultCacheRegionName(final String resultCacheRegionName) {
        this.resultCacheRegionName = resultCacheRegionName;
    }
    
    @Override
    public void setTimeout(final int timeout) {
        this.timeout = timeout;
    }
    
    @Override
    public void setFetchSize(final int fetchSize) {
        this.fetchSize = fetchSize;
    }
    
    @Override
    public void setReadOnly(final boolean readOnly) {
        this.readOnlyEnabled = readOnly;
    }
    
    @Override
    public Boolean isReadOnly() {
        return this.readOnlyEnabled;
    }
    
    @Override
    public void applyGraph(final RootGraphImplementor<?> rootGraph, final GraphSemantic graphSemantic) {
        this.rootGraph = rootGraph;
        this.graphSemantic = graphSemantic;
    }
    
    @Override
    public void enableFetchProfile(final String profileName) {
        if (this.enabledFetchProfiles == null) {
            this.enabledFetchProfiles = new HashSet<String>();
        }
        this.enabledFetchProfiles.add(profileName);
        if (this.disabledFetchProfiles != null) {
            this.disabledFetchProfiles.remove(profileName);
        }
    }
    
    @Override
    public void disableFetchProfile(final String profileName) {
        if (this.disabledFetchProfiles == null) {
            this.disabledFetchProfiles = new HashSet<String>();
        }
        this.disabledFetchProfiles.add(profileName);
        if (this.enabledFetchProfiles != null) {
            this.enabledFetchProfiles.remove(profileName);
        }
    }
    
    @Override
    public Set<String> getEnabledFetchProfiles() {
        return this.enabledFetchProfiles;
    }
    
    @Override
    public Set<String> getDisabledFetchProfiles() {
        return this.disabledFetchProfiles;
    }
    
    @Override
    public AppliedGraph getAppliedGraph() {
        return this;
    }
    
    @Override
    public RootGraphImplementor<?> getGraph() {
        return this.rootGraph;
    }
    
    @Override
    public GraphSemantic getSemantic() {
        return this.graphSemantic;
    }
}
