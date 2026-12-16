// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.PessimisticLockScope;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.TypedQuery;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.CriteriaUpdate;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.CriteriaDelete;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.CriteriaQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.Query;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.EntityGraph;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.RootGraph;
import ru.elementcraft.commons.__libraries__.org.hibernate.stat.SessionStatistics;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.CacheRetrieveMode;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.CacheStoreMode;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.FlushModeType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.EntityManager;

public interface Session extends SharedSessionContract, EntityManager
{
    void flush();
    
    void setFlushMode(final FlushModeType p0);
    
    void setHibernateFlushMode(final FlushMode p0);
    
    FlushModeType getFlushMode();
    
    FlushMode getHibernateFlushMode();
    
    void setCacheMode(final CacheMode p0);
    
    CacheMode getCacheMode();
    
    CacheStoreMode getCacheStoreMode();
    
    CacheRetrieveMode getCacheRetrieveMode();
    
    void setCacheStoreMode(final CacheStoreMode p0);
    
    void setCacheRetrieveMode(final CacheRetrieveMode p0);
    
    int getFetchBatchSize();
    
    void setFetchBatchSize(final int p0);
    
    boolean isSubselectFetchingEnabled();
    
    void setSubselectFetchingEnabled(final boolean p0);
    
    SessionFactory getSessionFactory();
    
    void cancelQuery();
    
    boolean isDirty();
    
    boolean isDefaultReadOnly();
    
    void setDefaultReadOnly(final boolean p0);
    
    Object getIdentifier(final Object p0);
    
    boolean contains(final String p0, final Object p1);
    
    void detach(final Object p0);
    
    void evict(final Object p0);
    
    @Deprecated(since = "6.0")
     <T> T load(final Class<T> p0, final Object p1, final LockMode p2);
    
    @Deprecated(since = "6.0")
     <T> T load(final Class<T> p0, final Object p1, final LockOptions p2);
    
    @Deprecated(since = "6.0")
    Object load(final String p0, final Object p1, final LockMode p2);
    
    @Deprecated(since = "6.0")
    Object load(final String p0, final Object p1, final LockOptions p2);
    
    @Deprecated(since = "6.0")
     <T> T load(final Class<T> p0, final Object p1);
    
    @Deprecated(since = "6.0")
    Object load(final String p0, final Object p1);
    
    void load(final Object p0, final Object p1);
    
    @Deprecated(since = "6.0")
    void replicate(final Object p0, final ReplicationMode p1);
    
    @Deprecated(since = "6.0")
    void replicate(final String p0, final Object p1, final ReplicationMode p2);
    
    @Deprecated(since = "6.0")
    Object save(final Object p0);
    
    @Deprecated(since = "6.0")
    Object save(final String p0, final Object p1);
    
    @Deprecated(since = "6.0")
    void saveOrUpdate(final Object p0);
    
    @Deprecated(since = "6.0")
    void saveOrUpdate(final String p0, final Object p1);
    
    @Deprecated(since = "6.0")
    void update(final Object p0);
    
    @Deprecated(since = "6.0")
    void update(final String p0, final Object p1);
    
     <T> T merge(final T p0);
    
     <T> T merge(final String p0, final T p1);
    
    void persist(final Object p0);
    
    void persist(final String p0, final Object p1);
    
    @Deprecated(since = "6.0")
    void delete(final Object p0);
    
    @Deprecated(since = "6.0")
    void delete(final String p0, final Object p1);
    
    void lock(final Object p0, final LockMode p1);
    
    void lock(final Object p0, final LockOptions p1);
    
    @Deprecated(since = "6.2")
    void lock(final String p0, final Object p1, final LockMode p2);
    
    @Deprecated(since = "6.2")
    LockRequest buildLockRequest(final LockOptions p0);
    
    void refresh(final Object p0);
    
    @Deprecated(since = "6.0")
    void refresh(final String p0, final Object p1);
    
    void refresh(final Object p0, final LockMode p1);
    
    void refresh(final Object p0, final LockOptions p1);
    
    @Deprecated(since = "6.0")
    void refresh(final String p0, final Object p1, final LockOptions p2);
    
    void remove(final Object p0);
    
    LockMode getCurrentLockMode(final Object p0);
    
