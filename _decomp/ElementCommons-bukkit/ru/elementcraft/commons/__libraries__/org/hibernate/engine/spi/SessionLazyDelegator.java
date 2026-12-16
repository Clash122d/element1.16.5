// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.TypedQuery;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.StoredProcedureQuery;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.EntityTransaction;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.CriteriaBuilder;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Metamodel;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.EntityManagerFactory;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.LockModeType;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaCriteriaInsert;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaCriteriaInsertSelect;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.MutationQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.SelectionQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.NativeQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.jdbc.ReturningWork;
import ru.elementcraft.commons.__libraries__.org.hibernate.jdbc.Work;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.HibernateCriteriaBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.procedure.ProcedureCall;
import ru.elementcraft.commons.__libraries__.org.hibernate.Transaction;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.CriteriaUpdate;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.CriteriaDelete;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.CriteriaQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.Query;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.EntityGraph;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.RootGraph;
import ru.elementcraft.commons.__libraries__.org.hibernate.SessionEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.SharedSessionBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.LobHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.UnknownProfileException;
import ru.elementcraft.commons.__libraries__.org.hibernate.stat.SessionStatistics;
import ru.elementcraft.commons.__libraries__.org.hibernate.Filter;
import ru.elementcraft.commons.__libraries__.org.hibernate.NaturalIdMultiLoadAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.SimpleNaturalIdLoadAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.NaturalIdLoadAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.MultiIdentifierLoadAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.IdentifierLoadAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.ReplicationMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.CacheStoreMode;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.CacheRetrieveMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.CacheMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.FlushMode;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.FlushModeType;
import ru.elementcraft.commons.__libraries__.org.hibernate.SessionFactory;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.Session;

public class SessionLazyDelegator implements Session
{
    private final Supplier<Session> lazySession;
    
    @Override
    public SessionFactory getFactory() {
        return this.lazySession.get().getFactory();
    }
    
    public SessionLazyDelegator(final Supplier<Session> lazySessionLookup) {
        this.lazySession = lazySessionLookup;
    }
    
    @Override
    public void flush() {
        this.lazySession.get().flush();
    }
    
    @Override
    public void setFlushMode(final FlushModeType flushMode) {
        this.lazySession.get().setFlushMode(flushMode);
    }
    
    @Override
    public void setHibernateFlushMode(final FlushMode flushMode) {
        this.lazySession.get().setHibernateFlushMode(flushMode);
    }
    
    @Override
    public FlushModeType getFlushMode() {
        return this.lazySession.get().getFlushMode();
    }
    
    @Override
    public FlushMode getHibernateFlushMode() {
        return this.lazySession.get().getHibernateFlushMode();
    }
    
    @Override
    public void setCacheMode(final CacheMode cacheMode) {
        this.lazySession.get().setCacheMode(cacheMode);
    }
    
    @Override
    public void setCacheRetrieveMode(final CacheRetrieveMode cacheRetrieveMode) {
        this.lazySession.get().setCacheRetrieveMode(cacheRetrieveMode);
    }
    
    @Override
    public void setCacheStoreMode(final CacheStoreMode cacheStoreMode) {
        this.lazySession.get().setCacheStoreMode(cacheStoreMode);
    }
    
    @Override
    public CacheStoreMode getCacheStoreMode() {
        return this.lazySession.get().getCacheStoreMode();
    }
    
    @Override
    public CacheRetrieveMode getCacheRetrieveMode() {
        return this.lazySession.get().getCacheRetrieveMode();
    }
    
    @Override
    public CacheMode getCacheMode() {
        return this.lazySession.get().getCacheMode();
    }
    
    @Override
    public SessionFactory getSessionFactory() {
        return this.lazySession.get().getSessionFactory();
    }
    
    @Override
    public void cancelQuery() {
        this.lazySession.get().cancelQuery();
    }
    
    @Override
    public boolean isDirty() {
        return this.lazySession.get().isDirty();
    }
    
    @Override
    public boolean isDefaultReadOnly() {
        return this.lazySession.get().isDefaultReadOnly();
    }
    
    @Override
    public void setDefaultReadOnly(final boolean readOnly) {
        this.lazySession.get().setDefaultReadOnly(readOnly);
    }
    
    @Override
    public Object getIdentifier(final Object object) {
        return this.lazySession.get().getIdentifier(object);
    }
    
    @Override
    public boolean contains(final String entityName, final Object object) {
        return this.lazySession.get().contains(entityName, object);
    }
    
