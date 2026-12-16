// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.mutation;

import ru.elementcraft.commons.__libraries__.org.hibernate.generator.values.GeneratedValues;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationTarget;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.internal.MutationOperationGroupFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationType;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.AbstractEntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationOperationGroup;

public class UpdateCoordinatorNoOp implements UpdateCoordinator
{
    private final MutationOperationGroup operationGroup;
    
    public UpdateCoordinatorNoOp(final AbstractEntityPersister entityPersister) {
        this.operationGroup = MutationOperationGroupFactory.noOperations(MutationType.UPDATE, entityPersister);
    }
    
    @Override
    public MutationOperationGroup getStaticMutationOperationGroup() {
        return this.operationGroup;
    }
    
    @Override
    public GeneratedValues update(final Object entity, final Object id, final Object rowId, final Object[] values, final Object oldVersion, final Object[] incomingOldValues, final int[] dirtyAttributeIndexes, final boolean hasDirtyCollection, final SharedSessionContractImplementor session) {
        return null;
    }
    
    @Override
    public void forceVersionIncrement(final Object id, final Object currentVersion, final Object nextVersion, final SharedSessionContractImplementor session) {
    }
}
