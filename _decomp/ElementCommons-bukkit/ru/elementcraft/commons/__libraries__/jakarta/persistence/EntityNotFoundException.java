// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jakarta.persistence;

public class EntityNotFoundException extends PersistenceException
{
    public EntityNotFoundException() {
    }
    
    public EntityNotFoundException(final Exception cause) {
        super(cause);
    }
    
    public EntityNotFoundException(final String message) {
        super(message);
    }
    
    public EntityNotFoundException(final String message, final Exception cause) {
        super(message, cause);
    }
}