    @Override
    public void detach(final Object object) {
        this.lazySession.get().detach(object);
    }
    
    @Override
    public void evict(final Object object) {
        this.lazySession.get().evict(object);
    }
    
    @Deprecated
    @Override
    public <T> T load(final Class<T> theClass, final Object id, final LockMode lockMode) {
        return this.lazySession.get().load(theClass, id, lockMode);
    }
    
    @Deprecated
    @Override
    public <T> T load(final Class<T> theClass, final Object id, final LockOptions lockOptions) {
        return this.lazySession.get().load(theClass, id, lockOptions);
    }
    
    @Deprecated
    @Override
    public Object load(final String entityName, final Object id, final LockMode lockMode) {
        return this.lazySession.get().load(entityName, id, lockMode);
    }
    
    @Deprecated
    @Override
    public Object load(final String entityName, final Object id, final LockOptions lockOptions) {
        return this.lazySession.get().load(entityName, id, lockOptions);
    }
    
    @Deprecated
    @Override
    public <T> T load(final Class<T> theClass, final Object id) {
        return this.lazySession.get().load(theClass, id);
    }
    
    @Deprecated
    @Override
    public Object load(final String entityName, final Object id) {
        return this.lazySession.get().load(entityName, id);
    }
    
    @Override
    public void load(final Object object, final Object id) {
        this.lazySession.get().load(object, id);
    }
    
    @Deprecated
    @Override
    public void replicate(final Object object, final ReplicationMode replicationMode) {
        this.lazySession.get().replicate(object, replicationMode);
    }
    
    @Deprecated
    @Override
    public void replicate(final String entityName, final Object object, final ReplicationMode replicationMode) {
        this.lazySession.get().replicate(entityName, object, replicationMode);
    }
    
    @Deprecated
    @Override
    public Object save(final Object object) {
        return this.lazySession.get().save(object);
    }
    
    @Deprecated
    @Override
    public Object save(final String entityName, final Object object) {
        return this.lazySession.get().save(entityName, object);
    }
    
    @Deprecated
    @Override
    public void saveOrUpdate(final Object object) {
        this.lazySession.get().saveOrUpdate(object);
    }
    
    @Deprecated
    @Override
    public void saveOrUpdate(final String entityName, final Object object) {
        this.lazySession.get().saveOrUpdate(entityName, object);
    }
    
    @Deprecated
    @Override
    public void update(final Object object) {
        this.lazySession.get().update(object);
    }
    
    @Deprecated
    @Override
    public void update(final String entityName, final Object object) {
        this.lazySession.get().update(entityName, object);
    }
    
    @Override
    public <T> T merge(final T object) {
        return this.lazySession.get().merge(object);
    }
    
    @Override
    public <T> T merge(final String entityName, final T object) {
        return this.lazySession.get().merge(entityName, object);
    }
    
    @Override
    public void persist(final Object object) {
        this.lazySession.get().persist(object);
    }
    
    @Override
    public void persist(final String entityName, final Object object) {
        this.lazySession.get().persist(entityName, object);
    }
    
    @Deprecated
    @Override
    public void delete(final Object object) {
        this.lazySession.get().delete(object);
    }
    
    @Deprecated
    @Override
    public void delete(final String entityName, final Object object) {
        this.lazySession.get().delete(entityName, object);
    }
    
    @Override
    public void lock(final Object object, final LockMode lockMode) {
        this.lazySession.get().lock(object, lockMode);
    }
    
    @Deprecated
    @Override
    public void lock(final String entityName, final Object object, final LockMode lockMode) {
        this.lazySession.get().lock(entityName, object, lockMode);
    }
    
    @Override
    public void lock(final Object object, final LockOptions lockOptions) {
        this.lazySession.get().lock(object, lockOptions);
    }
    
    @Deprecated
    @Override
    public LockRequest buildLockRequest(final LockOptions lockOptions) {
        return this.lazySession.get().buildLockRequest(lockOptions);
    }
    
    @Override
    public void refresh(final Object object) {
        this.lazySession.get().refresh(object);
    }
    
    @Deprecated
    @Override
    public void refresh(final String entityName, final Object object) {
        this.lazySession.get().refresh(entityName, object);
    }
    
    @Override
    public void refresh(final Object object, final LockMode lockMode) {
        this.lazySession.get().refresh(object, lockMode);
    }
    
    @Override
    public void refresh(final Object object, final LockOptions lockOptions) {
        this.lazySession.get().refresh(object, lockOptions);
    }
    
