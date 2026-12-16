// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.SessionBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.transaction.spi.TransactionImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.JdbcCoordinator;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.jdbc.spi.StatementInspector;
import java.util.TimeZone;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.jdbc.spi.PhysicalConnectionHandlingMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.ConnectionAcquisitionMode;
import java.sql.Connection;
import ru.elementcraft.commons.__libraries__.org.hibernate.Interceptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.SessionException;
import java.sql.NClob;
import java.io.Reader;
import java.sql.Clob;
import java.io.InputStream;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.NonContextualLobCreator;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.LobCreator;
import java.sql.Blob;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.CriteriaQuery;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.CriteriaUpdate;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.CriteriaDelete;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.TypedQuery;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.StoredProcedureQuery;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.EntityTransaction;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.EntityManagerFactory;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.CriteriaBuilder;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.EntityGraph;
import ru.elementcraft.commons.__libraries__.org.hibernate.SessionFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.IdentifierLoadAccess;
import java.sql.SQLException;
import java.util.Iterator;
import java.io.ObjectInputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Metamodel;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.PersistenceException;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.EntityManager;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.UnknownSqlResultSetMappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.procedure.spi.NamedCallableQueryMemento;
import java.util.Collections;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.TransactionRequiredException;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.internal.util.LockModeTypeHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.internal.util.CacheModeHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.JDBCException;
import ru.elementcraft.commons.__libraries__.org.hibernate.TypeMismatchException;
import ru.elementcraft.commons.__libraries__.org.hibernate.ObjectNotFoundException;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.EntityNotFoundException;
import ru.elementcraft.commons.__libraries__.org.hibernate.EntityFilterException;
import ru.elementcraft.commons.__libraries__.org.hibernate.FetchNotFoundException;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.LockModeType;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.spi.TransactionStatus;
import ru.elementcraft.commons.__libraries__.org.hibernate.LobHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.UnknownProfileException;
import ru.elementcraft.commons.__libraries__.org.hibernate.CacheMode;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.CacheRetrieveMode;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.CacheStoreMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.stat.internal.SessionStatisticsImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.stat.SessionStatistics;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistenceContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.InitializeCollectionEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.InitializeCollectionEvent;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentCollection;
import ru.elementcraft.commons.__libraries__.org.hibernate.procedure.ProcedureCall;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistentAttributeInterceptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.interceptor.EnhancementAsProxyLazinessInterceptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal.ManagedTypeHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.internal.util.FlushModeTypeHelper;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.FlushModeType;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.FlushEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.FlushEvent;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.DirtyCheckEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.DirtyCheckEvent;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.AutoFlushEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.AutoFlushEvent;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EvictEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EvictEvent;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.ReplicateEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.ReplicateEvent;
import ru.elementcraft.commons.__libraries__.org.hibernate.ReplicationMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.RefreshEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.RefreshContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.RefreshEvent;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.ResolveNaturalIdEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.ResolveNaturalIdEvent;
import ru.elementcraft.commons.__libraries__.org.hibernate.NaturalIdMultiLoadAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.internal.SimpleNaturalIdLoadAccessImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.SimpleNaturalIdLoadAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.internal.NaturalIdLoadAccessImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.NaturalIdLoadAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.MultiIdentifierLoadAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.internal.IdentifierLoadAccessImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.spi.RootGraphImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.GraphSemantic;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EffectiveEntityGraph;
import ru.elementcraft.commons.__libraries__.org.hibernate.UnresolvableObjectException;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.LoadEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.DeleteEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.pretty.MessageHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.DeleteContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.DeleteEvent;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.MergeEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.MergeContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.MergeEvent;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.ExceptionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PersistEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PersistContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PersistEvent;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.LockEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.Session;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.LockEvent;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.SaveOrUpdateEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.SaveOrUpdateEvent;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.spi.TransactionCoordinator;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.backend.jta.internal.JtaTransactionCoordinatorImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityEntry;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.LazyInitializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.ObjectDeletedException;
import ru.elementcraft.commons.__libraries__.org.hibernate.TransientObjectException;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.HibernateProxy;
import ru.elementcraft.commons.__libraries__.org.hibernate.SessionEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventManager;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.ClearEvent;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.ClearEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.SharedSessionBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.Query;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.internal.LegacySpecHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.SelectionQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.internal.util.ConfigurationHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.FlushMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.stat.spi.StatisticsImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.HibernateMonitoringEvent;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.internal.util.LockOptionsHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.transaction.spi.TransactionObserver;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.LoadEvent;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.LoadQueryInfluencers;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal.StatefulPersistenceContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.ActionQueue;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.internal.LoadAccessContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.spi.TransactionCoordinatorBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.jdbc.spi.JdbcSessionOwner;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import java.io.Serializable;

public class SessionImpl extends AbstractSharedSessionContract implements Serializable, SharedSessionContractImplementor, JdbcSessionOwner, SessionImplementor, EventSource, TransactionCoordinatorBuilder.Options, WrapperOptions, LoadAccessContext
{
    private static final EntityManagerMessageLogger log;
    private Map<String, Object> properties;
    private transient ActionQueue actionQueue;
    private transient StatefulPersistenceContext persistenceContext;
    private transient LoadQueryInfluencers loadQueryInfluencers;
    private LockOptions lockOptions;
    private boolean autoClear;
    private final boolean autoClose;
    private transient LoadEvent loadEvent;
    private transient TransactionObserver transactionObserver;
    private transient boolean isEnforcingFetchGraph;
    private transient LobHelperImpl lobHelper;
    
    public SessionImpl(final SessionFactoryImpl factory, final SessionCreationOptions options) {
        super(factory, options);
        final HibernateMonitoringEvent sessionOpenEvent = this.getEventManager().beginSessionOpenEvent();
        this.persistenceContext = this.createPersistenceContext();
        this.actionQueue = this.createActionQueue();
        this.autoClear = options.shouldAutoClear();
        this.autoClose = options.shouldAutoClose();
        if (options instanceof SharedSessionCreationOptions) {
            final SharedSessionCreationOptions sharedOptions = (SharedSessionCreationOptions)options;
            final ActionQueue.TransactionCompletionProcesses transactionCompletionProcesses = sharedOptions.getTransactionCompletionProcesses();
            if (sharedOptions.isTransactionCoordinatorShared() && transactionCompletionProcesses != null) {
                this.actionQueue.setTransactionCompletionProcesses(transactionCompletionProcesses, true);
            }
        }
        this.loadQueryInfluencers = new LoadQueryInfluencers(factory, options);
        final StatisticsImplementor statistics = factory.getStatistics();
        if (statistics.isStatisticsEnabled()) {
            statistics.openSession();
        }
        if (this.properties != null) {
            LockOptionsHelper.applyPropertiesToLockOptions(this.properties, this::getLockOptionsForWrite);
        }
        this.setCacheMode(this.fastSessionServices.initialSessionCacheMode);
        this.getTransactionCoordinator().pulse();
        if (this.getHibernateFlushMode() == null) {
            this.setHibernateFlushMode(this.getInitialFlushMode());
        }
        this.setUpMultitenancy(factory, this.loadQueryInfluencers);
        if (SessionImpl.log.isTraceEnabled()) {
            SessionImpl.log.tracef("Opened Session [%s] at timestamp: %s", this.getSessionIdentifier(), System.currentTimeMillis());
        }
        this.getEventManager().completeSessionOpenEvent(sessionOpenEvent, this);
    }
    
    private FlushMode getInitialFlushMode() {
        return (this.properties == null) ? this.fastSessionServices.initialSessionFlushMode : ConfigurationHelper.getFlushMode(this.getSessionProperty("ru.elementcraft.commons.__libraries__.org.hibernate.flushMode"), FlushMode.AUTO);
    }
    
    protected StatefulPersistenceContext createPersistenceContext() {
        return new StatefulPersistenceContext(this);
    }
    
    protected ActionQueue createActionQueue() {
        return new ActionQueue(this);
    }
    
    private LockOptions getLockOptionsForRead() {
        return (this.lockOptions == null) ? this.fastSessionServices.defaultLockOptions : this.lockOptions;
    }
    
    private LockOptions getLockOptionsForWrite() {
        if (this.lockOptions == null) {
            this.lockOptions = new LockOptions();
        }
        return this.lockOptions;
    }
    
    @Override
    protected void applyQuerySettingsAndHints(final SelectionQuery<?> query) {
        this.applyLockOptionsHint(query);
    }
    
    protected void applyLockOptionsHint(final SelectionQuery<?> query) {
        final LockOptions lockOptionsForRead = this.getLockOptionsForRead();
        if (lockOptionsForRead.getLockMode() != LockMode.NONE) {
            query.setLockMode(this.getLockMode(lockOptionsForRead.getLockMode()));
        }
        final Object specQueryTimeout = LegacySpecHelper.getInteger("ru.elementcraft.commons.__libraries__.jakarta.persistence.query.timeout", "javax.persistence.query.timeout", this::getSessionProperty);
        if (specQueryTimeout != null) {
            query.setHint("ru.elementcraft.commons.__libraries__.jakarta.persistence.query.timeout", specQueryTimeout);
        }
    }
    
    @Override
    protected void applyQuerySettingsAndHints(final Query<?> query) {
        this.applyQuerySettingsAndHints((SelectionQuery<?>)query);
        final Integer specLockTimeout = LegacySpecHelper.getInteger("ru.elementcraft.commons.__libraries__.jakarta.persistence.lock.timeout", "javax.persistence.lock.timeout", this::getSessionProperty, value -> !Integer.valueOf(-1).equals(value));
        if (specLockTimeout != null) {
            query.setHint("ru.elementcraft.commons.__libraries__.jakarta.persistence.lock.timeout", (Object)specLockTimeout);
        }
    }
    
    private Object getSessionProperty(final String name) {
        if (this.properties == null) {
            return this.fastSessionServices.defaultSessionProperties.get(name);
        }
        return this.properties.get(name);
    }
    
    @Override
    public SharedSessionBuilder sessionWithOptions() {
        return new SharedSessionBuilderImpl(this);
    }
    
    @Override
    public void clear() {
        this.checkOpen();
        this.pulseTransactionCoordinator();
        try {
            this.internalClear();
        }
        catch (final RuntimeException e) {
            throw this.getExceptionConverter().convert(e);
        }
    }
    
    private void internalClear() {
        this.persistenceContext.clear();
        this.actionQueue.clear();
        this.fastSessionServices.eventListenerGroup_CLEAR.fireLazyEventOnEachListener(this::createClearEvent, ClearEventListener::onClear);
    }
    
    private ClearEvent createClearEvent() {
        return new ClearEvent(this);
    }
    
    @Override
    public void close() throws HibernateException {
        if (!this.isClosed()) {
            this.closeWithoutOpenChecks();
            return;
        }
        if (this.getFactory().getSessionFactoryOptions().getJpaCompliance().isJpaClosedComplianceEnabled()) {
            throw new IllegalStateException("Illegal call to #close() on already closed Session/EntityManager");
        }
        SessionImpl.log.trace("Already closed");
    }
    
