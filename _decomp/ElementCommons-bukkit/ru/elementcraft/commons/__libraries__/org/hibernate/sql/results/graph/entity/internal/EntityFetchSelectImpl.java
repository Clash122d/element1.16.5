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

public class EntityFetchSelectImpl extends AbstractNonJoinedEntityFetch
{
    private final boolean isAffectedByFilter;
    
    public EntityFetchSelectImpl(final FetchParent fetchParent, final ToOneAttributeMapping fetchedAttribute, final NavigablePath navigablePath, final DomainResult<?> keyResult, final boolean selectByUniqueKey, final boolean isAffectedByFilter, final DomainResultCreationState creationState) {
        super(navigablePath, fetchedAttribute, fetchParent, keyResult, false, selectByUniqueKey, creationState);
        this.isAffectedByFilter = isAffectedByFilter;
    }
    
    protected EntityFetchSelectImpl(final EntityFetchSelectImpl original) {
        super(original.getNavigablePath(), original.getFetchedMapping(), original.getFetchParent(), original.getKeyResult(), original.getDiscriminatorFetch(), original.isSelectByUniqueKey());
        this.isAffectedByFilter = original.isAffectedByFilter();
    }
    
    @Override
    public FetchTiming getTiming() {
        return FetchTiming.IMMEDIATE;
    }
    
    public boolean isAffectedByFilter() {
        return this.isAffectedByFilter;
    }
    
    @Override
    public EntityInitializer<?> createInitializer(final InitializerParent<?> parent, final AssemblerCreationState creationState) {
        return EntitySelectFetchInitializerBuilder.createInitializer(parent, this.getFetchedMapping(), this.getReferencedMappingContainer().getEntityPersister(), this.getKeyResult(), this.getNavigablePath(), this.isSelectByUniqueKey(), this.isAffectedByFilter(), creationState);
    }
}
