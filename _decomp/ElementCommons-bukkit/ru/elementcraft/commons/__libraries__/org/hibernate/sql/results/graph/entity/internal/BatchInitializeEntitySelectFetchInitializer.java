// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.entity.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.log.LoggingHelper;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityKey;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.InitializerData;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.RowProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.AssemblerCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.ToOneAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.InitializerParent;

public class BatchInitializeEntitySelectFetchInitializer extends AbstractBatchEntitySelectFetchInitializer<BatchInitializeEntitySelectFetchInitializerData>
{
    public BatchInitializeEntitySelectFetchInitializer(final InitializerParent<?> parent, final ToOneAttributeMapping referencedModelPart, final NavigablePath fetchedNavigable, final EntityPersister concreteDescriptor, final DomainResult<?> keyResult, final boolean affectedByFilter, final AssemblerCreationState creationState) {
        super(parent, referencedModelPart, fetchedNavigable, concreteDescriptor, keyResult, affectedByFilter, creationState);
    }
    
    @Override
    protected InitializerData createInitializerData(final RowProcessingState rowProcessingState) {
        return new BatchInitializeEntitySelectFetchInitializerData(this, rowProcessingState);
    }
    
    @Override
    protected void registerResolutionListener(final BatchInitializeEntitySelectFetchInitializerData data) {
    }
    
    @Override
    protected void registerToBatchFetchQueue(final BatchInitializeEntitySelectFetchInitializerData data) {
        super.registerToBatchFetchQueue(data);
        data.setInstance(data.getRowProcessingState().getSession().internalLoad(data.entityKey.getEntityName(), data.entityKey.getIdentifier(), false, false));
        HashSet<EntityKey> toBatchLoad = data.toBatchLoad;
        if (toBatchLoad == null) {
            final HashSet<EntityKey> toBatchLoad2 = new HashSet<EntityKey>();
            data.toBatchLoad = toBatchLoad2;
            toBatchLoad = toBatchLoad2;
        }
        toBatchLoad.add(data.entityKey);
    }
    
    @Override
    public void endLoading(final BatchInitializeEntitySelectFetchInitializerData data) {
        super.endLoading(data);
        final HashSet<EntityKey> toBatchLoad = data.toBatchLoad;
        if (toBatchLoad != null) {
            final SharedSessionContractImplementor session = data.getRowProcessingState().getSession();
            for (final EntityKey key : toBatchLoad) {
                AbstractBatchEntitySelectFetchInitializer.loadInstance(key, this.toOneMapping, this.affectedByFilter, session);
            }
            data.toBatchLoad = null;
        }
    }
    
    @Override
    public String toString() {
        return "BatchInitializeEntitySelectFetchInitializer(" + LoggingHelper.toLoggableString(this.getNavigablePath());
    }
    
    public static class BatchInitializeEntitySelectFetchInitializerData extends AbstractBatchEntitySelectFetchInitializerData
    {
        private HashSet<EntityKey> toBatchLoad;
        
        public BatchInitializeEntitySelectFetchInitializerData(final BatchInitializeEntitySelectFetchInitializer initializer, final RowProcessingState rowProcessingState) {
            super(initializer, rowProcessingState);
        }
    }
}
