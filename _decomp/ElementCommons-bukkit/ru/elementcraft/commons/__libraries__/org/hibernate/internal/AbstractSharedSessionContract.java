// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.internal;

import java.sql.Connection;
import ru.elementcraft.commons.__libraries__.org.hibernate.jdbc.WorkExecutor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.NativeQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.SessionFactory;
import java.io.ObjectInputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import ru.elementcraft.commons.__libraries__.org.hibernate.Filter;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.EntityGraph;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.ManagedDomainType;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.RootGraph;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.internal.RootGraphImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.spi.RootGraphImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmQuerySpec;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectableNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmQueryGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.HibernateCriteriaBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventManager;
import ru.elementcraft.commons.__libraries__.org.hibernate.procedure.internal.ProcedureCallImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.procedure.spi.NamedCallableQueryMemento;
import ru.elementcraft.commons.__libraries__.org.hibernate.procedure.ProcedureCall;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.insert.SqmInsertStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaCriteriaInsert;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.insert.SqmInsertSelectStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaCriteriaInsertSelect;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.delete.SqmDeleteStatement;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.CriteriaDelete;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.update.SqmUpdateStatement;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.CriteriaUpdate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.IllegalNamedQueryOptionsException;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.IllegalMutationQueryException;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmDmlStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.MutationQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SqmQueryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.UnknownNamedQueryException;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.org.hibernate.jdbc.WorkExecutorVisitable;
import ru.elementcraft.commons.__libraries__.org.hibernate.jdbc.ReturningWork;
import ru.elementcraft.commons.__libraries__.org.hibernate.jdbc.Work;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmSelectionQuery;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.NamedNativeQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sql.spi.NamedNativeQueryMemento;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.spi.NamedSqmQueryMemento;
import ru.elementcraft.commons.__libraries__.org.hibernate.UnknownEntityTypeException;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.spi.UnknownBasicJavaType;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.spi.NativeQueryConstructorTransformer;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.ReflectHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.spi.NativeQueryListTransformer;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.spi.NativeQueryMapTransformer;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.TupleTransformer;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.spi.NativeQueryTupleTransformer;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Tuple;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.named.NamedResultSetMappingMemento;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sql.internal.NativeQueryImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sql.spi.NativeQueryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.Query;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal.QuerySqmImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal.SqmUtil;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.QueryProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.CriteriaDefinition;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.CriteriaQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.QueryTypeMismatchException;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.IllegalSelectQueryException;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryEngine;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal.SqmSelectionQueryImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.HqlInterpretation;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.SelectionQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.internal.util.FlushModeTypeHelper;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.FlushModeType;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.JdbcServices;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.LobCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.LobCreator;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.backend.jta.internal.JtaTransactionCoordinatorImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.TransactionRequiredForJoinException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.transaction.internal.TransactionImpl;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.TransactionRequiredException;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.uuid.StandardRandomStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.jdbc.internal.EmptyStatementInspector;
import ru.elementcraft.commons.__libraries__.org.hibernate.Transaction;
import ru.elementcraft.commons.__libraries__.org.hibernate.stat.spi.StatisticsImplementor;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.SessionEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal.SessionEventListenerManagerImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.jdbc.spi.JdbcObserver;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.jdbc.spi.JdbcSessionOwner;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.internal.JdbcCoordinatorImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.context.spi.CurrentTenantIdentifierResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.LoadQueryInfluencers;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.jdbc.spi.StatementInspector;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.spi.TransactionCoordinatorBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.spi.TransactionCoordinatorOwner;
import ru.elementcraft.commons.__libraries__.org.hibernate.SessionException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.ExceptionConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.EntityNameResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionEventListenerManager;
import ru.elementcraft.commons.__libraries__.org.hibernate.CacheMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.FlushMode;
import java.util.TimeZone;
import ru.elementcraft.commons.__libraries__.org.hibernate.Interceptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.jdbc.spi.PhysicalConnectionHandlingMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.CacheTransactionSynchronization;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.spi.TransactionCoordinator;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.transaction.spi.TransactionImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.JdbcCoordinator;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.jdbc.spi.JdbcSessionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.connections.spi.JdbcConnectionAccess;
import java.util.UUID;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;

public abstract class AbstractSharedSessionContract implements SharedSessionContractImplementor
{
    private static final EntityManagerMessageLogger log;
    private transient SessionFactoryImpl factory;
    protected transient FastSessionServices fastSessionServices;
    private UUID sessionIdentifier;
    private Object sessionToken;
    private transient JdbcConnectionAccess jdbcConnectionAccess;
    private transient JdbcSessionContext jdbcSessionContext;
    private transient JdbcCoordinator jdbcCoordinator;
    private transient TransactionImplementor currentHibernateTransaction;
    private transient TransactionCoordinator transactionCoordinator;
    private transient CacheTransactionSynchronization cacheTransactionSync;
    private final boolean autoJoinTransactions;
    private final boolean isTransactionCoordinatorShared;
    private final PhysicalConnectionHandlingMode connectionHandlingMode;
    private final Interceptor interceptor;
    private final Object tenantIdentifier;
    private final TimeZone jdbcTimeZone;
    private FlushMode flushMode;
    private CacheMode cacheMode;
    private Integer jdbcBatchSize;
    private boolean criteriaCopyTreeEnabled;
    private boolean nativeJdbcParametersIgnored;
    protected boolean closed;
    protected boolean waitingForAutoClose;
    private transient SessionEventListenerManager sessionEventsManager;
    private transient EntityNameResolver entityNameResolver;
    private transient ExceptionConverter exceptionConverter;
    