    void clear();
    
     <T> T get(final Class<T> p0, final Object p1);
    
     <T> T get(final Class<T> p0, final Object p1, final LockMode p2);
    
     <T> T get(final Class<T> p0, final Object p1, final LockOptions p2);
    
    Object get(final String p0, final Object p1);
    
    Object get(final String p0, final Object p1, final LockMode p2);
    
    Object get(final String p0, final Object p1, final LockOptions p2);
    
    String getEntityName(final Object p0);
    
     <T> T getReference(final Class<T> p0, final Object p1);
    
    Object getReference(final String p0, final Object p1);
    
     <T> T getReference(final T p0);
    
     <T> IdentifierLoadAccess<T> byId(final Class<T> p0);
    
     <T> IdentifierLoadAccess<T> byId(final String p0);
    
     <T> MultiIdentifierLoadAccess<T> byMultipleIds(final Class<T> p0);
    
     <T> MultiIdentifierLoadAccess<T> byMultipleIds(final String p0);
    
     <T> NaturalIdLoadAccess<T> byNaturalId(final Class<T> p0);
    
     <T> NaturalIdLoadAccess<T> byNaturalId(final String p0);
    
     <T> SimpleNaturalIdLoadAccess<T> bySimpleNaturalId(final Class<T> p0);
    
     <T> SimpleNaturalIdLoadAccess<T> bySimpleNaturalId(final String p0);
    
     <T> NaturalIdMultiLoadAccess<T> byMultipleNaturalId(final Class<T> p0);
    
     <T> NaturalIdMultiLoadAccess<T> byMultipleNaturalId(final String p0);
    
    Filter enableFilter(final String p0);
    
    Filter getEnabledFilter(final String p0);
    
    void disableFilter(final String p0);
    
    SessionStatistics getStatistics();
    
    boolean isReadOnly(final Object p0);
    
    void setReadOnly(final Object p0, final boolean p1);
    
    boolean isFetchProfileEnabled(final String p0) throws UnknownProfileException;
    
    void enableFetchProfile(final String p0) throws UnknownProfileException;
    
    void disableFetchProfile(final String p0) throws UnknownProfileException;
    
    LobHelper getLobHelper();
    
    SharedSessionBuilder sessionWithOptions();
    
    void addEventListeners(final SessionEventListener... p0);
    
     <T> RootGraph<T> createEntityGraph(final Class<T> p0);
    
    RootGraph<?> createEntityGraph(final String p0);
    
    RootGraph<?> getEntityGraph(final String p0);
    
     <T> List<EntityGraph<? super T>> getEntityGraphs(final Class<T> p0);
    
     <R> Query<R> createQuery(final String p0, final Class<R> p1);
    
    @Deprecated
    Query createQuery(final String p0);
    
     <R> Query<R> createNamedQuery(final String p0, final Class<R> p1);
    
    @Deprecated
    Query createNamedQuery(final String p0);
    
     <R> Query<R> createQuery(final CriteriaQuery<R> p0);
    
    @Deprecated(since = "6.0")
    Query createQuery(final CriteriaDelete p0);
    
    @Deprecated(since = "6.0")
    Query createQuery(final CriteriaUpdate p0);
    
    @Deprecated(since = "6.2")
    public interface LockRequest
    {
        public static final int PESSIMISTIC_NO_WAIT = 0;
        public static final int PESSIMISTIC_WAIT_FOREVER = -1;
        
        LockMode getLockMode();
        
        LockRequest setLockMode(final LockMode p0);
        
        int getTimeOut();
        
        LockRequest setTimeOut(final int p0);
        
        @Deprecated(since = "6.2")
        boolean getScope();
        
        default PessimisticLockScope getLockScope() {
            return this.getScope() ? PessimisticLockScope.EXTENDED : PessimisticLockScope.NORMAL;
        }
        
        @Deprecated(since = "6.2")
        LockRequest setScope(final boolean p0);
        
        default LockRequest setLockScope(final PessimisticLockScope scope) {
            return this.setScope(scope == PessimisticLockScope.EXTENDED);
        }
        
        @Deprecated(since = "6.2")
        void lock(final String p0, final Object p1);
        
        void lock(final Object p0);
    }
}
