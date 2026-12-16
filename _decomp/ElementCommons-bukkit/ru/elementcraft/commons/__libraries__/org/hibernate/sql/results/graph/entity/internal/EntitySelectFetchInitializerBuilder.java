// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.entity.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.access.EntityDataAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.embeddable.EmbeddableInitializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.internal.StandardEmbeddableInstantiator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.entity.EntityInitializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.AssemblerCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.ToOneAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.InitializerParent;

public class EntitySelectFetchInitializerBuilder
{
    public static EntityInitializer<?> createInitializer(final InitializerParent<?> parent, final ToOneAttributeMapping fetchedAttribute, final EntityPersister entityPersister, final DomainResult<?> keyResult, final NavigablePath navigablePath, final boolean selectByUniqueKey, final boolean affectedByFilter, final AssemblerCreationState creationState) {
        if (selectByUniqueKey) {
            return new EntitySelectFetchByUniqueKeyInitializer(parent, fetchedAttribute, navigablePath, entityPersister, keyResult, affectedByFilter, creationState);
        }
        if (!parent.isEntityInitializer() && parent.findOwningEntityInitializer() == null) {
            return new EntitySelectFetchInitializer<Object>(parent, fetchedAttribute, navigablePath, entityPersister, keyResult, affectedByFilter, creationState);
        }
        final BatchMode batchMode = determineBatchMode(entityPersister, parent, creationState);
        switch (batchMode) {
            case NONE: {
                return new EntitySelectFetchInitializer<Object>(parent, fetchedAttribute, navigablePath, entityPersister, keyResult, affectedByFilter, creationState);
            }
            case BATCH_LOAD: {
                if (parent.isEmbeddableInitializer()) {
                    return new BatchEntityInsideEmbeddableSelectFetchInitializer(parent, fetchedAttribute, navigablePath, entityPersister, keyResult, affectedByFilter, creationState);
                }
                return new BatchEntitySelectFetchInitializer(parent, fetchedAttribute, navigablePath, entityPersister, keyResult, affectedByFilter, creationState);
            }
            case BATCH_INITIALIZE: {
                return new BatchInitializeEntitySelectFetchInitializer(parent, fetchedAttribute, navigablePath, entityPersister, keyResult, affectedByFilter, creationState);
            }
            default: {
                throw new IllegalStateException("Should be unreachable");
            }
        }
    }
    
    private static BatchMode determineBatchMode(final EntityPersister entityPersister, InitializerParent<?> parent, final AssemblerCreationState creationState) {
        if (!entityPersister.isBatchLoadable()) {
            return BatchMode.NONE;
        }
        if (!creationState.isDynamicInstantiation()) {
            while (parent.isEmbeddableInitializer()) {
                final EmbeddableInitializer<?> embeddableInitializer = parent.asEmbeddableInitializer();
                final EmbeddableValuedModelPart initializedPart = embeddableInitializer.getInitializedPart();
                if (initializedPart.isEntityIdentifierMapping() || initializedPart.isVirtual() || initializedPart.getMappedType().isPolymorphic() || !(initializedPart.getMappedType().getRepresentationStrategy().getInstantiator() instanceof StandardEmbeddableInstantiator)) {
                    return entityPersister.hasSubclasses() ? BatchMode.NONE : BatchMode.BATCH_INITIALIZE;
                }
                parent = parent.getParent();
                if (parent == null) {
                    break;
                }
            }
            if (parent != null) {
                assert parent.getInitializedPart() instanceof EntityValuedModelPart;
                final EntityPersister parentPersister = parent.asEntityInitializer().getEntityDescriptor();
                final EntityDataAccess cacheAccess = parentPersister.getCacheAccessStrategy();
                if (cacheAccess != null) {
                    if (canBatchInitializeBeUsed(entityPersister)) {
                        return BatchMode.BATCH_INITIALIZE;
                    }
                    return BatchMode.NONE;
                }
            }
            return BatchMode.BATCH_LOAD;
        }
        if (canBatchInitializeBeUsed(entityPersister)) {
            return BatchMode.BATCH_INITIALIZE;
        }
        return BatchMode.NONE;
    }
    
    private static boolean canBatchInitializeBeUsed(final EntityPersister entityPersister) {
        return entityPersister.getRepresentationStrategy().getProxyFactory() != null;
    }
    
    enum BatchMode
    {
        NONE, 
        BATCH_LOAD, 
        BATCH_INITIALIZE;
    }
}
