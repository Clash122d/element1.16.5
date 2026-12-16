// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.event.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;

@Deprecated(since = "6")
public interface SaveOrUpdateEventListener
{
    void onSaveOrUpdate(final SaveOrUpdateEvent p0) throws HibernateException;
}
