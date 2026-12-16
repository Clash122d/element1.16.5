// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.image.loader;

public class SubImageNotFoundException extends ImageException
{
    private static final long serialVersionUID = 3785613905389979249L;
    
    public SubImageNotFoundException(final String s) {
        super(s);
    }
    
    public SubImageNotFoundException(final String message, final Throwable cause) {
        super(message, cause);
    }
}
