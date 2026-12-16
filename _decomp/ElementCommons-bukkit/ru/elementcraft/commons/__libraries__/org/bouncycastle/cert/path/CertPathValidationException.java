// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.cert.path;

public class CertPathValidationException extends Exception
{
    private final Exception cause;
    
    public CertPathValidationException(final String s) {
        this(s, null);
    }
    
    public CertPathValidationException(final String message, final Exception cause) {
        super(message);
        this.cause = cause;
    }
    
    @Override
    public Throwable getCause() {
        return this.cause;
    }
}
