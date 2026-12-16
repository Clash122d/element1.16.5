// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.event.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentCollection;

public class InitializeCollectionEvent extends AbstractCollectionEvent
{
    public InitializeCollectionEvent(final PersistentCollection<?> collection, final EventSource source) {
        super(AbstractCollectionEvent.getLoadedCollectionPersister(collection, source), collection, source, AbstractCollectionEvent.getLoadedOwnerOrNull(collection, source), AbstractCollectionEvent.getLoadedOwnerIdOrNull(collection, source));
    }
}
