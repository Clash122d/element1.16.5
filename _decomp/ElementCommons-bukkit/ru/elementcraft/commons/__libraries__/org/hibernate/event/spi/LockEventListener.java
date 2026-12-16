// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.event.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;

public interface LockEventListener
{
    void onLock(final LockEvent p0) throws HibernateException;
}
