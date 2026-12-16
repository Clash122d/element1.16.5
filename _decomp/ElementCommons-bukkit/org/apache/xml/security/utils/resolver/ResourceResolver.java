// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.utils.resolver;

import java.util.concurrent.CopyOnWriteArrayList;
import org.slf4j.LoggerFactory;
import org.apache.xml.security.signature.XMLSignatureInput;
import org.apache.xml.security.utils.resolver.implementations.ResolverDirectHTTP;
import org.apache.xml.security.utils.resolver.implementations.ResolverXPointer;
import org.apache.xml.security.utils.resolver.implementations.ResolverLocalFilesystem;
import org.apache.xml.security.utils.resolver.implementations.ResolverFragment;
import java.util.Iterator;
import java.util.Collection;
import java.util.ArrayList;
import org.apache.xml.security.utils.ClassLoaderUtils;
import org.apache.xml.security.utils.JavaUtils;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.List;
import org.slf4j.Logger;

public class ResourceResolver
{
    private static final Logger LOG;
    private static final List<ResourceResolverSpi> resolverList;
    private static final AtomicBoolean defaultResolversAdded;
    
    public static void register(final String className) throws ClassNotFoundException, IllegalAccessException, InstantiationException {
        JavaUtils.checkRegisterPermission();
        final Class<ResourceResolverSpi> resourceResolverClass = (Class<ResourceResolverSpi>)ClassLoaderUtils.loadClass(className, ResourceResolver.class);
        register(resourceResolverClass.newInstance(), false);
    }
    
    public static void registerAtStart(final String className) throws ClassNotFoundException, IllegalAccessException, InstantiationException {
        JavaUtils.checkRegisterPermission();
        final Class<ResourceResolverSpi> resourceResolverClass = (Class<ResourceResolverSpi>)ClassLoaderUtils.loadClass(className, ResourceResolver.class);
        register(resourceResolverClass.newInstance(), true);
    }
    
    public static void register(final ResourceResolverSpi resourceResolverSpi, final boolean start) {
        JavaUtils.checkRegisterPermission();
        if (start) {
            ResourceResolver.resolverList.add(0, resourceResolverSpi);
        }
        else {
            ResourceResolver.resolverList.add(resourceResolverSpi);
        }
        ResourceResolver.LOG.debug("Registered resolver: {}", (Object)resourceResolverSpi.toString());
    }
    
    public static void registerClassNames(final List<String> classNames) throws ClassNotFoundException, IllegalAccessException, InstantiationException {
        JavaUtils.checkRegisterPermission();
        final List<ResourceResolverSpi> resourceResolversToAdd = new ArrayList<ResourceResolverSpi>(classNames.size());
        for (final String className : classNames) {
            final ResourceResolverSpi resourceResolverSpi = (ResourceResolverSpi)ClassLoaderUtils.loadClass(className, ResourceResolver.class).newInstance();
            resourceResolversToAdd.add(resourceResolverSpi);
        }
        ResourceResolver.resolverList.addAll(resourceResolversToAdd);
    }
    
    public static void registerDefaultResolvers() {
        if (ResourceResolver.defaultResolversAdded.compareAndSet(false, true)) {
            final List<ResourceResolverSpi> resourceResolversToAdd = new ArrayList<ResourceResolverSpi>();
            resourceResolversToAdd.add(new ResolverFragment());
            resourceResolversToAdd.add(new ResolverLocalFilesystem());
            resourceResolversToAdd.add(new ResolverXPointer());
            resourceResolversToAdd.add(new ResolverDirectHTTP());
            ResourceResolver.resolverList.addAll(resourceResolversToAdd);
        }
    }
    
    public static XMLSignatureInput resolve(final ResourceResolverContext context) throws ResourceResolverException {
        for (final ResourceResolverSpi resolver : ResourceResolver.resolverList) {
            ResourceResolver.LOG.debug("check resolvability by class {}", (Object)resolver.getClass().getName());
            if (resolver.engineCanResolveURI(context)) {
                if (context.secureValidation && (resolver instanceof ResolverLocalFilesystem || resolver instanceof ResolverDirectHTTP)) {
                    final Object[] exArgs = { resolver.getClass().getName() };
                    throw new ResourceResolverException("signature.Reference.ForbiddenResolver", exArgs, context.uriToResolve, context.baseUri);
                }
                return resolver.engineResolveURI(context);
            }
        }
        final Object[] exArgs2 = { (context.uriToResolve != null) ? context.uriToResolve : "null", context.baseUri };
        throw new ResourceResolverException("utils.resolver.noClass", exArgs2, context.uriToResolve, context.baseUri);
    }
    
    public static XMLSignatureInput resolve(final List<ResourceResolverSpi> individualResolvers, final ResourceResolverContext context) throws ResourceResolverException {
        ResourceResolver.LOG.debug("I was asked to create a ResourceResolver and got {}", (Object)((individualResolvers == null) ? 0 : individualResolvers.size()));
        if (individualResolvers != null) {
            for (final ResourceResolverSpi resolver : individualResolvers) {
                final String currentClass = resolver.getClass().getName();
                ResourceResolver.LOG.debug("check resolvability by class {}", (Object)currentClass);
                if (resolver.engineCanResolveURI(context)) {
                    return resolver.engineResolveURI(context);
                }
            }
        }
        return resolve(context);
    }
    
    static {
        LOG = LoggerFactory.getLogger((Class)ResourceResolver.class);
        resolverList = new CopyOnWriteArrayList<ResourceResolverSpi>();
        defaultResolversAdded = new AtomicBoolean();
    }
}