    public void closeWithoutOpenChecks() throws HibernateException {
        if (SessionImpl.log.isTraceEnabled()) {
            SessionImpl.log.tracef("Closing session [%s]", this.getSessionIdentifier());
        }
        final EventManager eventManager = this.getEventManager();
        final HibernateMonitoringEvent sessionClosedEvent = eventManager.beginSessionClosedEvent();
        final SessionFactoryImplementor sessionFactory = this.getSessionFactory();
        try {
            if (sessionFactory.getSessionFactoryOptions().isJpaBootstrap()) {
                this.checkSessionFactoryOpen();
                this.checkOpenOrWaitingForAutoClose();
                if (this.fastSessionServices.discardOnClose || !this.isTransactionInProgressAndNotMarkedForRollback()) {
                    super.close();
                }
                else {
                    this.prepareForAutoClose();
                }
            }
            else {
                super.close();
            }
        }
        finally {
            final StatisticsImplementor statistics = sessionFactory.getStatistics();
            if (statistics.isStatisticsEnabled()) {
                statistics.closeSession();
            }
            eventManager.completeSessionClosedEvent(sessionClosedEvent, this);
        }
    }
    
    private boolean isTransactionInProgressAndNotMarkedForRollback() {
        if (this.waitingForAutoClose) {
            return this.getSessionFactory().isOpen() && this.getTransactionCoordinator().isTransactionActive(false);
        }
        return !this.isClosed() && this.getTransactionCoordinator().isTransactionActive(false);
    }
    
    @Override
    protected boolean shouldCloseJdbcCoordinatorOnClose(final boolean isTransactionCoordinatorShared) {
        if (!isTransactionCoordinatorShared) {
            return super.shouldCloseJdbcCoordinatorOnClose(isTransactionCoordinatorShared);
        }
        final ActionQueue actionQueue = this.getActionQueue();
        if (actionQueue.hasBeforeTransactionActions() || actionQueue.hasAfterTransactionActions()) {
            SessionImpl.log.warn("On close, shared Session had before/after transaction actions that have not yet been processed");
        }
        return false;
    }
    
    @Override
    public boolean isAutoCloseSessionEnabled() {
        return this.autoClose;
    }
    
    @Override
    public boolean isOpen() {
        this.checkSessionFactoryOpen();
        this.checkTransactionSynchStatus();
        try {
            return !this.isClosed();
        }
        catch (final HibernateException he) {
            throw this.getExceptionConverter().convert(he);
        }
    }
    
    protected void checkSessionFactoryOpen() {
        if (!this.getFactory().isOpen()) {
            SessionImpl.log.debug("Forcing Session/EntityManager closed as SessionFactory/EntityManagerFactory has been closed");
            this.setClosed();
        }
    }
    
    private void managedFlush() {
        if (this.isClosed() && !this.waitingForAutoClose) {
            SessionImpl.log.trace("Skipping auto-flush due to session closed");
            return;
        }
        SessionImpl.log.trace("Automatically flushing session");
        this.doFlush();
    }
    
    @Override
    public boolean shouldAutoClose() {
        return this.waitingForAutoClose || (!this.isClosed() && this.isAutoCloseSessionEnabled());
    }
    
    private void managedClose() {
        SessionImpl.log.trace("Automatically closing session");
        this.closeWithoutOpenChecks();
    }
    
    @Override
    public void setAutoClear(final boolean enabled) {
        this.checkOpenOrWaitingForAutoClose();
        this.autoClear = enabled;
    }
    
    @Override
    public void afterOperation(final boolean success) {
        if (!this.isTransactionInProgress()) {
            this.getJdbcCoordinator().afterTransaction();
        }
    }
    
    @Override
    public void addEventListeners(final SessionEventListener... listeners) {
        this.getEventListenerManager().addListener(listeners);
    }
    
    @Override
    protected void cleanupOnClose() {
        this.persistenceContext.clear();
    }
    
    @Override
    public LockMode getCurrentLockMode(Object object) throws HibernateException {
        this.checkOpen();
        this.checkTransactionSynchStatus();
        if (object == null) {
            throw new NullPointerException("null object passed to getCurrentLockMode()");
        }
        final LazyInitializer lazyInitializer = HibernateProxy.extractLazyInitializer(object);
        if (lazyInitializer != null) {
            object = lazyInitializer.getImplementation(this);
            if (object == null) {
                return LockMode.NONE;
            }
        }
        final EntityEntry e = this.persistenceContext.getEntry(object);
        if (e == null) {
            throw new TransientObjectException("Given object not associated with the session");
        }
        if (e.getStatus().isDeletedOrGone()) {
            throw new ObjectDeletedException("The given object was deleted", e.getId(), e.getPersister().getEntityName());
        }
        return e.getLockMode();
    }
    
    @Override
    public Object getEntityUsingInterceptor(final EntityKey key) throws HibernateException {
        this.checkOpenOrWaitingForAutoClose();
        final Object result = this.persistenceContext.getEntity(key);
        if (result == null) {
            final Object newObject = this.getInterceptor().getEntity(key.getEntityName(), key.getIdentifier());
            if (newObject != null) {
                this.lock(newObject, LockMode.NONE);
            }
            return newObject;
        }
        return result;
    }
    
    protected void checkNoUnresolvedActionsBeforeOperation() {
        if (this.persistenceContext.getCascadeLevel() == 0 && this.actionQueue.hasUnresolvedEntityInsertActions()) {
            throw new IllegalStateException("There are delayed insert actions before operation as cascade level 0.");
        }
    }
    
    protected void checkNoUnresolvedActionsAfterOperation() {
        if (this.persistenceContext.getCascadeLevel() == 0) {
            this.actionQueue.checkNoUnresolvedActionsAfterOperation();
        }
        this.delayedAfterCompletion();
    }
    
    @Override
    public void delayedAfterCompletion() {
        final TransactionCoordinator coordinator = this.getTransactionCoordinator();
        if (coordinator instanceof JtaTransactionCoordinatorImpl) {
            ((JtaTransactionCoordinatorImpl)coordinator).getSynchronizationCallbackCoordinator().processAnyDelayedAfterCompletion();
        }
    }
    
    @Override
    public void pulseTransactionCoordinator() {
        super.pulseTransactionCoordinator();
    }
    
    @Override
    public void checkOpenOrWaitingForAutoClose() {
        super.checkOpenOrWaitingForAutoClose();
    }
    
    @Deprecated
    @Override
    public void saveOrUpdate(final Object object) throws HibernateException {
        this.saveOrUpdate(null, object);
    }
    
    @Deprecated
    @Override
    public void saveOrUpdate(final String entityName, final Object obj) throws HibernateException {
        this.fireSaveOrUpdate(new SaveOrUpdateEvent(entityName, obj, this));
    }
    
    private void fireSaveOrUpdate(final SaveOrUpdateEvent event) {
        this.checkOpen();
        this.checkTransactionSynchStatus();
        this.checkNoUnresolvedActionsBeforeOperation();
        this.fastSessionServices.eventListenerGroup_SAVE_UPDATE.fireEventOnEachListener(event, SaveOrUpdateEventListener::onSaveOrUpdate);
        this.checkNoUnresolvedActionsAfterOperation();
    }
    
    @Deprecated
    @Override
    public Object save(final Object obj) throws HibernateException {
        return this.save(null, obj);
    }
    
    @Deprecated
    @Override
    public Object save(final String entityName, final Object object) throws HibernateException {
        return this.fireSave(new SaveOrUpdateEvent(entityName, object, this));
    }
    
    private Object fireSave(final SaveOrUpdateEvent event) {
        this.checkOpen();
        this.checkTransactionSynchStatus();
        this.checkNoUnresolvedActionsBeforeOperation();
        this.fastSessionServices.eventListenerGroup_SAVE.fireEventOnEachListener(event, SaveOrUpdateEventListener::onSaveOrUpdate);
        this.checkNoUnresolvedActionsAfterOperation();
        return event.getResultId();
    }
    
    @Deprecated
    @Override
    public void update(final Object obj) throws HibernateException {
        this.update(null, obj);
    }
    
    @Deprecated
    @Override
    public void update(final String entityName, final Object object) throws HibernateException {
        this.fireUpdate(new SaveOrUpdateEvent(entityName, object, this));
    }
    
    private void fireUpdate(final SaveOrUpdateEvent event) {
        this.checkOpen();
        this.checkTransactionSynchStatus();
        this.checkNoUnresolvedActionsBeforeOperation();
        this.fastSessionServices.eventListenerGroup_UPDATE.fireEventOnEachListener(event, SaveOrUpdateEventListener::onSaveOrUpdate);
        this.checkNoUnresolvedActionsAfterOperation();
    }
    
    @Override
    public void lock(final Object object, final LockOptions lockOptions) {
        this.fireLock(new LockEvent(object, lockOptions, this));
    }
    
    @Override
    public void lock(final String entityName, final Object object, final LockOptions lockOptions) {
        this.fireLock(new LockEvent(entityName, object, lockOptions, this));
    }
    
    @Override
    public void lock(final String entityName, final Object object, final LockMode lockMode) throws HibernateException {
        this.fireLock(new LockEvent(entityName, object, lockMode, this));
    }
    
    @Deprecated
    @Override
    public Session.LockRequest buildLockRequest(final LockOptions lockOptions) {
        return new LockRequestImpl(lockOptions);
    }
    
    @Override
    public void lock(final Object object, final LockMode lockMode) throws HibernateException {
        this.fireLock(new LockEvent(object, lockMode, this));
    }
    
    private void fireLock(final String entityName, final Object object, final LockOptions options) {
        this.fireLock(new LockEvent(entityName, object, options, this));
    }
    
    private void fireLock(final Object object, final LockOptions options) {
        this.fireLock(new LockEvent(object, options, this));
    }
    
    private void fireLock(final LockEvent event) {
        this.checkOpen();
        this.pulseTransactionCoordinator();
        this.fastSessionServices.eventListenerGroup_LOCK.fireEventOnEachListener(event, LockEventListener::onLock);
        this.delayedAfterCompletion();
    }
    
    @Override
    public void persist(final String entityName, final Object object) throws HibernateException {
        this.checkOpen();
        this.firePersist(new PersistEvent(entityName, object, this));
    }
    
    @Override
    public void persist(final Object object) throws HibernateException {
        this.checkOpen();
        this.firePersist(new PersistEvent(null, object, this));
    }
    
    @Override
    public void persist(final String entityName, final Object object, final PersistContext copiedAlready) throws HibernateException {
        this.checkOpenOrWaitingForAutoClose();
        this.firePersist(copiedAlready, new PersistEvent(entityName, object, this));
    }
    
    private void firePersist(final PersistEvent event) {
        Throwable originalException = null;
        try {
            this.checkTransactionSynchStatus();
            this.checkNoUnresolvedActionsBeforeOperation();
            this.fastSessionServices.eventListenerGroup_PERSIST.fireEventOnEachListener(event, PersistEventListener::onPersist);
        }
        catch (final MappingException e) {
            originalException = this.getExceptionConverter().convert(new IllegalArgumentException(e.getMessage(), e));
        }
        catch (final RuntimeException e2) {
            originalException = this.getExceptionConverter().convert(e2);
        }
        catch (final Throwable t1) {
            originalException = t1;
        }
        finally {
            Throwable suppressed = null;
            try {
                this.checkNoUnresolvedActionsAfterOperation();
            }
            catch (final RuntimeException e3) {
                suppressed = this.getExceptionConverter().convert(e3);
            }
            catch (final Throwable t2) {
                suppressed = t2;
            }
            if (suppressed != null) {
                if (originalException == null) {
                    originalException = suppressed;
                }
                else {
                    originalException.addSuppressed(suppressed);
                }
            }
        }
        if (originalException != null) {
            ExceptionHelper.doThrow(originalException);
        }
    }
    
