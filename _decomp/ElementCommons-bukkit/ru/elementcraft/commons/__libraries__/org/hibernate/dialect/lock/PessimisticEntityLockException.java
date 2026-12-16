// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.lock;

import ru.elementcraft.commons.__libraries__.org.hibernate.JDBCException;

public class PessimisticEntityLockException extends LockingStrategyException
{
    public PessimisticEntityLockException(final Object entity, final String message, final JDBCException cause) {
        super(entity, message, cause);
    }
}
