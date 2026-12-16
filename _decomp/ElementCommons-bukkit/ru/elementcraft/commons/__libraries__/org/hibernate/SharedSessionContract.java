// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.EntityGraph;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.RootGraph;
import ru.elementcraft.commons.__libraries__.org.hibernate.jdbc.ReturningWork;
import ru.elementcraft.commons.__libraries__.org.hibernate.jdbc.Work;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.HibernateCriteriaBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.procedure.ProcedureCall;
import java.io.Serializable;
import java.io.Closeable;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.QueryProducer;

public interface SharedSessionContract extends QueryProducer, Closeable, Serializable
{
    String getTenantIdentifier();
    
    Object getTenantIdentifierValue();
    
    void close() throws HibernateException;
    
    boolean isOpen();
    
    boolean isConnected();
    
    Transaction beginTransaction();
    
    Transaction getTransaction();
    
    void joinTransaction();
    
    boolean isJoinedToTransaction();
    
    ProcedureCall getNamedProcedureCall(final String p0);
    
    ProcedureCall createStoredProcedureCall(final String p0);
    
    ProcedureCall createStoredProcedureCall(final String p0, final Class<?>... p1);
    
    ProcedureCall createStoredProcedureCall(final String p0, final String... p1);
    
    ProcedureCall createNamedStoredProcedureQuery(final String p0);
    
    ProcedureCall createStoredProcedureQuery(final String p0);
    
    ProcedureCall createStoredProcedureQuery(final String p0, final Class<?>... p1);
    
    ProcedureCall createStoredProcedureQuery(final String p0, final String... p1);
    
    Integer getJdbcBatchSize();
    
    void setJdbcBatchSize(final Integer p0);
    
    HibernateCriteriaBuilder getCriteriaBuilder();
    
    default void doWork(final Work work) throws HibernateException {
        throw new UnsupportedOperationException();
    }
    
    default <T> T doReturningWork(final ReturningWork<T> work) throws HibernateException {
        throw new UnsupportedOperationException();
    }
    
     <T> RootGraph<T> createEntityGraph(final Class<T> p0);
    
    RootGraph<?> createEntityGraph(final String p0);
    
     <T> RootGraph<T> createEntityGraph(final Class<T> p0, final String p1);
    
    RootGraph<?> getEntityGraph(final String p0);
    
     <T> List<EntityGraph<? super T>> getEntityGraphs(final Class<T> p0);
    
    Filter enableFilter(final String p0);
    
    Filter getEnabledFilter(final String p0);
    
    void disableFilter(final String p0);
    
    SessionFactory getFactory();
}