    private void firePersist(final PersistContext copiedAlready, final PersistEvent event) {
        this.pulseTransactionCoordinator();
        try {
            this.fastSessionServices.eventListenerGroup_PERSIST.fireEventOnEachListener(event, copiedAlready, PersistEventListener::onPersist);
        }
        catch (final MappingException e) {
            throw this.getExceptionConverter().convert(new IllegalArgumentException(e.getMessage()));
        }
        catch (final RuntimeException e2) {
            throw this.getExceptionConverter().convert(e2);
        }
        finally {
            this.delayedAfterCompletion();
        }
    }
    
    @Override
    public void persistOnFlush(final String entityName, final Object object, final PersistContext copiedAlready) {
        this.checkOpenOrWaitingForAutoClose();
        this.pulseTransactionCoordinator();
        final PersistEvent event = new PersistEvent(entityName, object, this);
        this.fastSessionServices.eventListenerGroup_PERSIST_ONFLUSH.fireEventOnEachListener(event, copiedAlready, PersistEventListener::onPersist);
        this.delayedAfterCompletion();
    }
    
    @Override
    public <T> T merge(final String entityName, final T object) throws HibernateException {
        this.checkOpen();
        return (T)this.fireMerge(new MergeEvent(entityName, object, this));
    }
    
    @Override
    public <T> T merge(final T object) throws HibernateException {
        this.checkOpen();
        return (T)this.fireMerge(new MergeEvent(null, object, this));
    }
    
    @Override
    public void merge(final String entityName, final Object object, final MergeContext copiedAlready) throws HibernateException {
        this.checkOpenOrWaitingForAutoClose();
        this.fireMerge(copiedAlready, new MergeEvent(entityName, object, this));
    }
    
    private Object fireMerge(final MergeEvent event) {
        try {
            this.checkTransactionSynchStatus();
            this.checkNoUnresolvedActionsBeforeOperation();
            this.fastSessionServices.eventListenerGroup_MERGE.fireEventOnEachListener(event, MergeEventListener::onMerge);
            this.checkNoUnresolvedActionsAfterOperation();
        }
        catch (final ObjectDeletedException sse) {
            throw this.getExceptionConverter().convert(new IllegalArgumentException(sse));
        }
        catch (final MappingException e) {
            throw this.getExceptionConverter().convert(new IllegalArgumentException(e.getMessage(), e));
        }
        catch (final RuntimeException e2) {
            throw this.getExceptionConverter().convert(e2);
        }
        return event.getResult();
    }
    
    private void fireMerge(final MergeContext mergeContext, final MergeEvent event) {
        try {
            this.pulseTransactionCoordinator();
            this.fastSessionServices.eventListenerGroup_MERGE.fireEventOnEachListener(event, mergeContext, MergeEventListener::onMerge);
        }
        catch (final ObjectDeletedException sse) {
            throw this.getExceptionConverter().convert(new IllegalArgumentException(sse));
        }
        catch (final MappingException e) {
            throw this.getExceptionConverter().convert(new IllegalArgumentException(e.getMessage(), e));
        }
        catch (final RuntimeException e2) {
            throw this.getExceptionConverter().convert(e2);
        }
        finally {
            this.delayedAfterCompletion();
        }
    }
    
    @Deprecated
    @Override
    public void delete(final Object object) throws HibernateException {
        this.checkOpen();
        this.fireDelete(new DeleteEvent(object, this));
    }
    
    @Deprecated
    @Override
    public void delete(final String entityName, final Object object) throws HibernateException {
        this.checkOpen();
        this.fireDelete(new DeleteEvent(entityName, object, this));
    }
    
    @Override
    public void delete(final String entityName, final Object object, final boolean isCascadeDeleteEnabled, final DeleteContext transientEntities) throws HibernateException {
        this.checkOpenOrWaitingForAutoClose();
        final boolean removingOrphanBeforeUpates = this.persistenceContext.isRemovingOrphanBeforeUpates();
        final boolean traceEnabled = SessionImpl.log.isTraceEnabled();
        if (traceEnabled && removingOrphanBeforeUpates) {
            this.logRemoveOrphanBeforeUpdates("before continuing", entityName, object);
        }
        this.fireDelete(new DeleteEvent(entityName, object, isCascadeDeleteEnabled, removingOrphanBeforeUpates, this), transientEntities);
        if (traceEnabled && removingOrphanBeforeUpates) {
            this.logRemoveOrphanBeforeUpdates("after continuing", entityName, object);
        }
    }
    
    @Override
    public void removeOrphanBeforeUpdates(final String entityName, final Object child) {
        final boolean traceEnabled = SessionImpl.log.isTraceEnabled();
        if (traceEnabled) {
            this.logRemoveOrphanBeforeUpdates("begin", entityName, child);
        }
        this.persistenceContext.beginRemoveOrphanBeforeUpdates();
        try {
            this.checkOpenOrWaitingForAutoClose();
            this.fireDelete(new DeleteEvent(entityName, child, false, true, this));
        }
        finally {
            this.persistenceContext.endRemoveOrphanBeforeUpdates();
            if (traceEnabled) {
                this.logRemoveOrphanBeforeUpdates("end", entityName, child);
            }
        }
    }
    
    private void logRemoveOrphanBeforeUpdates(final String timing, final String entityName, final Object entity) {
        if (SessionImpl.log.isTraceEnabled()) {
            final EntityEntry entityEntry = this.persistenceContext.getEntry(entity);
            SessionImpl.log.tracef("%s remove orphan before updates: [%s]", timing, (entityEntry == null) ? entityName : MessageHelper.infoString(entityName, entityEntry.getId()));
        }
    }
    
    private void fireDelete(final DeleteEvent event) {
        try {
            this.pulseTransactionCoordinator();
            this.fastSessionServices.eventListenerGroup_DELETE.fireEventOnEachListener(event, DeleteEventListener::onDelete);
        }
        catch (final ObjectDeletedException sse) {
            throw this.getExceptionConverter().convert(new IllegalArgumentException(sse));
        }
        catch (final MappingException e) {
            throw this.getExceptionConverter().convert(new IllegalArgumentException(e.getMessage(), e));
        }
        catch (final RuntimeException e2) {
            throw this.getExceptionConverter().convert(e2);
        }
        finally {
            this.delayedAfterCompletion();
        }
    }
    
    private void fireDelete(final DeleteEvent event, final DeleteContext transientEntities) {
        try {
            this.pulseTransactionCoordinator();
            this.fastSessionServices.eventListenerGroup_DELETE.fireEventOnEachListener(event, transientEntities, DeleteEventListener::onDelete);
        }
        catch (final ObjectDeletedException sse) {
            throw this.getExceptionConverter().convert(new IllegalArgumentException(sse));
        }
        catch (final MappingException e) {
            throw this.getExceptionConverter().convert(new IllegalArgumentException(e.getMessage(), e));
        }
        catch (final RuntimeException e2) {
            throw this.getExceptionConverter().convert(e2);
        }
        finally {
            this.delayedAfterCompletion();
        }
    }
    
    @Override
    public void load(final Object object, final Object id) throws HibernateException {
        this.fireLoad(new LoadEvent(id, object, this, this.getReadOnlyFromLoadQueryInfluencers()), LoadEventListener.RELOAD);
    }
    
    @Deprecated
    @Override
    public <T> T load(final Class<T> entityClass, final Object id) throws HibernateException {
        return this.byId(entityClass).getReference(id);
    }
    
    @Deprecated
    @Override
    public Object load(final String entityName, final Object id) throws HibernateException {
        return this.byId(entityName).getReference(id);
    }
    
    @Override
    public <T> T get(final Class<T> entityClass, final Object id) throws HibernateException {
        return this.byId(entityClass).load(id);
    }
    
    @Override
    public Object get(final String entityName, final Object id) throws HibernateException {
        return this.byId(entityName).load(id);
    }
    
    @Override
    public Object immediateLoad(final String entityName, final Object id) throws HibernateException {
        if (SessionImpl.log.isDebugEnabled()) {
            final EntityPersister persister = this.getFactory().getMappingMetamodel().getEntityDescriptor(entityName);
            SessionImpl.log.debugf("Initializing proxy: %s", MessageHelper.infoString(persister, id, this.getFactory()));
        }
        LoadEvent event = this.loadEvent;
        this.loadEvent = null;
        event = this.recycleEventInstance(event, id, entityName);
        this.fireLoadNoChecks(event, LoadEventListener.IMMEDIATE_LOAD);
        final Object result = event.getResult();
        this.finishWithEventInstance(event);
        final LazyInitializer lazyInitializer = HibernateProxy.extractLazyInitializer(result);
        return (lazyInitializer != null) ? lazyInitializer.getImplementation() : result;
    }
    
    @Override
    public Object internalLoad(final String entityName, final Object id, final boolean eager, final boolean nullable) {
        final LoadEventListener.LoadType type = internalLoadType(eager, nullable);
        final EffectiveEntityGraph effectiveEntityGraph = this.loadQueryInfluencers.getEffectiveEntityGraph();
        final GraphSemantic semantic = effectiveEntityGraph.getSemantic();
        final RootGraphImplementor<?> graph = effectiveEntityGraph.getGraph();
        boolean clearedEffectiveGraph;
        if (semantic == null || graph.appliesTo(this.getFactory().getJpaMetamodel().entity(entityName))) {
            clearedEffectiveGraph = false;
        }
        else {
            SessionImpl.log.debug("Clearing effective entity graph for subsequent-select");
            clearedEffectiveGraph = true;
            effectiveEntityGraph.clear();
        }
        try {
            LoadEvent event = this.loadEvent;
            this.loadEvent = null;
            event = this.recycleEventInstance(event, id, entityName);
            this.fireLoadNoChecks(event, type);
            final Object result = event.getResult();
            if (!nullable) {
                UnresolvableObjectException.throwIfNull(result, id, entityName);
            }
            this.finishWithEventInstance(event);
            return result;
        }
        finally {
            if (clearedEffectiveGraph) {
                effectiveEntityGraph.applyGraph(graph, semantic);
            }
        }
    }
    
    protected static LoadEventListener.LoadType internalLoadType(final boolean eager, final boolean nullable) {
        if (nullable) {
            return LoadEventListener.INTERNAL_LOAD_NULLABLE;
        }
        return eager ? LoadEventListener.INTERNAL_LOAD_EAGER : LoadEventListener.INTERNAL_LOAD_LAZY;
    }
    
    private LoadEvent recycleEventInstance(final LoadEvent event, final Object id, final String entityName) {
        if (event == null) {
            return new LoadEvent(id, entityName, true, this, this.getReadOnlyFromLoadQueryInfluencers());
        }
        event.setEntityClassName(entityName);
        event.setEntityId(id);
        event.setInstanceToLoad(null);
        return event;
    }
    
