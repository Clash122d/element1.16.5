// 
// Decompiled by Procyon v0.6.0
// 

package me.main__.util.SerializationConfig;

public class MissingAnnotationException extends Exception
{
    private static final long serialVersionUID = 1L;
    
    public MissingAnnotationException() {
    }
    
    public MissingAnnotationException(final String message) {
        super(message);
    }
    
    public MissingAnnotationException(final Throwable cause) {
        super(cause);
    }
    
    public MissingAnnotationException(final String message, final Throwable cause) {
        super(message, cause);
    }
}
