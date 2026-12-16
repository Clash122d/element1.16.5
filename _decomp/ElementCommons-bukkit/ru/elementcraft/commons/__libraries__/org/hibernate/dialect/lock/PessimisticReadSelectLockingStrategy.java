// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.lock;

import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.JDBCException;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.Lockable;

public class PessimisticReadSelectLockingStrategy extends AbstractSelectLockingStrategy
{
    public PessimisticReadSelectLockingStrategy(final Lockable lockable, final LockMode lockMode) {
        super(lockable, lockMode);
    }
    
    @Override
    protected HibernateException convertException(final Object entity, final JDBCException ex) {
        return new PessimisticEntityLockException(entity, "could not obtain pessimistic lock", ex);
    }
}
