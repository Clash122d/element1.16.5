// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.spi.Loadable;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.spi.SingleIdEntityLoader;

public abstract class SingleIdEntityLoaderSupport<T> implements SingleIdEntityLoader<T>
{
    private final EntityMappingType entityDescriptor;
    protected final SessionFactoryImplementor sessionFactory;
    private DatabaseSnapshotExecutor databaseSnapshotExecutor;
    
    public SingleIdEntityLoaderSupport(final EntityMappingType entityDescriptor, final SessionFactoryImplementor sessionFactory) {
        this.entityDescriptor = entityDescriptor;
        this.sessionFactory = sessionFactory;
    }
    
    @Override
    public EntityMappingType getLoadable() {
        return this.entityDescriptor;
    }
    
    @Override
    public Object[] loadDatabaseSnapshot(final Object id, final SharedSessionContractImplementor session) {
        if (this.databaseSnapshotExecutor == null) {
            this.databaseSnapshotExecutor = new DatabaseSnapshotExecutor(this.entityDescriptor, this.sessionFactory);
        }
        return this.databaseSnapshotExecutor.loadDatabaseSnapshot(id, session);
    }
}
