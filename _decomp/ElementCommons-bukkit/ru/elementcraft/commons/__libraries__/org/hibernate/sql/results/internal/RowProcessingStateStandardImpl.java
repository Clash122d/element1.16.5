// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.resource.jdbc.spi.LogicalConnectionImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityHolder;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.CollectionKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.Callback;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryParameterBindings;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.internal.JdbcValuesCacheHit;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.entity.EntityFetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.JdbcValuesSourceProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.InitializerData;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.ExecutionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.JdbcValues;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.spi.RowReader;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.internal.JdbcValuesSourceProcessingStateStandardImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.RowProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal.BaseExecutionContext;

public class RowProcessingStateStandardImpl extends BaseExecutionContext implements RowProcessingState
{
    private final JdbcValuesSourceProcessingStateStandardImpl resultSetProcessingState;
    private final RowReader<?> rowReader;
    private final JdbcValues jdbcValues;
    private final ExecutionContext executionContext;
    private final boolean needsResolveState;
    private final InitializerData[] initializerData;
    
    public RowProcessingStateStandardImpl(final JdbcValuesSourceProcessingStateStandardImpl resultSetProcessingState, final ExecutionContext executionContext, final RowReader<?> rowReader, final JdbcValues jdbcValues) {
        super(resultSetProcessingState.getSession());
        this.resultSetProcessingState = resultSetProcessingState;
        this.executionContext = executionContext;
        this.rowReader = rowReader;
        this.jdbcValues = jdbcValues;
        this.needsResolveState = (!this.isQueryCacheHit() && this.getQueryOptions().isResultCachingEnabled() == Boolean.TRUE);
        this.initializerData = new InitializerData[rowReader.getInitializerCount()];
    }
    
    @Override
    public JdbcValuesSourceProcessingState getJdbcValuesSourceProcessingState() {
        return this.resultSetProcessingState;
    }
    
    @Override
    public LockMode determineEffectiveLockMode(final String alias) {
        if (this.jdbcValues.usesFollowOnLocking()) {
            return LockMode.NONE;
        }
        final LockMode effectiveLockMode = this.resultSetProcessingState.getQueryOptions().getLockOptions().getEffectiveLockMode(alias);
        return (effectiveLockMode == LockMode.NONE) ? this.jdbcValues.getValuesMapping().determineDefaultLockMode(alias, effectiveLockMode) : effectiveLockMode;
    }
    
    @Override
    public boolean needsResolveState() {
        return this.needsResolveState;
    }
    
    @Override
    public <T extends InitializerData> T getInitializerData(final int initializerId) {
        return (T)this.initializerData[initializerId];
    }
    
    @Override
    public void setInitializerData(final int initializerId, final InitializerData state) {
        this.initializerData[initializerId] = state;
    }
    
    @Override
    public RowReader<?> getRowReader() {
        return this.rowReader;
    }
    
    public boolean next() {
        return this.jdbcValues.next(this);
    }
    
    public boolean previous() {
        return this.jdbcValues.previous(this);
    }
    
    public boolean scroll(final int i) {
        return this.jdbcValues.scroll(i, this);
    }
    
    public boolean position(final int i) {
        return this.jdbcValues.position(i, this);
    }
    
    public int getPosition() {
        return this.jdbcValues.getPosition();
    }
    
    public boolean isBeforeFirst() {
        return this.jdbcValues.isBeforeFirst(this);
    }
    
    public void beforeFirst() {
        this.jdbcValues.beforeFirst(this);
    }
    
    public boolean isFirst() {
        return this.jdbcValues.isFirst(this);
    }
    
    public boolean first() {
        return this.jdbcValues.first(this);
    }
    
    public boolean last() {
        return this.jdbcValues.last(this);
    }
    
    public boolean isLast() {
        return this.jdbcValues.isLast(this);
    }
    
    public void afterLast() {
        this.jdbcValues.afterLast(this);
    }
    
    public boolean isAfterLast() {
        return this.jdbcValues.isAfterLast(this);
    }
    
    @Override
    public Object getJdbcValue(final int position) {
        return this.jdbcValues.getCurrentRowValue(position);
    }
    
    @Override
    public void registerNonExists(final EntityFetch fetch) {
    }
    
    @Override
    public boolean isQueryCacheHit() {
        return this.jdbcValues instanceof JdbcValuesCacheHit;
    }
    
    @Override
    public void finishRowProcessing(final boolean wasAdded) {
        this.jdbcValues.finishRowProcessing(this, wasAdded);
    }
    
    @Override
    public QueryOptions getQueryOptions() {
        return this.executionContext.getQueryOptions();
    }
    
    @Override
    public QueryParameterBindings getQueryParameterBindings() {
        return this.getJdbcValuesSourceProcessingState().getExecutionContext().getQueryParameterBindings();
    }
    
    @Override
    public boolean isScrollResult() {
        return this.executionContext.isScrollResult();
    }
    
    @Override
    public Callback getCallback() {
        return this.executionContext.getCallback();
    }
    
    @Override
    public boolean hasCallbackActions() {
        return this.executionContext.hasCallbackActions();
    }
    
    @Override
    public CollectionKey getCollectionKey() {
        return this.executionContext.getCollectionKey();
    }
    
    @Override
    public Object getEntityInstance() {
        return this.executionContext.getEntityInstance();
    }
    
    @Override
    public Object getEntityId() {
        return this.executionContext.getEntityId();
    }
    
    @Override
    public String getEntityUniqueKeyAttributePath() {
        return this.executionContext.getEntityUniqueKeyAttributePath();
    }
    
    @Override
    public Object getEntityUniqueKey() {
        return this.executionContext.getEntityUniqueKey();
    }
    
    @Override
    public EntityMappingType getRootEntityDescriptor() {
        return this.executionContext.getRootEntityDescriptor();
    }
    
    @Override
    public void registerLoadingEntityHolder(final EntityHolder holder) {
        this.executionContext.registerLoadingEntityHolder(holder);
    }
    
    @Override
    public void afterStatement(final LogicalConnectionImplementor logicalConnection) {
        this.executionContext.afterStatement(logicalConnection);
    }
    
    @Override
    public boolean hasQueryExecutionToBeAddedToStatistics() {
        return this.executionContext.hasQueryExecutionToBeAddedToStatistics();
    }
    
    @Override
    public boolean upgradeLocks() {
        return this.executionContext.upgradeLocks();
    }
}