    private void finishWithEventInstance(final LoadEvent event) {
        if (this.loadEvent == null) {
            event.setEntityClassName(null);
            event.setEntityId(null);
            event.setInstanceToLoad(null);
            event.setResult(null);
            this.loadEvent = event;
        }
    }
    
    @Deprecated
    @Override
    public <T> T load(final Class<T> entityClass, final Object id, final LockMode lockMode) throws HibernateException {
        return this.byId(entityClass).with(new LockOptions(lockMode)).getReference(id);
    }
    
    @Deprecated
    @Override
    public <T> T load(final Class<T> entityClass, final Object id, final LockOptions lockOptions) throws HibernateException {
        return this.byId(entityClass).with(lockOptions).getReference(id);
    }
    
    @Deprecated
    @Override
    public Object load(final String entityName, final Object id, final LockMode lockMode) throws HibernateException {
        return this.byId(entityName).with(new LockOptions(lockMode)).getReference(id);
    }
    
    @Deprecated
    @Override
    public Object load(final String entityName, final Object id, final LockOptions lockOptions) throws HibernateException {
        return this.byId(entityName).with(lockOptions).getReference(id);
    }
    
    @Override
    public <T> T get(final Class<T> entityClass, final Object id, final LockMode lockMode) throws HibernateException {
        return this.byId(entityClass).with(new LockOptions(lockMode)).load(id);
    }
    
    @Override
    public <T> T get(final Class<T> entityClass, final Object id, final LockOptions lockOptions) throws HibernateException {
        return this.byId(entityClass).with(lockOptions).load(id);
    }
    
    @Override
    public Object get(final String entityName, final Object id, final LockMode lockMode) throws HibernateException {
        return this.byId(entityName).with(new LockOptions(lockMode)).load(id);
    }
    
    @Override
    public Object get(final String entityName, final Object id, final LockOptions lockOptions) throws HibernateException {
        return this.byId(entityName).with(lockOptions).load(id);
    }
    
    @Override
    public <T> IdentifierLoadAccessImpl<T> byId(final String entityName) {
        return new IdentifierLoadAccessImpl<T>(this, this.requireEntityPersister(entityName));
    }
    
    @Override
    public <T> IdentifierLoadAccessImpl<T> byId(final Class<T> entityClass) {
        return new IdentifierLoadAccessImpl<T>(this, this.requireEntityPersister(entityClass));
    }
    
    @Override
    public <T> MultiIdentifierLoadAccess<T> byMultipleIds(final Class<T> entityClass) {
        return new MultiIdentifierLoadAccessImpl<T>(this, this.requireEntityPersister(entityClass));
    }
    
    @Override
    public <T> MultiIdentifierLoadAccess<T> byMultipleIds(final String entityName) {
        return new MultiIdentifierLoadAccessImpl<T>(this, this.requireEntityPersister(entityName));
    }
    
    @Override
    public <T> NaturalIdLoadAccess<T> byNaturalId(final String entityName) {
        return new NaturalIdLoadAccessImpl<T>(this, this.requireEntityPersister(entityName));
    }
    
    @Override
    public <T> NaturalIdLoadAccess<T> byNaturalId(final Class<T> entityClass) {
        return new NaturalIdLoadAccessImpl<T>(this, this.requireEntityPersister(entityClass));
    }
    
    @Override
    public <T> SimpleNaturalIdLoadAccess<T> bySimpleNaturalId(final String entityName) {
        return new SimpleNaturalIdLoadAccessImpl<T>(this, this.requireEntityPersister(entityName));
    }
    
    @Override
    public <T> SimpleNaturalIdLoadAccess<T> bySimpleNaturalId(final Class<T> entityClass) {
        return new SimpleNaturalIdLoadAccessImpl<T>(this, this.requireEntityPersister(entityClass));
    }
    
    @Override
    public <T> NaturalIdMultiLoadAccess<T> byMultipleNaturalId(final Class<T> entityClass) {
        return new NaturalIdMultiLoadAccessStandard<T>(this.requireEntityPersister(entityClass), this);
    }
    
    @Override
    public <T> NaturalIdMultiLoadAccess<T> byMultipleNaturalId(final String entityName) {
        return new NaturalIdMultiLoadAccessStandard<T>(this.requireEntityPersister(entityName), this);
    }
    
    @Override
    public void fireLoad(final LoadEvent event, final LoadEventListener.LoadType loadType) {
        this.checkOpenOrWaitingForAutoClose();
        this.fireLoadNoChecks(event, loadType);
        this.delayedAfterCompletion();
    }
    
    private void fireLoadNoChecks(final LoadEvent event, final LoadEventListener.LoadType loadType) {
        this.pulseTransactionCoordinator();
        this.fastSessionServices.eventListenerGroup_LOAD.fireEventOnEachListener(event, loadType, LoadEventListener::onLoad);
    }
    
    private void fireResolveNaturalId(final ResolveNaturalIdEvent event) {
        this.checkOpenOrWaitingForAutoClose();
        this.pulseTransactionCoordinator();
        this.fastSessionServices.eventListenerGroup_RESOLVE_NATURAL_ID.fireEventOnEachListener(event, ResolveNaturalIdEventListener::onResolveNaturalId);
        this.delayedAfterCompletion();
    }
    
    @Override
    public void refresh(final Object object) throws HibernateException {
        this.checkOpen();
        this.fireRefresh(new RefreshEvent(null, object, this));
    }
    
    @Deprecated
    @Override
    public void refresh(final String entityName, final Object object) throws HibernateException {
        this.checkOpen();
        this.fireRefresh(new RefreshEvent(entityName, object, this));
    }
    
    @Override
    public void refresh(final Object object, final LockMode lockMode) throws HibernateException {
        this.checkOpen();
        this.fireRefresh(new RefreshEvent(object, lockMode, this));
    }
    
    @Override
    public void refresh(final Object object, final LockOptions lockOptions) throws HibernateException {
        this.checkOpen();
        this.refresh(null, object, lockOptions);
    }
    
    @Deprecated
    @Override
    public void refresh(final String entityName, final Object object, final LockOptions lockOptions) throws HibernateException {
        this.checkOpen();
        this.fireRefresh(new RefreshEvent(entityName, object, lockOptions, this));
    }
    
    @Override
    public void refresh(final String entityName, final Object object, final RefreshContext refreshedAlready) throws HibernateException {
        this.checkOpenOrWaitingForAutoClose();
        this.fireRefresh(refreshedAlready, new RefreshEvent(entityName, object, this));
    }
    
    private void fireRefresh(final RefreshEvent event) {
        try {
            if (!this.getSessionFactory().getSessionFactoryOptions().isAllowRefreshDetachedEntity()) {
                if (event.getEntityName() != null) {
                    if (!this.contains(event.getEntityName(), event.getObject())) {
                        throw new IllegalArgumentException("Entity not managed");
                    }
                }
                else if (!this.contains(event.getObject())) {
                    throw new IllegalArgumentException("Entity not managed");
                }
            }
            this.pulseTransactionCoordinator();
            this.fastSessionServices.eventListenerGroup_REFRESH.fireEventOnEachListener(event, RefreshEventListener::onRefresh);
        }
        catch (final RuntimeException e) {
            if (!this.getSessionFactory().getSessionFactoryOptions().isJpaBootstrap() && e instanceof HibernateException) {
                throw e;
            }
            throw this.getExceptionConverter().convert(e);
        }
        finally {
            this.delayedAfterCompletion();
        }
    }
    
    private void fireRefresh(final RefreshContext refreshedAlready, final RefreshEvent event) {
        try {
            this.pulseTransactionCoordinator();
            this.fastSessionServices.eventListenerGroup_REFRESH.fireEventOnEachListener(event, refreshedAlready, RefreshEventListener::onRefresh);
        }
        catch (final RuntimeException e) {
            throw this.getExceptionConverter().convert(e);
        }
        finally {
            this.delayedAfterCompletion();
        }
    }
    
    @Override
    public void replicate(final Object obj, final ReplicationMode replicationMode) throws HibernateException {
        this.fireReplicate(new ReplicateEvent(obj, replicationMode, this));
    }
    
    @Override
    public void replicate(final String entityName, final Object obj, final ReplicationMode replicationMode) throws HibernateException {
        this.fireReplicate(new ReplicateEvent(entityName, obj, replicationMode, this));
    }
    
    private void fireReplicate(final ReplicateEvent event) {
        this.checkOpen();
        this.pulseTransactionCoordinator();
        this.fastSessionServices.eventListenerGroup_REPLICATE.fireEventOnEachListener(event, ReplicateEventListener::onReplicate);
        this.delayedAfterCompletion();
    }
    
    @Override
    public void evict(final Object object) throws HibernateException {
        this.checkOpen();
        this.pulseTransactionCoordinator();
        final EvictEvent event = new EvictEvent(object, this);
        this.fastSessionServices.eventListenerGroup_EVICT.fireEventOnEachListener(event, EvictEventListener::onEvict);
        this.delayedAfterCompletion();
    }
    
    @Override
    public boolean autoFlushIfRequired(final Set<String> querySpaces) throws HibernateException {
        return this.autoFlushIfRequired(querySpaces, false);
    }
    
    @Override
    public boolean autoFlushIfRequired(final Set<String> querySpaces, final boolean skipPreFlush) throws HibernateException {
        this.checkOpen();
        if (!this.isTransactionInProgress()) {
            return false;
        }
        final AutoFlushEvent event = new AutoFlushEvent(querySpaces, skipPreFlush, this);
        this.fastSessionServices.eventListenerGroup_AUTO_FLUSH.fireEventOnEachListener(event, AutoFlushEventListener::onAutoFlush);
        return event.isFlushRequired();
    }
    
    @Override
    public void autoPreFlush() {
        this.checkOpen();
        if (!this.isTransactionInProgress()) {
            return;
        }
        this.fastSessionServices.eventListenerGroup_AUTO_FLUSH.fireEventOnEachListener(this, AutoFlushEventListener::onAutoPreFlush);
    }
    
    @Override
    public boolean isDirty() throws HibernateException {
        this.checkOpen();
        this.pulseTransactionCoordinator();
        SessionImpl.log.debug("Checking session dirtiness");
        if (this.actionQueue.areInsertionsOrDeletionsQueued()) {
            SessionImpl.log.debug("Session dirty (scheduled updates and insertions)");
            return true;
        }
        final DirtyCheckEvent event = new DirtyCheckEvent(this);
        this.fastSessionServices.eventListenerGroup_DIRTY_CHECK.fireEventOnEachListener(event, DirtyCheckEventListener::onDirtyCheck);
        this.delayedAfterCompletion();
        return event.isDirty();
    }
    
    @Override
    public void flush() throws HibernateException {
        this.checkOpen();
        this.doFlush();
    }
    
    private void doFlush() {
        this.pulseTransactionCoordinator();
        this.checkTransactionNeededForUpdateOperation();
        try {
            if (this.persistenceContext.getCascadeLevel() > 0) {
                throw new HibernateException("Flush during cascade is dangerous");
            }
            final FlushEvent event = new FlushEvent(this);
            this.fastSessionServices.eventListenerGroup_FLUSH.fireEventOnEachListener(event, FlushEventListener::onFlush);
            this.delayedAfterCompletion();
        }
        catch (final RuntimeException e) {
            throw this.getExceptionConverter().convert(e);
        }
    }
    
