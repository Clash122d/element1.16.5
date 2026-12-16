// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jakarta.persistence;

public class LockTimeoutException extends PersistenceException
{
    Object entity;
    
    public LockTimeoutException() {
    }
    
    public LockTimeoutException(final String message) {
        super(message);
    }
    
    public LockTimeoutException(final String message, final Throwable cause) {
        super(message, cause);
    }
    
    public LockTimeoutException(final Throwable cause) {
        super(cause);
    }
    
    public LockTimeoutException(final Object entity) {
        this.entity = entity;
    }
    
    public LockTimeoutException(final String message, final Throwable cause, final Object entity) {
        super(message, cause);
        this.entity = entity;
    }
    
    public Object getObject() {
        return this.entity;
    }
}
