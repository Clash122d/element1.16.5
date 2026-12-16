// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.signature;

public class InvalidSignatureValueException extends XMLSignatureException
{
    private static final long serialVersionUID = 1L;
    
    public InvalidSignatureValueException() {
    }
    
    public InvalidSignatureValueException(final String msgID) {
        super(msgID);
    }
    
    public InvalidSignatureValueException(final String msgID, final Object[] exArgs) {
        super(msgID, exArgs);
    }
    
    public InvalidSignatureValueException(final Exception originalException, final String msgID) {
        super(originalException, msgID);
    }
    
    @Deprecated
    public InvalidSignatureValueException(final String msgID, final Exception originalException) {
        this(originalException, msgID);
    }
    
    public InvalidSignatureValueException(final Exception originalException, final String msgID, final Object[] exArgs) {
        super(originalException, msgID, exArgs);
    }
    
    @Deprecated
    public InvalidSignatureValueException(final String msgID, final Object[] exArgs, final Exception originalException) {
        this(originalException, msgID, exArgs);
    }
}