    public AbstractSharedSessionContract(final SessionFactoryImpl factory, final SessionCreationOptions options) {
        this.factory = factory;
        this.fastSessionServices = factory.getFastSessionServices();
        this.cacheTransactionSync = factory.getCache().getRegionFactory().createTransactionContext(this);
        this.flushMode = options.getInitialSessionFlushMode();
        this.tenantIdentifier = this.getTenantId(factory, options);
        this.interceptor = this.interpret(options.getInterceptor());
        this.jdbcTimeZone = options.getJdbcTimeZone();
        this.sessionEventsManager = this.createSessionEventsManager(options);
        this.entityNameResolver = new CoordinatingEntityNameResolver(factory, this.interceptor);
        this.setCriteriaCopyTreeEnabled(factory.getSessionFactoryOptions().isCriteriaCopyTreeEnabled());
        this.setNativeJdbcParametersIgnored(factory.getSessionFactoryOptions().getNativeJdbcParametersIgnored());
        final StatementInspector statementInspector = this.interpret(options.getStatementInspector());
        this.isTransactionCoordinatorShared = isTransactionCoordinatorShared(options);
        if (this.isTransactionCoordinatorShared) {
            final SharedSessionCreationOptions sharedOptions = (SharedSessionCreationOptions)options;
            if (options.getConnection() != null) {
                throw new SessionException("Cannot simultaneously share transaction context and specify connection");
            }
            this.transactionCoordinator = sharedOptions.getTransactionCoordinator();
            this.jdbcCoordinator = sharedOptions.getJdbcCoordinator();
            this.currentHibernateTransaction = sharedOptions.getTransaction();
            this.connectionHandlingMode = this.jdbcCoordinator.getLogicalConnection().getConnectionHandlingMode();
            this.autoJoinTransactions = false;
            this.jdbcSessionContext = this.createJdbcSessionContext(statementInspector);
            this.logInconsistentOptions(sharedOptions);
            this.addSharedSessionTransactionObserver(this.transactionCoordinator);
        }
        else {
            this.autoJoinTransactions = options.shouldAutoJoinTransactions();
            this.connectionHandlingMode = options.getPhysicalConnectionHandlingMode();
            this.jdbcSessionContext = this.createJdbcSessionContext(statementInspector);
            this.jdbcCoordinator = this.createJdbcCoordinator(options);
            this.transactionCoordinator = this.fastSessionServices.transactionCoordinatorBuilder.buildTransactionCoordinator(this.jdbcCoordinator, this);
        }
    }
    
    private static boolean isTransactionCoordinatorShared(final SessionCreationOptions options) {
        return options instanceof SharedSessionCreationOptions && ((SharedSessionCreationOptions)options).isTransactionCoordinatorShared();
    }
    
    protected final void setUpMultitenancy(final SessionFactoryImplementor factory, final LoadQueryInfluencers loadQueryInfluencers) {
        if (factory.getDefinedFilterNames().contains("_tenantId")) {
            final Object tenantIdentifier = this.getTenantIdentifierValue();
            if (tenantIdentifier == null) {
                throw new HibernateException("SessionFactory configured for multi-tenancy, but no tenant identifier specified");
            }
            final CurrentTenantIdentifierResolver<Object> resolver = factory.getCurrentTenantIdentifierResolver();
            if (resolver == null || !resolver.isRoot(tenantIdentifier)) {
                loadQueryInfluencers.enableFilter("_tenantId").setParameter("tenantId", tenantIdentifier);
            }
        }
    }
    
    private void logInconsistentOptions(final SharedSessionCreationOptions sharedOptions) {
        if (sharedOptions.shouldAutoJoinTransactions()) {
            AbstractSharedSessionContract.log.debug("Session creation specified 'autoJoinTransactions', which is invalid in conjunction with sharing JDBC connection between sessions; ignoring");
        }
        if (sharedOptions.getPhysicalConnectionHandlingMode() != this.connectionHandlingMode) {
            AbstractSharedSessionContract.log.debug("Session creation specified 'PhysicalConnectionHandlingMode' which is invalid in conjunction with sharing JDBC connection between sessions; ignoring");
        }
    }
    
    private JdbcCoordinatorImpl createJdbcCoordinator(final SessionCreationOptions options) {
        return new JdbcCoordinatorImpl(options.getConnection(), this, this.fastSessionServices.jdbcServices);
    }
    
    private JdbcSessionContextImpl createJdbcSessionContext(final StatementInspector statementInspector) {
        return new JdbcSessionContextImpl(this.factory, statementInspector, this.connectionHandlingMode, this.fastSessionServices.jdbcServices, this.fastSessionServices.batchBuilder, new JdbcObserverImpl(this.fastSessionServices.getDefaultJdbcObserver(), this.sessionEventsManager, () -> this.jdbcCoordinator.abortBatch()));
    }
    
    private Object getTenantId(final SessionFactoryImpl factory, final SessionCreationOptions options) {
        final Object tenantIdentifier = options.getTenantIdentifierValue();
        if (factory.getSessionFactoryOptions().isMultiTenancyEnabled() && tenantIdentifier == null) {
            throw new HibernateException("SessionFactory configured for multi-tenancy, but no tenant identifier specified");
        }
        return tenantIdentifier;
    }
    
    private SessionEventListenerManager createSessionEventsManager(final SessionCreationOptions options) {
        final List<SessionEventListener> customSessionEventListener = options.getCustomSessionEventListener();
        return (customSessionEventListener == null) ? new SessionEventListenerManagerImpl(this.fastSessionServices.defaultSessionEventListeners.buildBaseline()) : new SessionEventListenerManagerImpl((SessionEventListener[])customSessionEventListener.toArray(new SessionEventListener[0]));
    }
    
    @Override
    public Integer getConfiguredJdbcBatchSize() {
        final Integer sessionJdbcBatchSize = this.jdbcBatchSize;
        return (sessionJdbcBatchSize == null) ? this.fastSessionServices.defaultJdbcBatchSize : sessionJdbcBatchSize;
    }
    
    void afterTransactionBeginEvents() {
        this.getInterceptor().afterTransactionBegin(this.getTransactionIfAccessible());
    }
    
    void beforeTransactionCompletionEvents() {
        try {
            this.getInterceptor().beforeTransactionCompletion(this.getTransactionIfAccessible());
        }
        catch (final Throwable t) {
            AbstractSharedSessionContract.log.exceptionInBeforeTransactionCompletionInterceptor(t);
        }
    }
    
    void afterTransactionCompletionEvents(final boolean successful) {
        this.getEventListenerManager().transactionCompletion(successful);
        final StatisticsImplementor statistics = this.getFactory().getStatistics();
        if (statistics.isStatisticsEnabled()) {
            statistics.endTransaction(successful);
        }
        try {
            this.getInterceptor().afterTransactionCompletion(this.getTransactionIfAccessible());
        }
        catch (final Throwable t) {
            AbstractSharedSessionContract.log.exceptionInAfterTransactionCompletionInterceptor(t);
        }
    }
    
    private Transaction getTransactionIfAccessible() {
        return this.fastSessionServices.isJtaTransactionAccessible ? this.accessTransaction() : null;
    }
    
    protected void addSharedSessionTransactionObserver(final TransactionCoordinator transactionCoordinator) {
    }
    
    protected void removeSharedSessionTransactionObserver(final TransactionCoordinator transactionCoordinator) {
        transactionCoordinator.invalidate();
    }
    
    protected void prepareForAutoClose() {
        this.waitingForAutoClose = true;
        this.closed = true;
        if (!this.isTransactionCoordinatorShared) {
            this.addSharedSessionTransactionObserver(this.transactionCoordinator);
        }
    }
    
    @Override
    public boolean shouldAutoJoinTransaction() {
        return this.autoJoinTransactions;
    }
    
    private Interceptor interpret(final Interceptor interceptor) {
        return (interceptor == null) ? EmptyInterceptor.INSTANCE : interceptor;
    }
    
