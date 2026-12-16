// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.ArrayHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.internal.CachedJdbcValuesMetadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.JdbcValuesMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.QueryResultsCache;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.JdbcValuesMappingProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.CacheMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.internal.JdbcValuesCacheHit;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.internal.ResultSetAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.JdbcValuesMetadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.QueryKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.SqlExecLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.stat.spi.StatisticsImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.TupleTransformer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.JdbcValues;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.spi.RowReader;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal.RowProcessingStateStandardImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal.ResultsHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.internal.JdbcValuesSourceProcessingStateStandardImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.JdbcValuesSourceProcessingOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.internal.JdbcValuesResultSetImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal.RowTransformerTupleTransformerAdapter;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal.RowTransformerStandardImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.internal.DeferredResultSetAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistenceContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.spi.ResultsConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.spi.RowTransformer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.ExecutionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParameterBindings;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcOperationQuerySelect;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcSelectExecutor;

public class JdbcSelectExecutorStandardImpl implements JdbcSelectExecutor
{
    public static final JdbcSelectExecutorStandardImpl INSTANCE;
    
    @Override
    public <T, R> T executeQuery(final JdbcOperationQuerySelect jdbcSelect, final JdbcParameterBindings jdbcParameterBindings, final ExecutionContext executionContext, final RowTransformer<R> rowTransformer, final Class<R> domainResultType, final StatementCreator statementCreator, final ResultsConsumer<T, R> resultsConsumer) {
        return this.executeQuery(jdbcSelect, jdbcParameterBindings, executionContext, rowTransformer, domainResultType, -1, statementCreator, resultsConsumer);
    }
    
    @Override
    public <T, R> T executeQuery(final JdbcOperationQuerySelect jdbcSelect, final JdbcParameterBindings jdbcParameterBindings, final ExecutionContext executionContext, final RowTransformer<R> rowTransformer, final Class<R> domainResultType, final int resultCountEstimate, final StatementCreator statementCreator, final ResultsConsumer<T, R> resultsConsumer) {
        final PersistenceContext persistenceContext = executionContext.getSession().getPersistenceContext();
        final boolean defaultReadOnlyOrig = persistenceContext.isDefaultReadOnly();
        final Boolean readOnly = executionContext.getQueryOptions().isReadOnly();
        if (readOnly != null) {
            persistenceContext.setDefaultReadOnly(readOnly);
        }
        try {
            return (T)this.doExecuteQuery(jdbcSelect, jdbcParameterBindings, executionContext, (RowTransformer<Object>)rowTransformer, (Class<Object>)domainResultType, resultCountEstimate, statementCreator, (ResultsConsumer<Object, Object>)resultsConsumer);
        }
        finally {
            if (readOnly != null) {
                persistenceContext.setDefaultReadOnly(defaultReadOnlyOrig);
            }
        }
    }
    
