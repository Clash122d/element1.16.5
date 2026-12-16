// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal;

import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.action.internal.DelayedPostInsertIdentifier;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.CollectionType;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityEntry;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.CollectionEntry;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistenceContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.CollectionPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.AssertionFailure;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.pretty.MessageHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentCollection;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;

public final class Collections
{
    private static final CoreMessageLogger LOG;
    
    public static void processUnreachableCollection(final PersistentCollection<?> coll, final SessionImplementor session) {
        if (coll.getOwner() == null) {
            processNeverReferencedCollection(coll, session);
        }
        else {
            processDereferencedCollection(coll, session);
        }
    }
    
    private static void processDereferencedCollection(final PersistentCollection<?> coll, final SessionImplementor session) {
        final PersistenceContext persistenceContext = session.getPersistenceContextInternal();
        final CollectionEntry entry = persistenceContext.getCollectionEntry(coll);
        final CollectionPersister loadedPersister = entry.getLoadedPersister();
        if (loadedPersister != null && Collections.LOG.isDebugEnabled()) {
            Collections.LOG.debugf("Collection dereferenced: %s", MessageHelper.collectionInfoString(loadedPersister, coll, entry.getLoadedKey(), session));
        }
        final boolean hasOrphanDelete = loadedPersister != null && loadedPersister.hasOrphanDelete();
        if (hasOrphanDelete) {
            Object ownerId = loadedPersister.getOwnerEntityPersister().getIdentifier(coll.getOwner(), session);
            if (ownerId == null) {
                if (session.getFactory().getSessionFactoryOptions().isIdentifierRollbackEnabled()) {
                    final EntityEntry ownerEntry = persistenceContext.getEntry(coll.getOwner());
                    if (ownerEntry != null) {
                        ownerId = ownerEntry.getId();
                    }
                }
                if (ownerId == null) {
                    throw new AssertionFailure("Unable to determine collection owner identifier for orphan-delete processing");
                }
            }
            final EntityKey key = session.generateEntityKey(ownerId, loadedPersister.getOwnerEntityPersister());
            final Object owner = persistenceContext.getEntity(key);
            if (owner == null) {
                throw new AssertionFailure("collection owner not associated with session: " + loadedPersister.getRole());
            }
            final EntityEntry e = persistenceContext.getEntry(owner);
            if (e != null && !e.getStatus().isDeletedOrGone()) {
                throw new HibernateException("A collection with orphan deletion was no longer referenced by the owning entity instance: " + loadedPersister.getRole());
            }
        }
        entry.setCurrentPersister(null);
        entry.setCurrentKey(null);
        prepareCollectionForUpdate(coll, entry, session.getFactory());
    }
    
    private static void processNeverReferencedCollection(final PersistentCollection<?> coll, final SessionImplementor session) throws HibernateException {
        final PersistenceContext persistenceContext = session.getPersistenceContextInternal();
        final CollectionEntry entry = persistenceContext.getCollectionEntry(coll);
        if (Collections.LOG.isDebugEnabled()) {
            Collections.LOG.debugf("Found collection with unloaded owner: %s", MessageHelper.collectionInfoString(entry.getLoadedPersister(), coll, entry.getLoadedKey(), session));
        }
        entry.setCurrentPersister(entry.getLoadedPersister());
        entry.setCurrentKey(entry.getLoadedKey());
        prepareCollectionForUpdate(coll, entry, session.getFactory());
    }
    
