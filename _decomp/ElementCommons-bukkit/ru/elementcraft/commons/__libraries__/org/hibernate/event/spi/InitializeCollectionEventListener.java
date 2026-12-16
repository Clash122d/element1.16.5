// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.event.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;

public interface InitializeCollectionEventListener
{
    void onInitializeCollection(final InitializeCollectionEvent p0) throws HibernateException;
}
