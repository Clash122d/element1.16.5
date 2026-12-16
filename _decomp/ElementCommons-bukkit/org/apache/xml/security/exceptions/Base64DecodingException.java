// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.exceptions;

public class Base64DecodingException extends XMLSecurityException
{
    private static final long serialVersionUID = 1L;
    
    public Base64DecodingException() {
    }
    
    public Base64DecodingException(final String msgID) {
        super(msgID);
    }
    
    public Base64DecodingException(final String msgID, final Object[] exArgs) {
        super(msgID, exArgs);
    }
    
    public Base64DecodingException(final Exception originalException, final String msgID) {
        super(originalException, msgID);
    }
    
    @Deprecated
    public Base64DecodingException(final String msgID, final Exception originalException) {
        this(originalException, msgID);
    }
    
    public Base64DecodingException(final Exception originalException, final String msgID, final Object[] exArgs) {
        super(originalException, msgID, exArgs);
    }
    
    @Deprecated
    public Base64DecodingException(final String msgID, final Object[] exArgs, final Exception originalException) {
        this(originalException, msgID, exArgs);
    }
}
