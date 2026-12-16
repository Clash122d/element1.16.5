// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmDeleteOrUpdateStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.internal.Handler;

public abstract class AbstractMutationHandler implements Handler
{
    private final SqmDeleteOrUpdateStatement<?> sqmDeleteOrUpdateStatement;
    private final SessionFactoryImplementor sessionFactory;
    private final EntityMappingType entityDescriptor;
    
    public AbstractMutationHandler(final SqmDeleteOrUpdateStatement<?> sqmDeleteOrUpdateStatement, final SessionFactoryImplementor sessionFactory) {
        this.sqmDeleteOrUpdateStatement = sqmDeleteOrUpdateStatement;
        this.sessionFactory = sessionFactory;
        final String entityName = sqmDeleteOrUpdateStatement.getTarget().getModel().getHibernateEntityName();
        this.entityDescriptor = sessionFactory.getRuntimeMetamodels().getEntityMappingType(entityName);
    }
    
    public SqmDeleteOrUpdateStatement<?> getSqmDeleteOrUpdateStatement() {
        return this.sqmDeleteOrUpdateStatement;
    }
    
    public EntityMappingType getEntityDescriptor() {
        return this.entityDescriptor;
    }
    
    public SessionFactoryImplementor getSessionFactory() {
        return this.sessionFactory;
    }
}
