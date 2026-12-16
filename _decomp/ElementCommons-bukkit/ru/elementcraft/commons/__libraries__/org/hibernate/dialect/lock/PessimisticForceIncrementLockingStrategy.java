// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.lock;

import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityEntry;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.Lockable;

public class PessimisticForceIncrementLockingStrategy implements LockingStrategy
{
    private final Lockable lockable;
    private final LockMode lockMode;
    
    public PessimisticForceIncrementLockingStrategy(final Lockable lockable, final LockMode lockMode) {
        this.lockable = lockable;
        this.lockMode = lockMode;
        if (lockMode.lessThan(LockMode.PESSIMISTIC_READ)) {
            throw new HibernateException("[" + lockMode + "] not valid for [" + lockable.getEntityName());
        }
    }
    
    @Override
    public void lock(final Object id, final Object version, final Object object, final int timeout, final EventSource session) {
        if (!this.lockable.isVersioned()) {
            throw new HibernateException("[" + this.lockMode + "] not supported for non-versioned entities [" + this.lockable.getEntityName());
        }
        final EntityEntry entry = session.getPersistenceContextInternal().getEntry(object);
        final EntityPersister persister = entry.getPersister();
        final Object nextVersion = persister.forceVersionIncrement(entry.getId(), entry.getVersion(), false, session);
        entry.forceLocked(object, nextVersion);
    }
    
    protected LockMode getLockMode() {
        return this.lockMode;
    }
}
