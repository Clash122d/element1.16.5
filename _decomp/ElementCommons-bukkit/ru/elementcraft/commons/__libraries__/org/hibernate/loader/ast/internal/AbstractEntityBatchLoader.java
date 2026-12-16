// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.Hibernate;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.LoadQueryInfluencers;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.spi.EntityBatchLoader;

public abstract class AbstractEntityBatchLoader<T> extends SingleIdEntityLoaderSupport<T> implements EntityBatchLoader<T>
{
    private final SingleIdEntityLoaderStandardImpl<T> singleIdLoader;
    
    public AbstractEntityBatchLoader(final EntityMappingType entityDescriptor, final LoadQueryInfluencers loadQueryInfluencers) {
        super(entityDescriptor, loadQueryInfluencers.getSessionFactory());
        this.singleIdLoader = new SingleIdEntityLoaderStandardImpl<T>(entityDescriptor, loadQueryInfluencers);
    }
    
    protected abstract void initializeEntities(final Object[] p0, final Object p1, final Object p2, final LockOptions p3, final Boolean p4, final SharedSessionContractImplementor p5);
    
    protected abstract Object[] resolveIdsToInitialize(final Object p0, final SharedSessionContractImplementor p1);
    
    @Override
    public final T load(final Object id, final Object entityInstance, final LockOptions lockOptions, final Boolean readOnly, final SharedSessionContractImplementor session) {
        if (MultiKeyLoadLogging.MULTI_KEY_LOAD_LOGGER.isDebugEnabled()) {
            MultiKeyLoadLogging.MULTI_KEY_LOAD_LOGGER.debugf("Batch fetching entity `%s#%s`", this.getLoadable().getEntityName(), id);
        }
        final Object[] ids = this.resolveIdsToInitialize(id, session);
        return this.load(id, ids, MultiKeyLoadHelper.hasSingleId(ids), entityInstance, lockOptions, readOnly, session);
    }
    
    @Override
    public T load(final Object id, final Object entityInstance, final LockOptions lockOptions, final SharedSessionContractImplementor session) {
        if (MultiKeyLoadLogging.MULTI_KEY_LOAD_LOGGER.isDebugEnabled()) {
            MultiKeyLoadLogging.MULTI_KEY_LOAD_LOGGER.debugf("Batch fetching entity `%s#%s`", this.getLoadable().getEntityName(), id);
        }
        final Object[] ids = this.resolveIdsToInitialize(id, session);
        final boolean hasSingleId = MultiKeyLoadHelper.hasSingleId(ids);
        final T entity = this.load(id, ids, hasSingleId, entityInstance, lockOptions, null, session);
        if (hasSingleId) {
            return entity;
        }
        if (Hibernate.isInitialized(entity)) {
            return entity;
        }
        return null;
    }
    
    private T load(final Object id, final Object[] ids, final boolean hasSingleId, final Object entityInstance, final LockOptions lockOptions, final Boolean readOnly, final SharedSessionContractImplementor session) {
        if (hasSingleId || lockOptions.getLockMode() != LockMode.NONE) {
            return this.singleIdLoader.load(id, entityInstance, lockOptions, readOnly, session);
        }
        this.initializeEntities(ids, id, entityInstance, lockOptions, readOnly, session);
        final EntityKey entityKey = session.generateEntityKey(id, this.getLoadable().getEntityPersister());
        return (T)session.getPersistenceContext().getEntity(entityKey);
    }
}
