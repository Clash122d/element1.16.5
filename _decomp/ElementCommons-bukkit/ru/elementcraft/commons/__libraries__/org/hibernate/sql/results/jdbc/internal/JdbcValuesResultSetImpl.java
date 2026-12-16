// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.JDBCException;
import ru.elementcraft.commons.__libraries__.org.hibernate.exception.LockTimeoutException;
import ru.elementcraft.commons.__libraries__.org.hibernate.exception.DataException;
import ru.elementcraft.commons.__libraries__.org.hibernate.QueryTimeoutException;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.ExecutionException;
import java.util.Arrays;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.RowProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.QueryResultsCache;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.caching.internal.QueryCachePutManagerEnabledImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.Limit;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.QueryKey;
import java.util.BitSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlSelection;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.ExecutionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.JdbcValuesMapping;
import java.sql.ResultSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.caching.QueryCachePutManager;

public class JdbcValuesResultSetImpl extends AbstractJdbcValues
{
    private final QueryCachePutManager queryCachePutManager;
    private final ResultSet resultSet;
    private final ResultSetAccess resultSetAccess;
    private final JdbcValuesMapping valuesMapping;
    private final ExecutionContext executionContext;
    private final boolean usesFollowOnLocking;
    private final int resultCountEstimate;
    private final SqlSelection[] sqlSelections;
    private final BitSet initializedIndexes;
    private final Object[] currentRowJdbcValues;
    private final int[] valueIndexesToCacheIndexes;
    private final int rowToCacheSize;
    private int resultCount;
    
    public JdbcValuesResultSetImpl(final ResultSetAccess resultSetAccess, final QueryKey queryCacheKey, final String queryIdentifier, final QueryOptions queryOptions, final boolean usesFollowOnLocking, final JdbcValuesMapping valuesMapping, final CachedJdbcValuesMetadata metadataForCache, final ExecutionContext executionContext) {
        this.queryCachePutManager = resolveQueryCachePutManager(executionContext, queryOptions, queryCacheKey, queryIdentifier, metadataForCache);
        this.resultSetAccess = resultSetAccess;
        this.resultSet = resultSetAccess.getResultSet();
        this.valuesMapping = valuesMapping;
        this.executionContext = executionContext;
        this.usesFollowOnLocking = usesFollowOnLocking;
        this.resultCountEstimate = this.determineResultCountEstimate(resultSetAccess, queryOptions, executionContext);
        final int rowSize = valuesMapping.getRowSize();
        this.sqlSelections = new SqlSelection[rowSize];
        for (final SqlSelection selection : valuesMapping.getSqlSelections()) {
            this.sqlSelections[selection.getValuesArrayPosition()] = selection;
        }
        this.initializedIndexes = new BitSet(rowSize);
        this.currentRowJdbcValues = new Object[rowSize];
        if (this.queryCachePutManager == null) {
            this.valueIndexesToCacheIndexes = null;
            this.rowToCacheSize = -1;
        }
        else {
            this.valueIndexesToCacheIndexes = valuesMapping.getValueIndexesToCacheIndexes();
            final int rowToCacheSize = valuesMapping.getRowToCacheSize();
            assert rowToCacheSize > 0;
            int cacheIndex;
            if ((cacheIndex = rowToCacheSize) == 1) {
                for (int i = 0; i < this.valueIndexesToCacheIndexes.length; ++i) {
                    if (this.valueIndexesToCacheIndexes[i] != -1) {
                        cacheIndex = -i;
                        break;
                    }
                }
            }
            this.rowToCacheSize = cacheIndex;
        }
    }
    
    private int determineResultCountEstimate(final ResultSetAccess resultSetAccess, final QueryOptions queryOptions, final ExecutionContext executionContext) {
        final Limit limit = queryOptions.getLimit();
        if (limit != null && limit.getMaxRows() != null) {
            return limit.getMaxRows();
        }
        final int resultCountEstimate = resultSetAccess.getResultCountEstimate();
        if (resultCountEstimate > 0) {
            return resultCountEstimate;
        }
        return -1;
    }
    
