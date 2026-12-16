// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi;

import java.util.ListIterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.MarkerObject;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import java.util.UUID;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityEntry;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.TypedValue;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.Status;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal.ForeignKeys;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.IdentitySet;
import java.util.HashSet;
import java.util.Collection;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.CompositeType;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.spi.TransactionStatus;
import ru.elementcraft.commons.__libraries__.org.hibernate.pretty.MessageHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.LazyInitializationException;
import java.util.Iterator;
import java.util.Map;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.FlushMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.SessionFactoryRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistenceContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.AssertionFailure;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.CollectionPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.CollectionEntry;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;
import java.io.Serializable;

public abstract class AbstractPersistentCollection<E> implements Serializable, PersistentCollection<E>
{
    private static final CoreMessageLogger LOG;
    private transient SharedSessionContractImplementor session;
    private boolean isTempSession;
    private boolean initialized;
    private transient boolean initializing;
    private transient List<DelayedOperation<E>> operationQueue;
    private transient boolean directlyAccessible;
    private Object owner;
    private int cachedSize;
    private String role;
    private Object key;
    private boolean dirty;
    protected boolean elementRemoved;
    private Serializable storedSnapshot;
    private String sessionFactoryUuid;
    private boolean allowLoadOutsideTransaction;
    protected static final Object UNKNOWN;
    
    public AbstractPersistentCollection() {
        this.isTempSession = false;
        this.cachedSize = -1;
    }
    
    protected AbstractPersistentCollection(final SharedSessionContractImplementor session) {
        this.isTempSession = false;
        this.cachedSize = -1;
        this.session = session;
    }
    
    @Override
    public final String getRole() {
        return this.role;
    }
    
    @Override
    public final Object getKey() {
        return this.key;
    }
    
    @Override
    public final boolean isUnreferenced() {
        return this.role == null;
    }
    
    @Override
    public final boolean isDirty() {
        return this.dirty;
    }
    
    @Override
    public boolean isElementRemoved() {
        return this.elementRemoved;
    }
    
    @Override
    public final void clearDirty() {
        this.dirty = false;
        this.elementRemoved = false;
    }
    
    @Override
    public final void dirty() {
        this.dirty = true;
    }
    
    @Override
    public final Serializable getStoredSnapshot() {
        return this.storedSnapshot;
    }
    
    @Override
    public abstract boolean empty();
    
    protected final void read() {
        this.initialize(false);
    }
    
    protected boolean readSize() {
        return !this.initialized && ((this.cachedSize != -1 && !this.hasQueuedOperations()) || this.withTemporarySessionIfNeeded(() -> {
            final CollectionEntry entry = this.session.getPersistenceContextInternal().getCollectionEntry(this);
            if (entry != null) {
                final CollectionPersister persister = entry.getLoadedPersister();
                if (persister.isExtraLazy()) {
                    if (this.hasQueuedOperations()) {
                        this.session.flush();
                    }
                    this.cachedSize = persister.getSize(entry.getLoadedKey(), this.session);
                    return true;
                }
                else {
                    this.read();
                }
            }
            else {
                this.throwLazyInitializationExceptionIfNotConnected();
            }
            return false;
        }));
    }
    
    @Override
    public int getSize() {
        if (this.cachedSize >= 0) {
            return this.cachedSize;
        }
        final CollectionEntry entry = this.session.getPersistenceContextInternal().getCollectionEntry(this);
        if (entry == null) {
            this.throwLazyInitializationExceptionIfNotConnected();
            this.throwLazyInitializationException("collection not associated with session");
            throw new AssertionFailure("impossible");
        }
        if (this.hasQueuedOperations()) {
            this.session.flush();
        }
        return this.cachedSize = entry.getLoadedPersister().getSize(entry.getLoadedKey(), this.session);
    }
    
