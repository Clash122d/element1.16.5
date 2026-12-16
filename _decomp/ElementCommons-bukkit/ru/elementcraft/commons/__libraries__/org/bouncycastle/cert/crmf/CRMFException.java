// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.cert.crmf;

public class CRMFException extends Exception
{
    private Throwable cause;
    
    public CRMFException(final String s) {
        this(s, null);
    }
    
    public CRMFException(final String message, final Throwable cause) {
        super(message);
        this.cause = cause;
    }
    
    @Override
    public Throwable getCause() {
        return this.cause;
    }
}
