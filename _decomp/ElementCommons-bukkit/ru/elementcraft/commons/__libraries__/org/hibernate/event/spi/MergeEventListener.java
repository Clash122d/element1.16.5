// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.event.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;

public interface MergeEventListener
{
    void onMerge(final MergeEvent p0) throws HibernateException;
    
    void onMerge(final MergeEvent p0, final MergeContext p1) throws HibernateException;
}
