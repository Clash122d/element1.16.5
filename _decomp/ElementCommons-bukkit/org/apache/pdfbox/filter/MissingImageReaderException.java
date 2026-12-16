// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.filter;

import java.io.IOException;

public class MissingImageReaderException extends IOException
{
    private static final long serialVersionUID = 1L;
    
    public MissingImageReaderException(final String message) {
        super(message);
    }
}
