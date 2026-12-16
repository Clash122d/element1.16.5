// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.mutation;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;

public class RemoveCoordinatorNoOp implements RemoveCoordinator
{
    private final CollectionMutationTarget mutationTarget;
    
    public RemoveCoordinatorNoOp(final CollectionMutationTarget mutationTarget) {
        this.mutationTarget = mutationTarget;
    }
    
    @Override
    public String toString() {
        return "RemoveCoordinator(" + this.mutationTarget.getRolePath() + " [DISABLED])";
    }
    
    @Override
    public CollectionMutationTarget getMutationTarget() {
        return this.mutationTarget;
    }
    
    @Override
    public String getSqlString() {
        return null;
    }
    
    @Override
    public void deleteAllRows(final Object key, final SharedSessionContractImplementor session) {
    }
}
