// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.mime;

import java.io.IOException;

public class MimeIOException extends IOException
{
    private Throwable cause;
    
    public MimeIOException(final String message, final Throwable cause) {
        super(message);
        this.cause = cause;
    }
    
    public MimeIOException(final String message) {
        super(message);
    }
    
    @Override
    public Throwable getCause() {
        return this.cause;
    }
}
