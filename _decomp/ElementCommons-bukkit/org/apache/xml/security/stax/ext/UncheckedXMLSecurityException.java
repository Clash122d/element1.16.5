// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.ext;

public class UncheckedXMLSecurityException extends RuntimeException
{
    private static final long serialVersionUID = 3440022764012033141L;
    
    public UncheckedXMLSecurityException(final String message) {
        super(message);
    }
    
    public UncheckedXMLSecurityException(final String message, final Throwable cause) {
        super(message, cause);
    }
    
    public UncheckedXMLSecurityException(final Throwable cause) {
        super(cause);
    }
}
