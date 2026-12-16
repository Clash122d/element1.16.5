// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.event.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentCollection;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.CollectionPersister;

public class PreCollectionRecreateEvent extends AbstractCollectionEvent
{
    public PreCollectionRecreateEvent(final CollectionPersister collectionPersister, final PersistentCollection<?> collection, final EventSource source) {
        super(collectionPersister, collection, source, collection.getOwner(), AbstractCollectionEvent.getOwnerIdOrNull(collection.getOwner(), source));
    }
}
