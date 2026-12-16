// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jakarta.persistence;

public class PersistenceException extends RuntimeException
{
    public PersistenceException() {
    }
    
    public PersistenceException(final String message) {
        super(message);
    }
    
    public PersistenceException(final String message, final Throwable cause) {
        super(message, cause);
    }
    
    public PersistenceException(final Throwable cause) {
        super(cause);
    }
}
