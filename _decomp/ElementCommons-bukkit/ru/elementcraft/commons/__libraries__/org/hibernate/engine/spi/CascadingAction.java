// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.CollectionType;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventSource;

public interface CascadingAction<T>
{
    void cascade(final EventSource p0, final Object p1, final String p2, final T p3, final boolean p4) throws HibernateException;
    
    Iterator<?> getCascadableChildrenIterator(final EventSource p0, final CollectionType p1, final Object p2);
    
    boolean deleteOrphans();
    
    @Deprecated(since = "6.6", forRemoval = true)
    default boolean requiresNoCascadeChecking() {
        return false;
    }
    
    @Deprecated(since = "6.6", forRemoval = true)
    default void noCascade(final EventSource session, final Object parent, final EntityPersister persister, final Type propertyType, final int propertyIndex) {
    }
    
    boolean performOnLazyProperty();
}
