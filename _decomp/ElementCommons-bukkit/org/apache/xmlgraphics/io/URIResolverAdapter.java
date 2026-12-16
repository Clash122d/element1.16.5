// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.io;

import java.io.OutputStream;
import java.io.InputStream;
import javax.xml.transform.Source;
import javax.xml.transform.TransformerException;
import java.io.IOException;
import java.net.URL;
import java.net.URI;
import javax.xml.transform.URIResolver;

public class URIResolverAdapter implements ResourceResolver
{
    private final URIResolver resolver;
    
    public URIResolverAdapter(final URIResolver resolver) {
        this.resolver = resolver;
    }
    
    @Override
    public Resource getResource(final URI uri) throws IOException {
        try {
            final Source src = this.resolver.resolve(uri.toASCIIString(), null);
            InputStream resourceStream = XmlSourceUtil.getInputStream(src);
            if (resourceStream == null) {
                final URL url = new URL(src.getSystemId());
                resourceStream = url.openStream();
            }
            return new Resource(resourceStream);
        }
        catch (final TransformerException e) {
            throw new IOException(e.getMessage());
        }
    }
    
    @Override
    public OutputStream getOutputStream(final URI uri) throws IOException {
        try {
            final Source src = this.resolver.resolve(uri.toASCIIString(), null);
            return new URL(src.getSystemId()).openConnection().getOutputStream();
        }
        catch (final TransformerException te) {
            throw new IOException(te.getMessage());
        }
    }
}
