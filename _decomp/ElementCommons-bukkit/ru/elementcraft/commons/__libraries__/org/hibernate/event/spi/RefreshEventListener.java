// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.event.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;

public interface RefreshEventListener
{
    void onRefresh(final RefreshEvent p0) throws HibernateException;
    
    void onRefresh(final RefreshEvent p0, final RefreshContext p1) throws HibernateException;
}
