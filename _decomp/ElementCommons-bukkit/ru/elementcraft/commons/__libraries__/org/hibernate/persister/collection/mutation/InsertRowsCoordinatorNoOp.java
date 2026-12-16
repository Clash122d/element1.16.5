// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.mutation;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentCollection;

public class InsertRowsCoordinatorNoOp implements InsertRowsCoordinator
{
    private final CollectionMutationTarget mutationTarget;
    
    public InsertRowsCoordinatorNoOp(final CollectionMutationTarget mutationTarget) {
        this.mutationTarget = mutationTarget;
    }
    
    @Override
    public String toString() {
        return "InsertRowsCoordinator(" + this.mutationTarget.getRolePath() + " (no-op))";
    }
    
    @Override
    public CollectionMutationTarget getMutationTarget() {
        return this.mutationTarget;
    }
    
    @Override
    public void insertRows(final PersistentCollection<?> collection, final Object id, final EntryFilter entryChecker, final SharedSessionContractImplementor session) {
    }
}