    private <T> T withTemporarySessionIfNeeded(final LazyInitializationWork<T> lazyInitializationWork) {
        SharedSessionContractImplementor tempSession = null;
        if (this.session == null) {
            if (this.allowLoadOutsideTransaction) {
                tempSession = this.openTemporarySessionForLoading();
            }
            else {
                this.throwLazyInitializationException("could not initialize proxy - no Session");
            }
        }
        else if (!this.session.isOpenOrWaitingForAutoClose()) {
            if (this.allowLoadOutsideTransaction) {
                tempSession = this.openTemporarySessionForLoading();
            }
            else {
                this.throwLazyInitializationException("could not initialize proxy - the owning Session was closed");
            }
        }
        else if (!this.session.isConnected()) {
            if (this.allowLoadOutsideTransaction) {
                tempSession = this.openTemporarySessionForLoading();
            }
            else {
                this.throwLazyInitializationException("could not initialize proxy - the owning Session is disconnected");
            }
        }
        SharedSessionContractImplementor originalSession = null;
        boolean isJTA = false;
        try {
            if (tempSession != null) {
                this.isTempSession = true;
                originalSession = this.session;
                this.session = tempSession;
                isJTA = this.session.getTransactionCoordinator().getTransactionCoordinatorBuilder().isJta();
                if (!isJTA) {
                    this.session.beginTransaction();
                }
                final CollectionPersister collectionDescriptor = this.session.getSessionFactory().getMappingMetamodel().getCollectionDescriptor(this.getRole());
                this.session.getPersistenceContextInternal().addUninitializedDetachedCollection(collectionDescriptor, this);
            }
            return lazyInitializationWork.doWork();
        }
        finally {
            if (tempSession != null) {
                this.isTempSession = false;
                this.session = originalSession;
                try {
                    if (!isJTA) {
                        tempSession.getTransaction().commit();
                    }
                    tempSession.close();
                }
                catch (final Exception e) {
                    AbstractPersistentCollection.LOG.warn("Unable to close temporary session used to load lazy collection associated to no session");
                }
            }
            else {
                final PersistenceContext persistenceContext = this.session.getPersistenceContext();
                if (!this.session.isTransactionInProgress() && (!persistenceContext.hasLoadContext() || (persistenceContext.hasLoadContext() && persistenceContext.getLoadContexts().isLoadingFinished()))) {
                    this.session.getJdbcCoordinator().afterTransaction();
                }
            }
        }
    }
    
    private SharedSessionContractImplementor openTemporarySessionForLoading() {
        if (this.sessionFactoryUuid == null) {
            this.throwLazyInitializationException("SessionFactory UUID not known to create temporary Session for loading");
        }
        final SharedSessionContractImplementor session = SessionFactoryRegistry.INSTANCE.getSessionFactory(this.sessionFactoryUuid).openSession();
        session.getPersistenceContextInternal().setDefaultReadOnly(true);
        session.setHibernateFlushMode(FlushMode.MANUAL);
        return session;
    }
    
    protected Boolean readIndexExistence(final Object index) {
        if (!this.initialized) {
            return this.withTemporarySessionIfNeeded(() -> {
                final CollectionEntry entry = this.session.getPersistenceContextInternal().getCollectionEntry(this);
                final CollectionPersister persister = entry.getLoadedPersister();
                if (persister.isExtraLazy()) {
                    if (this.hasQueuedOperations()) {
                        this.session.flush();
                    }
                    return persister.indexExists(entry.getLoadedKey(), index, this.session);
                }
                else {
                    this.read();
                    return null;
                }
            });
        }
        return null;
    }
    
    protected Boolean readElementExistence(final Object element) {
        if (!this.initialized) {
            return this.withTemporarySessionIfNeeded(() -> {
                final CollectionEntry entry = this.session.getPersistenceContextInternal().getCollectionEntry(this);
                final CollectionPersister persister = entry.getLoadedPersister();
                if (persister.isExtraLazy()) {
                    if (this.hasQueuedOperations()) {
                        this.session.flush();
                    }
                    return persister.elementExists(entry.getLoadedKey(), element, this.session);
                }
                else {
                    this.read();
                    return null;
                }
            });
        }
        return null;
    }
    
