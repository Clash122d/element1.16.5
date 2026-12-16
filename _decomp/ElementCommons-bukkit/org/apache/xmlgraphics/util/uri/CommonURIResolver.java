// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.util.uri;

import javax.xml.transform.TransformerException;
import javax.xml.transform.Source;
import java.util.Iterator;
import org.apache.xmlgraphics.util.Service;
import java.util.LinkedList;
import java.util.List;
import javax.xml.transform.URIResolver;

public class CommonURIResolver implements URIResolver
{
    private final List uriResolvers;
    
    public CommonURIResolver() {
        this.uriResolvers = new LinkedList();
        final Iterator iter = Service.providers(URIResolver.class);
        while (iter.hasNext()) {
            final URIResolver resolver = iter.next();
            this.register(resolver);
        }
    }
    
    public static CommonURIResolver getDefaultURIResolver() {
        return DefaultInstanceHolder.INSTANCE;
    }
    
    @Override
    public Source resolve(final String href, final String base) {
        synchronized (this.uriResolvers) {
            for (final Object uriResolver : this.uriResolvers) {
                final URIResolver currentResolver = (URIResolver)uriResolver;
                try {
                    final Source result = currentResolver.resolve(href, base);
                    if (result != null) {
                        return result;
                    }
                    continue;
                }
                catch (final TransformerException ex) {}
            }
        }
        return null;
    }
    
    public void register(final URIResolver uriResolver) {
        synchronized (this.uriResolvers) {
            this.uriResolvers.add(uriResolver);
        }
    }
    
    public void unregister(final URIResolver uriResolver) {
        synchronized (this.uriResolvers) {
            this.uriResolvers.remove(uriResolver);
        }
    }
    
    private static final class DefaultInstanceHolder
    {
        private static final CommonURIResolver INSTANCE;
        
        static {
            INSTANCE = new CommonURIResolver();
        }
    }
}
