// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.event.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.PersistentObjectException;
import ru.elementcraft.commons.__libraries__.org.hibernate.Hibernate;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityEntry;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.Status;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.SaveOrUpdateEvent;

@Deprecated(since = "6")
public class DefaultSaveEventListener extends DefaultSaveOrUpdateEventListener
{
    @Override
    protected Object performSaveOrUpdate(final SaveOrUpdateEvent event) {
        final EntityEntry entry = event.getSession().getPersistenceContextInternal().getEntry(event.getEntity());
        return (entry != null && entry.getStatus() != Status.DELETED) ? this.entityIsPersistent(event) : this.entityIsTransient(event);
    }
    
    @Override
    protected boolean reassociateIfUninitializedProxy(final Object object, final SessionImplementor source) {
        if (!Hibernate.isInitialized(object)) {
            throw new PersistentObjectException("uninitialized proxy passed to save()");
        }
        return false;
    }
}
