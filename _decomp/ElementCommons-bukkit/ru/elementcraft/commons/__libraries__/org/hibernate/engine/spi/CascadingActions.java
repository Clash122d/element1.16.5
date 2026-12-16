// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi;

import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.TransientObjectException;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentCollection;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.CollectionType;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal.ForeignKeys;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal.ManagedTypeHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.ReplicationMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.MergeContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PersistContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.RefreshContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.DeleteContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;

public class CascadingActions
{
    private static final CoreMessageLogger LOG;
    public static final CascadingAction<DeleteContext> REMOVE;
    @Deprecated(since = "6.6")
    public static final CascadingAction<DeleteContext> DELETE;
    public static final CascadingAction<LockOptions> LOCK;
    public static final CascadingAction<RefreshContext> REFRESH;
    public static final CascadingAction<Void> EVICT;
    public static final CascadingAction<PersistContext> SAVE_UPDATE;
    public static final CascadingAction<MergeContext> MERGE;
    public static final CascadingAction<PersistContext> PERSIST;
    public static final CascadingAction<PersistContext> PERSIST_ON_FLUSH;
    @Internal
    public static final CascadingAction<Void> CHECK_ON_FLUSH;
    public static final CascadingAction<ReplicationMode> REPLICATE;
    
    private CascadingActions() {
    }
    
    private static boolean isChildTransient(final EventSource session, final Object child, final String entityName) {
        if (ManagedTypeHelper.isHibernateProxy(child)) {
            return false;
        }
        final EntityEntry entry = session.getPersistenceContextInternal().getEntry(child);
        if (entry != null) {
            return entry.getStatus().isDeletedOrGone();
        }
        return ForeignKeys.isTransient(entityName, child, null, session);
    }
    
    public static Iterator<?> getAllElementsIterator(final EventSource session, final CollectionType collectionType, final Object collection) {
        return collectionType.getElementsIterator(collection);
    }
    
    public static Iterator<?> getLoadedElementsIterator(final SharedSessionContractImplementor session, final CollectionType collectionType, final Object collection) {
        if (collectionIsInitialized(collection)) {
            return collectionType.getElementsIterator(collection);
        }
        return ((PersistentCollection)collection).queuedAdditionIterator();
    }
    
    private static boolean collectionIsInitialized(final Object collection) {
        return !(collection instanceof PersistentCollection) || ((PersistentCollection)collection).wasInitialized();
    }
    