    @Override
    public void setFlushMode(final FlushModeType flushModeType) {
        this.checkOpen();
        this.setHibernateFlushMode(FlushModeTypeHelper.getFlushMode(flushModeType));
    }
    
    @Override
    public void forceFlush(final EntityEntry entityEntry) throws HibernateException {
        this.forceFlush(entityEntry.getEntityKey());
    }
    
    @Override
    public void forceFlush(final EntityKey key) throws HibernateException {
        if (SessionImpl.log.isDebugEnabled()) {
            SessionImpl.log.debugf("Flushing to force deletion of re-saved object: %s", MessageHelper.infoString(key.getPersister(), key.getIdentifier(), this.getFactory()));
        }
        if (this.persistenceContext.getCascadeLevel() > 0) {
            throw new ObjectDeletedException("deleted object would be re-saved by cascade (remove deleted object from associations)", key.getIdentifier(), key.getPersister().getEntityName());
        }
        this.checkOpenOrWaitingForAutoClose();
        this.doFlush();
    }
    
    @Override
    public Object instantiate(final String entityName, final Object id) throws HibernateException {
        final EntityPersister persister = this.getFactory().getRuntimeMetamodels().getMappingMetamodel().getEntityDescriptor(entityName);
        return this.instantiate(persister, id);
    }
    
    @Override
    public Object instantiate(final EntityPersister persister, final Object id) throws HibernateException {
        this.checkOpenOrWaitingForAutoClose();
        this.pulseTransactionCoordinator();
        Object result = this.getInterceptor().instantiate(persister.getEntityName(), persister.getRepresentationStrategy(), id);
        if (result == null) {
            result = persister.instantiate(id, this);
        }
        this.delayedAfterCompletion();
        return result;
    }
    
    @Override
    public EntityPersister getEntityPersister(final String entityName, final Object object) {
        this.checkOpenOrWaitingForAutoClose();
        if (entityName == null) {
            return this.getFactory().getRuntimeMetamodels().getMappingMetamodel().getEntityDescriptor(this.guessEntityName(object));
        }
        try {
            return this.getFactory().getRuntimeMetamodels().getMappingMetamodel().getEntityDescriptor(entityName).getSubclassEntityPersister(object, this.getFactory());
        }
        catch (final HibernateException e) {
            try {
                return this.getEntityPersister(null, object);
            }
            catch (final HibernateException e2) {
                throw e;
            }
        }
    }
    
    @Override
    public Object getIdentifier(final Object object) throws HibernateException {
        this.checkOpen();
        this.checkTransactionSynchStatus();
        final LazyInitializer lazyInitializer = HibernateProxy.extractLazyInitializer(object);
        if (lazyInitializer != null) {
            if (lazyInitializer.getSession() != this) {
                throw new TransientObjectException("The proxy was not associated with this session");
            }
            return lazyInitializer.getInternalIdentifier();
        }
        else {
            final EntityEntry entry = this.persistenceContext.getEntry(object);
            if (entry == null) {
                throw new TransientObjectException("The instance was not associated with this session");
            }
            return entry.getId();
        }
    }
    
    @Override
    public Object getContextEntityIdentifier(final Object object) {
        this.checkOpenOrWaitingForAutoClose();
        final LazyInitializer lazyInitializer = HibernateProxy.extractLazyInitializer(object);
        if (lazyInitializer != null) {
            return lazyInitializer.getInternalIdentifier();
        }
        if (ManagedTypeHelper.isPersistentAttributeInterceptable(object)) {
            final PersistentAttributeInterceptor interceptor = ManagedTypeHelper.asPersistentAttributeInterceptable(object).$$_hibernate_getInterceptor();
            if (interceptor instanceof EnhancementAsProxyLazinessInterceptor) {
                return ((EnhancementAsProxyLazinessInterceptor)interceptor).getIdentifier();
            }
        }
        final EntityEntry entry = this.persistenceContext.getEntry(object);
        return (entry != null) ? entry.getId() : null;
    }
    
    @Override
    public boolean contains(Object object) {
        this.checkOpen();
        this.pulseTransactionCoordinator();
        if (object == null) {
            return false;
        }
        try {
            final LazyInitializer lazyInitializer = HibernateProxy.extractLazyInitializer(object);
            if (lazyInitializer != null) {
                if (lazyInitializer.isUninitialized()) {
                    return lazyInitializer.getSession() == this;
                }
                object = lazyInitializer.getImplementation();
            }
            final EntityEntry entry = this.persistenceContext.getEntry(object);
            this.delayedAfterCompletion();
            if (entry == null) {
                if (lazyInitializer == null && this.persistenceContext.getEntry(object) == null) {
                    try {
                        final String entityName = this.getEntityNameResolver().resolveEntityName(object);
                        if (entityName == null) {
                            throw new IllegalArgumentException("Could not resolve entity name for class '" + object.getClass());
                        }
                        this.getFactory().getRuntimeMetamodels().getMappingMetamodel().getEntityDescriptor(entityName);
                    }
                    catch (final HibernateException e) {
                        throw new IllegalArgumentException("Class '" + object.getClass() + "' is not an entity class", (Throwable)e);
                    }
                }
                return false;
            }
            return !entry.getStatus().isDeletedOrGone();
        }
        catch (final MappingException e2) {
            throw new IllegalArgumentException(e2.getMessage(), e2);
        }
        catch (final RuntimeException e3) {
            throw this.getExceptionConverter().convert(e3);
        }
    }
    
    @Override
    public boolean contains(final String entityName, Object object) {
        this.checkOpenOrWaitingForAutoClose();
        this.pulseTransactionCoordinator();
        if (object == null) {
            return false;
        }
        try {
            final LazyInitializer lazyInitializer = HibernateProxy.extractLazyInitializer(object);
            if (lazyInitializer == null && this.persistenceContext.getEntry(object) == null) {
                try {
                    this.getFactory().getMappingMetamodel().getEntityDescriptor(entityName);
                }
                catch (final HibernateException e) {
                    throw new IllegalArgumentException("Not an entity [" + entityName + "] : " + object);
                }
            }
            if (lazyInitializer != null) {
                if (lazyInitializer.isUninitialized()) {
                    return lazyInitializer.getSession() == this;
                }
                object = lazyInitializer.getImplementation();
            }
            final EntityEntry entry = this.persistenceContext.getEntry(object);
            this.delayedAfterCompletion();
            return entry != null && !entry.getStatus().isDeletedOrGone();
        }
        catch (final MappingException e2) {
            throw new IllegalArgumentException(e2.getMessage(), e2);
        }
        catch (final RuntimeException e3) {
            throw this.getExceptionConverter().convert(e3);
        }
    }
    
    @Override
    public ProcedureCall createStoredProcedureCall(final String procedureName) {
        this.checkOpen();
        return super.createStoredProcedureCall(procedureName);
    }
    
    @Override
    public ProcedureCall createStoredProcedureCall(final String procedureName, final String... resultSetMappings) {
        this.checkOpen();
        return super.createStoredProcedureCall(procedureName, resultSetMappings);
    }
    
    @Override
    public ProcedureCall createStoredProcedureCall(final String procedureName, final Class<?>... resultClasses) {
        this.checkOpen();
        return super.createStoredProcedureCall(procedureName, resultClasses);
    }
    
    @Override
    public SessionFactoryImplementor getSessionFactory() {
        return this.getFactory();
    }
    
    @Override
    public void initializeCollection(final PersistentCollection<?> collection, final boolean writing) {
        this.checkOpenOrWaitingForAutoClose();
        this.pulseTransactionCoordinator();
        final InitializeCollectionEvent event = new InitializeCollectionEvent(collection, this);
        this.fastSessionServices.eventListenerGroup_INIT_COLLECTION.fireEventOnEachListener(event, InitializeCollectionEventListener::onInitializeCollection);
        this.delayedAfterCompletion();
    }
    
    @Override
    public String bestGuessEntityName(Object object) {
        final LazyInitializer lazyInitializer = HibernateProxy.extractLazyInitializer(object);
        if (lazyInitializer != null) {
            if (lazyInitializer.isUninitialized()) {
                return lazyInitializer.getEntityName();
            }
            object = lazyInitializer.getImplementation();
        }
        final EntityEntry entry = this.persistenceContext.getEntry(object);
        if (entry == null) {
            return this.guessEntityName(object);
        }
        return entry.getPersister().getEntityName();
    }
    
    @Override
    public String bestGuessEntityName(Object object, final EntityEntry entry) {
        final LazyInitializer lazyInitializer = HibernateProxy.extractLazyInitializer(object);
        if (lazyInitializer != null) {
            if (lazyInitializer.isUninitialized()) {
                return lazyInitializer.getEntityName();
            }
            object = lazyInitializer.getImplementation();
        }
        if (entry == null) {
            return this.guessEntityName(object);
        }
        return entry.getPersister().getEntityName();
    }
    
    @Override
    public String getEntityName(Object object) {
        this.checkOpen();
        final LazyInitializer lazyInitializer = HibernateProxy.extractLazyInitializer(object);
        if (lazyInitializer != null) {
            if (!this.persistenceContext.containsProxy(object)) {
                throw new TransientObjectException("proxy was not associated with the session");
            }
            object = lazyInitializer.getImplementation();
        }
        final EntityEntry entry = this.persistenceContext.getEntry(object);
        if (entry == null) {
            this.throwTransientObjectException(object);
        }
        return entry.getPersister().getEntityName();
    }
    
    @Override
    public <T> T getReference(final T object) {
        this.checkOpen();
        final LazyInitializer lazyInitializer = HibernateProxy.extractLazyInitializer(object);
        if (lazyInitializer != null) {
            return this.getReference(lazyInitializer.getPersistentClass(), lazyInitializer.getIdentifier());
        }
        final EntityPersister persister = this.getEntityPersister(null, object);
        return this.getReference(persister.getMappedClass(), persister.getIdentifier(object, this));
    }
    
    private void throwTransientObjectException(final Object object) throws HibernateException {
        throw new TransientObjectException("object references an unsaved transient instance - save the transient instance before flushing: " + this.guessEntityName(object));
    }
    
    @Override
    public String guessEntityName(final Object object) throws HibernateException {
        this.checkOpenOrWaitingForAutoClose();
        return this.getEntityNameResolver().resolveEntityName(object);
    }
    
    @Override
    public void cancelQuery() throws HibernateException {
        this.checkOpen();
        this.getJdbcCoordinator().cancelLastQuery();
    }
    
    @Override
    public String toString() {
        final StringBuilder string = new StringBuilder(500).append("SessionImpl(").append(System.identityHashCode(this));
        if (!this.isClosed()) {
            if (SessionImpl.log.isTraceEnabled()) {
                string.append(this.persistenceContext).append(";").append(this.actionQueue);
            }
            else {
                string.append("<open>");
            }
        }
        else {
            string.append("<closed>");
        }
        return string.append(')').toString();
    }
    
    @Override
    public ActionQueue getActionQueue() {
        this.checkOpenOrWaitingForAutoClose();
        return this.actionQueue;
    }
    
