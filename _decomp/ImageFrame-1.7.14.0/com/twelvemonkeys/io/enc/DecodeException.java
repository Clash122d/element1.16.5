// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.io.enc;

import java.io.IOException;

public class DecodeException extends IOException
{
    public DecodeException(final String message) {
        super(message);
    }
    
    public DecodeException(final String message, final Throwable cause) {
        super(message);
        this.initCause(cause);
    }
    
    public DecodeException(final Throwable t) {
        this(t.getMessage(), t);
    }
}
