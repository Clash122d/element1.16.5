// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.mutation;

import ru.elementcraft.commons.__libraries__.org.hibernate.generator.values.GeneratedValues;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;

public interface UpdateCoordinator extends MutationCoordinator
{
    GeneratedValues update(final Object p0, final Object p1, final Object p2, final Object[] p3, final Object p4, final Object[] p5, final int[] p6, final boolean p7, final SharedSessionContractImplementor p8);
    
    void forceVersionIncrement(final Object p0, final Object p1, final Object p2, final SharedSessionContractImplementor p3);
    
    default void forceVersionIncrement(final Object id, final Object currentVersion, final Object nextVersion, final boolean batching, final SharedSessionContractImplementor session) {
        this.forceVersionIncrement(id, currentVersion, nextVersion, session);
    }
}
