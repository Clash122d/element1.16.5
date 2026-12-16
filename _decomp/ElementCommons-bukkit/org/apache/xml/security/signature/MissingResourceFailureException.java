// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.signature;

public class MissingResourceFailureException extends XMLSignatureException
{
    private static final long serialVersionUID = 1L;
    private Reference uninitializedReference;
    
    public MissingResourceFailureException(final Reference reference, final String msgID) {
        super(msgID);
        this.uninitializedReference = reference;
    }
    
    @Deprecated
    public MissingResourceFailureException(final String msgID, final Reference reference) {
        this(reference, msgID);
    }
    
    public MissingResourceFailureException(final Reference reference, final String msgID, final Object[] exArgs) {
        super(msgID, exArgs);
        this.uninitializedReference = reference;
    }
    
    @Deprecated
    public MissingResourceFailureException(final String msgID, final Object[] exArgs, final Reference reference) {
        this(reference, msgID, exArgs);
    }
    
    public MissingResourceFailureException(final Exception originalException, final Reference reference, final String msgID) {
        super(originalException, msgID);
        this.uninitializedReference = reference;
    }
    
    @Deprecated
    public MissingResourceFailureException(final String msgID, final Exception originalException, final Reference reference) {
        this(originalException, reference, msgID);
    }
    
    public MissingResourceFailureException(final Exception originalException, final Reference reference, final String msgID, final Object[] exArgs) {
        super(originalException, msgID, exArgs);
        this.uninitializedReference = reference;
    }
    
    @Deprecated
    public MissingResourceFailureException(final String msgID, final Object[] exArgs, final Exception originalException, final Reference reference) {
        this(originalException, reference, msgID, exArgs);
    }
    
    public void setReference(final Reference reference) {
        this.uninitializedReference = reference;
    }
    
    public Reference getReference() {
        return this.uninitializedReference;
    }
}
