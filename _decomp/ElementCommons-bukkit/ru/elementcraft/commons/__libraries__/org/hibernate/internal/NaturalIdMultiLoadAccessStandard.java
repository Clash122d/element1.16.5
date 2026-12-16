// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EffectiveEntityGraph;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.LoadQueryInfluencers;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.RootGraph;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.GraphSemantic;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.spi.RootGraphImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.CacheMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.spi.MultiNaturalIdLoadOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.NaturalIdMultiLoadAccess;

public class NaturalIdMultiLoadAccessStandard<T> implements NaturalIdMultiLoadAccess<T>, MultiNaturalIdLoadOptions
{
    private final EntityPersister entityDescriptor;
    private final SessionImpl session;
    private LockOptions lockOptions;
    private CacheMode cacheMode;
    private RootGraphImplementor<T> rootGraph;
    private GraphSemantic graphSemantic;
    private Integer batchSize;
    private boolean returnOfDeletedEntitiesEnabled;
    private boolean orderedReturnEnabled;
    
    public NaturalIdMultiLoadAccessStandard(final EntityPersister entityDescriptor, final SessionImpl session) {
        this.orderedReturnEnabled = true;
        this.entityDescriptor = entityDescriptor;
        this.session = session;
    }
    
    @Override
    public NaturalIdMultiLoadAccess<T> with(final LockOptions lockOptions) {
        this.lockOptions = lockOptions;
        return this;
    }
    
    @Override
    public NaturalIdMultiLoadAccess<T> with(final CacheMode cacheMode) {
        this.cacheMode = cacheMode;
        return this;
    }
    
    @Override
    public NaturalIdMultiLoadAccess<T> with(final RootGraph<T> graph, final GraphSemantic semantic) {
        this.rootGraph = (RootGraphImplementor)graph;
        this.graphSemantic = semantic;
        return this;
    }
    
    @Override
    public NaturalIdMultiLoadAccess<T> withBatchSize(final int batchSize) {
        this.batchSize = batchSize;
        return this;
    }
    
    @Override
    public NaturalIdMultiLoadAccess<T> enableReturnOfDeletedEntities(final boolean enabled) {
        this.returnOfDeletedEntitiesEnabled = enabled;
        return this;
    }
    
    @Override
    public NaturalIdMultiLoadAccess<T> enableOrderedReturn(final boolean enabled) {
        this.orderedReturnEnabled = enabled;
        return this;
    }
    
    @Override
    public List<T> multiLoad(final Object... ids) {
        final CacheMode sessionCacheMode = this.session.getCacheMode();
        boolean cacheModeChanged = false;
        if (this.cacheMode != null && this.cacheMode != sessionCacheMode) {
            this.session.setCacheMode(this.cacheMode);
            cacheModeChanged = true;
        }
        final LoadQueryInfluencers loadQueryInfluencers = this.session.getLoadQueryInfluencers();
        try {
            final EffectiveEntityGraph effectiveEntityGraph = loadQueryInfluencers.getEffectiveEntityGraph();
            final GraphSemantic initialGraphSemantic = effectiveEntityGraph.getSemantic();
            final RootGraphImplementor<?> initialGraph = effectiveEntityGraph.getGraph();
            final boolean hadInitialGraph = initialGraphSemantic != null;
            if (this.graphSemantic != null) {
                if (this.rootGraph == null) {
                    throw new IllegalArgumentException("Graph semantic specified, but no RootGraph was supplied");
                }
                effectiveEntityGraph.applyGraph(this.rootGraph, this.graphSemantic);
            }
            try {
                this.session.autoFlushIfRequired(CollectionHelper.setOf((String[])this.entityDescriptor.getQuerySpaces()));
                return (List<T>)this.entityDescriptor.getMultiNaturalIdLoader().multiLoad(ids, this, this.session);
            }
            finally {
                if (this.graphSemantic != null) {
                    if (hadInitialGraph) {
                        effectiveEntityGraph.applyGraph(initialGraph, initialGraphSemantic);
                    }
                    else {
                        effectiveEntityGraph.clear();
                    }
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
    public List<T> multiLoad(final List<?> ids) {
        return this.multiLoad(ids.toArray(new Object[0]));
    }
    
    @Override
    public boolean isReturnOfDeletedEntitiesEnabled() {
        return this.returnOfDeletedEntitiesEnabled;
    }
    
    @Override
    public boolean isOrderReturnEnabled() {
        return this.orderedReturnEnabled;
    }
    
    @Override
    public LockOptions getLockOptions() {
        return this.lockOptions;
    }
    
    @Override
    public Integer getBatchSize() {
        return this.batchSize;
    }
}
