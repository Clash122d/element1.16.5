// 
// Decompiled by Procyon v0.6.0
// 

package me.main__.util.SerializationConfig;

public class IllegalPropertyValueException extends Exception
{
    private static final long serialVersionUID = 1L;
    
    public IllegalPropertyValueException() {
    }
    
    public IllegalPropertyValueException(final String message) {
        super(message);
    }
    
    public IllegalPropertyValueException(final Throwable cause) {
        super(cause);
    }
    
    public IllegalPropertyValueException(final String message, final Throwable cause) {
        super(message, cause);
    }
}
