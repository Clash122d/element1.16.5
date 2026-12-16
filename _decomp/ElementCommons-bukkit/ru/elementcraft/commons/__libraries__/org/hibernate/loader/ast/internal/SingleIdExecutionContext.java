// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityHolder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryOptionsAdapter;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SubselectFetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal.BaseExecutionContext;

class SingleIdExecutionContext extends BaseExecutionContext
{
    private final Object entityInstance;
    private final Object entityId;
    private final EntityMappingType rootEntityDescriptor;
    private final Boolean readOnly;
    private final LockOptions lockOptions;
    private final SubselectFetch.RegistrationHandler subSelectFetchableKeysHandler;
    
    public SingleIdExecutionContext(final Object entityId, final Object entityInstance, final EntityMappingType rootEntityDescriptor, final Boolean readOnly, final LockOptions lockOptions, final SubselectFetch.RegistrationHandler subSelectFetchableKeysHandler, final SharedSessionContractImplementor session) {
        super(session);
        this.entityInstance = entityInstance;
        this.entityId = entityId;
        this.rootEntityDescriptor = rootEntityDescriptor;
        this.readOnly = readOnly;
        this.lockOptions = lockOptions;
        this.subSelectFetchableKeysHandler = subSelectFetchableKeysHandler;
    }
    
    @Override
    public Object getEntityInstance() {
        return this.entityInstance;
    }
    
    @Override
    public Object getEntityId() {
        return this.entityId;
    }
    
    @Override
    public EntityMappingType getRootEntityDescriptor() {
        return this.rootEntityDescriptor;
    }
    
    @Override
    public QueryOptions getQueryOptions() {
        return new QueryOptionsAdapter() {
            @Override
            public Boolean isReadOnly() {
                return SingleIdExecutionContext.this.readOnly;
            }
            
            @Override
            public LockOptions getLockOptions() {
                return SingleIdExecutionContext.this.lockOptions;
            }
        };
    }
    
    @Override
    public void registerLoadingEntityHolder(final EntityHolder holder) {
        this.subSelectFetchableKeysHandler.addKey(holder);
    }
}