    private static QueryCachePutManager resolveQueryCachePutManager(final ExecutionContext executionContext, final QueryOptions queryOptions, final QueryKey queryCacheKey, final String queryIdentifier, final CachedJdbcValuesMetadata metadataForCache) {
        if (queryCacheKey != null) {
            final SessionFactoryImplementor factory = executionContext.getSession().getFactory();
            final QueryResultsCache queryCache = factory.getCache().getQueryResultsCache(queryOptions.getResultCacheRegionName());
            return new QueryCachePutManagerEnabledImpl(queryCache, factory.getStatistics(), queryCacheKey, queryIdentifier, metadataForCache);
        }
        return null;
    }
    
    @Override
    protected final boolean processNext(final RowProcessingState rowProcessingState) {
        return this.advance(this.advanceNext());
    }
    
    @Override
    protected boolean processPrevious(final RowProcessingState rowProcessingState) {
        return this.advance(this.advancePrevious());
    }
    
    @Override
    protected boolean processScroll(final int numberOfRows, final RowProcessingState rowProcessingState) {
        return this.advance(this.scrollRows(numberOfRows));
    }
    
    private boolean scrollRows(final int numberOfRows) {
        try {
            return this.resultSet.relative(numberOfRows);
        }
        catch (final SQLException e) {
            throw this.makeExecutionException("Error advancing (scroll) ResultSet position", e);
        }
    }
    
    @Override
    public int getPosition() {
        try {
            return this.resultSet.getRow() - 1;
        }
        catch (final SQLException e) {
            throw this.makeExecutionException("Error calling ResultSet#getRow", e);
        }
    }
    
    @Override
    protected boolean processPosition(final int position, final RowProcessingState rowProcessingState) {
        return this.advance(this.advanceToPosition(position));
    }
    
    private boolean advanceToPosition(final int position) {
        try {
            return this.resultSet.absolute(position);
        }
        catch (final SQLException e) {
            throw this.makeExecutionException("Error advancing (scroll) ResultSet position", e);
        }
    }
    
    @Override
    public boolean isBeforeFirst(final RowProcessingState rowProcessingState) {
        try {
            return this.resultSet.isBeforeFirst();
        }
        catch (final SQLException e) {
            throw this.makeExecutionException("Error calling ResultSet#isBeforeFirst()", e);
        }
    }
    
    @Override
    public void beforeFirst(final RowProcessingState rowProcessingState) {
        try {
            this.resultSet.beforeFirst();
            Arrays.fill(this.currentRowJdbcValues, null);
        }
        catch (final SQLException e) {
            throw this.makeExecutionException("Error calling ResultSet#beforeFirst()", e);
        }
    }
    
    @Override
    public boolean isFirst(final RowProcessingState rowProcessingState) {
        try {
            return this.resultSet.isFirst();
        }
        catch (final SQLException e) {
            throw this.makeExecutionException("Error calling ResultSet#isFirst()", e);
        }
    }
    
    @Override
    public boolean first(final RowProcessingState rowProcessingState) {
        return this.advance(this.advanceToFirst());
    }
    
    @Override
    public boolean isAfterLast(final RowProcessingState rowProcessingState) {
        try {
            return this.resultSet.isAfterLast();
        }
        catch (final SQLException e) {
            throw this.makeExecutionException("Error calling ResultSet#isAfterLast()", e);
        }
    }
    
    @Override
    public void afterLast(final RowProcessingState rowProcessingState) {
        try {
            this.resultSet.afterLast();
            Arrays.fill(this.currentRowJdbcValues, null);
        }
        catch (final SQLException e) {
            throw this.makeExecutionException("Error calling ResultSet#afterLast()", e);
        }
    }
    
    @Override
    public boolean isLast(final RowProcessingState rowProcessingState) {
        try {
            return this.resultSet.isLast();
        }
        catch (final SQLException e) {
            throw this.makeExecutionException("Error calling ResultSet#isLast()", e);
        }
    }
    
    @Override
    public boolean last(final RowProcessingState rowProcessingState) {
        return this.advance(this.advanceToLast());
    }
    
    private boolean advanceNext() {
        try {
            return this.resultSet.next();
        }
        catch (final SQLException e) {
            throw this.makeExecutionException("Error advancing (next) ResultSet position", e);
        }
    }
    
