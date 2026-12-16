// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi;

import java.sql.SQLException;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryParameterBindings;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.Limit;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockOptions;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.CacheStoreMode;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.CacheRetrieveMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ResultListTransformer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.TupleTransformer;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.spi.AppliedGraph;
import ru.elementcraft.commons.__libraries__.org.hibernate.FlushMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal.BaseExecutionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.spi.ScrollableResultsConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.ScrollableResultsImplementor;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.spi.ListResultsConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.ScrollMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal.StandardStatementCreator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.spi.ResultsConsumer;
import java.sql.PreparedStatement;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.spi.RowTransformer;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public interface JdbcSelectExecutor
{
    @Deprecated(forRemoval = true, since = "6.6")
    default <T, R> T executeQuery(final JdbcOperationQuerySelect jdbcSelect, final JdbcParameterBindings jdbcParameterBindings, final ExecutionContext executionContext, final RowTransformer<R> rowTransformer, final Class<R> domainResultType, final Function<String, PreparedStatement> statementCreator, final ResultsConsumer<T, R> resultsConsumer) {
        return this.executeQuery(jdbcSelect, jdbcParameterBindings, executionContext, rowTransformer, domainResultType, (executionContext1, sql) -> statementCreator.apply(sql), resultsConsumer);
    }
    
     <T, R> T executeQuery(final JdbcOperationQuerySelect p0, final JdbcParameterBindings p1, final ExecutionContext p2, final RowTransformer<R> p3, final Class<R> p4, final StatementCreator p5, final ResultsConsumer<T, R> p6);
    
    default <T, R> T executeQuery(final JdbcOperationQuerySelect jdbcSelect, final JdbcParameterBindings jdbcParameterBindings, final ExecutionContext executionContext, final RowTransformer<R> rowTransformer, final Class<R> domainResultType, final int resultCountEstimate, final ResultsConsumer<T, R> resultsConsumer) {
        return this.executeQuery(jdbcSelect, jdbcParameterBindings, executionContext, rowTransformer, domainResultType, resultCountEstimate, StandardStatementCreator.getStatementCreator(null), resultsConsumer);
    }
    
    default <T, R> T executeQuery(final JdbcOperationQuerySelect jdbcSelect, final JdbcParameterBindings jdbcParameterBindings, final ExecutionContext executionContext, final RowTransformer<R> rowTransformer, final Class<R> domainResultType, final int resultCountEstimate, final StatementCreator statementCreator, final ResultsConsumer<T, R> resultsConsumer) {
        return this.executeQuery(jdbcSelect, jdbcParameterBindings, executionContext, rowTransformer, domainResultType, statementCreator, resultsConsumer);
    }
    
    default <R> List<R> list(final JdbcOperationQuerySelect jdbcSelect, final JdbcParameterBindings jdbcParameterBindings, final ExecutionContext executionContext, final RowTransformer<R> rowTransformer, final ListResultsConsumer.UniqueSemantic uniqueSemantic) {
        return this.list(jdbcSelect, jdbcParameterBindings, executionContext, rowTransformer, null, uniqueSemantic);
    }
    
    default <R> List<R> list(final JdbcOperationQuerySelect jdbcSelect, final JdbcParameterBindings jdbcParameterBindings, final ExecutionContext executionContext, final RowTransformer<R> rowTransformer, final Class<R> requestedJavaType, final ListResultsConsumer.UniqueSemantic uniqueSemantic) {
        return this.list(jdbcSelect, jdbcParameterBindings, executionContext, rowTransformer, requestedJavaType, uniqueSemantic, -1);
    }
    
    default <R> List<R> list(final JdbcOperationQuerySelect jdbcSelect, final JdbcParameterBindings jdbcParameterBindings, final ExecutionContext executionContext, final RowTransformer<R> rowTransformer, final Class<R> requestedJavaType, final ListResultsConsumer.UniqueSemantic uniqueSemantic, final int resultCountEstimate) {
        return this.executeQuery(jdbcSelect, jdbcParameterBindings, executionContext, rowTransformer, requestedJavaType, resultCountEstimate, (ResultsConsumer<List<R>, R>)ListResultsConsumer.instance(uniqueSemantic));
    }
    
    default <R> ScrollableResultsImplementor<R> scroll(final JdbcOperationQuerySelect jdbcSelect, final ScrollMode scrollMode, final JdbcParameterBindings jdbcParameterBindings, final ExecutionContext executionContext, final RowTransformer<R> rowTransformer) {
        return this.scroll(jdbcSelect, scrollMode, jdbcParameterBindings, executionContext, rowTransformer, -1);
    }
    
    default <R> ScrollableResultsImplementor<R> scroll(final JdbcOperationQuerySelect jdbcSelect, final ScrollMode scrollMode, final JdbcParameterBindings jdbcParameterBindings, final ExecutionContext executionContext, final RowTransformer<R> rowTransformer, final int resultCountEstimate) {
        return this.executeQuery(jdbcSelect, jdbcParameterBindings, this.getScrollContext(executionContext), rowTransformer, null, resultCountEstimate, StandardStatementCreator.getStatementCreator(scrollMode), (ResultsConsumer<ScrollableResultsImplementor<R>, R>)ScrollableResultsConsumer.instance());
    }
    
    default ExecutionContext getScrollContext(final ExecutionContext context) {
        class ScrollableExecutionContext extends BaseExecutionContext implements QueryOptions
        {
            private final Integer timeout = flushMode;
            private final FlushMode flushMode = readOnly;
            private final Boolean readOnly = appliedGraph;
            private final AppliedGraph appliedGraph = tupleTransformer;
            private final TupleTransformer<?> tupleTransformer = resultListTransformer;
            private final ResultListTransformer<?> resultListTransformer = resultCachingEnabled;
            private final Boolean resultCachingEnabled = cacheRetrieveMode;
            private final CacheRetrieveMode cacheRetrieveMode = cacheStoreMode;
            private final CacheStoreMode cacheStoreMode = resultCacheRegionName;
            private final String resultCacheRegionName = lockOptions;
            private final LockOptions lockOptions = comment;
            private final String comment = databaseHints;
            private final List<String> databaseHints = fetchSize;
            private final Integer fetchSize = limit;
            private final Limit limit = context;
            private final ExecutionContext context;
            
            public ScrollableExecutionContext(final FlushMode flushMode, final Boolean readOnly, final AppliedGraph appliedGraph, final TupleTransformer<?> tupleTransformer, final ResultListTransformer<?> resultListTransformer, final Boolean resultCachingEnabled, final CacheRetrieveMode cacheRetrieveMode, final CacheStoreMode cacheStoreMode, final String resultCacheRegionName, final LockOptions lockOptions, final String comment, final List<String> databaseHints, final Integer fetchSize, final Limit limit, final ExecutionContext context) {
                super(context.getSession());
                this.context = context;
            }
            
            @Override
            public boolean isScrollResult() {
                return true;
            }
            
            @Override
            public QueryOptions getQueryOptions() {
                return this;
            }
            
            @Override
            public Integer getTimeout() {
                return this.timeout;
            }
            
            @Override
            public FlushMode getFlushMode() {
                return this.flushMode;
            }
            
            @Override
            public Boolean isReadOnly() {
                return this.readOnly;
            }
            
            @Override
            public AppliedGraph getAppliedGraph() {
                return this.appliedGraph;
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
            public Boolean isResultCachingEnabled() {
                return this.resultCachingEnabled;
            }
            
            @Override
            public Boolean getQueryPlanCachingEnabled() {
                return null;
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
            public String getResultCacheRegionName() {
                return this.resultCacheRegionName;
            }
            
            @Override
            public LockOptions getLockOptions() {
                return this.lockOptions;
            }
            
            @Override
            public String getComment() {
                return this.comment;
            }
            
            @Override
            public List<String> getDatabaseHints() {
                return this.databaseHints;
            }
            
            @Override
            public Integer getFetchSize() {
                return this.fetchSize;
            }
            
            @Override
            public Limit getLimit() {
                return this.limit;
            }
            
            @Override
            public QueryParameterBindings getQueryParameterBindings() {
                return this.context.getQueryParameterBindings();
            }
            
            @Override
            public Callback getCallback() {
                return this.context.getCallback();
            }
            
            @Override
            public boolean hasCallbackActions() {
                return this.context.hasCallbackActions();
            }
            
            @Override
            public Set<String> getEnabledFetchProfiles() {
                return null;
            }
            
            @Override
            public Set<String> getDisabledFetchProfiles() {
                return null;
            }
        }
        
        final QueryOptions queryOptions = context.getQueryOptions();
        Boolean readOnly;
        if (queryOptions.isReadOnly() == null) {
            readOnly = context.getSession().getPersistenceContext().isDefaultReadOnly();
        }
        else {
            readOnly = queryOptions.isReadOnly();
        }
        final Integer timeout = queryOptions.getTimeout();
        final FlushMode flushMode = queryOptions.getFlushMode();
        final AppliedGraph appliedGraph = queryOptions.getAppliedGraph();
        final TupleTransformer<?> tupleTransformer = queryOptions.getTupleTransformer();
        final ResultListTransformer<?> resultListTransformer = queryOptions.getResultListTransformer();
        final Boolean resultCachingEnabled = queryOptions.isResultCachingEnabled();
        final CacheRetrieveMode cacheRetrieveMode = queryOptions.getCacheRetrieveMode();
        final CacheStoreMode cacheStoreMode = queryOptions.getCacheStoreMode();
        final String resultCacheRegionName = queryOptions.getResultCacheRegionName();
        final LockOptions lockOptions = queryOptions.getLockOptions();
        final String comment = queryOptions.getComment();
        final List<String> databaseHints = queryOptions.getDatabaseHints();
        final Integer fetchSize = queryOptions.getFetchSize();
        final Limit limit = queryOptions.getLimit();
        return new ScrollableExecutionContext(timeout, readOnly, tupleTransformer, resultCachingEnabled, cacheStoreMode, lockOptions, databaseHints, limit);
    }
    
    @FunctionalInterface
    public interface StatementCreator
    {
        PreparedStatement createStatement(final ExecutionContext p0, final String p1) throws SQLException;
    }
}
