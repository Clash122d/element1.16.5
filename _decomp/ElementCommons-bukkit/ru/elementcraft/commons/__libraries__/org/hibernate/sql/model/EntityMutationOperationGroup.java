// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.model;

import ru.elementcraft.commons.__libraries__.org.hibernate.generator.values.GeneratedValuesMutationDelegate;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.mutation.EntityMutationTarget;

public interface EntityMutationOperationGroup extends MutationOperationGroup
{
    EntityMutationTarget getMutationTarget();
    
    default EntityMutationOperationGroup asEntityMutationOperationGroup() {
        return this;
    }
    
    default GeneratedValuesMutationDelegate getMutationDelegate() {
        return this.getMutationTarget().getMutationDelegate(this.getMutationType());
    }
}
