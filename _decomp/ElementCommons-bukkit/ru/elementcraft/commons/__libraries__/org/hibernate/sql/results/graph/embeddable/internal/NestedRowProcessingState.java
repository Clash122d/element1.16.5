// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.embeddable.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.resource.jdbc.spi.LogicalConnectionImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityHolder;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.CollectionKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.Callback;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryParameterBindings;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.entity.EntityFetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.spi.RowReader;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.JdbcValuesSourceProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.InitializerData;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.RowProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal.BaseExecutionContext;

public class NestedRowProcessingState extends BaseExecutionContext implements RowProcessingState
{
    private final AggregateEmbeddableInitializerImpl aggregateEmbeddableInitializer;
    final RowProcessingState processingState;
    
    public NestedRowProcessingState(final AggregateEmbeddableInitializerImpl aggregateEmbeddableInitializer, final RowProcessingState processingState) {
        super(processingState.getSession());
        this.aggregateEmbeddableInitializer = aggregateEmbeddableInitializer;
        this.processingState = processingState;
    }
    
    public static NestedRowProcessingState wrap(final AggregateEmbeddableInitializerImpl aggregateEmbeddableInitializer, final RowProcessingState processingState) {
        if (processingState instanceof NestedRowProcessingState) {
            return new NestedRowProcessingState(aggregateEmbeddableInitializer, ((NestedRowProcessingState)processingState).processingState);
        }
        return new NestedRowProcessingState(aggregateEmbeddableInitializer, processingState);
    }
    
    @Override
    public Object getJdbcValue(final int position) {
        final Object[] jdbcValue = this.aggregateEmbeddableInitializer.getJdbcValues(this.processingState);
        return (jdbcValue == null) ? null : jdbcValue[position];
    }
    
    @Override
    public RowProcessingState unwrap() {
        return this.processingState;
    }
    
    @Override
    public <T extends InitializerData> T getInitializerData(final int initializerId) {
        return this.processingState.getInitializerData(initializerId);
    }
    
    @Override
    public void setInitializerData(final int initializerId, final InitializerData state) {
        this.processingState.setInitializerData(initializerId, state);
    }
    
    @Override
    public JdbcValuesSourceProcessingState getJdbcValuesSourceProcessingState() {
        return this.processingState.getJdbcValuesSourceProcessingState();
    }
    
    @Override
    public LockMode determineEffectiveLockMode(final String alias) {
        return this.processingState.determineEffectiveLockMode(alias);
    }
    
    @Override
    public boolean needsResolveState() {
        return this.processingState.needsResolveState();
    }
    
    @Override
    public RowReader<?> getRowReader() {
        return this.processingState.getRowReader();
    }
    
    @Override
    public void registerNonExists(final EntityFetch fetch) {
        this.processingState.registerNonExists(fetch);
    }
    
    @Override
    public boolean isQueryCacheHit() {
        return this.processingState.isQueryCacheHit();
    }
    
    @Override
    public void finishRowProcessing(final boolean wasAdded) {
        this.processingState.finishRowProcessing(wasAdded);
    }
    
    @Override
    public QueryOptions getQueryOptions() {
        return this.processingState.getQueryOptions();
    }
    
    @Override
    public QueryParameterBindings getQueryParameterBindings() {
        return this.processingState.getQueryParameterBindings();
    }
    
    @Override
    public boolean isScrollResult() {
        return this.processingState.isScrollResult();
    }
    
    @Override
    public Callback getCallback() {
        return this.processingState.getCallback();
    }
    
    @Override
    public boolean hasCallbackActions() {
        return this.processingState.hasCallbackActions();
    }
    
    @Override
    public CollectionKey getCollectionKey() {
        return this.processingState.getCollectionKey();
    }
    
    @Override
    public Object getEntityInstance() {
        return this.processingState.getEntityInstance();
    }
    
    @Override
    public Object getEntityId() {
        return this.processingState.getEntityId();
    }
    
    @Override
    public String getEntityUniqueKeyAttributePath() {
        return this.processingState.getEntityUniqueKeyAttributePath();
    }
    
    @Override
    public Object getEntityUniqueKey() {
        return this.processingState.getEntityUniqueKey();
    }
    
    @Override
    public EntityMappingType getRootEntityDescriptor() {
        return this.processingState.getRootEntityDescriptor();
    }
    
    @Override
    public void registerLoadingEntityHolder(final EntityHolder holder) {
        this.processingState.registerLoadingEntityHolder(holder);
    }
    
    @Override
    public void afterStatement(final LogicalConnectionImplementor logicalConnection) {
        this.processingState.afterStatement(logicalConnection);
    }
    
    @Override
    public boolean hasQueryExecutionToBeAddedToStatistics() {
        return this.processingState.hasQueryExecutionToBeAddedToStatistics();
    }
}
