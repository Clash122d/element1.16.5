// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.event.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;

public interface AutoFlushEventListener
{
    void onAutoFlush(final AutoFlushEvent p0) throws HibernateException;
    
    default void onAutoPreFlush(final EventSource source) throws HibernateException {
    }
}