    @Deprecated
    @Override
    public void refresh(final String entityName, final Object object, final LockOptions lockOptions) {
        this.lazySession.get().refresh(entityName, object, lockOptions);
    }
    
    @Override
    public void remove(final Object object) {
        this.lazySession.get().remove(object);
    }
    
    @Override
    public LockMode getCurrentLockMode(final Object object) {
        return this.lazySession.get().getCurrentLockMode(object);
    }
    
    @Override
    public void clear() {
        this.lazySession.get().clear();
    }
    
    @Override
    public <T> T get(final Class<T> entityType, final Object id) {
        return this.lazySession.get().get(entityType, id);
    }
    
    @Override
    public <T> T get(final Class<T> entityType, final Object id, final LockMode lockMode) {
        return this.lazySession.get().get(entityType, id, lockMode);
    }
    
    @Override
    public <T> T get(final Class<T> entityType, final Object id, final LockOptions lockOptions) {
        return this.lazySession.get().get(entityType, id, lockOptions);
    }
    
    @Override
    public Object get(final String entityName, final Object id) {
        return this.lazySession.get().get(entityName, id);
    }
    
    @Override
    public Object get(final String entityName, final Object id, final LockMode lockMode) {
        return this.lazySession.get().get(entityName, id, lockMode);
    }
    
    @Override
    public Object get(final String entityName, final Object id, final LockOptions lockOptions) {
        return this.lazySession.get().get(entityName, id, lockOptions);
    }
    
    @Override
    public String getEntityName(final Object object) {
        return this.lazySession.get().getEntityName(object);
    }
    
    @Override
    public <T> T getReference(final Class<T> entityType, final Object id) {
        return this.lazySession.get().getReference(entityType, id);
    }
    
    @Override
    public Object getReference(final String entityName, final Object id) {
        return this.lazySession.get().getReference(entityName, id);
    }
    
    @Override
    public <T> T getReference(final T object) {
        return this.lazySession.get().getReference(object);
    }
    
    @Override
    public <T> IdentifierLoadAccess<T> byId(final String entityName) {
        return this.lazySession.get().byId(entityName);
    }
    
    @Override
    public <T> MultiIdentifierLoadAccess<T> byMultipleIds(final Class<T> entityClass) {
        return this.lazySession.get().byMultipleIds(entityClass);
    }
    
    @Override
    public <T> MultiIdentifierLoadAccess<T> byMultipleIds(final String entityName) {
        return this.lazySession.get().byMultipleIds(entityName);
    }
    
    @Override
    public <T> IdentifierLoadAccess<T> byId(final Class<T> entityClass) {
        return this.lazySession.get().byId(entityClass);
    }
    
    @Override
    public <T> NaturalIdLoadAccess<T> byNaturalId(final String entityName) {
        return this.lazySession.get().byNaturalId(entityName);
    }
    
    @Override
    public <T> NaturalIdLoadAccess<T> byNaturalId(final Class<T> entityClass) {
        return this.lazySession.get().byNaturalId(entityClass);
    }
    
    @Override
    public <T> SimpleNaturalIdLoadAccess<T> bySimpleNaturalId(final String entityName) {
        return this.lazySession.get().bySimpleNaturalId(entityName);
    }
    
    @Override
    public <T> SimpleNaturalIdLoadAccess<T> bySimpleNaturalId(final Class<T> entityClass) {
        return this.lazySession.get().bySimpleNaturalId(entityClass);
    }
    
    @Override
    public <T> NaturalIdMultiLoadAccess<T> byMultipleNaturalId(final Class<T> entityClass) {
        return this.lazySession.get().byMultipleNaturalId(entityClass);
    }
    
    @Override
    public <T> NaturalIdMultiLoadAccess<T> byMultipleNaturalId(final String entityName) {
        return this.lazySession.get().byMultipleNaturalId(entityName);
    }
    
    @Override
    public Filter enableFilter(final String filterName) {
        return this.lazySession.get().enableFilter(filterName);
    }
    
    @Override
    public Filter getEnabledFilter(final String filterName) {
        return this.lazySession.get().getEnabledFilter(filterName);
    }
    
    @Override
    public void disableFilter(final String filterName) {
        this.lazySession.get().disableFilter(filterName);
    }
    
    @Override
    public SessionStatistics getStatistics() {
        return this.lazySession.get().getStatistics();
    }
    
    @Override
    public boolean isReadOnly(final Object entityOrProxy) {
        return this.lazySession.get().isReadOnly(entityOrProxy);
    }
    
