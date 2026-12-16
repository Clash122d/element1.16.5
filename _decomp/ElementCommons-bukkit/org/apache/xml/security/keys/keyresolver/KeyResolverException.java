// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.keys.keyresolver;

import org.apache.xml.security.exceptions.XMLSecurityException;

public class KeyResolverException extends XMLSecurityException
{
    private static final long serialVersionUID = 1L;
    
    public KeyResolverException() {
    }
    
    public KeyResolverException(final Exception ex) {
        super(ex);
    }
    
    public KeyResolverException(final String msgID) {
        super(msgID);
    }
    
    public KeyResolverException(final String msgID, final Object[] exArgs) {
        super(msgID, exArgs);
    }
    
    public KeyResolverException(final Exception originalException, final String msgID) {
        super(originalException, msgID);
    }
    
    @Deprecated
    public KeyResolverException(final String msgID, final Exception originalException) {
        this(originalException, msgID);
    }
    
    public KeyResolverException(final Exception originalException, final String msgID, final Object[] exArgs) {
        super(originalException, msgID, exArgs);
    }
    
    @Deprecated
    public KeyResolverException(final String msgID, final Object[] exArgs, final Exception originalException) {
        this(originalException, msgID, exArgs);
    }
}
