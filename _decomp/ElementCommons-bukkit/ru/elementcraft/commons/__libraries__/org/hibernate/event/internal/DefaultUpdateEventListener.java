// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.event.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityEntry;
import ru.elementcraft.commons.__libraries__.org.hibernate.ObjectDeletedException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.Status;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.SaveOrUpdateEvent;

@Deprecated(since = "6")
public class DefaultUpdateEventListener extends DefaultSaveOrUpdateEventListener
{
    @Override
    protected Object performSaveOrUpdate(final SaveOrUpdateEvent event) {
        final EntityEntry entry = event.getSession().getPersistenceContextInternal().getEntry(event.getEntity());
        if (entry == null) {
            this.entityIsDetached(event);
            return null;
        }
        if (entry.getStatus() == Status.DELETED) {
            throw new ObjectDeletedException("deleted instance passed to update()", null, event.getEntityName());
        }
        return this.entityIsPersistent(event);
    }
    
    @Override
    protected Object getUpdateId(final Object entity, final EntityPersister persister, final Object requestedId, final SessionImplementor session) throws HibernateException {
        if (requestedId == null) {
            return super.getUpdateId(entity, persister, null, session);
        }
        persister.setIdentifier(entity, requestedId, session);
        return requestedId;
    }
}
