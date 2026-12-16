// 
// Decompiled by Procyon v0.6.0
// 

package me.main__.util.SerializationConfig;

public class NoSuchPropertyException extends Exception
{
    private static final long serialVersionUID = 1L;
    
    public NoSuchPropertyException() {
    }
    
    public NoSuchPropertyException(final MissingAnnotationException cause) {
        super("Missing Property-annotation", cause);
    }
    
    public NoSuchPropertyException(final NoSuchFieldException cause) {
        super(cause.getMessage(), cause);
    }
    
    public NoSuchPropertyException(final Throwable cause) {
        super(cause);
    }
}
