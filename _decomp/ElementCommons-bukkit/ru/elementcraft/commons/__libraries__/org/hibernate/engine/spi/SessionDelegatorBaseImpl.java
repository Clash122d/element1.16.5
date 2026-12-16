// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.TypedQuery;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.StoredProcedureQuery;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.EntityTransaction;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.CriteriaBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.NativeQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.SessionFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.Query;
import java.util.TimeZone;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventManager;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.LobCreator;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.DeleteContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.RefreshContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PersistContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.MergeContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.SessionEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.LobHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.UnknownProfileException;
import ru.elementcraft.commons.__libraries__.org.hibernate.jdbc.ReturningWork;
import ru.elementcraft.commons.__libraries__.org.hibernate.jdbc.Work;
import ru.elementcraft.commons.__libraries__.org.hibernate.stat.SessionStatistics;
import ru.elementcraft.commons.__libraries__.org.hibernate.Filter;
import ru.elementcraft.commons.__libraries__.org.hibernate.NaturalIdMultiLoadAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.SimpleNaturalIdLoadAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.NaturalIdLoadAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.MultiIdentifierLoadAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.IdentifierLoadAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.Session;
import ru.elementcraft.commons.__libraries__.org.hibernate.ReplicationMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.SharedSessionBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.procedure.ProcedureCall;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.SelectionQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sql.spi.NativeQueryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryImplementor;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.CriteriaQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaCriteriaInsert;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaCriteriaInsertSelect;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.CriteriaDelete;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.MutationQuery;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.CriteriaUpdate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryProducerImplementor;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.EntityGraph;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.RootGraph;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.spi.RootGraphImplementor;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Metamodel;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.HibernateCriteriaBuilder;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.EntityManagerFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.CacheTransactionSynchronization;
import ru.elementcraft.commons.__libraries__.org.hibernate.Transaction;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.jdbc.spi.JdbcSessionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.JdbcServices;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.JdbcCoordinator;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.spi.TransactionCoordinator;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventSource;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.LockModeType;
import ru.elementcraft.commons.__libraries__.org.hibernate.FlushMode;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.FlushModeType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.CacheStoreMode;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.CacheRetrieveMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.CacheMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentCollection;
import ru.elementcraft.commons.__libraries__.org.hibernate.Interceptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.connections.spi.JdbcConnectionAccess;
import java.util.UUID;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.LobCreationContext;

public class SessionDelegatorBaseImpl implements SessionImplementor
{
    protected final SessionImplementor delegate;
    
    public SessionDelegatorBaseImpl(final SessionImplementor delegate) {
        this.delegate = delegate;
    }
    
    protected SessionImplementor delegate() {
        return this.delegate;
    }
    
    @Override
    public <T> T execute(final LobCreationContext.Callback<T> callback) {
        return this.delegate.execute(callback);
    }
    
    @Override
    public String getTenantIdentifier() {
        return this.delegate.getTenantIdentifier();
    }
    
    @Override
    public Object getTenantIdentifierValue() {
        return this.delegate.getTenantIdentifierValue();
    }
    
    @Override
    public UUID getSessionIdentifier() {
        return this.delegate.getSessionIdentifier();
    }
    
    @Override
    public JdbcConnectionAccess getJdbcConnectionAccess() {
        return this.delegate.getJdbcConnectionAccess();
    }
    
    @Override
    public EntityKey generateEntityKey(final Object id, final EntityPersister persister) {
        return this.delegate.generateEntityKey(id, persister);
    }
    
    @Override
    public Interceptor getInterceptor() {
        return this.delegate.getInterceptor();
    }
    
    @Override
    public void setAutoClear(final boolean enabled) {
        this.delegate.setAutoClear(enabled);
    }
    
    @Override
    public boolean isTransactionInProgress() {
        return this.delegate.isTransactionInProgress();
    }
    
    @Override
    public void checkTransactionNeededForUpdateOperation(final String exceptionMessage) {
        this.delegate.checkTransactionNeededForUpdateOperation(exceptionMessage);
    }
    
    @Override
    public void initializeCollection(final PersistentCollection<?> collection, final boolean writing) throws HibernateException {
        this.delegate.initializeCollection(collection, writing);
    }
    
    @Override
    public Object internalLoad(final String entityName, final Object id, final boolean eager, final boolean nullable) throws HibernateException {
        return this.delegate.internalLoad(entityName, id, eager, nullable);
    }
    
    @Override
    public Object immediateLoad(final String entityName, final Object id) throws HibernateException {
        return this.delegate.immediateLoad(entityName, id);
    }
    