    @Override
    public boolean elementExists(final Object element) {
        final CollectionEntry entry = this.session.getPersistenceContextInternal().getCollectionEntry(this);
        if (entry == null) {
            this.throwLazyInitializationExceptionIfNotConnected();
            this.throwLazyInitializationException("collection not associated with session");
            throw new AssertionFailure("impossible");
        }
        if (this.hasQueuedOperations()) {
            this.session.flush();
        }
        return entry.getLoadedPersister().elementExists(entry.getLoadedKey(), element, this.session);
    }
    
    protected Object readElementByIndex(final Object index) {
        if (!this.initialized) {
            class ExtraLazyElementByIndexReader implements LazyInitializationWork<Object>
            {
                private boolean isExtraLazy;
                private Object element;
                
                @Override
                public Object doWork() {
                    final CollectionEntry entry = AbstractPersistentCollection.this.session.getPersistenceContextInternal().getCollectionEntry(AbstractPersistentCollection.this);
                    final CollectionPersister persister = entry.getLoadedPersister();
                    this.isExtraLazy = persister.isExtraLazy();
                    if (this.isExtraLazy) {
                        if (AbstractPersistentCollection.this.hasQueuedOperations()) {
                            AbstractPersistentCollection.this.session.flush();
                        }
                        this.element = persister.getElementByIndex(entry.getLoadedKey(), index, AbstractPersistentCollection.this.session, AbstractPersistentCollection.this.owner);
                    }
                    else {
                        AbstractPersistentCollection.this.read();
                    }
                    return null;
                }
            }
            final ExtraLazyElementByIndexReader reader = new ExtraLazyElementByIndexReader();
            this.withTemporarySessionIfNeeded((LazyInitializationWork<Object>)reader);
            if (reader.isExtraLazy) {
                return reader.element;
            }
        }
        return AbstractPersistentCollection.UNKNOWN;
    }
    
    @Override
    public Object elementByIndex(final Object index) {
        final CollectionEntry entry = this.session.getPersistenceContextInternal().getCollectionEntry(this);
        if (entry == null) {
            this.throwLazyInitializationExceptionIfNotConnected();
            this.throwLazyInitializationException("collection not associated with session");
            throw new AssertionFailure("impossible");
        }
        if (this.hasQueuedOperations()) {
            this.session.flush();
        }
        return entry.getLoadedPersister().getElementByIndex(entry.getLoadedKey(), index, this.session, this.owner);
    }
    
    protected int getCachedSize() {
        return this.cachedSize;
    }
    
    protected boolean isConnectedToSession() {
        return this.session != null && this.session.isOpen() && this.session.getPersistenceContextInternal().containsCollection(this);
    }
    
    protected boolean isInitialized() {
        return this.initialized;
    }
    
    protected final void write() {
        this.initialize(true);
        this.dirty();
    }
    
    protected boolean isOperationQueueEnabled() {
        return !this.initialized && this.isConnectedToSession() && this.isInverseCollection();
    }
    
    protected boolean isPutQueueEnabled() {
        return !this.initialized && this.isConnectedToSession() && this.isInverseOneToManyOrNoOrphanDelete();
    }
    
    protected boolean isClearQueueEnabled() {
        return !this.initialized && this.isConnectedToSession() && this.isInverseCollectionNoOrphanDelete();
    }
    
    protected boolean isInverseCollection() {
        final CollectionEntry ce = this.session.getPersistenceContextInternal().getCollectionEntry(this);
        return ce != null && ce.getLoadedPersister().isInverse();
    }
    
    protected boolean isInverseCollectionNoOrphanDelete() {
        final CollectionEntry ce = this.session.getPersistenceContextInternal().getCollectionEntry(this);
        if (ce == null) {
            return false;
        }
        final CollectionPersister loadedPersister = ce.getLoadedPersister();
        return loadedPersister.isInverse() && !loadedPersister.hasOrphanDelete();
    }
    
    protected boolean isInverseOneToManyOrNoOrphanDelete() {
        final CollectionEntry ce = this.session.getPersistenceContextInternal().getCollectionEntry(this);
        if (ce == null) {
            return false;
        }
        final CollectionPersister loadedPersister = ce.getLoadedPersister();
        return loadedPersister.isInverse() && (loadedPersister.isOneToMany() || !loadedPersister.hasOrphanDelete());
    }
    