    private StatementInspector interpret(final StatementInspector statementInspector) {
        return (statementInspector == null) ? EmptyStatementInspector.INSTANCE : statementInspector;
    }
    
    @Override
    public SessionFactoryImplementor getFactory() {
        return this.factory;
    }
    
    @Override
    public Interceptor getInterceptor() {
        return this.interceptor;
    }
    
    @Override
    public JdbcCoordinator getJdbcCoordinator() {
        return this.jdbcCoordinator;
    }
    
    @Override
    public TransactionCoordinator getTransactionCoordinator() {
        return this.transactionCoordinator;
    }
    
    @Override
    public JdbcSessionContext getJdbcSessionContext() {
        return this.jdbcSessionContext;
    }
    
    public EntityNameResolver getEntityNameResolver() {
        return this.entityNameResolver;
    }
    
    @Override
    public SessionEventListenerManager getEventListenerManager() {
        return this.sessionEventsManager;
    }
    
    @Override
    public UUID getSessionIdentifier() {
        if (this.sessionIdentifier == null) {
            this.sessionIdentifier = StandardRandomStrategy.INSTANCE.generateUUID(null);
        }
        return this.sessionIdentifier;
    }
    
    @Override
    public Object getSessionToken() {
        if (this.sessionToken == null) {
            this.sessionToken = new Object();
        }
        return this.sessionToken;
    }
    
    @Override
    public String getTenantIdentifier() {
        if (this.tenantIdentifier == null) {
            return null;
        }
        return this.factory.getTenantIdentifierJavaType().toString(this.tenantIdentifier);
    }
    
    @Override
    public Object getTenantIdentifierValue() {
        return this.tenantIdentifier;
    }
    
    @Override
    public boolean isOpen() {
        return !this.isClosed();
    }
    
    @Override
    public boolean isClosed() {
        return this.closed || this.factory.isClosed();
    }
    
    @Override
    public void close() {
        if (this.closed && !this.waitingForAutoClose) {
            return;
        }
        try {
            this.delayedAfterCompletion();
        }
        catch (final HibernateException e) {
            if (this.getFactory().getSessionFactoryOptions().isJpaBootstrap()) {
                throw this.getExceptionConverter().convert(e);
            }
            throw e;
        }
        if (this.sessionEventsManager != null) {
            this.sessionEventsManager.end();
        }
        if (this.transactionCoordinator != null) {
            this.removeSharedSessionTransactionObserver(this.transactionCoordinator);
        }
        try {
            if (this.shouldCloseJdbcCoordinatorOnClose(this.isTransactionCoordinatorShared)) {
                this.jdbcCoordinator.close();
            }
        }
        finally {
            this.setClosed();
        }
    }
    
    protected void setClosed() {
        this.closed = true;
        this.waitingForAutoClose = false;
        this.cleanupOnClose();
    }
    
    protected boolean shouldCloseJdbcCoordinatorOnClose(final boolean isTransactionCoordinatorShared) {
        return true;
    }
    
    protected void cleanupOnClose() {
    }
    
    @Override
    public boolean isOpenOrWaitingForAutoClose() {
        return !this.isClosed() || this.waitingForAutoClose;
    }
    
    @Override
    public void checkOpen(final boolean markForRollbackIfClosed) {
        if (this.isClosed()) {
            if (markForRollbackIfClosed && this.transactionCoordinator.isTransactionActive()) {
                this.markForRollbackOnly();
            }
            throw new IllegalStateException("Session/EntityManager is closed");
        }
    }
    
    @Override
    public void prepareForQueryExecution(final boolean requiresTxn) {
        this.checkOpen();
        this.checkTransactionSynchStatus();
        if (requiresTxn && !this.isTransactionInProgress()) {
            throw new TransactionRequiredException("Query requires transaction be in progress, but no transaction is known to be in progress");
        }
    }
    
    protected void checkOpenOrWaitingForAutoClose() {
        if (!this.waitingForAutoClose) {
            this.checkOpen();
        }
    }
    
    @Override
    public void markForRollbackOnly() {
        try {
            this.accessTransaction().markRollbackOnly();
        }
        catch (final Exception ex) {}
    }
    
    @Override
    public boolean isTransactionInProgress() {
        if (this.waitingForAutoClose) {
            return this.factory.isOpen() && this.transactionCoordinator.isTransactionActive();
        }
        return !this.isClosed() && this.transactionCoordinator.isTransactionActive();
    }
    
    @Override
    public void checkTransactionNeededForUpdateOperation(final String exceptionMessage) {
        if (this.fastSessionServices.disallowOutOfTransactionUpdateOperations && !this.isTransactionInProgress()) {
            throw new TransactionRequiredException(exceptionMessage);
        }
    }
    
    @Override
    public Transaction getTransaction() throws HibernateException {
        if (!this.fastSessionServices.isJtaTransactionAccessible) {
            throw new IllegalStateException("Transaction is not accessible when using JTA with JPA-compliant transaction access enabled");
        }
        return this.accessTransaction();
    }
    
    @Override
    public Transaction accessTransaction() {
        if (this.currentHibernateTransaction == null) {
            this.currentHibernateTransaction = new TransactionImpl(this.getTransactionCoordinator(), this);
        }
        if (!this.isClosed() || (this.waitingForAutoClose && this.factory.isOpen())) {
            this.getTransactionCoordinator().pulse();
        }
        return this.currentHibernateTransaction;
    }
    
    @Override
    public void startTransactionBoundary() {
        this.getCacheTransactionSynchronization().transactionJoined();
    }
    
    @Override
    public void beforeTransactionCompletion() {
        this.getCacheTransactionSynchronization().transactionCompleting();
    }
    
    @Override
    public void afterTransactionCompletion(final boolean successful, final boolean delayed) {
        this.getCacheTransactionSynchronization().transactionCompleted(successful);
    }
    
    @Override
    public CacheTransactionSynchronization getCacheTransactionSynchronization() {
        return this.cacheTransactionSync;
    }
    
    @Override
    public Transaction beginTransaction() {
        this.checkOpen();
        final Transaction result = this.getTransaction();
        result.begin();
        return result;
    }
    
    protected void checkTransactionSynchStatus() {
        this.pulseTransactionCoordinator();
        this.delayedAfterCompletion();
    }
    
    protected void pulseTransactionCoordinator() {
        if (!this.isClosed()) {
            try {
                this.transactionCoordinator.pulse();
            }
            catch (final HibernateException e) {
                throw e;
            }
            catch (final RuntimeException e2) {
                throw new HibernateException("Exception pulsing TransactionCoordinator", e2);
            }
        }
    }
    
