// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.cert.dane;

public class DANEException extends Exception
{
    private Throwable cause;
    
    public DANEException(final String message, final Throwable cause) {
        super(message);
        this.cause = cause;
    }
    
    public DANEException(final String message) {
        super(message);
    }
    
    @Override
    public Throwable getCause() {
        return this.cause;
    }
}
