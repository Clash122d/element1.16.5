// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.event.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentCollection;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.CollectionPersister;

public class PostCollectionRemoveEvent extends AbstractCollectionEvent
{
    public PostCollectionRemoveEvent(final CollectionPersister collectionPersister, final PersistentCollection<?> collection, final EventSource source, final Object loadedOwner) {
        super(collectionPersister, collection, source, loadedOwner, AbstractCollectionEvent.getOwnerIdOrNull(loadedOwner, source));
    }
}