    protected final void queueOperation(final DelayedOperation<E> operation) {
        if (this.operationQueue == null) {
            this.operationQueue = new ArrayList<DelayedOperation<E>>(10);
        }
        this.operationQueue.add(operation);
        this.dirty = true;
    }
    
    public final void replaceQueuedOperationValues(final CollectionPersister persister, final Map<Object, Object> copyCache) {
        for (final DelayedOperation<?> operation : this.operationQueue) {
            if (operation instanceof ValueDelayedOperation) {
                ((ValueDelayedOperation)operation).replace(persister, copyCache);
            }
        }
    }
    
    protected final void performQueuedOperations() {
        for (final DelayedOperation<?> operation : this.operationQueue) {
            operation.operate();
        }
        this.clearOperationQueue();
    }
    
    @Override
    public void setSnapshot(final Object key, final String role, final Serializable snapshot) {
        this.key = key;
        this.role = role;
        this.storedSnapshot = snapshot;
    }
    
    @Override
    public void postAction() {
        this.clearOperationQueue();
        this.cachedSize = -1;
        this.clearDirty();
    }
    
    public final void clearOperationQueue() {
        this.operationQueue = null;
    }
    
    @Override
    public Object getValue() {
        return this;
    }
    
    @Override
    public void beginRead() {
        this.initializing = true;
    }
    
    @Override
    public boolean endRead() {
        return this.afterInitialize();
    }
    
    @Override
    public void beforeInitialize(final CollectionPersister persister, final int anticipatedSize) {
    }
    
    @Override
    public boolean afterInitialize() {
        this.setInitialized();
        if (this.hasQueuedOperations()) {
            this.performQueuedOperations();
            this.cachedSize = -1;
            return false;
        }
        return true;
    }
    
    protected final void initialize(final boolean writing) {
        if (!this.initialized) {
            this.withTemporarySessionIfNeeded(() -> {
                this.session.initializeCollection(this, writing);
                return null;
            });
        }
    }
    
    private void throwLazyInitializationExceptionIfNotConnected() {
        if (!this.isConnectedToSession()) {
            this.throwLazyInitializationException("no session or session was closed");
        }
        if (!this.session.isConnected()) {
            this.throwLazyInitializationException("session is disconnected");
        }
    }
    
    private void throwLazyInitializationException(final String message) {
        throw new LazyInitializationException("failed to lazily initialize a collection" + ((this.role == null) ? "" : (" of role: " + this.role)) + ": " + message);
    }
    
    protected final void setInitialized() {
        this.initializing = false;
        this.initialized = true;
    }
    
    @Override
    public boolean isInitializing() {
        return this.initializing;
    }
    
    protected final void setDirectlyAccessible(final boolean directlyAccessible) {
        this.directlyAccessible = directlyAccessible;
    }
    
    @Override
    public boolean isDirectlyAccessible() {
        return this.directlyAccessible;
    }
    
    @Override
    public final boolean unsetSession(final SharedSessionContractImplementor currentSession) {
        this.prepareForPossibleLoadingOutsideTransaction();
        if (currentSession == this.session) {
            if (!this.isTempSession) {
                if (this.hasQueuedOperations()) {
                    final String collectionInfoString = MessageHelper.collectionInfoString(this.getRole(), this.getKey());
                    try {
                        final TransactionStatus transactionStatus = this.session.getTransactionCoordinator().getTransactionDriverControl().getStatus();
                        if (transactionStatus.isOneOf(TransactionStatus.ROLLED_BACK, TransactionStatus.MARKED_ROLLBACK, TransactionStatus.FAILED_COMMIT, TransactionStatus.FAILED_ROLLBACK, TransactionStatus.ROLLING_BACK)) {
                            AbstractPersistentCollection.LOG.queuedOperationWhenDetachFromSessionOnRollback(collectionInfoString);
                        }
                        else {
                            AbstractPersistentCollection.LOG.queuedOperationWhenDetachFromSession(collectionInfoString);
                        }
                    }
                    catch (final Exception e) {
                        AbstractPersistentCollection.LOG.queuedOperationWhenDetachFromSession(collectionInfoString);
                    }
                }
                if (this.allowLoadOutsideTransaction && !this.initialized && this.session.getLoadQueryInfluencers().hasEnabledFilters()) {
                    final String collectionInfoString = MessageHelper.collectionInfoString(this.getRole(), this.getKey());
                    AbstractPersistentCollection.LOG.enabledFiltersWhenDetachFromSession(collectionInfoString);
                }
                this.session = null;
            }
            return true;
        }
        if (this.session != null) {
            AbstractPersistentCollection.LOG.logCannotUnsetUnexpectedSessionInCollection(this.generateUnexpectedSessionStateMessage(currentSession));
        }
        return false;
    }
    
