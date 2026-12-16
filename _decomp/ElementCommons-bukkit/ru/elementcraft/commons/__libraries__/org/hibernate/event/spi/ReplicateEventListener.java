// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.event.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;

@Deprecated(since = "6")
public interface ReplicateEventListener
{
    void onReplicate(final ReplicateEvent p0) throws HibernateException;
}
