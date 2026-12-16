// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationOperation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.MutationGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.mutation.EntityMutationTarget;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationOperationGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationTarget;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationType;

public final class MutationOperationGroupFactory
{
    public static MutationOperationGroup noOperations(final MutationType mutationType, final MutationTarget mutationTarget) {
        if (mutationTarget instanceof EntityMutationTarget) {
            return new EntityMutationOperationGroupStandard(mutationType, (EntityMutationTarget)mutationTarget);
        }
        return new MutationOperationGroupStandard(mutationType, mutationTarget);
    }
    
    public static MutationOperationGroup noOperations(final MutationGroup mutationGroup) {
        return noOperations(mutationGroup.getMutationType(), mutationGroup.getMutationTarget());
    }
    
    public static MutationOperationGroup singleOperation(final MutationType mutationType, final MutationTarget mutationTarget, final MutationOperation operation) {
        if (mutationTarget instanceof EntityMutationTarget) {
            return new EntityMutationOperationGroupStandard(mutationType, (EntityMutationTarget)mutationTarget, operation);
        }
        return new MutationOperationGroupStandard(mutationType, mutationTarget, operation);
    }
    
    public static MutationOperationGroup singleOperation(final MutationGroup mutationGroup, final MutationOperation operation) {
        return singleOperation(mutationGroup.getMutationType(), mutationGroup.getMutationTarget(), operation);
    }
    
    public static MutationOperationGroup manyOperations(final MutationType mutationType, final MutationTarget mutationTarget, final MutationOperation[] operations) {
        if (mutationTarget instanceof EntityMutationTarget) {
            return new EntityMutationOperationGroupStandard(mutationType, (EntityMutationTarget)mutationTarget, operations);
        }
        return new MutationOperationGroupStandard(mutationType, mutationTarget, operations);
    }
}