    protected void prepareForPossibleLoadingOutsideTransaction() {
        if (this.session != null) {
            this.allowLoadOutsideTransaction = this.session.getFactory().getSessionFactoryOptions().isInitializeLazyStateOutsideTransactionsEnabled();
            if (this.allowLoadOutsideTransaction && this.sessionFactoryUuid == null) {
                this.sessionFactoryUuid = this.session.getFactory().getUuid();
            }
        }
    }
    
    @Override
    public final boolean setCurrentSession(final SharedSessionContractImplementor session) throws HibernateException {
        if (session == this.session) {
            return false;
        }
        if (this.session != null) {
            final String msg = this.generateUnexpectedSessionStateMessage(session);
            if (this.isConnectedToSession()) {
                throw new HibernateException("Illegal attempt to associate a collection with two open sessions: " + msg);
            }
            AbstractPersistentCollection.LOG.logUnexpectedSessionInCollectionNotConnected(msg);
        }
        if (this.hasQueuedOperations()) {
            AbstractPersistentCollection.LOG.queuedOperationWhenAttachToSession(MessageHelper.collectionInfoString(this.getRole(), this.getKey()));
        }
        this.session = session;
        return true;
    }
    
    private String generateUnexpectedSessionStateMessage(final SharedSessionContractImplementor session) {
        final String roleCurrent = this.role;
        final Object keyCurrent = this.key;
        final StringBuilder sb = new StringBuilder("Collection : ");
        if (roleCurrent != null) {
            sb.append(MessageHelper.collectionInfoString(roleCurrent, keyCurrent));
        }
        else {
            final CollectionEntry ce = session.getPersistenceContextInternal().getCollectionEntry(this);
            if (ce != null) {
                sb.append(MessageHelper.collectionInfoString(ce.getLoadedPersister(), this, ce.getLoadedKey(), session));
            }
            else {
                sb.append("<unknown>");
            }
        }
        if (AbstractPersistentCollection.LOG.isDebugEnabled()) {
            final String collectionContents = this.wasInitialized() ? this.toString() : "<uninitialized>";
            sb.append("\nCollection contents: [").append(collectionContents).append("]");
        }
        return sb.toString();
    }
    
    @Override
    public boolean needsRecreate(final CollectionPersister persister) {
        Type whereType;
        if (persister.hasIndex()) {
            whereType = persister.getIndexType();
        }
        else {
            whereType = persister.getElementType();
        }
        if (whereType instanceof CompositeType) {
            final CompositeType componentIndexType = (CompositeType)whereType;
            return componentIndexType.hasNullProperty();
        }
        return false;
    }
    
    @Override
    public final void forceInitialization() throws HibernateException {
        if (!this.initialized) {
            if (this.initializing) {
                throw new AssertionFailure("force initializing collection loading");
            }
            this.initialize(false);
        }
    }
    
    protected final Serializable getSnapshot() {
        return this.session.getPersistenceContext().getSnapshot(this);
    }
    
    @Override
    public final boolean wasInitialized() {
        return this.initialized;
    }
    
    @Override
    public boolean isRowUpdatePossible() {
        return true;
    }
    
    @Override
    public final boolean hasQueuedOperations() {
        return this.operationQueue != null;
    }
    
