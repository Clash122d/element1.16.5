// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jakarta.persistence;

public class PessimisticLockException extends PersistenceException
{
    Object entity;
    
    public PessimisticLockException() {
    }
    
    public PessimisticLockException(final String message) {
        super(message);
    }
    
    public PessimisticLockException(final String message, final Throwable cause) {
        super(message, cause);
    }
    
    public PessimisticLockException(final Throwable cause) {
        super(cause);
    }
    
    public PessimisticLockException(final Object entity) {
        this.entity = entity;
    }
    
    public PessimisticLockException(final String message, final Throwable cause, final Object entity) {
        super(message, cause);
        this.entity = entity;
    }
    
    public Object getEntity() {
        return this.entity;
    }
}
