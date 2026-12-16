// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.entity.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.log.LoggingHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistenceContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.FetchNotFoundException;
import ru.elementcraft.commons.__libraries__.org.hibernate.EntityFilterException;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.NotFoundAction;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityUniqueKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.AssemblerCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.InitializerParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.ToOneAttributeMapping;

public class EntitySelectFetchByUniqueKeyInitializer extends EntitySelectFetchInitializer<EntitySelectFetchInitializerData>
{
    private final ToOneAttributeMapping fetchedAttribute;
    
    public EntitySelectFetchByUniqueKeyInitializer(final InitializerParent<?> parent, final ToOneAttributeMapping fetchedAttribute, final NavigablePath fetchedNavigable, final EntityPersister concreteDescriptor, final DomainResult<?> keyResult, final boolean affectedByFilter, final AssemblerCreationState creationState) {
        super(parent, fetchedAttribute, fetchedNavigable, concreteDescriptor, keyResult, affectedByFilter, creationState);
        this.fetchedAttribute = fetchedAttribute;
    }
    
    @Override
    protected void initialize(final EntitySelectFetchInitializerData data) {
        final String entityName = this.concreteDescriptor.getEntityName();
        final String uniqueKeyPropertyName = this.fetchedAttribute.getReferencedPropertyName();
        final SharedSessionContractImplementor session = data.getRowProcessingState().getSession();
        final EntityUniqueKey euk = new EntityUniqueKey(entityName, uniqueKeyPropertyName, data.entityIdentifier, this.concreteDescriptor.getPropertyType(uniqueKeyPropertyName), session.getFactory());
        final PersistenceContext persistenceContext = session.getPersistenceContextInternal();
        data.setInstance(persistenceContext.getEntity(euk));
        if (data.getInstance() == null) {
            final Object instance = this.concreteDescriptor.loadByUniqueKey(uniqueKeyPropertyName, data.entityIdentifier, session);
            data.setInstance(instance);
            if (instance == null && this.toOneMapping.getNotFoundAction() != NotFoundAction.IGNORE) {
                if (this.affectedByFilter) {
                    throw new EntityFilterException(entityName, data.entityIdentifier, this.toOneMapping.getNavigableRole().getFullPath());
                }
                if (this.toOneMapping.getNotFoundAction() == NotFoundAction.EXCEPTION) {
                    throw new FetchNotFoundException(entityName, data.entityIdentifier);
                }
            }
            persistenceContext.addEntity(euk, instance);
        }
        if (data.getInstance() != null) {
            data.setInstance(persistenceContext.proxyFor(data.getInstance()));
        }
    }
    
    @Override
    public String toString() {
        return "EntitySelectFetchByUniqueKeyInitializer(" + LoggingHelper.toLoggableString(this.getNavigablePath());
    }
}