    @Override
    public SessionFactoryImplementor getFactory() {
        return this.delegate.getFactory();
    }
    
    @Override
    public EntityPersister getEntityPersister(final String entityName, final Object object) throws HibernateException {
        return this.delegate.getEntityPersister(entityName, object);
    }
    
    @Override
    public Object getEntityUsingInterceptor(final EntityKey key) throws HibernateException {
        return this.delegate.getEntityUsingInterceptor(key);
    }
    
    @Override
    public Object getContextEntityIdentifier(final Object object) {
        return this.delegate.getContextEntityIdentifier(object);
    }
    
    @Override
    public String bestGuessEntityName(final Object object) {
        return this.delegate.bestGuessEntityName(object);
    }
    
    @Override
    public String guessEntityName(final Object entity) throws HibernateException {
        return this.delegate.guessEntityName(entity);
    }
    
    @Override
    public Object instantiate(final String entityName, final Object id) throws HibernateException {
        return this.delegate.instantiate(entityName, id);
    }
    
    @Override
    public PersistenceContext getPersistenceContext() {
        return this.delegate.getPersistenceContext();
    }
    
    @Override
    public CacheMode getCacheMode() {
        return this.delegate.getCacheMode();
    }
    
    @Override
    public CacheRetrieveMode getCacheRetrieveMode() {
        return this.delegate.getCacheRetrieveMode();
    }
    
    @Override
    public CacheStoreMode getCacheStoreMode() {
        return this.delegate.getCacheStoreMode();
    }
    
    @Override
    public void setCacheMode(final CacheMode cm) {
        this.delegate.setCacheMode(cm);
    }
    
    @Override
    public void setCacheStoreMode(final CacheStoreMode cacheStoreMode) {
        this.delegate.setCacheStoreMode(cacheStoreMode);
    }
    
    @Override
    public void setCacheRetrieveMode(final CacheRetrieveMode cacheRetrieveMode) {
        this.delegate.setCacheRetrieveMode(cacheRetrieveMode);
    }
    
    @Override
    public void setCriteriaCopyTreeEnabled(final boolean jpaCriteriaCopyComplianceEnabled) {
        this.delegate.setCriteriaCopyTreeEnabled(jpaCriteriaCopyComplianceEnabled);
    }
    
    @Override
    public boolean isCriteriaCopyTreeEnabled() {
        return this.delegate.isCriteriaCopyTreeEnabled();
    }
    
    @Override
    public boolean getNativeJdbcParametersIgnored() {
        return this.delegate.getNativeJdbcParametersIgnored();
    }
    
    @Override
    public void setNativeJdbcParametersIgnored(final boolean nativeJdbcParametersIgnored) {
        this.delegate.setNativeJdbcParametersIgnored(nativeJdbcParametersIgnored);
    }
    
    @Override
    public boolean isOpen() {
        return this.delegate.isOpen();
    }
    
    @Override
    public boolean isConnected() {
        return this.delegate.isConnected();
    }
    
    @Override
    public void checkOpen(final boolean markForRollbackIfClosed) {
        this.delegate.checkOpen(markForRollbackIfClosed);
    }
    
    @Override
    public void markForRollbackOnly() {
        this.delegate.markForRollbackOnly();
    }
    
    @Override
    public FlushModeType getFlushMode() {
        return this.delegate.getFlushMode();
    }
    
    @Override
    public void setFlushMode(final FlushModeType flushModeType) {
        this.delegate.setFlushMode(flushModeType);
    }
    
    @Override
    public void setHibernateFlushMode(final FlushMode flushMode) {
        this.delegate.setHibernateFlushMode(flushMode);
    }
    
    @Override
    public FlushMode getHibernateFlushMode() {
        return this.delegate.getHibernateFlushMode();
    }
    
    @Override
    public void lock(final Object entity, final LockModeType lockMode) {
        this.delegate.lock(entity, lockMode);
    }
    
    @Override
    public void lock(final Object entity, final LockModeType lockMode, final Map<String, Object> properties) {
        this.delegate.lock(entity, lockMode, properties);
    }
    
    @Override
    public void flush() {
        this.delegate.flush();
    }
    
    @Override
    public boolean isEventSource() {
        return this.delegate.isEventSource();
    }
    
    @Override
    public EventSource asEventSource() {
        return this.delegate.asEventSource();
    }
    
    @Override
    public void afterScrollOperation() {
        this.delegate.afterScrollOperation();
    }
    
