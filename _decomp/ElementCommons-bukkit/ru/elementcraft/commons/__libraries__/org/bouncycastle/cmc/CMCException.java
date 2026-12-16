// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.cmc;

public class CMCException extends Exception
{
    private final Throwable cause;
    
    public CMCException(final String s) {
        this(s, null);
    }
    
    public CMCException(final String message, final Throwable cause) {
        super(message);
        this.cause = cause;
    }
    
    @Override
    public Throwable getCause() {
        return this.cause;
    }
}
