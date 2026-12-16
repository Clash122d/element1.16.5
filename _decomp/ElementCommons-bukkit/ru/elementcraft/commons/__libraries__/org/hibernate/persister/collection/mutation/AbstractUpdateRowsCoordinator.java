// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.mutation;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ModelMutationLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentCollection;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.spi.MutationExecutorService;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;

public abstract class AbstractUpdateRowsCoordinator implements UpdateRowsCoordinator
{
    private final CollectionMutationTarget mutationTarget;
    private final SessionFactoryImplementor sessionFactory;
    protected final MutationExecutorService mutationExecutorService;
    
    public AbstractUpdateRowsCoordinator(final CollectionMutationTarget mutationTarget, final SessionFactoryImplementor sessionFactory) {
        this.mutationTarget = mutationTarget;
        this.sessionFactory = sessionFactory;
        this.mutationExecutorService = sessionFactory.getServiceRegistry().getService(MutationExecutorService.class);
    }
    
    @Override
    public String toString() {
        return "UpdateRowsCoordinator(" + this.getMutationTarget().getRolePath();
    }
    
    public SessionFactoryImplementor getSessionFactory() {
        return this.sessionFactory;
    }
    
    @Override
    public CollectionMutationTarget getMutationTarget() {
        return this.mutationTarget;
    }
    
    @Override
    public void updateRows(final Object key, final PersistentCollection<?> collection, final SharedSessionContractImplementor session) {
        ModelMutationLogging.MODEL_MUTATION_LOGGER.tracef("Updating collection rows - %s#%s", this.mutationTarget.getRolePath(), key);
        final int count = this.doUpdate(key, collection, session);
        ModelMutationLogging.MODEL_MUTATION_LOGGER.debugf("Updated `%s` collection rows - %s#%s", count, this.mutationTarget.getRolePath(), key);
    }
    
    protected abstract int doUpdate(final Object p0, final PersistentCollection<?> p1, final SharedSessionContractImplementor p2);
}
