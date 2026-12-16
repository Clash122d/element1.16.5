// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject;

public final class OutOfScopeException extends RuntimeException
{
    public OutOfScopeException(final String message) {
        super(message);
    }
    
    public OutOfScopeException(final String message, final Throwable cause) {
        super(message, cause);
    }
    
    public OutOfScopeException(final Throwable cause) {
        super(cause);
    }
}
