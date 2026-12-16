// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.transforms;

import org.apache.xml.security.exceptions.XMLSecurityException;

public class TransformationException extends XMLSecurityException
{
    private static final long serialVersionUID = 1L;
    
    public TransformationException() {
    }
    
    public TransformationException(final Exception ex) {
        super(ex);
    }
    
    public TransformationException(final String msgID) {
        super(msgID);
    }
    
    public TransformationException(final String msgID, final Object[] exArgs) {
        super(msgID, exArgs);
    }
    
    public TransformationException(final Exception originalException, final String msgID) {
        super(originalException, msgID);
    }
    
    @Deprecated
    public TransformationException(final String msgID, final Exception originalException) {
        this(originalException, msgID);
    }
    
    public TransformationException(final Exception originalException, final String msgID, final Object[] exArgs) {
        super(originalException, msgID, exArgs);
    }
    
    @Deprecated
    public TransformationException(final String msgID, final Object[] exArgs, final Exception originalException) {
        this(originalException, msgID, exArgs);
    }
}
