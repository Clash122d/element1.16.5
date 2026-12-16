// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.serialize;

import java.io.IOException;

public class FileCreateException extends IOException
{
    public FileCreateException() {
    }
    
    public FileCreateException(final String message) {
        super(message);
    }
    
    public FileCreateException(final String message, final Throwable cause) {
        super(message, cause);
    }
    
    public FileCreateException(final Throwable cause) {
        super(cause);
    }
}
