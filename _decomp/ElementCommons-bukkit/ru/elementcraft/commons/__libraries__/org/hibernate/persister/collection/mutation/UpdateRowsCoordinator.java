// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.mutation;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentCollection;

public interface UpdateRowsCoordinator extends CollectionOperationCoordinator
{
    void updateRows(final Object p0, final PersistentCollection<?> p1, final SharedSessionContractImplementor p2);
}