    @Override
    public void joinTransaction() {
        this.checkOpen();
        if (!this.getTransactionCoordinator().getTransactionCoordinatorBuilder().isJta()) {
            AbstractSharedSessionContract.log.callingJoinTransactionOnNonJtaEntityManager();
            return;
        }
        try {
            this.getTransactionCoordinator().explicitJoin();
        }
        catch (final TransactionRequiredForJoinException e) {
            throw new TransactionRequiredException(e.getMessage());
        }
        catch (final HibernateException he) {
            throw this.getExceptionConverter().convert(he);
        }
    }
    
    @Override
    public boolean isJoinedToTransaction() {
        this.checkOpen();
        return this.getTransactionCoordinator().isJoined();
    }
    
    protected void delayedAfterCompletion() {
        if (this.transactionCoordinator instanceof JtaTransactionCoordinatorImpl) {
            ((JtaTransactionCoordinatorImpl)this.transactionCoordinator).getSynchronizationCallbackCoordinator().processAnyDelayedAfterCompletion();
        }
    }
    
    protected TransactionImplementor getCurrentTransaction() {
        return this.currentHibernateTransaction;
    }
    
    @Override
    public boolean isConnected() {
        this.pulseTransactionCoordinator();
        return this.jdbcCoordinator.getLogicalConnection().isOpen();
    }
    
    @Override
    public JdbcConnectionAccess getJdbcConnectionAccess() {
        if (this.jdbcConnectionAccess == null) {
            if (!this.fastSessionServices.requiresMultiTenantConnectionProvider) {
                this.jdbcConnectionAccess = new NonContextualJdbcConnectionAccess(this.getEventListenerManager(), this.fastSessionServices.connectionProvider, this);
            }
            else {
                this.jdbcConnectionAccess = new ContextualJdbcConnectionAccess(this.getTenantIdentifierValue(), this.getEventListenerManager(), this.fastSessionServices.multiTenantConnectionProvider, this);
            }
        }
        return this.jdbcConnectionAccess;
    }
    
    @Override
    public EntityKey generateEntityKey(final Object id, final EntityPersister persister) {
        return new EntityKey(id, persister);
    }
    
    @Override
    public boolean useStreamForLobBinding() {
        return this.fastSessionServices.useStreamForLobBinding;
    }
    
    @Override
    public int getPreferredSqlTypeCodeForBoolean() {
        return this.fastSessionServices.preferredSqlTypeCodeForBoolean;
    }
    
    @Override
    public LobCreator getLobCreator() {
        return this.getFactory().getFastSessionServices().jdbcServices.getLobCreator(this);
    }
    
    @Override
    public <T> T execute(final LobCreationContext.Callback<T> callback) {
        return this.getJdbcCoordinator().coordinateWork((workExecutor, connection) -> {
            try {
                return callback.executeOnConnection(connection);
            }
            catch (final SQLException e) {
                throw this.getExceptionConverter().convert(e, "Error creating contextual LOB : " + e.getMessage());
            }
        });
    }
    
    @Override
    public TimeZone getJdbcTimeZone() {
        return this.jdbcTimeZone;
    }
    
    @Override
    public JdbcServices getJdbcServices() {
        return this.getFactory().getJdbcServices();
    }
    
    @Override
    public FlushModeType getFlushMode() {
        this.checkOpen();
        return FlushModeTypeHelper.getFlushModeType(this.flushMode);
    }
    
    @Override
    public void setHibernateFlushMode(final FlushMode flushMode) {
        this.flushMode = flushMode;
    }
    
    @Override
    public FlushMode getHibernateFlushMode() {
        return this.flushMode;
    }
    
    @Override
    public CacheMode getCacheMode() {
        return this.cacheMode;
    }
    
    @Override
    public void setCacheMode(final CacheMode cacheMode) {
        this.cacheMode = cacheMode;
    }
    
    @Override
    public void setCriteriaCopyTreeEnabled(final boolean jpaCriteriaCopyComplianceEnabled) {
        this.criteriaCopyTreeEnabled = jpaCriteriaCopyComplianceEnabled;
    }
    
    @Override
    public boolean isCriteriaCopyTreeEnabled() {
        return this.criteriaCopyTreeEnabled;
    }
    
    @Override
    public boolean getNativeJdbcParametersIgnored() {
        return this.nativeJdbcParametersIgnored;
    }
    
    @Override
    public void setNativeJdbcParametersIgnored(final boolean nativeJdbcParametersIgnored) {
        this.nativeJdbcParametersIgnored = nativeJdbcParametersIgnored;
    }
    
    @Override
    public QueryImplementor createQuery(final String queryString) {
        return this.createQuery(queryString, (Class<Object>)null);
    }
    
    @Override
    public SelectionQuery<?> createSelectionQuery(final String hqlString) {
        return this.interpretAndCreateSelectionQuery(hqlString, (Class<?>)null);
    }
    
    private <R> SelectionQuery<R> interpretAndCreateSelectionQuery(final String hql, final Class<R> resultType) {
        this.checkOpen();
        this.pulseTransactionCoordinator();
        this.delayedAfterCompletion();
        try {
            final HqlInterpretation<R> interpretation = this.interpretHql(hql, resultType);
            checkSelectionQuery(hql, interpretation);
            return this.createSelectionQuery(hql, resultType, interpretation);
        }
        catch (final RuntimeException e) {
            this.markForRollbackOnly();
            throw e;
        }
    }
    
    private <R> SelectionQuery<R> createSelectionQuery(final String hql, final Class<R> resultType, final HqlInterpretation<R> interpretation) {
        final SqmSelectionQueryImpl<R> query = new SqmSelectionQueryImpl<R>(hql, interpretation, resultType, this);
        if (resultType != null) {
            checkResultType(resultType, query);
        }
        query.setComment(hql);
        this.applyQuerySettingsAndHints(query);
        return query;
    }
    
    protected <R> HqlInterpretation<R> interpretHql(final String hql, final Class<R> resultType) {
        final QueryEngine queryEngine = this.getFactory().getQueryEngine();
        return queryEngine.interpretHql(hql, resultType);
    }
    
    protected static void checkSelectionQuery(final String hql, final HqlInterpretation<?> hqlInterpretation) {
        if (!(hqlInterpretation.getSqmStatement() instanceof SqmSelectStatement)) {
            throw new IllegalSelectQueryException("Expecting a selection query, but found `" + hql, hql);
        }
    }
    
    protected static <R> void checkResultType(final Class<R> expectedResultType, final SqmSelectionQueryImpl<R> query) {
        final Class<?> resultType = query.getResultType();
        if (!expectedResultType.isAssignableFrom(resultType)) {
            throw new QueryTypeMismatchException(String.format(Locale.ROOT, "Incorrect query result type: query produces '%s' but type '%s' was given", expectedResultType.getName(), resultType.getName()));
        }
    }
    
    @Override
    public <R> SelectionQuery<R> createSelectionQuery(final String hqlString, final Class<R> expectedResultType) {
        return (SelectionQuery<R>)this.interpretAndCreateSelectionQuery(hqlString, (Class<Object>)expectedResultType);
    }
    
