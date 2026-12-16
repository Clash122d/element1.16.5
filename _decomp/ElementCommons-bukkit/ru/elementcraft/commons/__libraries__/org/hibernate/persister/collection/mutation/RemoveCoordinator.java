// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.mutation;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;

public interface RemoveCoordinator extends CollectionOperationCoordinator
{
    String getSqlString();
    
    void deleteAllRows(final Object p0, final SharedSessionContractImplementor p1);
}
