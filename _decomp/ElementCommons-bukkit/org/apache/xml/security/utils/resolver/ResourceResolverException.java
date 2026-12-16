// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.utils.resolver;

import org.apache.xml.security.exceptions.XMLSecurityException;

public class ResourceResolverException extends XMLSecurityException
{
    private static final long serialVersionUID = 1L;
    private String uri;
    private String baseURI;
    
    public ResourceResolverException(final String msgID, final String uri, final String baseURI) {
        super(msgID);
        this.uri = uri;
        this.baseURI = baseURI;
    }
    
    public ResourceResolverException(final String msgID, final Object[] exArgs, final String uri, final String baseURI) {
        super(msgID, exArgs);
        this.uri = uri;
        this.baseURI = baseURI;
    }
    
    public ResourceResolverException(final Exception originalException, final String uri, final String baseURI, final String msgID) {
        super(originalException, msgID);
        this.uri = uri;
        this.baseURI = baseURI;
    }
    
    @Deprecated
    public ResourceResolverException(final String msgID, final Exception originalException, final String uri, final String baseURI) {
        this(originalException, uri, baseURI, msgID);
    }
    
    public ResourceResolverException(final Exception originalException, final String uri, final String baseURI, final String msgID, final Object[] exArgs) {
        super(originalException, msgID, exArgs);
        this.uri = uri;
        this.baseURI = baseURI;
    }
    
    @Deprecated
    public ResourceResolverException(final String msgID, final Object[] exArgs, final Exception originalException, final String uri, final String baseURI) {
        this(originalException, uri, baseURI, msgID, exArgs);
    }
    
    public void setURI(final String uri) {
        this.uri = uri;
    }
    
    public String getURI() {
        return this.uri;
    }
    
    public void setbaseURI(final String baseURI) {
        this.baseURI = baseURI;
    }
    
    public String getbaseURI() {
        return this.baseURI;
    }
}