    @Override
    public TransactionCoordinator getTransactionCoordinator() {
        return this.delegate.getTransactionCoordinator();
    }
    
    @Override
    public JdbcCoordinator getJdbcCoordinator() {
        return this.delegate.getJdbcCoordinator();
    }
    
    @Override
    public JdbcServices getJdbcServices() {
        return this.delegate.getJdbcServices();
    }
    
    @Override
    public JdbcSessionContext getJdbcSessionContext() {
        return this.delegate.getJdbcSessionContext();
    }
    
    @Override
    public boolean isClosed() {
        return this.delegate.isClosed();
    }
    
    @Override
    public void checkOpen() {
        this.delegate.checkOpen();
    }
    
    @Override
    public boolean isOpenOrWaitingForAutoClose() {
        return this.delegate.isOpenOrWaitingForAutoClose();
    }
    
    @Override
    public boolean shouldAutoClose() {
        return this.delegate.shouldAutoClose();
    }
    
    @Override
    public boolean isAutoCloseSessionEnabled() {
        return this.delegate.isAutoCloseSessionEnabled();
    }
    
    @Override
    public boolean shouldAutoJoinTransaction() {
        return this.delegate.shouldAutoJoinTransaction();
    }
    
    @Override
    public LoadQueryInfluencers getLoadQueryInfluencers() {
        return this.delegate.getLoadQueryInfluencers();
    }
    
    @Override
    public ExceptionConverter getExceptionConverter() {
        return this.delegate.getExceptionConverter();
    }
    
    @Override
    public PersistenceContext getPersistenceContextInternal() {
        return this.delegate.getPersistenceContextInternal();
    }
    
    @Override
    public boolean autoFlushIfRequired(final Set<String> querySpaces) throws HibernateException {
        return this.delegate.autoFlushIfRequired(querySpaces);
    }
    
    @Override
    public boolean autoFlushIfRequired(final Set<String> querySpaces, final boolean skipPreFlush) throws HibernateException {
        return this.delegate.autoFlushIfRequired(querySpaces, skipPreFlush);
    }
    
    @Override
    public void autoPreFlush() {
        this.delegate.autoPreFlush();
    }
    
    @Override
    public void afterOperation(final boolean success) {
        this.delegate.afterOperation(success);
    }
    
    @Override
    public SessionEventListenerManager getEventListenerManager() {
        return this.delegate.getEventListenerManager();
    }
    
    @Override
    public Transaction accessTransaction() {
        return this.delegate.accessTransaction();
    }
    
    @Override
    public Transaction beginTransaction() {
        return this.delegate.beginTransaction();
    }
    
    @Override
    public Transaction getTransaction() {
        return this.delegate.getTransaction();
    }
    
    @Override
    public void startTransactionBoundary() {
        this.delegate.startTransactionBoundary();
    }
    
    @Override
    public CacheTransactionSynchronization getCacheTransactionSynchronization() {
        return this.delegate.getCacheTransactionSynchronization();
    }
    
    @Override
    public void afterTransactionBegin() {
        this.delegate.afterTransactionBegin();
    }
    
    @Override
    public void beforeTransactionCompletion() {
        this.delegate.beforeTransactionCompletion();
    }
    
    @Override
    public void afterTransactionCompletion(final boolean successful, final boolean delayed) {
        this.delegate.afterTransactionCompletion(successful, delayed);
    }
    
    @Override
    public void flushBeforeTransactionCompletion() {
        this.delegate.flushBeforeTransactionCompletion();
    }
    
    @Override
    public EntityManagerFactory getEntityManagerFactory() {
        return this.delegate.getFactory();
    }
    
    @Override
    public HibernateCriteriaBuilder getCriteriaBuilder() {
        return this.delegate.getCriteriaBuilder();
    }
    
    @Override
    public Metamodel getMetamodel() {
        return this.delegate.getMetamodel();
    }
    
    @Override
    public <T> RootGraphImplementor<T> createEntityGraph(final Class<T> rootType) {
        return this.delegate.createEntityGraph(rootType);
    }
    
    @Override
    public RootGraphImplementor<?> createEntityGraph(final String graphName) {
        return this.delegate.createEntityGraph(graphName);
    }
    
    @Override
    public <T> RootGraph<T> createEntityGraph(final Class<T> rootType, final String graphName) {
        return this.delegate.createEntityGraph(rootType, graphName);
    }
    
    @Override
    public RootGraphImplementor<?> getEntityGraph(final String graphName) {
        return this.delegate.getEntityGraph(graphName);
    }
    
