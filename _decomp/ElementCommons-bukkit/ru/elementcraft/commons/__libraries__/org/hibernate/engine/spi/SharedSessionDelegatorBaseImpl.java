// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.Query;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.NativeQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.SessionFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.Filter;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.EntityGraph;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.RootGraph;
import java.util.TimeZone;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.LobCreator;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.spi.TransactionCoordinator;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.connections.spi.JdbcConnectionAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.jdbc.spi.JdbcSessionContext;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.FlushMode;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.FlushModeType;
import ru.elementcraft.commons.__libraries__.org.hibernate.CacheMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentCollection;
import ru.elementcraft.commons.__libraries__.org.hibernate.Interceptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.CacheTransactionSynchronization;
import java.util.UUID;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.JdbcServices;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.JdbcCoordinator;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.LobCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventManager;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.HibernateCriteriaBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.Transaction;
import ru.elementcraft.commons.__libraries__.org.hibernate.jdbc.ReturningWork;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.jdbc.Work;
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
import ru.elementcraft.commons.__libraries__.org.hibernate.SharedSessionContract;

public class SharedSessionDelegatorBaseImpl implements SharedSessionContractImplementor
{
    protected final SharedSessionContractImplementor delegate;
    
    public SharedSessionDelegatorBaseImpl(final SessionImplementor delegate) {
        this.delegate = delegate;
    }
    
    protected SharedSessionContract delegate() {
        return this.delegate;
    }
    
    @Override
    public String getTenantIdentifier() {
        return this.delegate.getTenantIdentifier();
    }
    
    @Override
    public Object getTenantIdentifierValue() {
        return this.delegate.getTenantIdentifierValue();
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
    public ProcedureCall createStoredProcedureQuery(final String procedureName, final Class<?>... resultClasses) {
        return this.delegate.createStoredProcedureQuery(procedureName, resultClasses);
    }
    
    @Override
    public ProcedureCall createStoredProcedureQuery(final String procedureName, final String... resultSetMappings) {
        return this.delegate.createStoredProcedureQuery(procedureName, resultSetMappings);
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
    public void doWork(final Work work) throws HibernateException {
        this.delegate.doWork(work);
    }
    
    @Override
    public <T> T doReturningWork(final ReturningWork<T> work) throws HibernateException {
        return this.delegate.doReturningWork(work);
    }
    
    @Override
    public void close() throws HibernateException {
        this.delegate.close();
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
    public Transaction beginTransaction() {
        return this.delegate.beginTransaction();
    }
    
    @Override
    public Transaction getTransaction() {
        return this.delegate.getTransaction();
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
    public HibernateCriteriaBuilder getCriteriaBuilder() {
        return this.delegate.getCriteriaBuilder();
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
    public <T> T execute(final LobCreationContext.Callback<T> callback) {
        return this.delegate.execute(callback);
    }
    
    @Override
    public SessionFactoryImplementor getFactory() {
        return this.delegate.getFactory();
    }
    
    @Override
    public SessionEventListenerManager getEventListenerManager() {
        return this.delegate.getEventListenerManager();
    }
    
    @Override
    public PersistenceContext getPersistenceContext() {
        return this.delegate.getPersistenceContext();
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
    public UUID getSessionIdentifier() {
        return this.delegate.getSessionIdentifier();
    }
    
    @Override
    public boolean isClosed() {
        return this.delegate.isClosed();
    }
    
    @Override
    public void checkOpen(final boolean markForRollbackIfClosed) {
        this.delegate.checkOpen(markForRollbackIfClosed);
    }
    
    @Override
    public void prepareForQueryExecution(final boolean requiresTxn) {
        this.delegate.prepareForQueryExecution(requiresTxn);
    }
    
    @Override
    public void markForRollbackOnly() {
        this.delegate.markForRollbackOnly();
    }
    
    @Override
    public CacheTransactionSynchronization getCacheTransactionSynchronization() {
        return this.delegate.getCacheTransactionSynchronization();
    }
    
    @Override
    public boolean isTransactionInProgress() {
        return this.delegate.isTransactionInProgress();
    }
    
    @Override
    public Transaction accessTransaction() {
        return this.delegate.accessTransaction();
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
    public Object instantiate(final EntityPersister persister, final Object id) throws HibernateException {
        return this.delegate.instantiate(persister, id);
    }
    
    @Override
    public boolean isDefaultReadOnly() {
        return this.delegate.isDefaultReadOnly();
    }
    
    @Override
    public CacheMode getCacheMode() {
        return this.delegate.getCacheMode();
    }
    
    @Override
    public void setCacheMode(final CacheMode cm) {
        this.delegate.setCacheMode(cm);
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
    public FlushModeType getFlushMode() {
        return this.delegate.getFlushMode();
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
    public void flush() {
        this.delegate.flush();
    }
    
    @Override
    public void afterScrollOperation() {
        this.delegate.afterScrollOperation();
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
    public JdbcSessionContext getJdbcSessionContext() {
        return this.delegate.getJdbcSessionContext();
    }
    
    @Override
    public JdbcConnectionAccess getJdbcConnectionAccess() {
        return this.delegate.getJdbcConnectionAccess();
    }
    
    @Override
    public TransactionCoordinator getTransactionCoordinator() {
        return this.delegate.getTransactionCoordinator();
    }
    
    @Override
    public void startTransactionBoundary() {
        this.delegate.startTransactionBoundary();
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
    public boolean shouldAutoJoinTransaction() {
        return this.delegate.shouldAutoJoinTransaction();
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
    public TimeZone getJdbcTimeZone() {
        return this.delegate.getJdbcTimeZone();
    }
    
    @Override
    public <T> RootGraph<T> createEntityGraph(final Class<T> rootType) {
        return this.delegate.createEntityGraph(rootType);
    }
    
    @Override
    public RootGraph<?> createEntityGraph(final String graphName) {
        return this.delegate.createEntityGraph(graphName);
    }
    
    @Override
    public <T> RootGraph<T> createEntityGraph(final Class<T> rootType, final String graphName) {
        return this.delegate.createEntityGraph(rootType, graphName);
    }
    
    @Override
    public RootGraph<?> getEntityGraph(final String graphName) {
        return this.delegate.getEntityGraph(graphName);
    }
    
    @Override
    public <T> List<EntityGraph<? super T>> getEntityGraphs(final Class<T> entityClass) {
        return this.delegate.getEntityGraphs(entityClass);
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
}
