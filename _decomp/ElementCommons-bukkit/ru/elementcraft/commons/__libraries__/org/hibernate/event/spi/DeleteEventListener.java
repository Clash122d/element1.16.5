// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.event.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;

public interface DeleteEventListener
{
    void onDelete(final DeleteEvent p0) throws HibernateException;
    
    void onDelete(final DeleteEvent p0, final DeleteContext p1) throws HibernateException;
}