    public static void processReachableCollection(final PersistentCollection<?> collection, final CollectionType type, final Object entity, final SessionImplementor session) {
        collection.setOwner(entity);
        final CollectionEntry ce = session.getPersistenceContextInternal().getCollectionEntry(collection);
        if (ce == null) {
            throw new HibernateException("Found two representations of same collection: " + type.getRole());
        }
        final SessionFactoryImplementor factory = session.getFactory();
        final CollectionPersister persister = factory.getRuntimeMetamodels().getMappingMetamodel().getCollectionDescriptor(type.getRole());
        ce.setCurrentPersister(persister);
        ce.setCurrentKey(type.getKeyOfOwner(entity, session));
        final boolean isBytecodeEnhanced = persister.getOwnerEntityPersister().getBytecodeEnhancementMetadata().isEnhancedForLazyLoading();
        if (isBytecodeEnhanced && !collection.wasInitialized()) {
            if (Collections.LOG.isDebugEnabled()) {
                Collections.LOG.debugf("Skipping uninitialized bytecode-lazy collection: %s", MessageHelper.collectionInfoString(persister, collection, ce.getCurrentKey(), session));
            }
            ce.setReached(true);
            ce.setProcessed(true);
            return;
        }
        if (ce.isReached()) {
            throw new HibernateException("Found shared references to a collection: " + type.getRole());
        }
        ce.setReached(true);
        if (Collections.LOG.isDebugEnabled()) {
            if (collection.wasInitialized()) {
                Collections.LOG.debugf("Collection found: %s, was: %s (initialized)", MessageHelper.collectionInfoString(persister, collection, ce.getCurrentKey(), session), MessageHelper.collectionInfoString(ce.getLoadedPersister(), collection, ce.getLoadedKey(), session));
            }
            else {
                Collections.LOG.debugf("Collection found: %s, was: %s (uninitialized)", MessageHelper.collectionInfoString(persister, collection, ce.getCurrentKey(), session), MessageHelper.collectionInfoString(ce.getLoadedPersister(), collection, ce.getLoadedKey(), session));
            }
        }
        prepareCollectionForUpdate(collection, ce, factory);
    }
    
    private static void prepareCollectionForUpdate(final PersistentCollection<?> collection, final CollectionEntry entry, final SessionFactoryImplementor factory) {
        if (entry.isProcessed()) {
            throw new AssertionFailure("collection was processed twice by flush()");
        }
        entry.setProcessed(true);
        final CollectionPersister loadedPersister = entry.getLoadedPersister();
        final CollectionPersister currentPersister = entry.getCurrentPersister();
        if (loadedPersister != null || currentPersister != null) {
            final boolean keyChanged = currentPersister != null && entry != null && !currentPersister.getKeyType().isEqual(entry.getLoadedKey(), entry.getCurrentKey(), factory) && !(entry.getLoadedKey() instanceof DelayedPostInsertIdentifier);
            final boolean ownerChanged = loadedPersister != currentPersister || keyChanged;
            if (ownerChanged) {
                final boolean orphanDeleteAndRoleChanged = loadedPersister != null && currentPersister != null && loadedPersister.hasOrphanDelete();
                if (orphanDeleteAndRoleChanged) {
                    throw new HibernateException("Don't change the reference to a collection with delete-orphan enabled : " + loadedPersister.getRole());
                }
                if (currentPersister != null) {
                    entry.setDorecreate(true);
                }
                if (loadedPersister != null) {
                    entry.setDoremove(true);
                    if (entry.isDorecreate()) {
                        Collections.LOG.trace("Forcing collection initialization");
                        collection.forceInitialization();
                    }
                }
            }
            else if (collection.isDirty()) {
                entry.setDoupdate(true);
            }
        }
    }
    
    public static boolean skipRemoval(final EventSource session, final CollectionPersister persister, final Object key) {
        if (persister != null && !persister.isOneToMany() && persister.isCascadeDeleteEnabled()) {
            final EntityKey entityKey = session.generateEntityKey(key, persister.getOwnerEntityPersister());
            final PersistenceContext persistenceContext = session.getPersistenceContextInternal();
            final EntityEntry entry = persistenceContext.getEntry(persistenceContext.getEntity(entityKey));
            return entry == null || entry.getStatus().isDeletedOrGone();
        }
        return false;
    }
    
    private Collections() {
    }
    
    static {
        LOG = Logger.getMessageLogger(CoreMessageLogger.class, Collections.class.getName());
    }
}
