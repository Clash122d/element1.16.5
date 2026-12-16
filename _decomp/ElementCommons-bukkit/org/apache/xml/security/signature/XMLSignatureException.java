// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.signature;

import org.apache.xml.security.exceptions.XMLSecurityException;

public class XMLSignatureException extends XMLSecurityException
{
    private static final long serialVersionUID = 1L;
    
    public XMLSignatureException() {
    }
    
    public XMLSignatureException(final Exception ex) {
        super(ex);
    }
    
    public XMLSignatureException(final String msgID) {
        super(msgID);
    }
    
    public XMLSignatureException(final String msgID, final Object[] exArgs) {
        super(msgID, exArgs);
    }
    
    public XMLSignatureException(final Exception originalException, final String msgID) {
        super(originalException, msgID);
    }
    
    @Deprecated
    public XMLSignatureException(final String msgID, final Exception originalException) {
        this(originalException, msgID);
    }
    
    public XMLSignatureException(final Exception originalException, final String msgID, final Object[] exArgs) {
        super(originalException, msgID, exArgs);
    }
    
    @Deprecated
    public XMLSignatureException(final String msgID, final Object[] exArgs, final Exception originalException) {
        this(originalException, msgID, exArgs);
    }
}
