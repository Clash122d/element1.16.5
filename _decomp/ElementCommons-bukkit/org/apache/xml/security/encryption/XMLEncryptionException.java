// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.encryption;

import org.apache.xml.security.exceptions.XMLSecurityException;

public class XMLEncryptionException extends XMLSecurityException
{
    private static final long serialVersionUID = 1L;
    
    public XMLEncryptionException() {
    }
    
    public XMLEncryptionException(final Exception ex) {
        super(ex);
    }
    
    public XMLEncryptionException(final String msgID) {
        super(msgID);
    }
    
    public XMLEncryptionException(final String msgID, final Object... exArgs) {
        super(msgID, exArgs);
    }
    
    public XMLEncryptionException(final Exception originalException, final String msgID) {
        super(originalException, msgID);
    }
    
    @Deprecated
    public XMLEncryptionException(final String msgID, final Exception originalException) {
        this(originalException, msgID);
    }
    
    public XMLEncryptionException(final Exception originalException, final String msgID, final Object[] exArgs) {
        super(originalException, msgID, exArgs);
    }
    
    @Deprecated
    public XMLEncryptionException(final String msgID, final Object[] exArgs, final Exception originalException) {
        this(originalException, msgID, exArgs);
    }
}
