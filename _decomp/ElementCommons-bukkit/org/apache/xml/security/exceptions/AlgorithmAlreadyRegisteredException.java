// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.exceptions;

public class AlgorithmAlreadyRegisteredException extends XMLSecurityException
{
    private static final long serialVersionUID = 1L;
    
    public AlgorithmAlreadyRegisteredException() {
    }
    
    public AlgorithmAlreadyRegisteredException(final String msgID) {
        super(msgID);
    }
    
    public AlgorithmAlreadyRegisteredException(final String msgID, final Object[] exArgs) {
        super(msgID, exArgs);
    }
    
    public AlgorithmAlreadyRegisteredException(final Exception originalException, final String msgID) {
        super(originalException, msgID);
    }
    
    @Deprecated
    public AlgorithmAlreadyRegisteredException(final String msgID, final Exception originalException) {
        this(originalException, msgID);
    }
    
    public AlgorithmAlreadyRegisteredException(final Exception originalException, final String msgID, final Object[] exArgs) {
        super(originalException, msgID, exArgs);
    }
    
    @Deprecated
    public AlgorithmAlreadyRegisteredException(final String msgID, final Object[] exArgs, final Exception originalException) {
        this(originalException, msgID, exArgs);
    }
}