    @Override
    public <R> SelectionQuery<R> createSelectionQuery(final CriteriaQuery<R> criteria) {
        if (criteria instanceof CriteriaDefinition) {
            return ((CriteriaDefinition)criteria).createSelectionQuery(this);
        }
        SqmUtil.verifyIsSelectStatement((SqmStatement)criteria, null);
        return new SqmSelectionQueryImpl<R>((SqmSelectStatement)criteria, criteria.getResultType(), this);
    }
    
    @Override
    public <T> QueryImplementor<T> createQuery(final String queryString, final Class<T> expectedResultType) {
        this.checkOpen();
        this.pulseTransactionCoordinator();
        this.delayedAfterCompletion();
        try {
            final HqlInterpretation<T> interpretation = this.interpretHql(queryString, expectedResultType);
            final QuerySqmImpl<T> query = new QuerySqmImpl<T>(queryString, interpretation, expectedResultType, this);
            this.applyQuerySettingsAndHints(query);
            query.setComment(queryString);
            return query;
        }
        catch (final RuntimeException e) {
            this.markForRollbackOnly();
            throw this.getExceptionConverter().convert(e);
        }
    }
    
    @Override
    public NativeQueryImplementor createNativeQuery(final String sqlString) {
        return this.createNativeQuery(sqlString, (Class)null);
    }
    
    @Override
    public NativeQueryImplementor createNativeQuery(final String sqlString, final String resultSetMappingName) {
        this.checkOpen();
        this.pulseTransactionCoordinator();
        this.delayedAfterCompletion();
        try {
            return StringHelper.isNotEmpty(resultSetMappingName) ? new NativeQueryImpl(sqlString, this.getResultSetMappingMemento(resultSetMappingName), this) : new NativeQueryImpl(sqlString, this);
        }
        catch (final RuntimeException he) {
            throw this.getExceptionConverter().convert(he);
        }
    }
    
    protected NamedResultSetMappingMemento getResultSetMappingMemento(final String resultSetMappingName) {
        final NamedResultSetMappingMemento resultSetMappingMemento = this.getFactory().getQueryEngine().getNamedObjectRepository().getResultSetMappingMemento(resultSetMappingName);
        if (resultSetMappingMemento == null) {
            throw new HibernateException("Could not resolve specified result-set mapping name: " + resultSetMappingName);
        }
        return resultSetMappingMemento;
    }
    
    @Override
    public NativeQueryImplementor createNativeQuery(final String sqlString, final Class resultClass) {
        this.checkOpen();
        this.pulseTransactionCoordinator();
        this.delayedAfterCompletion();
        try {
            final NativeQueryImpl query = new NativeQueryImpl(sqlString, resultClass, this);
            if (StringHelper.isEmpty(query.getComment())) {
                query.setComment("dynamic native SQL query");
            }
            this.applyQuerySettingsAndHints(query);
            return query;
        }
        catch (final RuntimeException he) {
            throw this.getExceptionConverter().convert(he);
        }
    }
    
    @Deprecated(forRemoval = true)
    protected <T> void addResultType(final Class<T> resultClass, final NativeQueryImplementor<T> query) {
        if (Tuple.class.equals(resultClass)) {
            query.setTupleTransformer((TupleTransformer<Object>)NativeQueryTupleTransformer.INSTANCE);
        }
        else if (Map.class.equals(resultClass)) {
            query.setTupleTransformer((TupleTransformer<Object>)NativeQueryMapTransformer.INSTANCE);
        }
        else if (List.class.equals(resultClass)) {
            query.setTupleTransformer((TupleTransformer<Object>)NativeQueryListTransformer.INSTANCE);
        }
        else if (this.getFactory().getMappingMetamodel().isEntityClass(resultClass)) {
            query.addEntity(resultClass, LockMode.READ);
        }
        else if (resultClass != Object.class && resultClass != Object[].class) {
            if (ReflectHelper.isClass(resultClass) && !this.hasJavaTypeDescriptor(resultClass)) {
                query.setTupleTransformer((TupleTransformer<Object>)new NativeQueryConstructorTransformer<Object>((Class<Object>)resultClass));
            }
            else {
                query.addResultTypeClass(resultClass);
            }
        }
    }
    
    private <T> boolean hasJavaTypeDescriptor(final Class<T> resultClass) {
        final JavaType<Object> descriptor = this.getTypeConfiguration().getJavaTypeRegistry().findDescriptor(resultClass);
        return descriptor != null && descriptor.getClass() != UnknownBasicJavaType.class;
    }
    
    @Override
    public <T> NativeQueryImplementor<T> createNativeQuery(final String sqlString, final Class<T> resultClass, final String tableAlias) {
        final NativeQueryImplementor<T> query = this.createNativeQuery(sqlString);
        if (this.getFactory().getMappingMetamodel().isEntityClass(resultClass)) {
            query.addEntity(tableAlias, resultClass.getName(), LockMode.READ);
            return query;
        }
        throw new UnknownEntityTypeException("unable to locate persister: " + resultClass.getName());
    }
    
    @Override
    public <T> NativeQueryImplementor<T> createNativeQuery(final String sqlString, final String resultSetMappingName, final Class<T> resultClass) {
        final NativeQueryImplementor<T> query = this.createNativeQuery(sqlString, resultSetMappingName);
        if (Tuple.class.equals(resultClass)) {
            query.setTupleTransformer((TupleTransformer<Object>)NativeQueryTupleTransformer.INSTANCE);
        }
        else if (Map.class.equals(resultClass)) {
            query.setTupleTransformer((TupleTransformer<Object>)NativeQueryMapTransformer.INSTANCE);
        }
        else if (List.class.equals(resultClass)) {
            query.setTupleTransformer((TupleTransformer<Object>)NativeQueryListTransformer.INSTANCE);
        }
        return query;
    }
    
    @Override
    public QueryImplementor getNamedQuery(final String queryName) {
        return this.buildNamedQuery(queryName, (Class<Object>)null);
    }
    
    @Override
    public QueryImplementor createNamedQuery(final String name) {
        return this.buildNamedQuery(name, (Class<Object>)null);
    }
    
    @Override
    public <R> QueryImplementor<R> createNamedQuery(final String name, final Class<R> resultClass) {
        return this.buildNamedQuery(name, resultClass);
    }
    
    @Override
    public SelectionQuery<?> createNamedSelectionQuery(final String queryName) {
        return this.createNamedSelectionQuery(queryName, (Class<?>)null);
    }
    
    @Override
    public <R> SelectionQuery<R> createNamedSelectionQuery(final String queryName, final Class<R> expectedResultType) {
        return this.buildNamedQuery(queryName, memento -> this.createNamedSqmSelectionQuery(memento, (Class<Object>)expectedResultType), memento -> this.createNamedNativeSelectionQuery(memento, (Class<Object>)expectedResultType));
    }
    