    @Override
    public <T> List<EntityGraph<? super T>> getEntityGraphs(final Class<T> entityClass) {
        return this.delegate.getEntityGraphs(entityClass);
    }
    
    private QueryProducerImplementor queryDelegate() {
        return this.delegate;
    }
    
    @Override
    public MutationQuery createMutationQuery(final CriteriaUpdate updateQuery) {
        return this.delegate().createMutationQuery(updateQuery);
    }
    
    @Override
    public MutationQuery createMutationQuery(final CriteriaDelete deleteQuery) {
        return this.delegate().createMutationQuery(deleteQuery);
    }
    
    @Override
    public MutationQuery createMutationQuery(final JpaCriteriaInsertSelect insertSelect) {
        return this.delegate().createMutationQuery(insertSelect);
    }
    
    @Override
    public MutationQuery createMutationQuery(final JpaCriteriaInsert insertSelect) {
        return this.delegate().createMutationQuery(insertSelect);
    }
    
    @Override
    public <T> QueryImplementor<T> createQuery(final CriteriaQuery<T> criteriaQuery) {
        return this.queryDelegate().createQuery(criteriaQuery);
    }
    
    @Override
    public QueryImplementor createQuery(final CriteriaUpdate updateQuery) {
        return this.queryDelegate().createQuery(updateQuery);
    }
    
    @Override
    public QueryImplementor createQuery(final CriteriaDelete deleteQuery) {
        return this.queryDelegate().createQuery(deleteQuery);
    }
    
    @Override
    public QueryImplementor getNamedQuery(final String name) {
        return this.queryDelegate().getNamedQuery(name);
    }
    
    @Override
    public NativeQueryImplementor getNamedNativeQuery(final String name) {
        return this.queryDelegate().getNamedNativeQuery(name);
    }
    
    @Override
    public NativeQueryImplementor getNamedNativeQuery(final String name, final String resultSetMapping) {
        return this.queryDelegate().getNamedNativeQuery(name, resultSetMapping);
    }
    
    @Override
    public QueryImplementor createQuery(final String queryString) {
        return this.queryDelegate().createQuery(queryString);
    }
    
    @Override
    public SelectionQuery<?> createSelectionQuery(final String hqlString) {
        return this.queryDelegate().createSelectionQuery(hqlString);
    }
    
    @Override
    public <R> SelectionQuery<R> createSelectionQuery(final String hqlString, final Class<R> resultType) {
        return this.queryDelegate().createSelectionQuery(hqlString, resultType);
    }
    
    @Override
    public <R> SelectionQuery<R> createSelectionQuery(final CriteriaQuery<R> criteria) {
        return this.queryDelegate().createSelectionQuery(criteria);
    }
    
    @Override
    public <T> QueryImplementor<T> createQuery(final String queryString, final Class<T> resultType) {
        return this.queryDelegate().createQuery(queryString, resultType);
    }
    
    @Override
    public QueryImplementor createNamedQuery(final String name) {
        return this.queryDelegate().createNamedQuery(name);
    }
    
    @Override
    public <T> QueryImplementor<T> createNamedQuery(final String name, final Class<T> resultClass) {
        return this.queryDelegate().createNamedQuery(name, resultClass);
    }
    
    @Override
    public SelectionQuery<?> createNamedSelectionQuery(final String name) {
        return this.delegate().createNamedSelectionQuery(name);
    }
    
    @Override
    public <R> SelectionQuery<R> createNamedSelectionQuery(final String name, final Class<R> resultType) {
        return this.delegate().createNamedSelectionQuery(name, resultType);
    }
    
    @Override
    public NativeQueryImplementor createNativeQuery(final String sqlString) {
        return this.queryDelegate().createNativeQuery(sqlString);
    }
    
    @Override
    public NativeQueryImplementor createNativeQuery(final String sqlString, final Class resultClass) {
        return this.queryDelegate().createNativeQuery(sqlString, (Class<Object>)resultClass);
    }
    
    @Override
    public <T> NativeQueryImplementor<T> createNativeQuery(final String sqlString, final Class<T> resultClass, final String tableAlias) {
        return this.queryDelegate().createNativeQuery(sqlString, resultClass, tableAlias);
    }
    
    @Override
    public NativeQueryImplementor createNativeQuery(final String sqlString, final String resultSetMappingName) {
        return this.queryDelegate().createNativeQuery(sqlString, resultSetMappingName);
    }
    
