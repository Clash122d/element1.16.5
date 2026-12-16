// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.mutation;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentCollection;

public class DeleteRowsCoordinatorNoOp implements DeleteRowsCoordinator
{
    private final CollectionMutationTarget mutationTarget;
    
    public DeleteRowsCoordinatorNoOp(final CollectionMutationTarget mutationTarget) {
        this.mutationTarget = mutationTarget;
    }
    
    @Override
    public String toString() {
        return "DeleteRowsCoordinator(" + this.mutationTarget.getRolePath() + " [DISABLED])";
    }
    
    @Override
    public CollectionMutationTarget getMutationTarget() {
        return this.mutationTarget;
    }
    
    @Override
    public void deleteRows(final PersistentCollection<?> collection, final Object key, final SharedSessionContractImplementor session) {
    }
}
