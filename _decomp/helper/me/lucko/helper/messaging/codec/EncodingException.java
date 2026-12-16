// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.messaging.codec;

public class EncodingException extends RuntimeException
{
    public EncodingException() {
    }
    
    public EncodingException(final String message) {
        super(message);
    }
    
    public EncodingException(final String message, final Throwable cause) {
        super(message, cause);
    }
    
    public EncodingException(final Throwable cause) {
        super(cause);
    }
}
