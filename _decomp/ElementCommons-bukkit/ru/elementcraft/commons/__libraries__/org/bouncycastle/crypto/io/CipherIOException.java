// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.io;

import java.io.IOException;

public class CipherIOException extends IOException
{
    private static final long serialVersionUID = 1L;
    private final Throwable cause;
    
    public CipherIOException(final String message, final Throwable cause) {
        super(message);
        this.cause = cause;
    }
    
    @Override
    public Throwable getCause() {
        return this.cause;
    }
}
