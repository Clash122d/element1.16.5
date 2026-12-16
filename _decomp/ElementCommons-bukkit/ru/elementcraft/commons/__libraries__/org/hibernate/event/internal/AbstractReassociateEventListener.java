// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.event.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistenceContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.Status;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal.Versioning;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.TypeHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.pretty.MessageHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityEntry;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.AbstractEvent;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;

public abstract class AbstractReassociateEventListener
{
    private static final Logger log;
    
    protected final EntityEntry reassociate(final AbstractEvent event, final Object object, final Object id, final EntityPersister persister) {
        if (AbstractReassociateEventListener.log.isTraceEnabled()) {
            AbstractReassociateEventListener.log.tracev("Reassociating transient instance: {0}", MessageHelper.infoString(persister, id, event.getFactory()));
        }
        final EventSource source = event.getSession();
        final EntityKey key = source.generateEntityKey(id, persister);
        final PersistenceContext persistenceContext = source.getPersistenceContext();
        persistenceContext.checkUniqueness(key, object);
        final Object[] values = persister.getValues(object);
        TypeHelper.deepCopy(values, persister.getPropertyTypes(), persister.getPropertyUpdateability(), values, source);
        final Object version = Versioning.getVersion(values, persister);
        final EntityEntry newEntry = persistenceContext.addEntity(object, persister.isMutable() ? Status.MANAGED : Status.READ_ONLY, values, key, version, LockMode.NONE, true, persister, false);
        new OnLockVisitor(source, id, object).process(object, persister);
        persister.afterReassociate(object, source);
        return newEntry;
    }
    
    static {
        log = CoreLogging.logger(AbstractReassociateEventListener.class);
    }
}
