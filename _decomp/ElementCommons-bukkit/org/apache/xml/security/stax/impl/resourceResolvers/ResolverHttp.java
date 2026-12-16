// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.impl.resourceResolvers;

import java.net.URL;
import java.io.IOException;
import java.net.URISyntaxException;
import org.apache.xml.security.exceptions.XMLSecurityException;
import java.net.HttpURLConnection;
import java.net.URI;
import java.io.InputStream;
import org.apache.xml.security.stax.ext.stax.XMLSecStartElement;
import java.util.regex.Pattern;
import java.net.Proxy;
import org.apache.xml.security.stax.ext.ResourceResolverLookup;
import org.apache.xml.security.stax.ext.ResourceResolver;

public class ResolverHttp implements ResourceResolver, ResourceResolverLookup
{
    private static Proxy proxy;
    private String uri;
    private String baseURI;
    private Pattern pattern;
    
    public ResolverHttp() {
        this.pattern = Pattern.compile("^http[s]?://.*");
    }
    
    public ResolverHttp(final String uri, final String baseURI) {
        this.pattern = Pattern.compile("^http[s]?://.*");
        this.uri = uri;
        this.baseURI = baseURI;
    }
    
    public static void setProxy(final Proxy proxy) {
        ResolverHttp.proxy = proxy;
    }
    
    @Override
    public ResourceResolverLookup canResolve(final String uri, final String baseURI) {
        if (uri == null) {
            return null;
        }
        if (this.pattern.matcher(uri).matches() || (baseURI != null && this.pattern.matcher(baseURI).matches())) {
            return this;
        }
        return null;
    }
    
    @Override
    public ResourceResolver newInstance(final String uri, final String baseURI) {
        return new ResolverHttp(uri, baseURI);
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
            final URL url = tmp.toURL();
            HttpURLConnection urlConnection;
            if (ResolverHttp.proxy != null) {
                urlConnection = (HttpURLConnection)url.openConnection(ResolverHttp.proxy);
            }
            else {
                urlConnection = (HttpURLConnection)url.openConnection();
            }
            return urlConnection.getInputStream();
        }
        catch (final URISyntaxException | IOException e) {
            throw new XMLSecurityException(e);
        }
    }
}
