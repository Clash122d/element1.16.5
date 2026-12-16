// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.utils.resolver;

import java.util.Collections;
import org.w3c.dom.Attr;
import java.util.Map;

public class ResourceResolverContext
{
    private final Map<String, String> properties;
    public final String uriToResolve;
    public final boolean secureValidation;
    public final String baseUri;
    public final Attr attr;
    
    public ResourceResolverContext(final Attr attr, final String baseUri, final boolean secureValidation) {
        this(attr, baseUri, secureValidation, Collections.emptyMap());
    }
    
    public ResourceResolverContext(final Attr attr, final String baseUri, final boolean secureValidation, final Map<String, String> properties) {
        this.attr = attr;
        this.baseUri = baseUri;
        this.secureValidation = secureValidation;
        this.uriToResolve = ((attr != null) ? attr.getValue() : null);
        this.properties = Collections.unmodifiableMap((Map<? extends String, ? extends String>)((properties != null) ? properties : Collections.emptyMap()));
    }
    
    public Map<String, String> getProperties() {
        return this.properties;
    }
}
