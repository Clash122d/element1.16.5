// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.ext;

import org.apache.xml.security.exceptions.XMLSecurityException;

public class XMLSecurityConfigurationException extends XMLSecurityException
{
    private static final long serialVersionUID = -214211575738383300L;
    
    public XMLSecurityConfigurationException(final Exception originalException) {
        super(originalException);
    }
    
    public XMLSecurityConfigurationException(final String msgID) {
        super(msgID);
    }
    
    public XMLSecurityConfigurationException(final String msgID, final Object... exArgs) {
        super(msgID, exArgs);
    }
    
    public XMLSecurityConfigurationException(final Exception originalException, final String msgID) {
        super(originalException, msgID);
    }
    
    @Deprecated
    public XMLSecurityConfigurationException(final String msgID, final Exception originalException) {
        this(originalException, msgID);
    }
}
