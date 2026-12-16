// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.lang3;

public class SerializationException extends RuntimeException
{
    private static final long serialVersionUID = 4029025366392702726L;
    
    public SerializationException() {
    }
    
    public SerializationException(final String msg) {
        super(msg);
    }
    
    public SerializationException(final String msg, final Throwable cause) {
        super(msg, cause);
    }
    
    public SerializationException(final Throwable cause) {
        super(cause);
    }
}
