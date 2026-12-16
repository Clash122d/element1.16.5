// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.LazyInitializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityEntry;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityHolder;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistenceContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.HibernateProxy;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.Status;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityKey;

public final class TwoPhaseLoad
{
    private TwoPhaseLoad() {
    }
    
    public static void addUninitializedCachedEntity(final EntityKey key, final Object object, final EntityPersister persister, final LockMode lockMode, final Object version, final SharedSessionContractImplementor session) {
        final PersistenceContext persistenceContext = session.getPersistenceContextInternal();
        final EntityHolder entityHolder = persistenceContext.addEntityHolder(key, object);
        final EntityEntry entityEntry = persistenceContext.addEntry(object, Status.LOADING, null, null, key.getIdentifier(), version, lockMode, true, persister, false);
        entityHolder.setEntityEntry(entityEntry);
        final Object proxy = entityHolder.getProxy();
        if (proxy != null) {
            final LazyInitializer lazyInitializer = HibernateProxy.extractLazyInitializer(proxy);
            assert lazyInitializer != null;
            lazyInitializer.setImplementation(object);
        }
    }
}
