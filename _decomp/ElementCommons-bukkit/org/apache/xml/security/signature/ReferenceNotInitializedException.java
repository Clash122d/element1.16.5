// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.signature;

public class ReferenceNotInitializedException extends XMLSignatureException
{
    private static final long serialVersionUID = 1L;
    
    public ReferenceNotInitializedException() {
    }
    
    public ReferenceNotInitializedException(final Exception ex) {
        super(ex);
    }
    
    public ReferenceNotInitializedException(final String msgID) {
        super(msgID);
    }
    
    public ReferenceNotInitializedException(final String msgID, final Object[] exArgs) {
        super(msgID, exArgs);
    }
    
    public ReferenceNotInitializedException(final Exception originalException, final String msgID) {
        super(originalException, msgID);
    }
    
    @Deprecated
    public ReferenceNotInitializedException(final String msgID, final Exception originalException) {
        this(originalException, msgID);
    }
    
    public ReferenceNotInitializedException(final Exception originalException, final String msgID, final Object[] exArgs) {
        super(originalException, msgID, exArgs);
    }
    
    @Deprecated
    public ReferenceNotInitializedException(final String msgID, final Object[] exArgs, final Exception originalException) {
        this(originalException, msgID, exArgs);
    }
}
