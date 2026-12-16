// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jakarta.persistence;

public class NonUniqueResultException extends PersistenceException
{
    public NonUniqueResultException() {
    }
    
    public NonUniqueResultException(final Exception cause) {
        super(cause);
    }
    
    public NonUniqueResultException(final String message) {
        super(message);
    }
    
    public NonUniqueResultException(final String message, final Exception cause) {
        super(message, cause);
    }
}
