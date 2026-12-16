// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.event.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;

public interface DirtyCheckEventListener
{
    void onDirtyCheck(final DirtyCheckEvent p0) throws HibernateException;
}