    @Override
    public <T> NativeQueryImplementor<T> createNativeQuery(final String sqlString, final String resultSetMappingName, final Class<T> resultClass) {
        return this.queryDelegate().createNativeQuery(sqlString, resultSetMappingName, resultClass);
    }
    
    @Override
    public MutationQuery createMutationQuery(final String statementString) {
        return this.delegate.createMutationQuery(statementString);
    }
    
    @Override
    public MutationQuery createNamedMutationQuery(final String name) {
        return this.delegate.createNamedMutationQuery(name);
    }
    
    @Override
    public MutationQuery createNativeMutationQuery(final String sqlString) {
        return this.delegate.createNativeMutationQuery(sqlString);
    }
    
    @Override
    public ProcedureCall createNamedStoredProcedureQuery(final String name) {
        return this.delegate.createNamedStoredProcedureQuery(name);
    }
    
    @Override
    public ProcedureCall createStoredProcedureQuery(final String procedureName) {
        return this.delegate.createStoredProcedureQuery(procedureName);
    }
    
    @Override
    public ProcedureCall createStoredProcedureQuery(final String procedureName, final Class... resultClasses) {
        return this.delegate.createStoredProcedureQuery(procedureName, (Class<?>[])resultClasses);
    }
    
    @Override
    public ProcedureCall createStoredProcedureQuery(final String procedureName, final String... resultSetMappings) {
        return this.delegate.createStoredProcedureQuery(procedureName, resultSetMappings);
    }
    
    @Override
    public void prepareForQueryExecution(final boolean requiresTxn) {
        this.delegate.prepareForQueryExecution(requiresTxn);
    }
    
    @Override
    public void joinTransaction() {
        this.delegate.joinTransaction();
    }
    
    @Override
    public boolean isJoinedToTransaction() {
        return this.delegate.isJoinedToTransaction();
    }
    
    @Override
    public <T> T unwrap(final Class<T> cls) {
        return this.delegate.unwrap(cls);
    }
    
    @Override
    public Object getDelegate() {
        return this;
    }
    
    @Override
    public ProcedureCall getNamedProcedureCall(final String name) {
        return this.delegate.getNamedProcedureCall(name);
    }
    
    @Override
    public ProcedureCall createStoredProcedureCall(final String procedureName) {
        return this.delegate.createStoredProcedureCall(procedureName);
    }
    
    @Override
    public ProcedureCall createStoredProcedureCall(final String procedureName, final Class<?>... resultClasses) {
        return this.delegate.createStoredProcedureCall(procedureName, resultClasses);
    }
    
    @Override
    public ProcedureCall createStoredProcedureCall(final String procedureName, final String... resultSetMappings) {
        return this.delegate.createStoredProcedureCall(procedureName, resultSetMappings);
    }
    
    @Override
    public SharedSessionBuilder sessionWithOptions() {
        return this.delegate.sessionWithOptions();
    }
    
    @Override
    public SessionFactoryImplementor getSessionFactory() {
        return this.delegate.getSessionFactory();
    }
    
    @Override
    public void close() throws HibernateException {
        this.delegate.close();
    }
    
    @Override
    public void cancelQuery() throws HibernateException {
        this.delegate.cancelQuery();
    }
    
    @Override
    public boolean isDirty() throws HibernateException {
        return this.delegate.isDirty();
    }
    
    @Override
    public boolean isDefaultReadOnly() {
        return this.delegate.isDefaultReadOnly();
    }
    
    @Override
    public void setDefaultReadOnly(final boolean readOnly) {
        this.delegate.setDefaultReadOnly(readOnly);
    }
    
    @Override
    public Object getIdentifier(final Object object) {
        return this.delegate.getIdentifier(object);
    }
    
    @Override
    public boolean contains(final String entityName, final Object object) {
        return this.delegate.contains(entityName, object);
    }
    
    @Override
    public boolean contains(final Object object) {
        return this.delegate.contains(object);
    }
    
    @Override
    public LockModeType getLockMode(final Object entity) {
        return this.delegate.getLockMode(entity);
    }
    
    @Override
    public void setProperty(final String propertyName, final Object value) {
        this.delegate.setProperty(propertyName, value);
    }
    
    @Override
    public Map<String, Object> getProperties() {
        return this.delegate.getProperties();
    }
    
    @Override
    public void evict(final Object object) {
        this.delegate.evict(object);
    }
    
    @Override
    public <T> T load(final Class<T> theClass, final Object id, final LockMode lockMode) {
        return this.delegate.load(theClass, id, lockMode);
    }
    
    @Override
    public <T> T load(final Class<T> theClass, final Object id, final LockOptions lockOptions) {
        return this.delegate.load(theClass, id, lockOptions);
    }
    
