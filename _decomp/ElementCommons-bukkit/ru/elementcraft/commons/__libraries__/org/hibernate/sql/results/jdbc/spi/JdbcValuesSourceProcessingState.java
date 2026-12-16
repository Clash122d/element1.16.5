// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.collection.LoadingCollectionEntry;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.CollectionKey;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityHolder;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PostLoadEvent;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PreLoadEvent;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.ExecutionContext;

public interface JdbcValuesSourceProcessingState
{
    ExecutionContext getExecutionContext();
    
    SharedSessionContractImplementor getSession();
    
    default QueryOptions getQueryOptions() {
        return this.getExecutionContext().getQueryOptions();
    }
    
    JdbcValuesSourceProcessingOptions getProcessingOptions();
    
    PreLoadEvent getPreLoadEvent();
    
    PostLoadEvent getPostLoadEvent();
    
    void registerLoadingEntityHolder(final EntityHolder p0);
    
    List<EntityHolder> getLoadingEntityHolders();
    
    void registerReloadedEntityHolder(final EntityHolder p0);
    
    List<EntityHolder> getReloadedEntityHolders();
    
    LoadingCollectionEntry findLoadingCollectionLocally(final CollectionKey p0);
    
    void registerLoadingCollection(final CollectionKey p0, final LoadingCollectionEntry p1);
    
    void finishUp(final boolean p0);
}
