// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.c14n;

import org.apache.xml.security.exceptions.XMLSecurityException;

public class InvalidCanonicalizerException extends XMLSecurityException
{
    private static final long serialVersionUID = 1L;
    
    public InvalidCanonicalizerException() {
    }
    
    public InvalidCanonicalizerException(final String msgID) {
        super(msgID);
    }
    
    public InvalidCanonicalizerException(final String msgID, final Object[] exArgs) {
        super(msgID, exArgs);
    }
    
    public InvalidCanonicalizerException(final Exception originalException, final String msgID) {
        super(originalException, msgID);
    }
    
    @Deprecated
    public InvalidCanonicalizerException(final String msgID, final Exception originalException) {
        this(originalException, msgID);
    }
    
    public InvalidCanonicalizerException(final Exception originalException, final String msgID, final Object[] exArgs) {
        super(originalException, msgID, exArgs);
    }
    
    @Deprecated
    public InvalidCanonicalizerException(final String msgID, final Object[] exArgs, final Exception originalException) {
        this(originalException, msgID, exArgs);
    }
}
