// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.serialize;

import java.io.IOException;

public class FileDeleteException extends IOException
{
    public FileDeleteException() {
    }
    
    public FileDeleteException(final String message) {
        super(message);
    }
    
    public FileDeleteException(final String message, final Throwable cause) {
        super(message, cause);
    }
    
    public FileDeleteException(final Throwable cause) {
        super(cause);
    }
}
