// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.event.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityEntry;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.CollectionEntry;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.CollectionPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentCollection;

public abstract class AbstractCollectionEvent extends AbstractEvent
{
    private final PersistentCollection<?> collection;
    private final Object affectedOwner;
    private final Object affectedOwnerId;
    private final String affectedOwnerEntityName;
    
    public AbstractCollectionEvent(final CollectionPersister collectionPersister, final PersistentCollection<?> collection, final EventSource source, final Object affectedOwner, final Object affectedOwnerId) {
        super(source);
        this.collection = collection;
        this.affectedOwner = affectedOwner;
        this.affectedOwnerId = affectedOwnerId;
        this.affectedOwnerEntityName = getAffectedOwnerEntityName(collectionPersister, affectedOwner, source);
    }
    
    protected static CollectionPersister getLoadedCollectionPersister(final PersistentCollection<?> collection, final EventSource source) {
        final CollectionEntry ce = source.getPersistenceContextInternal().getCollectionEntry(collection);
        return (ce == null) ? null : ce.getLoadedPersister();
    }
    
    protected static Object getLoadedOwnerOrNull(final PersistentCollection<?> collection, final EventSource source) {
        return source.getPersistenceContextInternal().getLoadedCollectionOwnerOrNull(collection);
    }
    
    protected static Object getLoadedOwnerIdOrNull(final PersistentCollection<?> collection, final EventSource source) {
        return source.getPersistenceContextInternal().getLoadedCollectionOwnerIdOrNull(collection);
    }
    
    protected static Object getOwnerIdOrNull(final Object owner, final EventSource source) {
        final EntityEntry ownerEntry = source.getPersistenceContextInternal().getEntry(owner);
        return (ownerEntry == null) ? null : ownerEntry.getId();
    }
    
    protected static String getAffectedOwnerEntityName(final CollectionPersister collectionPersister, final Object affectedOwner, final EventSource source) {
        if (affectedOwner != null) {
            final EntityEntry entry = source.getPersistenceContextInternal().getEntry(affectedOwner);
            if (entry != null && entry.getEntityName() != null) {
                return entry.getEntityName();
            }
        }
        if (collectionPersister != null) {
            return collectionPersister.getOwnerEntityPersister().getEntityName();
        }
        return null;
    }
    
    public PersistentCollection<?> getCollection() {
        return this.collection;
    }
    
    public Object getAffectedOwnerOrNull() {
        return this.affectedOwner;
    }
    
    public Object getAffectedOwnerIdOrNull() {
        return this.affectedOwnerId;
    }
    
    public String getAffectedOwnerEntityName() {
        return this.affectedOwnerEntityName;
    }
}