    private <T, R> T doExecuteQuery(final JdbcOperationQuerySelect jdbcSelect, final JdbcParameterBindings jdbcParameterBindings, final ExecutionContext executionContext, RowTransformer<R> rowTransformer, final Class<R> domainResultType, final int resultCountEstimate, final StatementCreator statementCreator, final ResultsConsumer<T, R> resultsConsumer) {
        final DeferredResultSetAccess deferredResultSetAccess = new DeferredResultSetAccess(jdbcSelect, jdbcParameterBindings, executionContext, statementCreator, resultCountEstimate);
        final JdbcValues jdbcValues = this.resolveJdbcValuesSource(executionContext.getQueryIdentifier(deferredResultSetAccess.getFinalSql()), jdbcSelect, resultsConsumer.canResultsBeCached(), executionContext, deferredResultSetAccess);
        if (rowTransformer == null) {
            final TupleTransformer<R> tupleTransformer = (TupleTransformer<R>)executionContext.getQueryOptions().getTupleTransformer();
            if (tupleTransformer == null) {
                rowTransformer = RowTransformerStandardImpl.instance();
            }
            else {
                final List<DomainResult<?>> domainResults = jdbcValues.getValuesMapping().getDomainResults();
                final String[] aliases = new String[domainResults.size()];
                for (int i = 0; i < domainResults.size(); ++i) {
                    aliases[i] = domainResults.get(i).getResultVariable();
                }
                rowTransformer = new RowTransformerTupleTransformerAdapter<R>(aliases, tupleTransformer);
            }
        }
        final SharedSessionContractImplementor session = executionContext.getSession();
        long startTime = 0L;
        final StatisticsImplementor statistics = session.getFactory().getStatistics();
        boolean stats;
        if (executionContext.hasQueryExecutionToBeAddedToStatistics() && jdbcValues instanceof JdbcValuesResultSetImpl) {
            stats = statistics.isStatisticsEnabled();
            if (stats) {
                startTime = System.nanoTime();
            }
        }
        else {
            stats = false;
        }
        final JdbcValuesSourceProcessingOptions processingOptions = new JdbcValuesSourceProcessingOptions() {
            @Override
            public Object getEffectiveOptionalObject() {
                return executionContext.getEntityInstance();
            }
            
            @Override
            public String getEffectiveOptionalEntityName() {
                return null;
            }
            
            @Override
            public Object getEffectiveOptionalId() {
                return executionContext.getEntityId();
            }
            
            @Override
            public boolean shouldReturnProxies() {
                return true;
            }
        };
        final JdbcValuesSourceProcessingStateStandardImpl valuesProcessingState = new JdbcValuesSourceProcessingStateStandardImpl(executionContext, processingOptions);
        final RowReader<R> rowReader = ResultsHelper.createRowReader(session.getFactory(), rowTransformer, domainResultType, jdbcValues);
        final RowProcessingStateStandardImpl rowProcessingState = new RowProcessingStateStandardImpl(valuesProcessingState, executionContext, rowReader, jdbcValues);
        final T result = resultsConsumer.consume(jdbcValues, session, processingOptions, valuesProcessingState, rowProcessingState, rowReader);
        if (stats) {
            final long endTime = System.nanoTime();
            final long milliseconds = TimeUnit.MILLISECONDS.convert(endTime - startTime, TimeUnit.NANOSECONDS);
            statistics.queryExecuted(executionContext.getQueryIdentifier(jdbcSelect.getSqlString()), this.getResultSize(result), milliseconds);
        }
        return result;
    }
    
    private <T> int getResultSize(final T result) {
        if (result instanceof List) {
            return ((List)result).size();
        }
        return -1;
    }
    
    private JdbcValues resolveJdbcValuesSource(final String queryIdentifier, final JdbcOperationQuerySelect jdbcSelect, final boolean canBeCached, final ExecutionContext executionContext, final DeferredResultSetAccess resultSetAccess) {
        final SharedSessionContractImplementor session = executionContext.getSession();
        final SessionFactoryImplementor factory = session.getFactory();
        final boolean queryCacheEnabled = factory.getSessionFactoryOptions().isQueryCacheEnabled();
        final CacheMode cacheMode = JdbcExecHelper.resolveCacheMode(executionContext);
        final JdbcValuesMappingProducer mappingProducer = jdbcSelect.getJdbcValuesMappingProducer();
        final boolean cacheable = queryCacheEnabled && canBeCached && executionContext.getQueryOptions().isResultCachingEnabled() == Boolean.TRUE;
        QueryKey queryResultsCacheKey;
        List<?> cachedResults;
        if (cacheable && cacheMode.isGetEnabled()) {
            SqlExecLogger.SQL_EXEC_LOGGER.debugf("Reading Query result cache data per CacheMode#isGetEnabled [%s]", cacheMode.name());
            final Set<String> querySpaces = jdbcSelect.getAffectedTableNames();
            if (querySpaces == null || querySpaces.size() == 0) {
                SqlExecLogger.SQL_EXEC_LOGGER.tracef("Unexpected querySpaces is empty", new Object[0]);
            }
            else {
                SqlExecLogger.SQL_EXEC_LOGGER.tracef("querySpaces is `%s`", querySpaces);
            }
            final QueryResultsCache queryCache = factory.getCache().getQueryResultsCache(executionContext.getQueryOptions().getResultCacheRegionName());
            queryResultsCacheKey = QueryKey.from(jdbcSelect.getSqlString(), executionContext.getQueryOptions().getLimit(), executionContext.getQueryParameterBindings(), session);
            cachedResults = queryCache.get(queryResultsCacheKey, querySpaces, session);
            final StatisticsImplementor statistics = factory.getStatistics();
            if (statistics.isStatisticsEnabled()) {
                if (cachedResults == null) {
                    statistics.queryCacheMiss(queryIdentifier, queryCache.getRegion().getName());
                }
                else {
                    statistics.queryCacheHit(queryIdentifier, queryCache.getRegion().getName());
                }
            }
        }
        else {
            SqlExecLogger.SQL_EXEC_LOGGER.debugf("Skipping reading Query result cache data: cache-enabled = %s, cache-mode = %s", (Object)queryCacheEnabled, cacheMode.name());
            cachedResults = null;
            if (cacheable && cacheMode.isPutEnabled()) {
                queryResultsCacheKey = QueryKey.from(jdbcSelect.getSqlString(), executionContext.getQueryOptions().getLimit(), executionContext.getQueryParameterBindings(), session);
            }
            else {
                queryResultsCacheKey = null;
            }
        }
        if (cachedResults == null) {
            JdbcValuesMapping jdbcValuesMapping;
            CachedJdbcValuesMetadata metadataForCache;
            if (queryResultsCacheKey == null) {
                jdbcValuesMapping = mappingProducer.resolve(resultSetAccess, session.getLoadQueryInfluencers(), factory);
                metadataForCache = null;
            }
            else {
                final CapturingJdbcValuesMetadata capturingMetadata = new CapturingJdbcValuesMetadata(resultSetAccess);
                jdbcValuesMapping = mappingProducer.resolve(capturingMetadata, session.getLoadQueryInfluencers(), factory);
                metadataForCache = capturingMetadata.resolveMetadataForCache();
            }
            return new JdbcValuesResultSetImpl(resultSetAccess, queryResultsCacheKey, queryIdentifier, executionContext.getQueryOptions(), resultSetAccess.usesFollowOnLocking(), jdbcValuesMapping, metadataForCache, executionContext);
        }
        JdbcValuesMapping jdbcValuesMapping2;
        if (cachedResults.isEmpty() || !(cachedResults.get(0) instanceof JdbcValuesMetadata)) {
            jdbcValuesMapping2 = mappingProducer.resolve(resultSetAccess, session.getLoadQueryInfluencers(), factory);
        }
        else {
            jdbcValuesMapping2 = mappingProducer.resolve((JdbcValuesMetadata)cachedResults.get(0), session.getLoadQueryInfluencers(), factory);
        }
        return new JdbcValuesCacheHit(cachedResults, jdbcValuesMapping2);
    }
    