    @Override
    public Object load(final String entityName, final Object id, final LockMode lockMode) {
        return this.delegate.load(entityName, id, lockMode);
    }
    
    @Override
    public Object load(final String entityName, final Object id, final LockOptions lockOptions) {
        return this.delegate.load(entityName, id, lockOptions);
    }
    
    @Override
    public <T> T load(final Class<T> theClass, final Object id) {
        return this.delegate.load(theClass, id);
    }
    
    @Override
    public Object load(final String entityName, final Object id) {
        return this.delegate.load(entityName, id);
    }
    
    @Override
    public void load(final Object object, final Object id) {
        this.delegate.load(object, id);
    }
    
    @Override
    public void replicate(final Object object, final ReplicationMode replicationMode) {
        this.delegate.replicate(object, replicationMode);
    }
    
    @Override
    public void replicate(final String entityName, final Object object, final ReplicationMode replicationMode) {
        this.delegate.replicate(entityName, object, replicationMode);
    }
    
    @Override
    public Object save(final Object object) {
        return this.delegate.save(object);
    }
    
    @Override
    public Object save(final String entityName, final Object object) {
        return this.delegate.save(entityName, object);
    }
    
    @Override
    public void saveOrUpdate(final Object object) {
        this.delegate.saveOrUpdate(object);
    }
    
    @Override
    public void saveOrUpdate(final String entityName, final Object object) {
        this.delegate.saveOrUpdate(entityName, object);
    }
    
    @Override
    public void update(final Object object) {
        this.delegate.update(object);
    }
    
    @Override
    public void update(final String entityName, final Object object) {
        this.delegate.update(entityName, object);
    }
    
    @Override
    public <T> T merge(final T object) {
        return this.delegate.merge(object);
    }
    
    @Override
    public <T> T merge(final String entityName, final T object) {
        return this.delegate.merge(entityName, object);
    }
    
    @Override
    public void persist(final Object object) {
        this.delegate.persist(object);
    }
    
    @Override
    public void remove(final Object entity) {
        this.delegate.remove(entity);
    }
    
    @Override
    public <T> T find(final Class<T> entityClass, final Object primaryKey) {
        return this.delegate.find(entityClass, primaryKey);
    }
    
    @Override
    public <T> T find(final Class<T> entityClass, final Object primaryKey, final Map<String, Object> properties) {
        return this.delegate.find(entityClass, primaryKey, properties);
    }
    
    @Override
    public <T> T find(final Class<T> entityClass, final Object primaryKey, final LockModeType lockMode) {
        return this.delegate.find(entityClass, primaryKey, lockMode);
    }
    
    @Override
    public <T> T find(final Class<T> entityClass, final Object primaryKey, final LockModeType lockMode, final Map<String, Object> properties) {
        return this.delegate.find(entityClass, primaryKey, lockMode, properties);
    }
    
    @Override
    public <T> T getReference(final Class<T> entityClass, final Object id) {
        return this.delegate.getReference(entityClass, id);
    }
    
    @Override
    public Object getReference(final String entityName, final Object id) {
        return this.delegate.getReference(entityName, id);
    }
    
    @Override
    public void persist(final String entityName, final Object object) {
        this.delegate.persist(entityName, object);
    }
    
    @Override
    public void delete(final Object object) {
        this.delegate.delete(object);
    }
    
    @Override
    public void delete(final String entityName, final Object object) {
        this.delegate.delete(entityName, object);
    }
    
    @Override
    public void lock(final Object object, final LockMode lockMode) {
        this.delegate.lock(object, lockMode);
    }
    
    @Override
    public void lock(final String entityName, final Object object, final LockMode lockMode) {
        this.delegate.lock(entityName, object, lockMode);
    }
    
    @Override
    public void lock(final String entityName, final Object object, final LockOptions lockOptions) {
        this.delegate.lock(entityName, object, lockOptions);
    }
    
    @Override
    public void lock(final Object object, final LockOptions lockOptions) {
        this.delegate.lock(object, lockOptions);
    }
    
    @Deprecated
    @Override
    public Session.LockRequest buildLockRequest(final LockOptions lockOptions) {
        return this.delegate.buildLockRequest(lockOptions);
    }
    
    @Override
    public void refresh(final Object object) {
        this.delegate.refresh(object);
    }
    
    @Override
    public void refresh(final Object entity, final Map<String, Object> properties) {
        this.delegate.refresh(entity, properties);
    }
    
