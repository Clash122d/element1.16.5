// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.mutation;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PluralAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentCollection;

public interface InsertRowsCoordinator extends CollectionOperationCoordinator
{
    void insertRows(final PersistentCollection<?> p0, final Object p1, final EntryFilter p2, final SharedSessionContractImplementor p3);
    
    @FunctionalInterface
    public interface EntryFilter
    {
        boolean include(final Object p0, final int p1, final PersistentCollection<?> p2, final PluralAttributeMapping p3);
        
        default boolean exclude(final Object entry, final int i, final PersistentCollection<?> collection, final PluralAttributeMapping attributeDescriptor) {
            return !this.include(entry, i, collection, attributeDescriptor);
        }
    }
}
