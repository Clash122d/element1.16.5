// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import java.util.Iterator;
import java.util.function.Consumer;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import java.util.HashMap;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PostLoadEvent;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PreLoadEvent;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.collection.LoadingCollectionEntry;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.CollectionKey;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityHolder;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.JdbcValuesSourceProcessingOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.ExecutionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.JdbcValuesSourceProcessingState;

public class JdbcValuesSourceProcessingStateStandardImpl implements JdbcValuesSourceProcessingState
{
    private static final CoreMessageLogger LOG;
    private final ExecutionContext executionContext;
    private final JdbcValuesSourceProcessingOptions processingOptions;
    private List<EntityHolder> loadingEntityHolders;
    private List<EntityHolder> reloadedEntityHolders;
    private Map<CollectionKey, LoadingCollectionEntry> loadingCollectionMap;
    private final PreLoadEvent preLoadEvent;
    private final PostLoadEvent postLoadEvent;
    
    public JdbcValuesSourceProcessingStateStandardImpl(final ExecutionContext executionContext, final JdbcValuesSourceProcessingOptions processingOptions) {
        this.executionContext = executionContext;
        this.processingOptions = processingOptions;
        if (executionContext.getSession().isEventSource()) {
            final EventSource eventSource = executionContext.getSession().asEventSource();
            this.preLoadEvent = new PreLoadEvent(eventSource);
            this.postLoadEvent = new PostLoadEvent(eventSource);
        }
        else {
            this.preLoadEvent = null;
            this.postLoadEvent = null;
        }
    }
    
    @Override
    public ExecutionContext getExecutionContext() {
        return this.executionContext;
    }
    
    @Override
    public QueryOptions getQueryOptions() {
        return this.executionContext.getQueryOptions();
    }
    
    @Override
    public JdbcValuesSourceProcessingOptions getProcessingOptions() {
        return this.processingOptions;
    }
    
    @Override
    public PreLoadEvent getPreLoadEvent() {
        return this.preLoadEvent;
    }
    
    @Override
    public PostLoadEvent getPostLoadEvent() {
        return this.postLoadEvent;
    }
    
    @Override
    public void registerLoadingEntityHolder(final EntityHolder holder) {
        if (this.loadingEntityHolders == null) {
            this.loadingEntityHolders = new ArrayList<EntityHolder>();
        }
        this.loadingEntityHolders.add(holder);
    }
    
    @Override
    public List<EntityHolder> getLoadingEntityHolders() {
        return this.loadingEntityHolders;
    }
    
    @Override
    public void registerReloadedEntityHolder(final EntityHolder holder) {
        if (this.reloadedEntityHolders == null) {
            this.reloadedEntityHolders = new ArrayList<EntityHolder>();
        }
        this.reloadedEntityHolders.add(holder);
    }
    
    @Override
    public List<EntityHolder> getReloadedEntityHolders() {
        return this.reloadedEntityHolders;
    }
    
    @Override
    public LoadingCollectionEntry findLoadingCollectionLocally(final CollectionKey key) {
        if (this.loadingCollectionMap == null) {
            return null;
        }
        return this.loadingCollectionMap.get(key);
    }
    
    @Override
    public void registerLoadingCollection(final CollectionKey key, final LoadingCollectionEntry loadingCollectionEntry) {
        if (this.loadingCollectionMap == null) {
            this.loadingCollectionMap = new HashMap<CollectionKey, LoadingCollectionEntry>();
        }
        this.loadingCollectionMap.put(key, loadingCollectionEntry);
    }
    
    @Override
    public SharedSessionContractImplementor getSession() {
        return this.executionContext.getSession();
    }
    
    @Override
    public void finishUp(final boolean registerSubselects) {
        this.finishLoadingCollections();
        Consumer<EntityHolder> holderConsumer;
        if (registerSubselects) {
            final ExecutionContext executionContext = this.executionContext;
            Objects.requireNonNull(executionContext);
            holderConsumer = executionContext::registerLoadingEntityHolder;
        }
        else {
            holderConsumer = null;
        }
        this.executionContext.getSession().getPersistenceContextInternal().postLoad(this, holderConsumer);
    }
    
    private boolean isReadOnly() {
        if (this.getQueryOptions().isReadOnly() != null) {
            return this.getQueryOptions().isReadOnly();
        }
        return this.executionContext.getSession() instanceof EventSource && this.executionContext.getSession().isDefaultReadOnly();
    }
    
    private void finishLoadingCollections() {
        if (this.loadingCollectionMap != null) {
            for (final LoadingCollectionEntry loadingCollectionEntry : this.loadingCollectionMap.values()) {
                loadingCollectionEntry.finishLoading(this.getExecutionContext());
            }
            this.loadingCollectionMap = null;
        }
    }
    
    static {
        LOG = CoreLogging.messageLogger(JdbcValuesSourceProcessingStateStandardImpl.class);
    }
}