    @Override
    public PersistenceContext getPersistenceContext() {
        this.checkOpenOrWaitingForAutoClose();
        return this.persistenceContext;
    }
    
    @Override
    public PersistenceContext getPersistenceContextInternal() {
        return this.persistenceContext;
    }
    
    @Override
    public SessionStatistics getStatistics() {
        this.pulseTransactionCoordinator();
        return new SessionStatisticsImpl(this);
    }
    
    @Override
    public boolean isEventSource() {
        this.pulseTransactionCoordinator();
        return true;
    }
    
    @Override
    public EventSource asEventSource() {
        return this;
    }
    
    @Override
    public boolean isDefaultReadOnly() {
        return this.persistenceContext.isDefaultReadOnly();
    }
    
    @Override
    public void setDefaultReadOnly(final boolean defaultReadOnly) {
        this.persistenceContext.setDefaultReadOnly(defaultReadOnly);
    }
    
    @Override
    public boolean isReadOnly(final Object entityOrProxy) {
        this.checkOpen();
        return this.persistenceContext.isReadOnly(entityOrProxy);
    }
    
    @Override
    public void setReadOnly(final Object entity, final boolean readOnly) {
        this.checkOpen();
        this.persistenceContext.setReadOnly(entity, readOnly);
    }
    
    @Override
    public CacheStoreMode getCacheStoreMode() {
        return this.getCacheMode().getJpaStoreMode();
    }
    
    @Override
    public CacheRetrieveMode getCacheRetrieveMode() {
        return this.getCacheMode().getJpaRetrieveMode();
    }
    
    @Override
    public void setCacheStoreMode(final CacheStoreMode cacheStoreMode) {
        this.setCacheMode(CacheMode.fromJpaModes(this.getCacheMode().getJpaRetrieveMode(), cacheStoreMode));
    }
    
    @Override
    public void setCacheRetrieveMode(final CacheRetrieveMode cacheRetrieveMode) {
        this.setCacheMode(CacheMode.fromJpaModes(cacheRetrieveMode, this.getCacheMode().getJpaStoreMode()));
    }
    
    @Override
    public void afterScrollOperation() {
    }
    
    @Override
    public LoadQueryInfluencers getLoadQueryInfluencers() {
        return this.loadQueryInfluencers;
    }
    
    @Override
    public boolean isFetchProfileEnabled(final String name) throws UnknownProfileException {
        return this.loadQueryInfluencers.isFetchProfileEnabled(name);
    }
    
    @Override
    public void enableFetchProfile(final String name) throws UnknownProfileException {
        this.loadQueryInfluencers.enableFetchProfile(name);
    }
    
    @Override
    public void disableFetchProfile(final String name) throws UnknownProfileException {
        this.loadQueryInfluencers.disableFetchProfile(name);
    }
    
    @Override
    public void setSubselectFetchingEnabled(final boolean enabled) {
        this.loadQueryInfluencers.setSubselectFetchEnabled(enabled);
    }
    
    @Override
    public boolean isSubselectFetchingEnabled() {
        return this.loadQueryInfluencers.getSubselectFetchEnabled();
    }
    
    @Override
    public void setFetchBatchSize(final int batchSize) {
        this.loadQueryInfluencers.setBatchSize(batchSize);
    }
    
    @Override
    public int getFetchBatchSize() {
        return this.loadQueryInfluencers.getBatchSize();
    }
    
    @Override
    public LobHelper getLobHelper() {
        if (this.lobHelper == null) {
            this.lobHelper = new LobHelperImpl();
        }
        return this.lobHelper;
    }
    
    @Override
    public void beforeTransactionCompletion() {
        SessionImpl.log.trace("SessionImpl#beforeTransactionCompletion()");
        this.flushBeforeTransactionCompletion();
        this.actionQueue.beforeTransactionCompletion();
        this.beforeTransactionCompletionEvents();
        super.beforeTransactionCompletion();
    }
    
    @Override
    public void afterTransactionCompletion(final boolean successful, final boolean delayed) {
        if (SessionImpl.log.isTraceEnabled()) {
            SessionImpl.log.tracef("SessionImpl#afterTransactionCompletion(successful=%s, delayed=%s)", (Object)successful, delayed);
        }
        if ((!this.isClosed() || this.waitingForAutoClose) && (this.autoClear || !successful)) {
            this.internalClear();
        }
        this.persistenceContext.afterTransactionCompletion();
        this.actionQueue.afterTransactionCompletion(successful);
        this.afterTransactionCompletionEvents(successful);
        if (!delayed && this.shouldAutoClose() && (!this.isClosed() || this.waitingForAutoClose)) {
            this.managedClose();
        }
        super.afterTransactionCompletion(successful, delayed);
    }
    
    @Override
    protected void addSharedSessionTransactionObserver(final TransactionCoordinator transactionCoordinator) {
        transactionCoordinator.addObserver(this.transactionObserver = new TransactionObserver() {
            @Override
            public void afterBegin() {
            }
            
            @Override
            public void beforeCompletion() {
                if (SessionImpl.this.isOpen() && SessionImpl.this.getHibernateFlushMode() != FlushMode.MANUAL) {
                    SessionImpl.this.managedFlush();
                }
                SessionImpl.this.actionQueue.beforeTransactionCompletion();
                SessionImpl.this.beforeTransactionCompletionEvents();
            }
            
            @Override
            public void afterCompletion(final boolean successful, final boolean delayed) {
                SessionImpl.this.afterTransactionCompletion(successful, delayed);
                if (!SessionImpl.this.isClosed() && SessionImpl.this.autoClose) {
                    SessionImpl.this.managedClose();
                }
            }
        });
    }
    
    @Override
    protected void removeSharedSessionTransactionObserver(final TransactionCoordinator transactionCoordinator) {
        super.removeSharedSessionTransactionObserver(transactionCoordinator);
        transactionCoordinator.removeObserver(this.transactionObserver);
    }
    
    private EntityPersister requireEntityPersister(final Class<?> entityClass) {
        return this.getFactory().getRuntimeMetamodels().getMappingMetamodel().getEntityDescriptor(entityClass);
    }
    
    private EntityPersister requireEntityPersister(final String entityName) {
        return this.getFactory().getRuntimeMetamodels().getMappingMetamodel().getEntityDescriptor(entityName);
    }
    
    @Override
    public void startTransactionBoundary() {
        this.checkOpenOrWaitingForAutoClose();
        super.startTransactionBoundary();
    }
    
    @Override
    public void afterTransactionBegin() {
        this.checkOpenOrWaitingForAutoClose();
        this.afterTransactionBeginEvents();
    }
    
    @Override
    public void flushBeforeTransactionCompletion() {
        if (this.mustFlushBeforeCompletion()) {
            try {
                this.managedFlush();
            }
            catch (final RuntimeException re) {
                throw ExceptionMapperStandardImpl.INSTANCE.mapManagedFlushFailure("error during managed flush", re, this);
            }
        }
    }
    
    private boolean mustFlushBeforeCompletion() {
        return this.isTransactionFlushable() && this.getHibernateFlushMode() != FlushMode.MANUAL;
    }
    
    private boolean isTransactionFlushable() {
        if (this.getCurrentTransaction() == null) {
            return true;
        }
        final TransactionStatus status = this.getCurrentTransaction().getStatus();
        return status == TransactionStatus.ACTIVE || status == TransactionStatus.COMMITTING;
    }
    
    @Override
    public SessionImplementor getSession() {
        return this;
    }
    
    @Override
    public void remove(final Object entity) {
        this.checkOpen();
        try {
            this.delete(entity);
        }
        catch (final MappingException e) {
            throw this.getExceptionConverter().convert(new IllegalArgumentException(e.getMessage(), e));
        }
        catch (final RuntimeException e2) {
            throw this.getExceptionConverter().convert(e2);
        }
    }
    
    @Override
    public <T> T find(final Class<T> entityClass, final Object primaryKey) {
        return this.find(entityClass, primaryKey, null, null);
    }
    
    @Override
    public <T> T find(final Class<T> entityClass, final Object primaryKey, final Map<String, Object> properties) {
        return this.find(entityClass, primaryKey, null, properties);
    }
    
    @Override
    public <T> T find(final Class<T> entityClass, final Object primaryKey, final LockModeType lockModeType) {
        return this.find(entityClass, primaryKey, lockModeType, null);
    }
    
    @Override
    public <T> T find(final Class<T> entityClass, final Object primaryKey, final LockModeType lockModeType, final Map<String, Object> properties) {
        this.checkOpen();
        LockOptions lockOptions = null;
        try {
            if (lockModeType != null) {
                this.checkTransactionNeededForLock(lockModeType);
                lockOptions = this.buildLockOptions(lockModeType, properties);
            }
            final EffectiveEntityGraph effectiveEntityGraph = this.loadQueryInfluencers.getEffectiveEntityGraph();
            effectiveEntityGraph.applyConfiguredGraph(properties);
            this.loadQueryInfluencers.setReadOnly(getReadOnlyHint(properties));
            if (effectiveEntityGraph.getSemantic() == GraphSemantic.FETCH) {
                this.setEnforcingFetchGraph(true);
            }
            return this.byId(entityClass).with(this.determineAppropriateLocalCacheMode(properties)).with(lockOptions).load(primaryKey);
        }
        catch (final EntityNotFoundException enfe) {
            if (enfe instanceof FetchNotFoundException) {
                throw enfe;
            }
            if (enfe instanceof EntityFilterException) {
                throw enfe;
            }
            if (SessionImpl.log.isDebugEnabled()) {
                final String entityName = (entityClass != null) ? entityClass.getName() : null;
                final String identifierValue = (primaryKey != null) ? primaryKey.toString() : null;
                SessionImpl.log.ignoringEntityNotFound(entityName, identifierValue);
            }
            return null;
        }
        catch (final ObjectDeletedException e) {
            return null;
        }
        catch (final ObjectNotFoundException e2) {
            throw new IllegalArgumentException(e2.getMessage(), e2);
        }
        catch (final MappingException | TypeMismatchException | ClassCastException e3) {
            throw this.getExceptionConverter().convert(new IllegalArgumentException(e3.getMessage(), e3));
        }
        catch (final JDBCException e4) {
            if (this.accessTransaction().isActive() && this.accessTransaction().getRollbackOnly()) {
                if (SessionImpl.log.isDebugEnabled()) {
                    SessionImpl.log.debug("JDBCException was thrown for a transaction marked for rollback; this is probably due to an operation failing fast due to the transaction marked for rollback.", e4);
                }
                return null;
            }
            throw this.getExceptionConverter().convert(e4, lockOptions);
        }
        catch (final RuntimeException e3) {
            throw this.getExceptionConverter().convert(e3, lockOptions);
        }
        finally {
            this.loadQueryInfluencers.getEffectiveEntityGraph().clear();
            this.loadQueryInfluencers.setReadOnly(null);
            this.setEnforcingFetchGraph(false);
        }
    }
    
    private void checkTransactionNeededForLock(final LockModeType lockModeType) {
        if (lockModeType != LockModeType.NONE) {
            this.checkTransactionNeededForUpdateOperation();
        }
    }
    
    private static Boolean getReadOnlyHint(final Map<String, Object> properties) {
        return (properties == null) ? null : properties.get("ru.elementcraft.commons.__libraries__.org.hibernate.readOnly");
    }
    