    private NamedSqmQueryMemento getSqmQueryMemento(final String queryName) {
        return this.getFactory().getQueryEngine().getNamedObjectRepository().getSqmQueryMemento(queryName);
    }
    
    private NamedNativeQueryMemento getNativeQueryMemento(final String queryName) {
        return this.getFactory().getQueryEngine().getNamedObjectRepository().getNativeQueryMemento(queryName);
    }
    
    private <R> SelectionQuery<R> createNamedNativeSelectionQuery(final NamedNativeQueryMemento memento, final Class<R> expectedResultType) {
        throw new UnsupportedOperationException(String.format(Locale.ROOT, "Support for `@%s` + `%s` is not (yet) implemented", NamedNativeQuery.class.getName(), SelectionQuery.class.getName()));
    }
    
    private <R> SqmSelectionQuery<R> createNamedSqmSelectionQuery(final NamedSqmQueryMemento memento, final Class<R> expectedResultType) {
        final SqmSelectionQuery<R> selectionQuery = memento.toSelectionQuery(expectedResultType, this);
        if (StringHelper.isEmpty(memento.getComment())) {
            selectionQuery.setComment("Named query : " + memento.getRegistrationName());
        }
        else {
            selectionQuery.setComment(memento.getComment());
        }
        this.applyQuerySettingsAndHints(selectionQuery);
        if (memento.getLockOptions() != null) {
            selectionQuery.getLockOptions().overlay(memento.getLockOptions());
        }
        return selectionQuery;
    }
    
    @Override
    public void doWork(final Work work) throws HibernateException {
        this.doWork((workExecutor, connection) -> {
            workExecutor.executeWork(work, connection);
            return null;
        });
    }
    
    @Override
    public <T> T doReturningWork(final ReturningWork<T> work) throws HibernateException {
        return this.doWork((workExecutor, connection) -> workExecutor.executeReturningWork(work, connection));
    }
    
    private <T> T doWork(final WorkExecutorVisitable<T> work) throws HibernateException {
        return this.getJdbcCoordinator().coordinateWork(work);
    }
    
    protected void applyQuerySettingsAndHints(final SelectionQuery<?> query) {
    }
    
    protected void applyQuerySettingsAndHints(final Query<?> query) {
    }
    
    protected <Q> Q buildNamedQuery(final String queryName, final Function<NamedSqmQueryMemento, Q> sqlCreator, final Function<NamedNativeQueryMemento, Q> nativeCreator) {
        this.checkOpen();
        this.pulseTransactionCoordinator();
        this.delayedAfterCompletion();
        final NamedSqmQueryMemento namedSqmQueryMemento = this.getSqmQueryMemento(queryName);
        if (namedSqmQueryMemento != null) {
            return sqlCreator.apply(namedSqmQueryMemento);
        }
        final NamedNativeQueryMemento namedNativeDescriptor = this.getNativeQueryMemento(queryName);
        if (namedNativeDescriptor != null) {
            return nativeCreator.apply(namedNativeDescriptor);
        }
        throw new UnknownNamedQueryException(queryName);
    }
    
    protected <T> QueryImplementor<T> buildNamedQuery(final String queryName, final Class<T> resultType) {
        try {
            return this.buildNamedQuery(queryName, memento -> this.createSqmQueryImplementor((Class<Object>)resultType, memento), memento -> this.createNativeQueryImplementor((Class<Object>)resultType, memento));
        }
        catch (final UnknownNamedQueryException e) {
            this.transactionCoordinator.getTransactionDriverControl().markRollbackOnly();
            throw new IllegalArgumentException(e.getMessage(), e);
        }
        catch (final IllegalArgumentException e2) {
            throw e2;
        }
        catch (final RuntimeException e3) {
            throw this.getExceptionConverter().convert(e3);
        }
    }
    
    protected <T> NativeQueryImplementor<T> createNativeQueryImplementor(final Class<T> resultType, final NamedNativeQueryMemento memento) {
        final NativeQueryImplementor<T> query = (resultType == null) ? memento.toQuery((SharedSessionContractImplementor)this) : memento.toQuery((SharedSessionContractImplementor)this, resultType);
        if (StringHelper.isEmpty(query.getComment())) {
            query.setComment("dynamic native-SQL query");
        }
        this.applyQuerySettingsAndHints(query);
        return query;
    }
    
    protected <T> SqmQueryImplementor<T> createSqmQueryImplementor(final Class<T> resultType, final NamedSqmQueryMemento memento) {
        final SqmQueryImplementor<T> query = memento.toQuery((SharedSessionContractImplementor)this, resultType);
        if (StringHelper.isEmpty(query.getComment())) {
            query.setComment("dynamic query");
        }
        this.applyQuerySettingsAndHints(query);
        if (memento.getLockOptions() != null) {
            query.setLockOptions(memento.getLockOptions());
        }
        return query;
    }
    
    @Override
    public NativeQueryImplementor getNamedNativeQuery(final String queryName) {
        final NamedNativeQueryMemento namedNativeDescriptor = this.getNativeQueryMemento(queryName);
        if (namedNativeDescriptor != null) {
            return namedNativeDescriptor.toQuery((SharedSessionContractImplementor)this);
        }
        throw this.noQueryForNameException(queryName);
    }
    
    @Override
    public NativeQueryImplementor getNamedNativeQuery(final String queryName, final String resultSetMapping) {
        final NamedNativeQueryMemento namedNativeDescriptor = this.getNativeQueryMemento(queryName);
        if (namedNativeDescriptor != null) {
            return namedNativeDescriptor.toQuery(this, resultSetMapping);
        }
        throw this.noQueryForNameException(queryName);
    }
    
    private RuntimeException noQueryForNameException(final String queryName) {
        return this.getExceptionConverter().convert(new IllegalArgumentException("No query defined for that name [" + queryName));
    }
    
    @Override
    public MutationQuery createMutationQuery(final String hqlString) {
        final QueryImplementor<?> query = this.createQuery(hqlString);
        final SqmStatement<?> sqmStatement = ((SqmQueryImplementor)query).getSqmStatement();
        checkMutationQuery(hqlString, sqmStatement);
        return query;
    }
    
    protected static void checkMutationQuery(final String hqlString, final SqmStatement<?> sqmStatement) {
        if (!(sqmStatement instanceof SqmDmlStatement)) {
            throw new IllegalMutationQueryException("Expecting a mutation query, but found `" + hqlString);
        }
    }
    
    @Override
    public MutationQuery createNativeMutationQuery(final String sqlString) {
        final NativeQueryImplementor<?> query = this.createNativeQuery(sqlString);
        if (query.isSelectQuery() == Boolean.TRUE) {
            throw new IllegalMutationQueryException("Expecting a native mutation query, but found `" + sqlString);
        }
        return query;
    }
    
