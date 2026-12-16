// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.c14n;

import org.apache.xml.security.exceptions.XMLSecurityException;

public class CanonicalizationException extends XMLSecurityException
{
    private static final long serialVersionUID = 1L;
    
    public CanonicalizationException() {
    }
    
    public CanonicalizationException(final Exception ex) {
        super(ex);
    }
    
    public CanonicalizationException(final String msgID) {
        super(msgID);
    }
    
    public CanonicalizationException(final String msgID, final Object[] exArgs) {
        super(msgID, exArgs);
    }
    
    public CanonicalizationException(final Exception originalException, final String msgID) {
        super(originalException, msgID);
    }
    
    @Deprecated
    public CanonicalizationException(final String msgID, final Exception originalException) {
        this(originalException, msgID);
    }
    
    public CanonicalizationException(final Exception originalException, final String msgID, final Object[] exArgs) {
        super(originalException, msgID, exArgs);
    }
    
    @Deprecated
    public CanonicalizationException(final String msgID, final Object[] exArgs, final Exception originalException) {
        this(originalException, msgID, exArgs);
    }
}
