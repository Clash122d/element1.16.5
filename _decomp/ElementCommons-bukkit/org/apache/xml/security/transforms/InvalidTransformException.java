// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.transforms;

import org.apache.xml.security.exceptions.XMLSecurityException;

public class InvalidTransformException extends XMLSecurityException
{
    private static final long serialVersionUID = 1L;
    
    public InvalidTransformException() {
    }
    
    public InvalidTransformException(final String msgId) {
        super(msgId);
    }
    
    public InvalidTransformException(final String msgId, final Object[] exArgs) {
        super(msgId, exArgs);
    }
    
    public InvalidTransformException(final Exception originalException, final String msgId) {
        super(originalException, msgId);
    }
    
    @Deprecated
    public InvalidTransformException(final String msgID, final Exception originalException) {
        this(originalException, msgID);
    }
    
    public InvalidTransformException(final Exception originalException, final String msgId, final Object[] exArgs) {
        super(originalException, msgId, exArgs);
    }
    
    @Deprecated
    public InvalidTransformException(final String msgID, final Object[] exArgs, final Exception originalException) {
        this(originalException, msgID, exArgs);
    }
}
