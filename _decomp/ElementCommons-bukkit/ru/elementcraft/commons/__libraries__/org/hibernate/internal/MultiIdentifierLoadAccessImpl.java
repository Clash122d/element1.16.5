// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.internal.LoaderHelper;
import java.util.Collections;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventSource;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.RootGraph;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.GraphSemantic;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.spi.RootGraphImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.CacheMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.spi.MultiIdLoadOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.MultiIdentifierLoadAccess;

class MultiIdentifierLoadAccessImpl<T> implements MultiIdentifierLoadAccess<T>, MultiIdLoadOptions
{
    private final SessionImpl session;
    private final EntityPersister entityPersister;
    private LockOptions lockOptions;
    private CacheMode cacheMode;
    private RootGraphImplementor<T> rootGraph;
    private GraphSemantic graphSemantic;
    private Integer batchSize;
    private boolean sessionCheckingEnabled;
    private boolean returnOfDeletedEntitiesEnabled;
    private boolean orderedReturnEnabled;
    
    public MultiIdentifierLoadAccessImpl(final SessionImpl session, final EntityPersister entityPersister) {
        this.orderedReturnEnabled = true;
        this.session = session;
        this.entityPersister = entityPersister;
    }
    
    @Override
    public LockOptions getLockOptions() {
        return this.lockOptions;
    }
    
    @Override
    public final MultiIdentifierLoadAccess<T> with(final LockOptions lockOptions) {
        this.lockOptions = lockOptions;
        return this;
    }
    
    @Override
    public MultiIdentifierLoadAccess<T> with(final CacheMode cacheMode) {
        this.cacheMode = cacheMode;
        return this;
    }
    
    @Override
    public MultiIdentifierLoadAccess<T> with(final RootGraph<T> graph, final GraphSemantic semantic) {
        this.rootGraph = (RootGraphImplementor)graph;
        this.graphSemantic = semantic;
        return this;
    }
    
    @Override
    public Integer getBatchSize() {
        return this.batchSize;
    }
    
    @Override
    public MultiIdentifierLoadAccess<T> withBatchSize(final int batchSize) {
        if (batchSize < 1) {
            this.batchSize = null;
        }
        else {
            this.batchSize = batchSize;
        }
        return this;
    }
    
    @Override
    public boolean isSessionCheckingEnabled() {
        return this.sessionCheckingEnabled;
    }
    
    @Override
    public boolean isSecondLevelCacheCheckingEnabled() {
        return this.cacheMode == CacheMode.NORMAL || this.cacheMode == CacheMode.GET;
    }
    
    @Override
    public MultiIdentifierLoadAccess<T> enableSessionCheck(final boolean enabled) {
        this.sessionCheckingEnabled = enabled;
        return this;
    }
    
    @Override
    public boolean isReturnOfDeletedEntitiesEnabled() {
        return this.returnOfDeletedEntitiesEnabled;
    }
    
    @Override
    public MultiIdentifierLoadAccess<T> enableReturnOfDeletedEntities(final boolean enabled) {
        this.returnOfDeletedEntitiesEnabled = enabled;
        return this;
    }
    
    @Override
    public boolean isOrderReturnEnabled() {
        return this.orderedReturnEnabled;
    }
    
    @Override
    public MultiIdentifierLoadAccess<T> enableOrderedReturn(final boolean enabled) {
        this.orderedReturnEnabled = enabled;
        return this;
    }
    
    @Override
    public <K> List<T> multiLoad(final K... ids) {
        return (List<T>)this.perform(() -> this.entityPersister.multiLoad(ids, this.session, this));
    }
    
    public List<T> perform(final Supplier<List<T>> executor) {
        final CacheMode sessionCacheMode = this.session.getCacheMode();
        boolean cacheModeChanged = false;
        if (this.cacheMode != null && this.cacheMode != sessionCacheMode) {
            this.session.setCacheMode(this.cacheMode);
            cacheModeChanged = true;
        }
        try {
            if (this.graphSemantic != null) {
                if (this.rootGraph == null) {
                    throw new IllegalArgumentException("Graph semantic specified, but no RootGraph was supplied");
                }
                this.session.getLoadQueryInfluencers().getEffectiveEntityGraph().applyGraph(this.rootGraph, this.graphSemantic);
            }
            try {
                return executor.get();
            }
            finally {
                if (this.graphSemantic != null) {
                    this.session.getLoadQueryInfluencers().getEffectiveEntityGraph().clear();
                }
            }
        }
        finally {
            if (cacheModeChanged) {
                this.session.setCacheMode(sessionCacheMode);
            }
        }
    }
    
    @Override
    public <K> List<T> multiLoad(final List<K> ids) {
        if (ids.isEmpty()) {
            return Collections.emptyList();
        }
        return (List<T>)this.perform(() -> this.entityPersister.multiLoad(ids.toArray(LoaderHelper.createTypedArray(ids.get(0).getClass(), ids.size())), this.session, this));
    }
}