    static {
        INSTANCE = new JdbcSelectExecutorStandardImpl();
    }
    
    static class CapturingJdbcValuesMetadata implements JdbcValuesMetadata
    {
        private final ResultSetAccess resultSetAccess;
        private String[] columnNames;
        private BasicType<?>[] types;
        
        public CapturingJdbcValuesMetadata(final ResultSetAccess resultSetAccess) {
            this.resultSetAccess = resultSetAccess;
        }
        
        private void initializeArrays() {
            final int columnCount = this.resultSetAccess.getColumnCount();
            this.columnNames = new String[columnCount];
            this.types = new BasicType[columnCount];
        }
        
        @Override
        public int getColumnCount() {
            if (this.columnNames == null) {
                this.initializeArrays();
            }
            return this.columnNames.length;
        }
        
        @Override
        public int resolveColumnPosition(final String columnName) {
            if (this.columnNames == null) {
                this.initializeArrays();
            }
            int position;
            if (this.columnNames == null) {
                position = this.resultSetAccess.resolveColumnPosition(columnName);
                this.columnNames[position - 1] = columnName;
            }
            else if ((position = ArrayHelper.indexOf(this.columnNames, columnName) + 1) == 0) {
                position = this.resultSetAccess.resolveColumnPosition(columnName);
                this.columnNames[position - 1] = columnName;
            }
            return position;
        }
        
        @Override
        public String resolveColumnName(final int position) {
            if (this.columnNames == null) {
                this.initializeArrays();
            }
            String name;
            if (this.columnNames == null) {
                name = this.resultSetAccess.resolveColumnName(position);
                this.columnNames[position - 1] = name;
            }
            else if ((name = this.columnNames[position - 1]) == null) {
                name = this.resultSetAccess.resolveColumnName(position);
                this.columnNames[position - 1] = name;
            }
            return name;
        }
        
        @Override
        public <J> BasicType<J> resolveType(final int position, final JavaType<J> explicitJavaType, final TypeConfiguration typeConfiguration) {
            if (this.columnNames == null) {
                this.initializeArrays();
            }
            final BasicType<J> basicType = this.resultSetAccess.resolveType(position, explicitJavaType, typeConfiguration);
            return (BasicType<J>)(this.types[position - 1] = basicType);
        }
        
        public CachedJdbcValuesMetadata resolveMetadataForCache() {
            if (this.columnNames == null) {
                return null;
            }
            return new CachedJdbcValuesMetadata(this.columnNames, this.types);
        }
    }
}
