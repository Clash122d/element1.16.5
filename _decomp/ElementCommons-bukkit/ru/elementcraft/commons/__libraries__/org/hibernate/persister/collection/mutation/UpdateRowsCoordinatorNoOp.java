// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.mutation;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentCollection;

public class UpdateRowsCoordinatorNoOp implements UpdateRowsCoordinator
{
    private final CollectionMutationTarget mutationTarget;
    
    public UpdateRowsCoordinatorNoOp(final CollectionMutationTarget mutationTarget) {
        this.mutationTarget = mutationTarget;
    }
    
    @Override
    public String toString() {
        return "UpdateRowsCoordinator(" + this.mutationTarget.getRolePath() + " (no-op))";
    }
    
    @Override
    public CollectionMutationTarget getMutationTarget() {
        return this.mutationTarget;
    }
    
    @Override
    public void updateRows(final Object key, final PersistentCollection<?> collection, final SharedSessionContractImplementor session) {
    }
}
