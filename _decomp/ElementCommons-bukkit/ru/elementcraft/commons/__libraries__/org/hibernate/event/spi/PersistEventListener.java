// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.event.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;

public interface PersistEventListener
{
    void onPersist(final PersistEvent p0) throws HibernateException;
    
    void onPersist(final PersistEvent p0, final PersistContext p1) throws HibernateException;
}