    @Override
    public void refresh(final Object entity, final LockModeType lockMode) {
        this.delegate.refresh(entity, lockMode);
    }
    
    @Override
    public void refresh(final Object entity, final LockModeType lockMode, final Map<String, Object> properties) {
        this.delegate.refresh(entity, lockMode, properties);
    }
    
    @Override
    public void refresh(final String entityName, final Object object) {
        this.delegate.refresh(entityName, object);
    }
    
    @Override
    public void refresh(final Object object, final LockMode lockMode) {
        this.delegate.refresh(object, lockMode);
    }
    
    @Override
    public void refresh(final Object object, final LockOptions lockOptions) {
        this.delegate.refresh(object, lockOptions);
    }
    
    @Override
    public void refresh(final String entityName, final Object object, final LockOptions lockOptions) {
        this.delegate.refresh(entityName, object, lockOptions);
    }
    
    @Override
    public LockMode getCurrentLockMode(final Object object) {
        return this.delegate.getCurrentLockMode(object);
    }
    
    @Override
    public void clear() {
        this.delegate.clear();
    }
    
    @Override
    public void detach(final Object entity) {
        this.delegate.detach(entity);
    }
    
    @Override
    public <T> T get(final Class<T> theClass, final Object id) {
        return this.delegate.get(theClass, id);
    }
    
    @Override
    public <T> T get(final Class<T> theClass, final Object id, final LockMode lockMode) {
        return this.delegate.get(theClass, id, lockMode);
    }
    
    @Override
    public <T> T get(final Class<T> theClass, final Object id, final LockOptions lockOptions) {
        return this.delegate.get(theClass, id, lockOptions);
    }
    
    @Override
    public Object get(final String entityName, final Object id) {
        return this.delegate.get(entityName, id);
    }
    
    @Override
    public Object get(final String entityName, final Object id, final LockMode lockMode) {
        return this.delegate.get(entityName, id, lockMode);
    }
    
    @Override
    public Object get(final String entityName, final Object id, final LockOptions lockOptions) {
        return this.delegate.get(entityName, id, lockOptions);
    }
    
    @Override
    public String getEntityName(final Object object) {
        return this.delegate.getEntityName(object);
    }
    
    @Override
    public <T> T getReference(final T object) {
        return this.delegate.getReference(object);
    }
    
    @Override
    public <T> IdentifierLoadAccess<T> byId(final String entityName) {
        return this.delegate.byId(entityName);
    }
    
    @Override
    public <T> MultiIdentifierLoadAccess<T> byMultipleIds(final Class<T> entityClass) {
        return this.delegate.byMultipleIds(entityClass);
    }
    
    @Override
    public <T> MultiIdentifierLoadAccess<T> byMultipleIds(final String entityName) {
        return this.delegate.byMultipleIds(entityName);
    }
    
    @Override
    public <T> IdentifierLoadAccess<T> byId(final Class<T> entityClass) {
        return this.delegate.byId(entityClass);
    }
    
    @Override
    public <T> NaturalIdLoadAccess<T> byNaturalId(final String entityName) {
        return this.delegate.byNaturalId(entityName);
    }
    
    @Override
    public <T> NaturalIdLoadAccess<T> byNaturalId(final Class<T> entityClass) {
        return this.delegate.byNaturalId(entityClass);
    }
    
    @Override
    public <T> SimpleNaturalIdLoadAccess<T> bySimpleNaturalId(final String entityName) {
        return this.delegate.bySimpleNaturalId(entityName);
    }
    
    @Override
    public <T> SimpleNaturalIdLoadAccess<T> bySimpleNaturalId(final Class<T> entityClass) {
        return this.delegate.bySimpleNaturalId(entityClass);
    }
    
    @Override
    public <T> NaturalIdMultiLoadAccess<T> byMultipleNaturalId(final Class<T> entityClass) {
        return this.delegate.byMultipleNaturalId(entityClass);
    }
    
    @Override
    public <T> NaturalIdMultiLoadAccess<T> byMultipleNaturalId(final String entityName) {
        return this.delegate.byMultipleNaturalId(entityName);
    }
    
    @Override
    public Filter enableFilter(final String filterName) {
        return this.delegate.enableFilter(filterName);
    }
    
    @Override
    public Filter getEnabledFilter(final String filterName) {
        return this.delegate.getEnabledFilter(filterName);
    }
    
    @Override
    public void disableFilter(final String filterName) {
        this.delegate.disableFilter(filterName);
    }
    
    @Override
    public SessionStatistics getStatistics() {
        return this.delegate.getStatistics();
    }
    