    protected CacheMode determineAppropriateLocalCacheMode(final Map<String, Object> localProperties) {
        CacheRetrieveMode retrieveMode = null;
        CacheStoreMode storeMode = null;
        if (localProperties != null) {
            retrieveMode = determineCacheRetrieveMode(localProperties);
            storeMode = determineCacheStoreMode(localProperties);
        }
        if (retrieveMode == null) {
            retrieveMode = this.fastSessionServices.getCacheRetrieveMode(this.properties);
        }
        if (storeMode == null) {
            storeMode = this.fastSessionServices.getCacheStoreMode(this.properties);
        }
        return CacheModeHelper.interpretCacheMode(storeMode, retrieveMode);
    }
    
    private static CacheRetrieveMode determineCacheRetrieveMode(final Map<String, Object> settings) {
        final CacheRetrieveMode cacheRetrieveMode = settings.get("javax.persistence.cache.retrieveMode");
        return (cacheRetrieveMode == null) ? settings.get("ru.elementcraft.commons.__libraries__.jakarta.persistence.cache.retrieveMode") : cacheRetrieveMode;
    }
    
    private static CacheStoreMode determineCacheStoreMode(final Map<String, Object> settings) {
        final CacheStoreMode cacheStoreMode = settings.get("javax.persistence.cache.storeMode");
        return (cacheStoreMode == null) ? settings.get("ru.elementcraft.commons.__libraries__.jakarta.persistence.cache.storeMode") : cacheStoreMode;
    }
    
    private void checkTransactionNeededForUpdateOperation() {
        this.checkTransactionNeededForUpdateOperation("no transaction is in progress");
    }
    
    @Override
    public <T> T getReference(final Class<T> entityClass, final Object id) {
        this.checkOpen();
        try {
            return this.byId(entityClass).getReference(id);
        }
        catch (final MappingException | TypeMismatchException | ClassCastException e) {
            throw this.getExceptionConverter().convert(new IllegalArgumentException(e.getMessage(), e));
        }
        catch (final RuntimeException e) {
            throw this.getExceptionConverter().convert(e);
        }
    }
    
    @Override
    public Object getReference(final String entityName, final Object id) {
        this.checkOpen();
        try {
            return this.byId(entityName).getReference(id);
        }
        catch (final MappingException | TypeMismatchException | ClassCastException e) {
            throw this.getExceptionConverter().convert(new IllegalArgumentException(e.getMessage(), e));
        }
        catch (final RuntimeException e) {
            throw this.getExceptionConverter().convert(e);
        }
    }
    
    @Override
    public void lock(final Object entity, final LockModeType lockModeType) {
        this.lock(entity, lockModeType, null);
    }
    
    @Override
    public void lock(final Object entity, final LockModeType lockModeType, final Map<String, Object> properties) {
        this.checkOpen();
        this.checkTransactionNeededForUpdateOperation();
        if (!this.contains(entity)) {
            throw new IllegalArgumentException("entity not in the persistence context");
        }
        final LockOptions lockOptions = this.buildLockOptions(lockModeType, properties);
        try {
            this.buildLockRequest(lockOptions).lock(entity);
        }
        catch (final RuntimeException e) {
            throw this.getExceptionConverter().convert(e, lockOptions);
        }
    }
    
    @Override
    public void refresh(final Object entity, final Map<String, Object> properties) {
        this.refresh(entity, null, properties);
    }
    
    @Override
    public void refresh(final Object entity, final LockModeType lockModeType) {
        this.refresh(entity, lockModeType, null);
    }
    
    @Override
    public void refresh(final Object entity, final LockModeType lockModeType, final Map<String, Object> properties) {
        this.checkOpen();
        final CacheMode previousCacheMode = this.getCacheMode();
        final CacheMode refreshCacheMode = this.determineAppropriateLocalCacheMode(properties);
        LockOptions lockOptions = null;
        try {
            this.setCacheMode(refreshCacheMode);
            if (!this.contains(entity)) {
                throw this.getExceptionConverter().convert(new IllegalArgumentException("Entity not managed"));
            }
            if (lockModeType != null) {
                this.checkTransactionNeededForLock(lockModeType);
                lockOptions = this.buildLockOptions(lockModeType, properties);
                this.refresh(entity, lockOptions);
            }
            else {
                this.refresh(entity);
            }
        }
        catch (final MappingException e) {
            throw this.getExceptionConverter().convert(new IllegalArgumentException(e.getMessage(), e));
        }
        catch (final RuntimeException e2) {
            throw this.getExceptionConverter().convert(e2, lockOptions);
        }
        finally {
            this.setCacheMode(previousCacheMode);
        }
    }
    
    private LockOptions buildLockOptions(final LockModeType lockModeType, final Map<String, Object> properties) {
        final LockOptions lockOptions = new LockOptions();
        if (this.lockOptions != null) {
            LockOptions.copy(this.lockOptions, lockOptions);
        }
        lockOptions.setLockMode(LockModeTypeHelper.getLockMode(lockModeType));
        if (properties != null) {
            LockOptionsHelper.applyPropertiesToLockOptions(properties, () -> lockOptions);
        }
        return lockOptions;
    }
    
    @Override
    public void detach(final Object entity) {
        this.checkOpen();
        try {
            this.evict(entity);
        }
        catch (final RuntimeException e) {
            throw this.getExceptionConverter().convert(e);
        }
    }
    
    @Override
    public LockModeType getLockMode(final Object entity) {
        this.checkOpen();
        if (!this.isTransactionInProgress()) {
            throw new TransactionRequiredException("Call to EntityManager#getLockMode should occur within transaction according to spec");
        }
        if (!this.contains(entity)) {
            throw this.getExceptionConverter().convert(new IllegalArgumentException("entity not in the persistence context"));
        }
        return LockModeTypeHelper.getLockModeType(this.getCurrentLockMode(entity));
    }
    
    @Override
    public void setProperty(final String propertyName, final Object value) {
        this.checkOpen();
        if (!(value instanceof Serializable)) {
            SessionImpl.log.warnf("Property '%s' is not serializable, value won't be set", propertyName);
            return;
        }
        if (propertyName == null) {
            SessionImpl.log.warn("Property having key null is illegal, value won't be set");
            return;
        }
        if (this.properties == null) {
            this.properties = this.computeCurrentSessionProperties();
        }
        this.properties.put(propertyName, value);
        this.interpretProperty(propertyName, value);
    }
    
    private void interpretProperty(final String propertyName, final Object value) {
        switch (propertyName) {
            case "ru.elementcraft.commons.__libraries__.org.hibernate.flushMode": {
                this.setHibernateFlushMode(ConfigurationHelper.getFlushMode(value, FlushMode.AUTO));
                break;
            }
            case "javax.persistence.lock.scope":
            case "ru.elementcraft.commons.__libraries__.jakarta.persistence.lock.scope": {
                this.properties.put("javax.persistence.lock.scope", value);
                this.properties.put("ru.elementcraft.commons.__libraries__.jakarta.persistence.lock.scope", value);
                LockOptionsHelper.applyPropertiesToLockOptions(this.properties, this::getLockOptionsForWrite);
                break;
            }
            case "javax.persistence.lock.timeout":
            case "ru.elementcraft.commons.__libraries__.jakarta.persistence.lock.timeout": {
                this.properties.put("javax.persistence.lock.timeout", value);
                this.properties.put("ru.elementcraft.commons.__libraries__.jakarta.persistence.lock.timeout", value);
                LockOptionsHelper.applyPropertiesToLockOptions(this.properties, this::getLockOptionsForWrite);
                break;
            }
            case "javax.persistence.cache.retrieveMode":
            case "ru.elementcraft.commons.__libraries__.jakarta.persistence.cache.retrieveMode": {
                this.properties.put("javax.persistence.cache.retrieveMode", value);
                this.properties.put("ru.elementcraft.commons.__libraries__.jakarta.persistence.cache.retrieveMode", value);
                this.setCacheMode(CacheModeHelper.interpretCacheMode(determineCacheStoreMode(this.properties), (CacheRetrieveMode)value));
                break;
            }
            case "javax.persistence.cache.storeMode":
            case "ru.elementcraft.commons.__libraries__.jakarta.persistence.cache.storeMode": {
                this.properties.put("javax.persistence.cache.storeMode", value);
                this.properties.put("ru.elementcraft.commons.__libraries__.jakarta.persistence.cache.storeMode", value);
                this.setCacheMode(CacheModeHelper.interpretCacheMode((CacheStoreMode)value, determineCacheRetrieveMode(this.properties)));
                break;
            }
            case "hibernate.criteria.copy_tree": {
                this.setCriteriaCopyTreeEnabled(Boolean.parseBoolean(value.toString()));
                break;
            }
            case "ru.elementcraft.commons.__libraries__.org.hibernate.fetchProfile": {
                this.enableFetchProfile((String)value);
                break;
            }
            case "hibernate.use_subselect_fetch":
            case "ru.elementcraft.commons.__libraries__.org.hibernate.enableSubselectFetch": {
                this.setSubselectFetchingEnabled(Boolean.parseBoolean(value.toString()));
                break;
            }
            case "hibernate.default_batch_fetch_size":
            case "ru.elementcraft.commons.__libraries__.org.hibernate.batchFetchSize": {
                this.setFetchBatchSize(Integer.parseInt(value.toString()));
                break;
            }
            case "hibernate.jdbc.batch_size":
            case "ru.elementcraft.commons.__libraries__.org.hibernate.jdbcBatchSize": {
                this.setJdbcBatchSize(Integer.parseInt(value.toString()));
                break;
            }
        }
    }
    
    private Map<String, Object> computeCurrentSessionProperties() {
        final Map<String, Object> map = new HashMap<String, Object>(this.fastSessionServices.defaultSessionProperties);
        map.put("ru.elementcraft.commons.__libraries__.org.hibernate.flushMode", this.getHibernateFlushMode().name());
        return map;
    }
    
    @Override
    public Map<String, Object> getProperties() {
        if (this.properties == null) {
            this.properties = this.computeCurrentSessionProperties();
        }
        return Collections.unmodifiableMap((Map<? extends String, ?>)this.properties);
    }
    
    @Override
    public ProcedureCall createNamedStoredProcedureQuery(final String name) {
        this.checkOpen();
        try {
            final NamedCallableQueryMemento memento = this.getFactory().getQueryEngine().getNamedObjectRepository().getCallableQueryMemento(name);
            if (memento == null) {
                throw new IllegalArgumentException("No @NamedStoredProcedureQuery was found with that name : " + name);
            }
            return memento.makeProcedureCall(this);
        }
        catch (final RuntimeException e) {
            throw this.getExceptionConverter().convert(e);
        }
    }
    
    @Override
    public ProcedureCall createStoredProcedureQuery(final String procedureName) {
        try {
            return this.createStoredProcedureCall(procedureName);
        }
        catch (final RuntimeException e) {
            throw this.getExceptionConverter().convert(e);
        }
    }
    
    @Override
    public ProcedureCall createStoredProcedureQuery(final String procedureName, final Class... resultClasses) {
        try {
            return this.createStoredProcedureCall(procedureName, (Class<?>[])resultClasses);
        }
        catch (final RuntimeException e) {
            throw this.getExceptionConverter().convert(e);
        }
    }
    