    @Override
    public void setReadOnly(final Object entityOrProxy, final boolean readOnly) {
        this.lazySession.get().setReadOnly(entityOrProxy, readOnly);
    }
    
    @Override
    public boolean isFetchProfileEnabled(final String name) throws UnknownProfileException {
        return this.lazySession.get().isFetchProfileEnabled(name);
    }
    
    @Override
    public void enableFetchProfile(final String name) throws UnknownProfileException {
        this.lazySession.get().enableFetchProfile(name);
    }
    
    @Override
    public void disableFetchProfile(final String name) throws UnknownProfileException {
        this.lazySession.get().disableFetchProfile(name);
    }
    
    @Override
    public LobHelper getLobHelper() {
        return this.lazySession.get().getLobHelper();
    }
    
    @Override
    public SharedSessionBuilder sessionWithOptions() {
        return this.lazySession.get().sessionWithOptions();
    }
    
    @Override
    public void addEventListeners(final SessionEventListener... listeners) {
        this.lazySession.get().addEventListeners(listeners);
    }
    
    @Override
    public <T> RootGraph<T> createEntityGraph(final Class<T> rootType) {
        return this.lazySession.get().createEntityGraph(rootType);
    }
    
    @Override
    public RootGraph<?> createEntityGraph(final String graphName) {
        return this.lazySession.get().createEntityGraph(graphName);
    }
    
    @Override
    public <T> RootGraph<T> createEntityGraph(final Class<T> rootType, final String graphName) {
        return this.lazySession.get().createEntityGraph(rootType, graphName);
    }
    
    @Override
    public RootGraph<?> getEntityGraph(final String graphName) {
        return this.lazySession.get().getEntityGraph(graphName);
    }
    
    @Override
    public <T> List<EntityGraph<? super T>> getEntityGraphs(final Class<T> entityClass) {
        return this.lazySession.get().getEntityGraphs(entityClass);
    }
    
    @Override
    public <R> Query<R> createQuery(final String queryString, final Class<R> resultClass) {
        return this.lazySession.get().createQuery(queryString, resultClass);
    }
    
    @Deprecated
    @Override
    public Query createQuery(final String queryString) {
        return this.lazySession.get().createQuery(queryString);
    }
    
    @Override
    public <R> Query<R> createNamedQuery(final String name, final Class<R> resultClass) {
        return this.lazySession.get().createNamedQuery(name, resultClass);
    }
    
    @Deprecated
    @Override
    public Query createNamedQuery(final String name) {
        return this.lazySession.get().createNamedQuery(name);
    }
    
    @Override
    public <R> Query<R> createQuery(final CriteriaQuery<R> criteriaQuery) {
        return this.lazySession.get().createQuery(criteriaQuery);
    }
    
    @Deprecated
    @Override
    public Query createQuery(final CriteriaDelete deleteQuery) {
        return this.lazySession.get().createQuery(deleteQuery);
    }
    
    @Deprecated
    @Override
    public Query createQuery(final CriteriaUpdate updateQuery) {
        return this.lazySession.get().createQuery(updateQuery);
    }
    
    @Override
    public String getTenantIdentifier() {
        return this.lazySession.get().getTenantIdentifier();
    }
    
    @Override
    public Object getTenantIdentifierValue() {
        return this.lazySession.get().getTenantIdentifierValue();
    }
    
    @Override
    public void close() throws HibernateException {
        this.lazySession.get().close();
    }
    
    @Override
    public boolean isOpen() {
        return this.lazySession.get().isOpen();
    }
    
    @Override
    public boolean isConnected() {
        return this.lazySession.get().isConnected();
    }
    
    @Override
    public Transaction beginTransaction() {
        return this.lazySession.get().beginTransaction();
    }
    
    @Override
    public Transaction getTransaction() {
        return this.lazySession.get().getTransaction();
    }
    
    @Override
    public ProcedureCall getNamedProcedureCall(final String name) {
        return this.lazySession.get().getNamedProcedureCall(name);
    }
    
    @Override
    public ProcedureCall createStoredProcedureCall(final String procedureName) {
        return this.lazySession.get().createStoredProcedureCall(procedureName);
    }
    
    @Override
    public ProcedureCall createStoredProcedureCall(final String procedureName, final Class<?>... resultClasses) {
        return this.lazySession.get().createStoredProcedureCall(procedureName, resultClasses);
    }
    