    @Override
    public final Iterator<E> queuedAdditionIterator() {
        if (this.hasQueuedOperations()) {
            return new Iterator<E>() {
                private int index;
                
                @Override
                public E next() {
                    return AbstractPersistentCollection.this.operationQueue.get(this.index++).getAddedInstance();
                }
                
                @Override
                public boolean hasNext() {
                    return this.index < AbstractPersistentCollection.this.operationQueue.size();
                }
                
                @Override
                public void remove() {
                    throw new UnsupportedOperationException();
                }
            };
        }
        return Collections.emptyIterator();
    }
    
    @Override
    public final Collection<E> getQueuedOrphans(final String entityName) {
        if (this.hasQueuedOperations()) {
            final Collection<E> additions = new ArrayList<E>(this.operationQueue.size());
            final Collection<E> removals = new ArrayList<E>(this.operationQueue.size());
            for (final DelayedOperation<E> operation : this.operationQueue) {
                additions.add(operation.getAddedInstance());
                removals.add(operation.getOrphan());
            }
            return getOrphans(removals, additions, entityName, this.session);
        }
        return (Collection<E>)Collections.emptyList();
    }
    
    @Override
    public void preInsert(final CollectionPersister persister) throws HibernateException {
    }
    
    @Override
    public void afterRowInsert(final CollectionPersister persister, final Object entry, final int i) throws HibernateException {
    }
    
    @Override
    public abstract Collection<E> getOrphans(final Serializable p0, final String p1) throws HibernateException;
    
    public final SharedSessionContractImplementor getSession() {
        return this.session;
    }
    
    protected static <E> Collection<E> getOrphans(final Collection<E> oldElements, final Collection<E> currentElements, final String entityName, final SharedSessionContractImplementor session) throws HibernateException {
        if (currentElements.size() == 0) {
            return oldElements;
        }
        if (oldElements.size() == 0) {
            return oldElements;
        }
        final EntityPersister entityDescriptor = session.getFactory().getRuntimeMetamodels().getMappingMetamodel().getEntityDescriptor(entityName);
        final Type idType = entityDescriptor.getIdentifierType();
        final boolean useIdDirect = mayUseIdDirect(idType);
        final Collection<E> res = new ArrayList<E>();
        final Set<Object> currentIds = new HashSet<Object>();
        final Set<Object> currentSaving = new IdentitySet<Object>();
        final PersistenceContext persistenceContext = session.getPersistenceContextInternal();
        for (final Object current : currentElements) {
            if (current != null && ForeignKeys.isNotTransient(entityName, current, null, session)) {
                final EntityEntry ee = persistenceContext.getEntry(current);
                if (ee != null && ee.getStatus() == Status.SAVING) {
                    currentSaving.add(current);
                }
                else {
                    final Object currentId = ForeignKeys.getEntityIdentifierIfNotUnsaved(entityName, current, session);
                    currentIds.add(useIdDirect ? currentId : new TypedValue(idType, currentId));
                }
            }
        }
        for (final E old : oldElements) {
            if (!currentSaving.contains(old)) {
                final Object oldId = ForeignKeys.getEntityIdentifier(entityName, old, session);
                if (oldId == null || currentIds.contains(useIdDirect ? oldId : new TypedValue(idType, oldId))) {
                    continue;
                }
                res.add(old);
            }
        }
        return res;
    }
    
    private static boolean mayUseIdDirect(final Type idType) {
        if (idType instanceof BasicType) {
            final Class<?> javaType = ((BasicType)idType).getJavaType();
            return javaType == String.class || javaType == Integer.class || javaType == Long.class || javaType == UUID.class;
        }
        return false;
    }
    
    public static void identityRemove(final Collection<?> list, final Object entityInstance, final String entityName, final SharedSessionContractImplementor session) {
        if (entityInstance != null && ForeignKeys.isNotTransient(entityName, entityInstance, null, session)) {
            final EntityPersister entityDescriptor = session.getFactory().getRuntimeMetamodels().getMappingMetamodel().getEntityDescriptor(entityName);
            final Object idOfCurrent = ForeignKeys.getEntityIdentifierIfNotUnsaved(entityName, entityInstance, session);
            final Iterator<?> itr = list.iterator();
            while (itr.hasNext()) {
                final Object idOfOld = ForeignKeys.getEntityIdentifierIfNotUnsaved(entityName, itr.next(), session);
                if (entityDescriptor.getIdentifierMapping().areEqual(idOfCurrent, idOfOld, session)) {
                    itr.remove();
                    break;
                }
            }
        }
    }
    
