// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jakarta.persistence;

public class RollbackException extends PersistenceException
{
    public RollbackException() {
    }
    
    public RollbackException(final String message) {
        super(message);
    }
    
    public RollbackException(final String message, final Throwable cause) {
        super(message, cause);
    }
    
    public RollbackException(final Throwable cause) {
        super(cause);
    }
}