    @Override
    public MutationQuery createNamedMutationQuery(final String queryName) {
        return this.buildNamedQuery(queryName, memento -> this.createSqmQueryImplementor(queryName, memento), memento -> this.createNativeQueryImplementor(queryName, memento));
    }
    
    protected NativeQueryImplementor<?> createNativeQueryImplementor(final String queryName, final NamedNativeQueryMemento memento) {
        final NativeQueryImplementor<?> query = memento.toQuery((SharedSessionContractImplementor)this);
        final Boolean isUnequivocallySelect = query.isSelectQuery();
        if (isUnequivocallySelect == Boolean.TRUE) {
            throw new IllegalMutationQueryException("Expecting named native query (" + queryName + ") to be a mutation query, but found `" + memento.getSqlString());
        }
        if (StringHelper.isEmpty(query.getComment())) {
            query.setComment("dynamic native-SQL query");
        }
        this.applyQuerySettingsAndHints(query);
        return query;
    }
    
    protected SqmQueryImplementor<?> createSqmQueryImplementor(final String queryName, final NamedSqmQueryMemento memento) {
        final SqmQueryImplementor<?> query = memento.toQuery((SharedSessionContractImplementor)this);
        final SqmStatement<?> sqmStatement = query.getSqmStatement();
        if (!(sqmStatement instanceof SqmDmlStatement)) {
            throw new IllegalMutationQueryException("Expecting a named mutation query (" + queryName + "), but found a select statement");
        }
        if (memento.getLockOptions() != null && !memento.getLockOptions().isEmpty()) {
            throw new IllegalNamedQueryOptionsException("Named mutation query `" + queryName + "` specified lock-options");
        }
        if (StringHelper.isEmpty(query.getComment())) {
            query.setComment("dynamic HQL query");
        }
        this.applyQuerySettingsAndHints(query);
        return query;
    }
    
    @Override
    public MutationQuery createMutationQuery(final CriteriaUpdate updateQuery) {
        this.checkOpen();
        try {
            return this.createCriteriaQuery((SqmUpdateStatement<Object>)updateQuery, null);
        }
        catch (final RuntimeException e) {
            throw this.getExceptionConverter().convert(e);
        }
    }
    
    @Override
    public MutationQuery createMutationQuery(final CriteriaDelete deleteQuery) {
        this.checkOpen();
        try {
            return this.createCriteriaQuery((SqmDeleteStatement<Object>)deleteQuery, null);
        }
        catch (final RuntimeException e) {
            throw this.getExceptionConverter().convert(e);
        }
    }
    
    @Override
    public MutationQuery createMutationQuery(final JpaCriteriaInsertSelect insertSelect) {
        this.checkOpen();
        try {
            return this.createCriteriaQuery((SqmInsertSelectStatement<Object>)insertSelect, null);
        }
        catch (final RuntimeException e) {
            throw this.getExceptionConverter().convert(e);
        }
    }
    
    @Override
    public MutationQuery createMutationQuery(final JpaCriteriaInsert insertSelect) {
        this.checkOpen();
        try {
            return this.createCriteriaQuery((SqmInsertStatement<Object>)insertSelect, null);
        }
        catch (final RuntimeException e) {
            throw this.getExceptionConverter().convert(e);
        }
    }
    
    @Override
    public ProcedureCall getNamedProcedureCall(final String name) {
        this.checkOpen();
        final NamedCallableQueryMemento memento = this.factory.getQueryEngine().getNamedObjectRepository().getCallableQueryMemento(name);
        if (memento == null) {
            throw new IllegalArgumentException("Could not find named stored procedure call with that registration name : " + name);
        }
        final ProcedureCall procedureCall = memento.makeProcedureCall(this);
        return procedureCall;
    }
    
    @Override
    public ProcedureCall createNamedStoredProcedureQuery(final String name) {
        return this.getNamedProcedureCall(name);
    }
    
    @Override
    public ProcedureCall createStoredProcedureCall(final String procedureName) {
        this.checkOpen();
        final ProcedureCall procedureCall = new ProcedureCallImpl<Object>(this, procedureName);
        return procedureCall;
    }
    
    @Override
    public ProcedureCall createStoredProcedureCall(final String procedureName, final Class<?>... resultClasses) {
        this.checkOpen();
        final ProcedureCall procedureCall = new ProcedureCallImpl<Object>(this, procedureName, resultClasses);
        return procedureCall;
    }
    
    @Override
    public ProcedureCall createStoredProcedureCall(final String procedureName, final String... resultSetMappings) {
        this.checkOpen();
        final ProcedureCall procedureCall = new ProcedureCallImpl<Object>(this, procedureName, resultSetMappings);
        return procedureCall;
    }
    
    @Override
    public ProcedureCall createStoredProcedureQuery(final String procedureName) {
        this.checkOpen();
        final ProcedureCall procedureCall = new ProcedureCallImpl<Object>(this, procedureName);
        return procedureCall;
    }
    
    @Override
    public ProcedureCall createStoredProcedureQuery(final String procedureName, final Class<?>... resultClasses) {
        this.checkOpen();
        final ProcedureCall procedureCall = new ProcedureCallImpl<Object>(this, procedureName, resultClasses);
        return procedureCall;
    }
    
    @Override
    public ProcedureCall createStoredProcedureQuery(final String procedureName, final String... resultSetMappings) {
        this.checkOpen();
        final ProcedureCall procedureCall = new ProcedureCallImpl<Object>(this, procedureName, resultSetMappings);
        return procedureCall;
    }
    
    protected abstract Object load(final String p0, final Object p1);
    
    @Override
    public ExceptionConverter getExceptionConverter() {
        if (this.exceptionConverter == null) {
            this.exceptionConverter = new ExceptionConverterImpl(this);
        }
        return this.exceptionConverter;
    }
    
    @Override
    public Integer getJdbcBatchSize() {
        return this.jdbcBatchSize;
    }
    
    @Override
    public EventManager getEventManager() {
        return this.fastSessionServices.getEventManager();
    }
    
    @Override
    public void setJdbcBatchSize(final Integer jdbcBatchSize) {
        this.jdbcBatchSize = jdbcBatchSize;
    }
    
    @Override
    public HibernateCriteriaBuilder getCriteriaBuilder() {
        this.checkOpen();
        return this.getFactory().getCriteriaBuilder();
    }
    