    @Override
    public ProcedureCall createStoredProcedureCall(final String procedureName, final String... resultSetMappings) {
        return this.lazySession.get().createStoredProcedureCall(procedureName, resultSetMappings);
    }
    
    @Override
    public ProcedureCall createNamedStoredProcedureQuery(final String name) {
        return this.lazySession.get().createNamedStoredProcedureQuery(name);
    }
    
    @Override
    public ProcedureCall createStoredProcedureQuery(final String procedureName) {
        return this.lazySession.get().createStoredProcedureQuery(procedureName);
    }
    
    @Override
    public ProcedureCall createStoredProcedureQuery(final String procedureName, final Class... resultClasses) {
        return this.lazySession.get().createStoredProcedureQuery(procedureName, (Class<?>[])resultClasses);
    }
    
    @Override
    public ProcedureCall createStoredProcedureQuery(final String procedureName, final String... resultSetMappings) {
        return this.lazySession.get().createStoredProcedureQuery(procedureName, resultSetMappings);
    }
    
    @Override
    public Integer getJdbcBatchSize() {
        return this.lazySession.get().getJdbcBatchSize();
    }
    
    @Override
    public void setJdbcBatchSize(final Integer jdbcBatchSize) {
        this.lazySession.get().setJdbcBatchSize(jdbcBatchSize);
    }
    
    @Override
    public int getFetchBatchSize() {
        return this.lazySession.get().getFetchBatchSize();
    }
    
    @Override
    public void setFetchBatchSize(final int batchSize) {
        this.lazySession.get().setFetchBatchSize(batchSize);
    }
    
    @Override
    public boolean isSubselectFetchingEnabled() {
        return this.lazySession.get().isSubselectFetchingEnabled();
    }
    
    @Override
    public void setSubselectFetchingEnabled(final boolean enabled) {
        this.lazySession.get().setSubselectFetchingEnabled(enabled);
    }
    
    @Override
    public HibernateCriteriaBuilder getCriteriaBuilder() {
        return this.lazySession.get().getCriteriaBuilder();
    }
    
    @Override
    public void doWork(final Work work) throws HibernateException {
        this.lazySession.get().doWork(work);
    }
    
    @Override
    public <T> T doReturningWork(final ReturningWork<T> work) throws HibernateException {
        return this.lazySession.get().doReturningWork(work);
    }
    
    @Deprecated
    @Override
    public NativeQuery createNativeQuery(final String sqlString) {
        return this.lazySession.get().createNativeQuery(sqlString);
    }
    
    @Override
    public NativeQuery createNativeQuery(final String sqlString, final Class resultClass) {
        return this.lazySession.get().createNativeQuery(sqlString, (Class<Object>)resultClass);
    }
    
    @Override
    public <R> NativeQuery<R> createNativeQuery(final String sqlString, final Class<R> resultClass, final String tableAlias) {
        return this.lazySession.get().createNativeQuery(sqlString, resultClass, tableAlias);
    }
    
    @Deprecated
    @Override
    public NativeQuery createNativeQuery(final String sqlString, final String resultSetMappingName) {
        return this.lazySession.get().createNativeQuery(sqlString, resultSetMappingName);
    }
    
    @Override
    public <R> NativeQuery<R> createNativeQuery(final String sqlString, final String resultSetMappingName, final Class<R> resultClass) {
        return this.lazySession.get().createNativeQuery(sqlString, resultSetMappingName, resultClass);
    }
    
    @Override
    public SelectionQuery<?> createSelectionQuery(final String hqlString) {
        return this.lazySession.get().createSelectionQuery(hqlString);
    }
    
    @Override
    public <R> SelectionQuery<R> createSelectionQuery(final String hqlString, final Class<R> resultType) {
        return this.lazySession.get().createSelectionQuery(hqlString, resultType);
    }
    
    @Override
    public <R> SelectionQuery<R> createSelectionQuery(final CriteriaQuery<R> criteria) {
        return this.lazySession.get().createSelectionQuery(criteria);
    }
    
    @Override
    public MutationQuery createMutationQuery(final String hqlString) {
        return this.lazySession.get().createMutationQuery(hqlString);
    }
    
    @Override
    public MutationQuery createMutationQuery(final CriteriaUpdate updateQuery) {
        return this.lazySession.get().createMutationQuery(updateQuery);
    }
    
    @Override
    public MutationQuery createMutationQuery(final CriteriaDelete deleteQuery) {
        return this.lazySession.get().createMutationQuery(deleteQuery);
    }
    