    @Override
    public ProcedureCall createStoredProcedureQuery(final String procedureName, final String... resultSetMappings) {
        this.checkOpen();
        try {
            try {
                return this.createStoredProcedureCall(procedureName, resultSetMappings);
            }
            catch (final UnknownSqlResultSetMappingException e) {
                throw new IllegalArgumentException(e.getMessage(), e);
            }
        }
        catch (final RuntimeException e2) {
            throw this.getExceptionConverter().convert(e2);
        }
    }
    
    @Override
    public <T> T unwrap(final Class<T> clazz) {
        this.checkOpen();
        if (Session.class.isAssignableFrom(clazz)) {
            return (T)this;
        }
        if (SessionImplementor.class.isAssignableFrom(clazz)) {
            return (T)this;
        }
        if (SharedSessionContractImplementor.class.isAssignableFrom(clazz)) {
            return (T)this;
        }
        if (EntityManager.class.isAssignableFrom(clazz)) {
            return (T)this;
        }
        if (PersistenceContext.class.isAssignableFrom(clazz)) {
            return (T)this;
        }
        throw new PersistenceException("Hibernate cannot unwrap " + clazz);
    }
    
    @Override
    public Object getDelegate() {
        this.checkOpen();
        return this;
    }
    
    @Override
    public SessionFactoryImplementor getEntityManagerFactory() {
        this.checkOpen();
        return this.getFactory();
    }
    
    @Override
    public Metamodel getMetamodel() {
        this.checkOpen();
        return this.getFactory().getJpaMetamodel();
    }
    
    private void writeObject(final ObjectOutputStream oos) throws IOException {
        if (SessionImpl.log.isTraceEnabled()) {
            SessionImpl.log.tracef("Serializing Session [%s]", this.getSessionIdentifier());
        }
        oos.defaultWriteObject();
        this.persistenceContext.serialize(oos);
        this.actionQueue.serialize(oos);
        oos.writeObject(this.loadQueryInfluencers);
    }
    
    private void readObject(final ObjectInputStream ois) throws IOException, ClassNotFoundException, SQLException {
        if (SessionImpl.log.isTraceEnabled()) {
            SessionImpl.log.tracef("Deserializing Session [%s]", this.getSessionIdentifier());
        }
        ois.defaultReadObject();
        this.persistenceContext = StatefulPersistenceContext.deserialize(ois, this);
        this.actionQueue = ActionQueue.deserialize(ois, this);
        this.loadQueryInfluencers = (LoadQueryInfluencers)ois.readObject();
        for (final String filterName : this.loadQueryInfluencers.getEnabledFilterNames()) {
            ((FilterImpl)this.loadQueryInfluencers.getEnabledFilter(filterName)).afterDeserialize(this.getFactory());
        }
    }
    
    private Boolean getReadOnlyFromLoadQueryInfluencers() {
        return (this.loadQueryInfluencers != null) ? this.loadQueryInfluencers.getReadOnly() : null;
    }
    
    @Deprecated(forRemoval = true)
    @Override
    public boolean isEnforcingFetchGraph() {
        return this.isEnforcingFetchGraph;
    }
    
    @Deprecated(forRemoval = true)
    @Override
    public void setEnforcingFetchGraph(final boolean isEnforcingFetchGraph) {
        this.isEnforcingFetchGraph = isEnforcingFetchGraph;
    }
    
    static {
        log = HEMLogging.messageLogger(SessionImpl.class);
    }
    
    private static class LobHelperImpl implements LobHelper
    {
        @Override
        public Blob createBlob(final byte[] bytes) {
            return this.lobCreator().createBlob(bytes);
        }
        
        private LobCreator lobCreator() {
            return NonContextualLobCreator.INSTANCE;
        }
        
        @Override
        public Blob createBlob(final InputStream stream, final long length) {
            return this.lobCreator().createBlob(stream, length);
        }
        
        @Override
        public Clob createClob(final String string) {
            return this.lobCreator().createClob(string);
        }
        
        @Override
        public Clob createClob(final Reader reader, final long length) {
            return this.lobCreator().createClob(reader, length);
        }
        
        @Override
        public NClob createNClob(final String string) {
            return this.lobCreator().createNClob(string);
        }
        
        @Override
        public NClob createNClob(final Reader reader, final long length) {
            return this.lobCreator().createNClob(reader, length);
        }
    }
    
    private static class SharedSessionBuilderImpl extends SessionFactoryImpl.SessionBuilderImpl implements SharedSessionBuilder, SharedSessionCreationOptions
    {
        private final SessionImpl session;
        private boolean shareTransactionContext;
        private boolean tenantIdChanged;
        
        private SharedSessionBuilderImpl(final SessionImpl session) {
            super((SessionFactoryImpl)session.getFactory());
            this.session = session;
            super.tenantIdentifier(session.getTenantIdentifierValue());
        }
        
        @Override
        public SessionImpl openSession() {
            if (this.session.getSessionFactory().getSessionFactoryOptions().isMultiTenancyEnabled() && this.tenantIdChanged && this.shareTransactionContext) {
                throw new SessionException("Cannot redefine the tenant identifier on a child session if the connection is reused");
            }
            return super.openSession();
        }
        
        @Deprecated
        @Override
        public SharedSessionBuilderImpl tenantIdentifier(final String tenantIdentifier) {
            super.tenantIdentifier(tenantIdentifier);
            this.tenantIdChanged = true;
            return this;
        }
        
        @Override
        public SharedSessionBuilderImpl tenantIdentifier(final Object tenantIdentifier) {
            super.tenantIdentifier(tenantIdentifier);
            this.tenantIdChanged = true;
            return this;
        }
        
        @Override
        public SharedSessionBuilderImpl interceptor() {
            super.interceptor(this.session.getInterceptor());
            return this;
        }
        
        @Override
        public SharedSessionBuilderImpl interceptor(final Interceptor interceptor) {
            super.interceptor(interceptor);
            return this;
        }
        
        @Override
        public SharedSessionBuilderImpl noInterceptor() {
            super.noInterceptor();
            return this;
        }
        
        @Override
        public SharedSessionBuilderImpl connection() {
            this.shareTransactionContext = true;
            return this;
        }
        
        @Override
        public SharedSessionBuilderImpl connection(final Connection connection) {
            super.connection(connection);
            return this;
        }
        
        @Deprecated(since = "6.0")
        @Override
        public SharedSessionBuilderImpl connectionReleaseMode() {
            final PhysicalConnectionHandlingMode handlingMode = PhysicalConnectionHandlingMode.interpret(ConnectionAcquisitionMode.AS_NEEDED, this.session.getJdbcCoordinator().getLogicalConnection().getConnectionHandlingMode().getReleaseMode());
            this.connectionHandlingMode(handlingMode);
            return this;
        }
        
        @Override
        public SharedSessionBuilderImpl connectionHandlingMode() {
            this.connectionHandlingMode(this.session.getJdbcCoordinator().getLogicalConnection().getConnectionHandlingMode());
            return this;
        }
        
        @Override
        public SharedSessionBuilderImpl autoJoinTransactions() {
            super.autoJoinTransactions(this.session.isAutoCloseSessionEnabled());
            return this;
        }
        
        @Override
        public SharedSessionBuilderImpl autoJoinTransactions(final boolean autoJoinTransactions) {
            super.autoJoinTransactions(autoJoinTransactions);
            return this;
        }
        
        @Override
        public SharedSessionBuilderImpl autoClose(final boolean autoClose) {
            super.autoClose(autoClose);
            return this;
        }
        
        @Override
        public SharedSessionBuilderImpl flushMode() {
            this.flushMode(this.session.getHibernateFlushMode());
            return this;
        }
        
        @Override
        public SharedSessionBuilderImpl autoClose() {
            this.autoClose(this.session.autoClose);
            return this;
        }
        
        @Override
        public SharedSessionBuilderImpl jdbcTimeZone(final TimeZone timeZone) {
            super.jdbcTimeZone(timeZone);
            return this;
        }
        
        @Override
        public SharedSessionBuilderImpl clearEventListeners() {
            super.clearEventListeners();
            return this;
        }
        
        @Override
        public SharedSessionBuilderImpl flushMode(final FlushMode flushMode) {
            super.flushMode(flushMode);
            return this;
        }
        
        @Override
        public SharedSessionBuilderImpl autoClear(final boolean autoClear) {
            super.autoClear(autoClear);
            return this;
        }
        
        @Override
        public SharedSessionBuilderImpl statementInspector(final StatementInspector statementInspector) {
            super.statementInspector(statementInspector);
            return this;
        }
        
        @Override
        public SharedSessionBuilderImpl connectionHandlingMode(final PhysicalConnectionHandlingMode connectionHandlingMode) {
            super.connectionHandlingMode(connectionHandlingMode);
            return this;
        }
        
        @Override
        public SharedSessionBuilderImpl eventListeners(final SessionEventListener... listeners) {
            super.eventListeners(listeners);
            return this;
        }
        
        @Override
        public boolean isTransactionCoordinatorShared() {
            return this.shareTransactionContext;
        }
        
        @Override
        public TransactionCoordinator getTransactionCoordinator() {
            return this.shareTransactionContext ? this.session.getTransactionCoordinator() : null;
        }
        
        @Override
        public JdbcCoordinator getJdbcCoordinator() {
            return this.shareTransactionContext ? this.session.getJdbcCoordinator() : null;
        }
        
        @Override
        public TransactionImplementor getTransaction() {
            return this.shareTransactionContext ? this.session.getCurrentTransaction() : null;
        }
        
        @Override
        public ActionQueue.TransactionCompletionProcesses getTransactionCompletionProcesses() {
            return this.shareTransactionContext ? this.session.getActionQueue().getTransactionCompletionProcesses() : null;
        }
    }
    
    @Deprecated
    private class LockRequestImpl implements Session.LockRequest
    {
        private final LockOptions lockOptions;
        
        private LockRequestImpl(final LockOptions lockOptions) {
            LockOptions.copy(lockOptions, this.lockOptions = new LockOptions());
        }
        
        @Override
        public LockMode getLockMode() {
            return this.lockOptions.getLockMode();
        }
        
        @Override
        public Session.LockRequest setLockMode(final LockMode lockMode) {
            this.lockOptions.setLockMode(lockMode);
            return this;
        }
        
        @Override
        public int getTimeOut() {
            return this.lockOptions.getTimeOut();
        }
        
        @Override
        public Session.LockRequest setTimeOut(final int timeout) {
            this.lockOptions.setTimeOut(timeout);
            return this;
        }
        
        @Deprecated
        @Override
        public boolean getScope() {
            return this.lockOptions.getScope();
        }
        
        @Deprecated
        @Override
        public Session.LockRequest setScope(final boolean scope) {
            this.lockOptions.setScope(scope);
            return this;
        }
        
        @Deprecated
        @Override
        public void lock(final String entityName, final Object object) throws HibernateException {
            SessionImpl.this.fireLock(entityName, object, this.lockOptions);
        }
        
        @Override
        public void lock(final Object object) throws HibernateException {
            SessionImpl.this.fireLock(object, this.lockOptions);
        }
    }
}