    private boolean advanceToLast() {
        try {
            return this.resultSet.last();
        }
        catch (final SQLException e) {
            throw this.makeExecutionException("Error advancing (last) ResultSet position", e);
        }
    }
    
    private boolean advanceToFirst() {
        try {
            return this.resultSet.first();
        }
        catch (final SQLException e) {
            throw this.makeExecutionException("Error advancing (first) ResultSet position", e);
        }
    }
    
    private boolean advancePrevious() {
        try {
            return this.resultSet.previous();
        }
        catch (final SQLException e) {
            throw this.makeExecutionException("Error advancing (previous) ResultSet position", e);
        }
    }
    
    private boolean advance(final boolean hasResult) {
        if (!hasResult) {
            return false;
        }
        this.readCurrentRowValues();
        return true;
    }
    
    private ExecutionException makeExecutionException(final String message, final SQLException cause) {
        final JDBCException jdbcException = this.executionContext.getSession().getJdbcServices().getSqlExceptionHelper().convert(cause, message);
        if (jdbcException instanceof QueryTimeoutException || jdbcException instanceof DataException || jdbcException instanceof LockTimeoutException) {
            throw jdbcException;
        }
        return new ExecutionException(message + " [" + cause.getMessage(), (Throwable)jdbcException);
    }
    
    public void readCurrentRowValues() {
        this.initializedIndexes.clear();
    }
    
    @Override
    public final void finishUp(final SharedSessionContractImplementor session) {
        if (this.queryCachePutManager != null) {
            this.queryCachePutManager.finishUp(this.resultCount, session);
        }
        this.resultSetAccess.release();
    }
    
    @Override
    public JdbcValuesMapping getValuesMapping() {
        return this.valuesMapping;
    }
    
    @Override
    public boolean usesFollowOnLocking() {
        return this.usesFollowOnLocking;
    }
    
    @Override
    public void finishRowProcessing(final RowProcessingState rowProcessingState, final boolean wasAdded) {
        if (this.queryCachePutManager != null) {
            if (wasAdded) {
                ++this.resultCount;
            }
            Object objectToCache;
            if (this.valueIndexesToCacheIndexes == null) {
                objectToCache = Arrays.copyOf(this.currentRowJdbcValues, this.currentRowJdbcValues.length);
            }
            else if (this.rowToCacheSize < 1) {
                if (!wasAdded) {
                    return;
                }
                objectToCache = this.currentRowJdbcValues[-this.rowToCacheSize];
            }
            else {
                final Object[] rowToCache = new Object[this.rowToCacheSize];
                for (int i = 0; i < this.currentRowJdbcValues.length; ++i) {
                    final int cacheIndex = this.valueIndexesToCacheIndexes[i];
                    if (cacheIndex != -1) {
                        rowToCache[cacheIndex] = (this.initializedIndexes.get(i) ? this.currentRowJdbcValues[i] : null);
                    }
                }
                objectToCache = rowToCache;
            }
            this.queryCachePutManager.registerJdbcRow(objectToCache);
        }
    }
    
    @Override
    public Object getCurrentRowValue(final int valueIndex) {
        if (!this.initializedIndexes.get(valueIndex)) {
            this.initializedIndexes.set(valueIndex);
            final SqlSelection sqlSelection = this.sqlSelections[valueIndex];
            try {
                this.currentRowJdbcValues[valueIndex] = sqlSelection.getJdbcValueExtractor().extract(this.resultSet, sqlSelection.getJdbcResultSetIndex(), this.executionContext.getSession());
            }
            catch (final SQLException e) {
                throw this.executionContext.getSession().getJdbcServices().getSqlExceptionHelper().convert(e, "Could not extract column [" + sqlSelection.getJdbcResultSetIndex() + "] from JDBC ResultSet");
            }
        }
        return this.currentRowJdbcValues[valueIndex];
    }
    
    @Override
    public void setFetchSize(final int fetchSize) {
        try {
            this.resultSet.setFetchSize(fetchSize);
        }
        catch (final SQLException e) {
            throw this.makeExecutionException("Error calling ResultSet.setFetchSize()", e);
        }
    }
    
    @Override
    public int getResultCountEstimate() {
        return this.resultCountEstimate;
    }
}
