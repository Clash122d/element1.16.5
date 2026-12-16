// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.io.ole2;

import java.io.IOException;

public class CorruptDocumentException extends IOException
{
    public CorruptDocumentException() {
        this("Corrupt OLE 2 Compound Document");
    }
    
    public CorruptDocumentException(final String message) {
        super(message);
    }
    
    public CorruptDocumentException(final Throwable cause) {
        super(cause.getMessage());
        this.initCause(cause);
    }
}
