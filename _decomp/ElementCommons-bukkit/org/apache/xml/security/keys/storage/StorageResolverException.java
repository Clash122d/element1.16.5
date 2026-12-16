// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.keys.storage;

import org.apache.xml.security.exceptions.XMLSecurityException;

public class StorageResolverException extends XMLSecurityException
{
    private static final long serialVersionUID = 1L;
    
    public StorageResolverException() {
    }
    
    public StorageResolverException(final Exception ex) {
        super(ex);
    }
    
    public StorageResolverException(final String msgID) {
        super(msgID);
    }
    
    public StorageResolverException(final String msgID, final Object[] exArgs) {
        super(msgID, exArgs);
    }
    
    public StorageResolverException(final Exception originalException, final String msgID) {
        super(originalException, msgID);
    }
    
    @Deprecated
    public StorageResolverException(final String msgID, final Exception originalException) {
        this(originalException, msgID);
    }
    
    public StorageResolverException(final Exception originalException, final String msgID, final Object[] exArgs) {
        super(originalException, msgID, exArgs);
    }
    
    @Deprecated
    public StorageResolverException(final String msgID, final Object[] exArgs, final Exception originalException) {
        this(originalException, msgID, exArgs);
    }
}
