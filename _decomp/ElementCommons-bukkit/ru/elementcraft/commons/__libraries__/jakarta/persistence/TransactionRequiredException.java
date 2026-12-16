// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jakarta.persistence;

public class TransactionRequiredException extends PersistenceException
{
    public TransactionRequiredException() {
    }
    
    public TransactionRequiredException(final Exception cause) {
        super(cause);
    }
    
    public TransactionRequiredException(final String message) {
        super(message);
    }
    
    public TransactionRequiredException(final String message, final Exception cause) {
        super(message, cause);
    }
}
