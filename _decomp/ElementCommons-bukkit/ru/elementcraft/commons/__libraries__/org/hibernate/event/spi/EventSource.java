// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.event.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityEntry;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.ActionQueue;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionImplementor;

public interface EventSource extends SessionImplementor
{
    ActionQueue getActionQueue();
    
    Object instantiate(final EntityPersister p0, final Object p1) throws HibernateException;
    
    void forceFlush(final EntityEntry p0) throws HibernateException;
    
    void forceFlush(final EntityKey p0) throws HibernateException;
    
    void merge(final String p0, final Object p1, final MergeContext p2) throws HibernateException;
    
    void persist(final String p0, final Object p1, final PersistContext p2) throws HibernateException;
    
    void persistOnFlush(final String p0, final Object p1, final PersistContext p2);
    
    void refresh(final String p0, final Object p1, final RefreshContext p2) throws HibernateException;
    
    void delete(final String p0, final Object p1, final boolean p2, final DeleteContext p3);
    
    void removeOrphanBeforeUpdates(final String p0, final Object p1);
}