    @Override
    public boolean isReadOnly(final Object entityOrProxy) {
        return this.delegate.isReadOnly(entityOrProxy);
    }
    
    @Override
    public void setReadOnly(final Object entityOrProxy, final boolean readOnly) {
        this.delegate.setReadOnly(entityOrProxy, readOnly);
    }
    
    @Override
    public void doWork(final Work work) throws HibernateException {
        this.delegate.doWork(work);
    }
    
    @Override
    public <T> T doReturningWork(final ReturningWork<T> work) throws HibernateException {
        return this.delegate.doReturningWork(work);
    }
    
    @Override
    public boolean isFetchProfileEnabled(final String name) throws UnknownProfileException {
        return this.delegate.isFetchProfileEnabled(name);
    }
    
    @Override
    public void enableFetchProfile(final String name) throws UnknownProfileException {
        this.delegate.enableFetchProfile(name);
    }
    
    @Override
    public void disableFetchProfile(final String name) throws UnknownProfileException {
        this.delegate.disableFetchProfile(name);
    }
    
    @Override
    public LobHelper getLobHelper() {
        return this.delegate.getLobHelper();
    }
    
    @Override
    public void addEventListeners(final SessionEventListener... listeners) {
        this.delegate.addEventListeners(listeners);
    }
    
    @Override
    public ActionQueue getActionQueue() {
        return this.delegate.getActionQueue();
    }
    
    @Override
    public Object instantiate(final EntityPersister persister, final Object id) throws HibernateException {
        return this.delegate.instantiate(persister, id);
    }
    
    @Override
    public void forceFlush(final EntityEntry e) throws HibernateException {
        this.delegate.forceFlush(e);
    }
    
    @Override
    public void forceFlush(final EntityKey e) throws HibernateException {
        this.delegate.forceFlush(e);
    }
    
    @Override
    public void merge(final String entityName, final Object object, final MergeContext copiedAlready) throws HibernateException {
        this.delegate.merge(entityName, object, copiedAlready);
    }
    
    @Override
    public void persist(final String entityName, final Object object, final PersistContext createdAlready) throws HibernateException {
        this.delegate.persist(entityName, object, createdAlready);
    }
    
    @Override
    public void persistOnFlush(final String entityName, final Object object, final PersistContext copiedAlready) {
        this.delegate.persistOnFlush(entityName, object, copiedAlready);
    }
    
    @Override
    public void refresh(final String entityName, final Object object, final RefreshContext refreshedAlready) throws HibernateException {
        this.delegate.refresh(entityName, object, refreshedAlready);
    }
    
    @Override
    public void delete(final String entityName, final Object child, final boolean isCascadeDeleteEnabled, final DeleteContext transientEntities) {
        this.delegate.delete(entityName, child, isCascadeDeleteEnabled, transientEntities);
    }
    
    @Override
    public void removeOrphanBeforeUpdates(final String entityName, final Object child) {
        this.delegate.removeOrphanBeforeUpdates(entityName, child);
    }
    
    @Override
    public SessionImplementor getSession() {
        return this;
    }
    
    @Override
    public boolean useStreamForLobBinding() {
        return this.delegate.useStreamForLobBinding();
    }
    
    @Override
    public int getPreferredSqlTypeCodeForBoolean() {
        return this.delegate.getPreferredSqlTypeCodeForBoolean();
    }
    
    @Override
    public LobCreator getLobCreator() {
        return this.delegate.getLobCreator();
    }
    
    @Override
    public Integer getJdbcBatchSize() {
        return this.delegate.getJdbcBatchSize();
    }
    
    @Override
    public EventManager getEventManager() {
        return this.delegate.getEventManager();
    }
    
    @Override
    public void setJdbcBatchSize(final Integer jdbcBatchSize) {
        this.delegate.setJdbcBatchSize(jdbcBatchSize);
    }
    
    @Override
    public boolean isSubselectFetchingEnabled() {
        return this.delegate.isSubselectFetchingEnabled();
    }
    
    @Override
    public void setSubselectFetchingEnabled(final boolean enabled) {
        this.delegate.setSubselectFetchingEnabled(enabled);
    }
    
    @Override
    public int getFetchBatchSize() {
        return this.delegate.getFetchBatchSize();
    }
    
    @Override
    public void setFetchBatchSize(final int batchSize) {
        this.delegate.setFetchBatchSize(batchSize);
    }
    
    @Override
    public TimeZone getJdbcTimeZone() {
        return this.delegate.getJdbcTimeZone();
    }
}
