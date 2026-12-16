// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.impl.resourceResolvers;

import org.apache.xml.security.exceptions.XMLSecurityException;
import java.net.URI;
import java.io.InputStream;
import org.apache.xml.security.stax.ext.stax.XMLSecStartElement;
import org.apache.xml.security.stax.ext.ResourceResolverLookup;
import org.apache.xml.security.stax.ext.ResourceResolver;

public class ResolverFilesystem implements ResourceResolver, ResourceResolverLookup
{
    private String uri;
    private String baseURI;
    
    public ResolverFilesystem() {
    }
    
    public ResolverFilesystem(final String uri, final String baseURI) {
        this.uri = uri;
        this.baseURI = baseURI;
    }
    
    @Override
    public ResourceResolverLookup canResolve(final String uri, final String baseURI) {
        if (uri == null) {
            return null;
        }
        if (uri.startsWith("file:") || (baseURI != null && baseURI.startsWith("file:"))) {
            return this;
        }
        return null;
    }
    
    @Override
    public ResourceResolver newInstance(final String uri, final String baseURI) {
        return new ResolverFilesystem(uri, baseURI);
    }
    
    @Override
    public boolean isSameDocumentReference() {
        return false;
    }
    
    @Override
    public boolean matches(final XMLSecStartElement xmlSecStartElement) {
        return false;
    }
    
    @Override
    public InputStream getInputStreamFromExternalReference() throws XMLSecurityException {
        try {
            URI tmp;
            if (this.baseURI == null || "".equals(this.baseURI)) {
                tmp = new URI(this.uri);
            }
            else {
                tmp = new URI(this.baseURI).resolve(this.uri);
            }
            if (tmp.getFragment() != null) {
                tmp = new URI(tmp.getScheme(), tmp.getSchemeSpecificPart(), null);
            }
            return tmp.toURL().openStream();
        }
        catch (final Exception e) {
            throw new XMLSecurityException(e);
        }
    }
}
