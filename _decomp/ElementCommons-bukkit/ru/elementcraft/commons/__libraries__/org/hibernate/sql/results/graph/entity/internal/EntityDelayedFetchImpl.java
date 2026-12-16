// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.entity.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Initializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.entity.EntityInitializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.AssemblerCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.InitializerParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchTiming;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.ToOneAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;

public class EntityDelayedFetchImpl extends AbstractNonJoinedEntityFetch
{
    public EntityDelayedFetchImpl(final FetchParent fetchParent, final ToOneAttributeMapping fetchedAttribute, final NavigablePath navigablePath, final DomainResult<?> keyResult, final boolean selectByUniqueKey, final DomainResultCreationState creationState) {
        super(navigablePath, fetchedAttribute, fetchParent, keyResult, fetchedAttribute.getEntityMappingType().getEntityPersister().isConcreteProxy(), selectByUniqueKey, creationState);
    }
    
    @Override
    public FetchTiming getTiming() {
        return FetchTiming.DELAYED;
    }
    
    @Override
    public EntityInitializer<?> createInitializer(final InitializerParent<?> parent, final AssemblerCreationState creationState) {
        return new EntityDelayedFetchInitializer(parent, this.getNavigablePath(), this.getEntityValuedModelPart(), this.isSelectByUniqueKey(), this.getKeyResult(), this.getDiscriminatorFetch(), creationState);
    }
}
