// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jakarta.persistence;

import java.util.List;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Metamodel;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.CriteriaBuilder;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.CriteriaDelete;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.CriteriaUpdate;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.CriteriaQuery;
import java.util.Map;

public interface EntityManager extends AutoCloseable
{
    void persist(final Object p0);
    
     <T> T merge(final T p0);
    
    void remove(final Object p0);
    
     <T> T find(final Class<T> p0, final Object p1);
    
     <T> T find(final Class<T> p0, final Object p1, final Map<String, Object> p2);
    
     <T> T find(final Class<T> p0, final Object p1, final LockModeType p2);
    
     <T> T find(final Class<T> p0, final Object p1, final LockModeType p2, final Map<String, Object> p3);
    
     <T> T getReference(final Class<T> p0, final Object p1);
    
    void flush();
    
    void setFlushMode(final FlushModeType p0);
    
    FlushModeType getFlushMode();
    
    void lock(final Object p0, final LockModeType p1);
    
    void lock(final Object p0, final LockModeType p1, final Map<String, Object> p2);
    
    void refresh(final Object p0);
    
    void refresh(final Object p0, final Map<String, Object> p1);
    
    void refresh(final Object p0, final LockModeType p1);
    
    void refresh(final Object p0, final LockModeType p1, final Map<String, Object> p2);
    
    void clear();
    
    void detach(final Object p0);
    
    boolean contains(final Object p0);
    
    LockModeType getLockMode(final Object p0);
    
    void setProperty(final String p0, final Object p1);
    
    Map<String, Object> getProperties();
    
    Query createQuery(final String p0);
    
     <T> TypedQuery<T> createQuery(final CriteriaQuery<T> p0);
    
    Query createQuery(final CriteriaUpdate p0);
    
    Query createQuery(final CriteriaDelete p0);
    
     <T> TypedQuery<T> createQuery(final String p0, final Class<T> p1);
    
    Query createNamedQuery(final String p0);
    
     <T> TypedQuery<T> createNamedQuery(final String p0, final Class<T> p1);
    
    Query createNativeQuery(final String p0);
    
    Query createNativeQuery(final String p0, final Class p1);
    
    Query createNativeQuery(final String p0, final String p1);
    
    StoredProcedureQuery createNamedStoredProcedureQuery(final String p0);
    
    StoredProcedureQuery createStoredProcedureQuery(final String p0);
    
    StoredProcedureQuery createStoredProcedureQuery(final String p0, final Class... p1);
    
    StoredProcedureQuery createStoredProcedureQuery(final String p0, final String... p1);
    
    void joinTransaction();
    
    boolean isJoinedToTransaction();
    
     <T> T unwrap(final Class<T> p0);
    
    Object getDelegate();
    
    void close();
    
    boolean isOpen();
    
    EntityTransaction getTransaction();
    
    EntityManagerFactory getEntityManagerFactory();
    
    CriteriaBuilder getCriteriaBuilder();
    
    Metamodel getMetamodel();
    
     <T> EntityGraph<T> createEntityGraph(final Class<T> p0);
    
    EntityGraph<?> createEntityGraph(final String p0);
    
    EntityGraph<?> getEntityGraph(final String p0);
    
     <T> List<EntityGraph<? super T>> getEntityGraphs(final Class<T> p0);
}