    static {
        LOG = Logger.getMessageLogger(CoreMessageLogger.class, CascadingAction.class.getName());
        REMOVE = new BaseCascadingAction<DeleteContext>() {
            @Override
            public void cascade(final EventSource session, final Object child, final String entityName, final DeleteContext context, final boolean isCascadeDeleteEnabled) {
                CascadingActions.LOG.tracev("Cascading to delete: {0}", entityName);
                session.delete(entityName, child, isCascadeDeleteEnabled, context);
            }
            
            @Override
            public Iterator<?> getCascadableChildrenIterator(final EventSource session, final CollectionType collectionType, final Object collection) {
                return CascadingActions.getAllElementsIterator(session, collectionType, collection);
            }
            
            @Override
            public boolean deleteOrphans() {
                return true;
            }
            
            @Override
            public String toString() {
                return "ACTION_DELETE";
            }
        };
        DELETE = CascadingActions.REMOVE;
        LOCK = new BaseCascadingAction<LockOptions>() {
            @Override
            public void cascade(final EventSource session, final Object child, final String entityName, final LockOptions lockOptions, final boolean isCascadeDeleteEnabled) {
                CascadingActions.LOG.tracev("Cascading to lock: {0}", entityName);
                session.lock(entityName, child, lockOptions);
            }
            
            @Override
            public Iterator<?> getCascadableChildrenIterator(final EventSource session, final CollectionType collectionType, final Object collection) {
                return CascadingActions.getLoadedElementsIterator(session, collectionType, collection);
            }
            
            @Override
            public boolean deleteOrphans() {
                return false;
            }
            
            @Override
            public String toString() {
                return "ACTION_LOCK";
            }
        };
        REFRESH = new BaseCascadingAction<RefreshContext>() {
            @Override
            public void cascade(final EventSource session, final Object child, final String entityName, final RefreshContext context, final boolean isCascadeDeleteEnabled) throws HibernateException {
                CascadingActions.LOG.tracev("Cascading to refresh: {0}", entityName);
                session.refresh(entityName, child, context);
            }
            
            @Override
            public Iterator<?> getCascadableChildrenIterator(final EventSource session, final CollectionType collectionType, final Object collection) {
                return CascadingActions.getLoadedElementsIterator(session, collectionType, collection);
            }
            
            @Override
            public boolean deleteOrphans() {
                return false;
            }
            
            @Override
            public String toString() {
                return "ACTION_REFRESH";
            }
        };
        EVICT = new BaseCascadingAction<Void>() {
            @Override
            public void cascade(final EventSource session, final Object child, final String entityName, final Void nothing, final boolean isCascadeDeleteEnabled) throws HibernateException {
                CascadingActions.LOG.tracev("Cascading to evict: {0}", entityName);
                session.evict(child);
            }
            
            @Override
            public Iterator<?> getCascadableChildrenIterator(final EventSource session, final CollectionType collectionType, final Object collection) {
                return CascadingActions.getLoadedElementsIterator(session, collectionType, collection);
            }
            
            @Override
            public boolean deleteOrphans() {
                return false;
            }
            
            @Override
            public boolean performOnLazyProperty() {
                return false;
            }
            
            @Override
            public String toString() {
                return "ACTION_EVICT";
            }
        };
        SAVE_UPDATE = new BaseCascadingAction<PersistContext>() {
            @Override
            public void cascade(final EventSource session, final Object child, final String entityName, final PersistContext nothing, final boolean isCascadeDeleteEnabled) throws HibernateException {
                CascadingActions.LOG.tracev("Cascading to save or update: {0}", entityName);
                session.saveOrUpdate(entityName, child);
            }
            
            @Override
            public Iterator<?> getCascadableChildrenIterator(final EventSource session, final CollectionType collectionType, final Object collection) {
                return CascadingActions.getLoadedElementsIterator(session, collectionType, collection);
            }
            
            @Override
            public boolean deleteOrphans() {
                return true;
            }
            
            @Override
            public boolean performOnLazyProperty() {
                return false;
            }
            
            @Override
            public String toString() {
                return "ACTION_SAVE_UPDATE";
            }
        };
        MERGE = new BaseCascadingAction<MergeContext>() {
            @Override
            public void cascade(final EventSource session, final Object child, final String entityName, final MergeContext context, final boolean isCascadeDeleteEnabled) throws HibernateException {
                CascadingActions.LOG.tracev("Cascading to merge: {0}", entityName);
                session.merge(entityName, child, context);
            }
            
            @Override
            public Iterator<?> getCascadableChildrenIterator(final EventSource session, final CollectionType collectionType, final Object collection) {
                return CascadingActions.getLoadedElementsIterator(session, collectionType, collection);
            }
            
            @Override
            public boolean deleteOrphans() {
                return false;
            }
            
            @Override
            public String toString() {
                return "ACTION_MERGE";
            }
        };
        PERSIST = new BaseCascadingAction<PersistContext>() {
            @Override
            public void cascade(final EventSource session, final Object child, final String entityName, final PersistContext context, final boolean isCascadeDeleteEnabled) throws HibernateException {
                CascadingActions.LOG.tracev("Cascading to persist: {0}", entityName);
                session.persist(entityName, child, context);
            }
            
            @Override
            public Iterator<?> getCascadableChildrenIterator(final EventSource session, final CollectionType collectionType, final Object collection) {
                return CascadingActions.getLoadedElementsIterator(session, collectionType, collection);
            }
            
            @Override
            public boolean deleteOrphans() {
                return false;
            }
            
            @Override
            public boolean performOnLazyProperty() {
                return false;
            }
            
            @Override
            public String toString() {
                return "ACTION_PERSIST";
            }
        };
        PERSIST_ON_FLUSH = new BaseCascadingAction<PersistContext>() {
            @Override
            public void cascade(final EventSource session, final Object child, final String entityName, final PersistContext anything, final boolean isCascadeDeleteEnabled) throws HibernateException {
                CascadingActions.LOG.tracev("Cascading to persist on flush: {0}", entityName);
                session.persistOnFlush(entityName, child, anything);
            }
            
            @Override
            public Iterator<?> getCascadableChildrenIterator(final EventSource session, final CollectionType collectionType, final Object collection) {
                return CascadingActions.getLoadedElementsIterator(session, collectionType, collection);
            }
            
            @Override
            public boolean deleteOrphans() {
                return true;
            }
            
            @Override
            public boolean performOnLazyProperty() {
                return false;
            }
            
            @Override
            public String toString() {
                return "ACTION_PERSIST_ON_FLUSH";
            }
        };
        CHECK_ON_FLUSH = new BaseCascadingAction<Void>() {
            @Override
            public void cascade(final EventSource session, final Object child, final String entityName, final Void context, final boolean isCascadeDeleteEnabled) throws HibernateException {
                if (child != null && CascadingActions.isChildTransient(session, child, entityName)) {
                    throw new TransientObjectException("persistent instance references an unsaved transient instance of '" + entityName + "' (save the transient instance before flushing)");
                }
            }
            
            @Override
            public Iterator<?> getCascadableChildrenIterator(final EventSource session, final CollectionType collectionType, final Object collection) {
                if (collectionType.isInverse(session.getSessionFactory())) {
                    return Collections.emptyIterator();
                }
                return CascadingActions.getLoadedElementsIterator(session, collectionType, collection);
            }
            
            @Override
            public boolean deleteOrphans() {
                return false;
            }
            
            @Override
            public boolean performOnLazyProperty() {
                return false;
            }
            
            @Override
            public String toString() {
                return "ACTION_CHECK_ON_FLUSH";
            }
        };
        REPLICATE = new BaseCascadingAction<ReplicationMode>() {
            @Override
            public void cascade(final EventSource session, final Object child, final String entityName, final ReplicationMode anything, final boolean isCascadeDeleteEnabled) throws HibernateException {
                CascadingActions.LOG.tracev("Cascading to replicate: {0}", entityName);
                session.replicate(entityName, child, anything);
            }
            
            @Override
            public Iterator<?> getCascadableChildrenIterator(final EventSource session, final CollectionType collectionType, final Object collection) {
                return CascadingActions.getLoadedElementsIterator(session, collectionType, collection);
            }
            
            @Override
            public boolean deleteOrphans() {
                return false;
            }
            
            @Override
            public String toString() {
                return "ACTION_REPLICATE";
            }
        };
    }
    
    public abstract static class BaseCascadingAction<T> implements CascadingAction<T>
    {
        @Override
        public boolean performOnLazyProperty() {
            return true;
        }
    }
}
