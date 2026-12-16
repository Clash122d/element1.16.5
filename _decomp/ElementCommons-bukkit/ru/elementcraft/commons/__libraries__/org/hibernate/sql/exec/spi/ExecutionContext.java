// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.resource.jdbc.spi.LogicalConnectionImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityHolder;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.CollectionKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryParameterBindings;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.LoadQueryInfluencers;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;

public interface ExecutionContext
{
    default boolean isScrollResult() {
        return false;
    }
    
    SharedSessionContractImplementor getSession();
    
    QueryOptions getQueryOptions();
    
    LoadQueryInfluencers getLoadQueryInfluencers();
    
    QueryParameterBindings getQueryParameterBindings();
    
    Callback getCallback();
    
    default boolean hasCallbackActions() {
        final Callback callback = this.getCallback();
        return callback != null && callback.hasAfterLoadActions();
    }
    
    String getQueryIdentifier(final String p0);
    
    default CollectionKey getCollectionKey() {
        return null;
    }
    
    default Object getEntityInstance() {
        return null;
    }
    
    default Object getEntityId() {
        return null;
    }
    
    default String getEntityUniqueKeyAttributePath() {
        return null;
    }
    
    default Object getEntityUniqueKey() {
        return null;
    }
    
    default EntityMappingType getRootEntityDescriptor() {
        return null;
    }
    
    default void registerLoadingEntityHolder(final EntityHolder holder) {
    }
    
    default void afterStatement(final LogicalConnectionImplementor logicalConnection) {
        logicalConnection.afterStatement();
    }
    
    default boolean hasQueryExecutionToBeAddedToStatistics() {
        return false;
    }
    
    default boolean upgradeLocks() {
        return false;
    }
}
