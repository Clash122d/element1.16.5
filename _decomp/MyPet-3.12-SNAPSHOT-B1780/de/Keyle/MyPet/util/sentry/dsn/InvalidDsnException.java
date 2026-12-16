// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.sentry.dsn;

public class InvalidDsnException extends RuntimeException
{
    public InvalidDsnException() {
    }
    
    public InvalidDsnException(final String message) {
        super(message);
    }
    
    public InvalidDsnException(final String message, final Throwable cause) {
        super(message, cause);
    }
    
    public InvalidDsnException(final Throwable cause) {
        super(cause);
    }
}