    @Override
    public Object getIdentifier(final Object entry, final int i) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public Object getOwner() {
        return this.owner;
    }
    
    @Override
    public void setOwner(final Object owner) {
        this.owner = owner;
    }
    
    static {
        LOG = CoreLogging.messageLogger(AbstractPersistentCollection.class);
        UNKNOWN = new MarkerObject("UNKNOWN");
    }
    
    protected final class IteratorProxy<E> implements Iterator<E>
    {
        private final Iterator<E> itr;
        
        public IteratorProxy(final Iterator<E> itr) {
            this.itr = itr;
        }
        
        @Override
        public boolean hasNext() {
            return this.itr.hasNext();
        }
        
        @Override
        public E next() {
            return this.itr.next();
        }
        
        @Override
        public void remove() {
            AbstractPersistentCollection.this.write();
            this.itr.remove();
        }
    }
    
    protected final class ListIteratorProxy implements ListIterator<E>
    {
        private final ListIterator<E> itr;
        
        public ListIteratorProxy(final ListIterator<E> itr) {
            this.itr = itr;
        }
        
        @Override
        public void add(final E o) {
            AbstractPersistentCollection.this.write();
            this.itr.add(o);
        }
        
        @Override
        public boolean hasNext() {
            return this.itr.hasNext();
        }
        
        @Override
        public boolean hasPrevious() {
            return this.itr.hasPrevious();
        }
        
        @Override
        public E next() {
            return this.itr.next();
        }
        
        @Override
        public int nextIndex() {
            return this.itr.nextIndex();
        }
        
        @Override
        public E previous() {
            return this.itr.previous();
        }
        
        @Override
        public int previousIndex() {
            return this.itr.previousIndex();
        }
        
        @Override
        public void remove() {
            AbstractPersistentCollection.this.write();
            this.itr.remove();
        }
        
        @Override
        public void set(final E o) {
            AbstractPersistentCollection.this.write();
            this.itr.set(o);
        }
    }
    
    protected class SetProxy<E> implements Set<E>
    {
        protected final Collection<E> set;
        
        public SetProxy(final Collection<E> set) {
            this.set = set;
        }
        
        @Override
        public boolean add(final E o) {
            AbstractPersistentCollection.this.write();
            return this.set.add(o);
        }
        
        @Override
        public boolean addAll(final Collection<? extends E> c) {
            AbstractPersistentCollection.this.write();
            return this.set.addAll(c);
        }
        
        @Override
        public void clear() {
            AbstractPersistentCollection.this.write();
            this.set.clear();
        }
        
        @Override
        public boolean contains(final Object o) {
            return this.set.contains(o);
        }
        
        @Override
        public boolean containsAll(final Collection<?> c) {
            return this.set.containsAll(c);
        }
        
        @Override
        public boolean isEmpty() {
            return this.set.isEmpty();
        }
        
        @Override
        public Iterator<E> iterator() {
            return new IteratorProxy<E>(this.set.iterator());
        }
        
        @Override
        public boolean remove(final Object o) {
            AbstractPersistentCollection.this.write();
            return this.set.remove(o);
        }
        
        @Override
        public boolean removeAll(final Collection<?> c) {
            AbstractPersistentCollection.this.write();
            return this.set.removeAll(c);
        }
        
        @Override
        public boolean retainAll(final Collection<?> c) {
            AbstractPersistentCollection.this.write();
            return this.set.retainAll(c);
        }
        
        @Override
        public int size() {
            return this.set.size();
        }
        
        @Override
        public Object[] toArray() {
            return this.set.toArray();
        }
        
        @Override
        public <A> A[] toArray(final A[] array) {
            return this.set.toArray(array);
        }
    }
    
    protected final class ListProxy implements List<E>
    {
        private final List<E> list;
        
        public ListProxy(final List<E> list) {
            this.list = list;
        }
        
