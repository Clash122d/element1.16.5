// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.mutation;

import ru.elementcraft.commons.__libraries__.org.hibernate.generator.values.GeneratedValues;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;

public interface InsertCoordinator extends MutationCoordinator
{
    GeneratedValues insert(final Object p0, final Object[] p1, final SharedSessionContractImplementor p2);
    
    GeneratedValues insert(final Object p0, final Object p1, final Object[] p2, final SharedSessionContractImplementor p3);
}