    @Override
    public MutationQuery createMutationQuery(final JpaCriteriaInsertSelect insertSelect) {
        return this.lazySession.get().createMutationQuery(insertSelect);
    }
    
    @Override
    public MutationQuery createMutationQuery(final JpaCriteriaInsert insertSelect) {
        return this.lazySession.get().createMutationQuery(insertSelect);
    }
    
    @Override
    public MutationQuery createNativeMutationQuery(final String sqlString) {
        return this.lazySession.get().createNativeMutationQuery(sqlString);
    }
    
    @Override
    public SelectionQuery<?> createNamedSelectionQuery(final String name) {
        return this.lazySession.get().createNamedSelectionQuery(name);
    }
    
    @Override
    public <R> SelectionQuery<R> createNamedSelectionQuery(final String name, final Class<R> resultType) {
        return this.lazySession.get().createNamedSelectionQuery(name, resultType);
    }
    
    @Override
    public MutationQuery createNamedMutationQuery(final String name) {
        return this.lazySession.get().createNamedMutationQuery(name);
    }
    
    @Deprecated
    @Override
    public Query getNamedQuery(final String queryName) {
        return this.lazySession.get().getNamedQuery(queryName);
    }
    
    @Deprecated
    @Override
    public NativeQuery getNamedNativeQuery(final String name) {
        return this.lazySession.get().getNamedNativeQuery(name);
    }
    
    @Deprecated
    @Override
    public NativeQuery getNamedNativeQuery(final String name, final String resultSetMapping) {
        return this.lazySession.get().getNamedNativeQuery(name, resultSetMapping);
    }
    
    @Override
    public <T> T find(final Class<T> entityClass, final Object primaryKey) {
        return this.lazySession.get().find(entityClass, primaryKey);
    }
    
    @Override
    public <T> T find(final Class<T> entityClass, final Object primaryKey, final Map<String, Object> properties) {
        return this.lazySession.get().find(entityClass, primaryKey, properties);
    }
    
    @Override
    public <T> T find(final Class<T> entityClass, final Object primaryKey, final LockModeType lockMode) {
        return this.lazySession.get().find(entityClass, primaryKey, lockMode);
    }
    
    @Override
    public <T> T find(final Class<T> entityClass, final Object primaryKey, final LockModeType lockMode, final Map<String, Object> properties) {
        return this.lazySession.get().find(entityClass, primaryKey, lockMode, properties);
    }
    
    @Override
    public void lock(final Object entity, final LockModeType lockMode) {
        this.lazySession.get().lock(entity, lockMode);
    }
    
    @Override
    public void lock(final Object entity, final LockModeType lockMode, final Map<String, Object> properties) {
        this.lazySession.get().lock(entity, lockMode, properties);
    }
    
    @Override
    public void refresh(final Object entity, final Map<String, Object> properties) {
        this.lazySession.get().refresh(entity, properties);
    }
    
    @Override
    public void refresh(final Object entity, final LockModeType lockMode) {
        this.lazySession.get().refresh(entity, lockMode);
    }
    
    @Override
    public void refresh(final Object entity, final LockModeType lockMode, final Map<String, Object> properties) {
        this.lazySession.get().refresh(entity, lockMode, properties);
    }
    
    @Override
    public boolean contains(final Object entity) {
        return this.lazySession.get().contains(entity);
    }
    
    @Override
    public LockModeType getLockMode(final Object entity) {
        return this.lazySession.get().getLockMode(entity);
    }
    
    @Override
    public void setProperty(final String propertyName, final Object value) {
        this.lazySession.get().setProperty(propertyName, value);
    }
    
    @Override
    public Map<String, Object> getProperties() {
        return this.lazySession.get().getProperties();
    }
    
    @Override
    public void joinTransaction() {
        this.lazySession.get().joinTransaction();
    }
    
    @Override
    public boolean isJoinedToTransaction() {
        return this.lazySession.get().isJoinedToTransaction();
    }
    
    @Override
    public <T> T unwrap(final Class<T> cls) {
        if (cls.isAssignableFrom(Session.class)) {
            return (T)this;
        }
        return this.lazySession.get().unwrap(cls);
    }
    
    @Override
    public Object getDelegate() {
        return this.lazySession.get().getDelegate();
    }
    
    @Override
    public EntityManagerFactory getEntityManagerFactory() {
        return this.lazySession.get().getEntityManagerFactory();
    }
    
    @Override
    public Metamodel getMetamodel() {
        return this.lazySession.get().getMetamodel();
    }
}
