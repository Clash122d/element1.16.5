// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.config;

import org.apache.xml.security.exceptions.XMLSecurityException;
import org.apache.xml.security.stax.ext.ResourceResolver;
import org.apache.xml.security.utils.ClassLoaderUtils;
import org.apache.xml.security.configuration.ResolverType;
import java.util.ArrayList;
import org.apache.xml.security.configuration.ResourceResolversType;
import org.apache.xml.security.stax.ext.ResourceResolverLookup;
import java.util.List;

public final class ResourceResolverMapper
{
    private static List<ResourceResolverLookup> resourceResolvers;
    
    private ResourceResolverMapper() {
    }
    
    protected static synchronized void init(final ResourceResolversType resourceResolversType, final Class<?> callingClass) throws Exception {
        final List<ResolverType> handlerList = resourceResolversType.getResolver();
        ResourceResolverMapper.resourceResolvers = new ArrayList<ResourceResolverLookup>(handlerList.size() + 1);
        for (int i = 0; i < handlerList.size(); ++i) {
            final ResolverType uriResolverType = handlerList.get(i);
            ResourceResolverMapper.resourceResolvers.add((ResourceResolverLookup)ClassLoaderUtils.loadClass(uriResolverType.getJAVACLASS(), callingClass).newInstance());
        }
    }
    
    public static ResourceResolver getResourceResolver(final String uri, final String baseURI) throws XMLSecurityException {
        for (int i = 0; i < ResourceResolverMapper.resourceResolvers.size(); ++i) {
            final ResourceResolverLookup resourceResolver = ResourceResolverMapper.resourceResolvers.get(i);
            final ResourceResolverLookup rr = resourceResolver.canResolve(uri, baseURI);
            if (rr != null) {
                return rr.newInstance(uri, baseURI);
            }
        }
        throw new XMLSecurityException("utils.resolver.noClass", new Object[] { uri, baseURI });
    }
}
