// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.EntityGraph;
import ru.elementcraft.commons.__libraries__.org.hibernate.SessionFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.RootGraph;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.DeleteContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.RefreshContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PersistContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.MergeContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.spi.RootGraphImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.Session;

public interface SessionImplementor extends Session, SharedSessionContractImplementor
{
    default SessionImplementor getSession() {
        return this;
    }
    
    SessionFactoryImplementor getSessionFactory();
    
     <T> RootGraphImplementor<T> createEntityGraph(final Class<T> p0);
    
    RootGraphImplementor<?> createEntityGraph(final String p0);
    
    RootGraphImplementor<?> getEntityGraph(final String p0);
    
    ActionQueue getActionQueue();
    
    Object instantiate(final EntityPersister p0, final Object p1) throws HibernateException;
    
    void forceFlush(final EntityEntry p0) throws HibernateException;
    
    void forceFlush(final EntityKey p0) throws HibernateException;
    
    void lock(final String p0, final Object p1, final LockOptions p2);
    
    @Deprecated
    void merge(final String p0, final Object p1, final MergeContext p2) throws HibernateException;
    
    @Deprecated
    void persist(final String p0, final Object p1, final PersistContext p2) throws HibernateException;
    
    @Deprecated
    void persistOnFlush(final String p0, final Object p1, final PersistContext p2);
    
    @Deprecated
    void refresh(final String p0, final Object p1, final RefreshContext p2) throws HibernateException;
    
    @Deprecated
    void delete(final String p0, final Object p1, final boolean p2, final DeleteContext p3);
    
    @Deprecated
    void removeOrphanBeforeUpdates(final String p0, final Object p1);
    
    default SessionImplementor asSessionImplementor() {
        return this;
    }
    
    default boolean isSessionImplementor() {
        return true;
    }
}
