// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.lock;

public class OptimisticEntityLockException extends LockingStrategyException
{
    public OptimisticEntityLockException(final Object entity, final String message) {
        super(entity, message);
    }
    
    public OptimisticEntityLockException(final Object entity, final String message, final Throwable cause) {
        super(entity, message, cause);
    }
}