        @Override
        public void add(final int index, final E value) {
            AbstractPersistentCollection.this.write();
            this.list.add(index, value);
        }
        
        @Override
        public boolean add(final E o) {
            AbstractPersistentCollection.this.write();
            return this.list.add(o);
        }
        
        @Override
        public boolean addAll(final Collection<? extends E> c) {
            AbstractPersistentCollection.this.write();
            return this.list.addAll(c);
        }
        
        @Override
        public boolean addAll(final int i, final Collection<? extends E> c) {
            AbstractPersistentCollection.this.write();
            return this.list.addAll(i, c);
        }
        
        @Override
        public void clear() {
            AbstractPersistentCollection.this.write();
            this.list.clear();
        }
        
        @Override
        public boolean contains(final Object o) {
            return this.list.contains(o);
        }
        
        @Override
        public boolean containsAll(final Collection<?> c) {
            return this.list.containsAll(c);
        }
        
        @Override
        public E get(final int i) {
            return this.list.get(i);
        }
        
        @Override
        public int indexOf(final Object o) {
            return this.list.indexOf(o);
        }
        
        @Override
        public boolean isEmpty() {
            return this.list.isEmpty();
        }
        
        @Override
        public Iterator<E> iterator() {
            return new IteratorProxy<E>(this.list.iterator());
        }
        
        @Override
        public int lastIndexOf(final Object o) {
            return this.list.lastIndexOf(o);
        }
        
        @Override
        public ListIterator<E> listIterator() {
            return new ListIteratorProxy(this.list.listIterator());
        }
        
        @Override
        public ListIterator<E> listIterator(final int i) {
            return new ListIteratorProxy(this.list.listIterator(i));
        }
        
        @Override
        public E remove(final int i) {
            AbstractPersistentCollection.this.write();
            return this.list.remove(i);
        }
        
        @Override
        public boolean remove(final Object o) {
            AbstractPersistentCollection.this.write();
            return this.list.remove(o);
        }
        
        @Override
        public boolean removeAll(final Collection<?> c) {
            AbstractPersistentCollection.this.write();
            return this.list.removeAll(c);
        }
        
        @Override
        public boolean retainAll(final Collection<?> c) {
            AbstractPersistentCollection.this.write();
            return this.list.retainAll(c);
        }
        
        @Override
        public E set(final int i, final E o) {
            AbstractPersistentCollection.this.write();
            return this.list.set(i, o);
        }
        
        @Override
        public int size() {
            return this.list.size();
        }
        
        @Override
        public List<E> subList(final int i, final int j) {
            return this.list.subList(i, j);
        }
        
        @Override
        public Object[] toArray() {
            return this.list.toArray();
        }
        
        @Override
        public <A> A[] toArray(final A[] array) {
            return this.list.toArray(array);
        }
    }
    
    protected abstract class AbstractValueDelayedOperation implements ValueDelayedOperation<E>
    {
        private E addedValue;
        private final E orphan;
        
        protected AbstractValueDelayedOperation(final E addedValue, final E orphan) {
            this.addedValue = addedValue;
            this.orphan = orphan;
        }
        
        @Override
        public void replace(final CollectionPersister persister, final Map<Object, Object> copyCache) {
            if (this.addedValue != null) {
                this.addedValue = this.getReplacement(persister.getElementType(), this.addedValue, copyCache);
            }
        }
        
        protected final E getReplacement(final Type type, final Object current, final Map<Object, Object> copyCache) {
            return (E)type.replace(current, null, AbstractPersistentCollection.this.session, AbstractPersistentCollection.this.owner, copyCache);
        }
        
        @Override
        public final E getAddedInstance() {
            return this.addedValue;
        }
        
        @Override
        public final E getOrphan() {
            return this.orphan;
        }
    }
    
    protected interface ValueDelayedOperation<E> extends DelayedOperation<E>
    {
        void replace(final CollectionPersister p0, final Map<Object, Object> p1);
    }
    
    protected interface DelayedOperation<E>
    {
        void operate();
        
        E getAddedInstance();
        
        E getOrphan();
    }
    
    public interface LazyInitializationWork<T>
    {
        T doWork();
    }
}
