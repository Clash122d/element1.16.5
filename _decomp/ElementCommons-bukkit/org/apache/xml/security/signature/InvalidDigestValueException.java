// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.signature;

public class InvalidDigestValueException extends XMLSignatureException
{
    private static final long serialVersionUID = 1L;
    
    public InvalidDigestValueException() {
    }
    
    public InvalidDigestValueException(final String msgID) {
        super(msgID);
    }
    
    public InvalidDigestValueException(final String msgID, final Object[] exArgs) {
        super(msgID, exArgs);
    }
    
    public InvalidDigestValueException(final Exception originalException, final String msgID) {
        super(originalException, msgID);
    }
    
    @Deprecated
    public InvalidDigestValueException(final String msgID, final Exception originalException) {
        this(originalException, msgID);
    }
    
    public InvalidDigestValueException(final Exception originalException, final String msgID, final Object[] exArgs) {
        super(originalException, msgID, exArgs);
    }
    
    @Deprecated
    public InvalidDigestValueException(final String msgID, final Object[] exArgs, final Exception originalException) {
        this(originalException, msgID, exArgs);
    }
}