    @Override
    public <T> QueryImplementor<T> createQuery(final CriteriaQuery<T> criteriaQuery) {
        this.checkOpen();
        if (criteriaQuery instanceof CriteriaDefinition) {
            return (QueryImplementor)((CriteriaDefinition)criteriaQuery).createSelectionQuery(this);
        }
        try {
            final SqmSelectStatement<T> selectStatement = (SqmSelectStatement)criteriaQuery;
            if (!(selectStatement.getQueryPart() instanceof SqmQueryGroup)) {
                final SqmQuerySpec<T> querySpec = selectStatement.getQuerySpec();
                if (querySpec.getSelectClause().getSelections().isEmpty() && querySpec.getFromClause().getRoots().size() == 1) {
                    querySpec.getSelectClause().setSelection(querySpec.getFromClause().getRoots().get(0));
                }
            }
            return this.createCriteriaQuery(selectStatement, criteriaQuery.getResultType());
        }
        catch (final RuntimeException e) {
            if (this.getSessionFactory().getJpaMetamodel().getJpaCompliance().isJpaTransactionComplianceEnabled()) {
                this.markForRollbackOnly();
            }
            throw this.getExceptionConverter().convert(e);
        }
    }
    
    @Override
    public QueryImplementor createQuery(final CriteriaUpdate criteriaUpdate) {
        this.checkOpen();
        try {
            return this.createCriteriaQuery((SqmUpdateStatement<Object>)criteriaUpdate, null);
        }
        catch (final RuntimeException e) {
            if (this.getSessionFactory().getJpaMetamodel().getJpaCompliance().isJpaTransactionComplianceEnabled()) {
                this.markForRollbackOnly();
            }
            throw this.getExceptionConverter().convert(e);
        }
    }
    
    @Override
    public QueryImplementor createQuery(final CriteriaDelete criteriaDelete) {
        this.checkOpen();
        try {
            return this.createCriteriaQuery((SqmDeleteStatement<Object>)criteriaDelete, null);
        }
        catch (final RuntimeException e) {
            if (this.getSessionFactory().getJpaMetamodel().getJpaCompliance().isJpaTransactionComplianceEnabled()) {
                this.markForRollbackOnly();
            }
            throw this.getExceptionConverter().convert(e);
        }
    }
    
    private <T> QueryImplementor<T> createCriteriaQuery(final SqmStatement<T> criteria, final Class<T> resultType) {
        final QuerySqmImpl<T> query = new QuerySqmImpl<T>(criteria, resultType, this);
        this.applyQuerySettingsAndHints(query);
        return query;
    }
    
    @Override
    public <T> RootGraphImplementor<T> createEntityGraph(final Class<T> rootType) {
        this.checkOpen();
        return new RootGraphImpl<T>(null, this.getFactory().getJpaMetamodel().entity(rootType));
    }
    
    @Override
    public <T> RootGraph<T> createEntityGraph(final Class<T> rootType, final String graphName) {
        final RootGraph<?> entityGraph = this.createEntityGraph(graphName);
        if (entityGraph == null) {
            return null;
        }
        final ManagedDomainType<T> type = this.getFactory().getJpaMetamodel().managedType(rootType);
        final ManagedDomainType<?> graphedType = entityGraph.getGraphedType();
        if (!Objects.equals(graphedType.getTypeName(), type.getTypeName())) {
            throw new IllegalArgumentException("Named entity graph '" + graphName + "' is for type '" + graphedType.getTypeName());
        }
        return (RootGraph<T>)entityGraph;
    }
    
    @Override
    public RootGraphImplementor<?> createEntityGraph(final String graphName) {
        this.checkOpen();
        final RootGraphImplementor<?> named = this.getFactory().findEntityGraphByName(graphName);
        if (named == null) {
            return null;
        }
        return named.makeRootGraph(graphName, true);
    }
    
    @Override
    public RootGraphImplementor<?> getEntityGraph(final String graphName) {
        this.checkOpen();
        final RootGraphImplementor<?> named = this.getFactory().findEntityGraphByName(graphName);
        if (named == null) {
            throw new IllegalArgumentException("Could not locate EntityGraph with given name : " + graphName);
        }
        return named;
    }
    
    @Override
    public <T> List<EntityGraph<? super T>> getEntityGraphs(final Class<T> entityClass) {
        this.checkOpen();
        return this.getFactory().findEntityGraphsByType(entityClass);
    }
    
    @Override
    public Filter getEnabledFilter(final String filterName) {
        this.pulseTransactionCoordinator();
        return this.getLoadQueryInfluencers().getEnabledFilter(filterName);
    }
    
    @Override
    public Filter enableFilter(final String filterName) {
        this.checkOpen();
        this.pulseTransactionCoordinator();
        return this.getLoadQueryInfluencers().enableFilter(filterName);
    }
    
    @Override
    public void disableFilter(final String filterName) {
        this.checkOpen();
        this.pulseTransactionCoordinator();
        this.getLoadQueryInfluencers().disableFilter(filterName);
    }
    
    private void writeObject(final ObjectOutputStream oos) throws IOException {
        if (AbstractSharedSessionContract.log.isTraceEnabled()) {
            AbstractSharedSessionContract.log.trace("Serializing " + this.getClass().getSimpleName() + " [");
        }
        if (!this.jdbcCoordinator.isReadyForSerialization()) {
            throw new IllegalStateException("Cannot serialize " + this.getClass().getSimpleName() + " [" + this.getSessionIdentifier() + "] while connected");
        }
        if (this.isTransactionCoordinatorShared) {
            throw new IllegalStateException("Cannot serialize " + this.getClass().getSimpleName() + " [" + this.getSessionIdentifier() + "] as it has a shared TransactionCoordinator");
        }
        oos.defaultWriteObject();
        this.factory.serialize(oos);
        oos.writeObject(this.jdbcSessionContext.getStatementInspector());
        this.jdbcCoordinator.serialize(oos);
    }
    
    private void readObject(final ObjectInputStream ois) throws IOException, ClassNotFoundException, SQLException {
        if (AbstractSharedSessionContract.log.isTraceEnabled()) {
            AbstractSharedSessionContract.log.trace("Deserializing " + this.getClass().getSimpleName());
        }
        ois.defaultReadObject();
        this.factory = SessionFactoryImpl.deserialize(ois);
        this.fastSessionServices = this.factory.getFastSessionServices();
        this.sessionEventsManager = new SessionEventListenerManagerImpl(this.fastSessionServices.defaultSessionEventListeners.buildBaseline());
        this.jdbcSessionContext = this.createJdbcSessionContext((StatementInspector)ois.readObject());
        this.jdbcCoordinator = JdbcCoordinatorImpl.deserialize(ois, this);
        this.cacheTransactionSync = this.factory.getCache().getRegionFactory().createTransactionContext(this);
        this.transactionCoordinator = this.factory.getServiceRegistry().requireService(TransactionCoordinatorBuilder.class).buildTransactionCoordinator(this.jdbcCoordinator, this);
        this.entityNameResolver = new CoordinatingEntityNameResolver(this.factory, this.interceptor);
    }
    
    static {
        log = HEMLogging.messageLogger(SessionImpl.class);
    }
}
