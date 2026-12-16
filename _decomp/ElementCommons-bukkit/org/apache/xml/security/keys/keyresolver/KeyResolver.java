// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.keys.keyresolver;

import java.util.concurrent.CopyOnWriteArrayList;
import org.slf4j.LoggerFactory;
import org.apache.xml.security.keys.keyresolver.implementations.ECKeyValueResolver;
import org.apache.xml.security.keys.keyresolver.implementations.X509DigestResolver;
import org.apache.xml.security.keys.keyresolver.implementations.KeyInfoReferenceResolver;
import org.apache.xml.security.keys.keyresolver.implementations.DEREncodedKeyValueResolver;
import org.apache.xml.security.keys.keyresolver.implementations.X509IssuerSerialResolver;
import org.apache.xml.security.keys.keyresolver.implementations.X509SubjectNameResolver;
import org.apache.xml.security.keys.keyresolver.implementations.RetrievalMethodResolver;
import org.apache.xml.security.keys.keyresolver.implementations.X509SKIResolver;
import org.apache.xml.security.keys.keyresolver.implementations.X509CertificateResolver;
import org.apache.xml.security.keys.keyresolver.implementations.DSAKeyValueResolver;
import org.apache.xml.security.keys.keyresolver.implementations.RSAKeyValueResolver;
import java.util.Collection;
import java.util.ArrayList;
import org.apache.xml.security.utils.ClassLoaderUtils;
import org.apache.xml.security.utils.JavaUtils;
import java.security.PublicKey;
import java.util.Iterator;
import java.security.cert.X509Certificate;
import org.apache.xml.security.keys.storage.StorageResolver;
import org.w3c.dom.Element;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.List;
import org.slf4j.Logger;

public class KeyResolver
{
    private static final Logger LOG;
    private static List<KeyResolverSpi> resolverList;
    private static final AtomicBoolean defaultResolversAdded;
    
    public static int length() {
        return KeyResolver.resolverList.size();
    }
    
    public static final X509Certificate getX509Certificate(final Element element, final String baseURI, final StorageResolver storage, final boolean secureValidation) throws KeyResolverException {
        for (final KeyResolverSpi resolver : KeyResolver.resolverList) {
            if (resolver == null) {
                final Object[] exArgs = { (element != null && element.getNodeType() == 1) ? element.getTagName() : "null" };
                throw new KeyResolverException("utils.resolver.noClass", exArgs);
            }
            KeyResolver.LOG.debug("check resolvability by class {}", (Object)resolver.getClass());
            final X509Certificate cert = resolver.engineLookupResolveX509Certificate(element, baseURI, storage, secureValidation);
            if (cert != null) {
                return cert;
            }
        }
        final Object[] exArgs2 = { (element != null && element.getNodeType() == 1) ? element.getTagName() : "null" };
        throw new KeyResolverException("utils.resolver.noClass", exArgs2);
    }
    
    public static final PublicKey getPublicKey(final Element element, final String baseURI, final StorageResolver storage, final boolean secureValidation) throws KeyResolverException {
        for (final KeyResolverSpi resolver : KeyResolver.resolverList) {
            if (resolver == null) {
                final Object[] exArgs = { (element != null && element.getNodeType() == 1) ? element.getTagName() : "null" };
                throw new KeyResolverException("utils.resolver.noClass", exArgs);
            }
            KeyResolver.LOG.debug("check resolvability by class {}", (Object)resolver.getClass());
            final PublicKey cert = resolver.engineLookupAndResolvePublicKey(element, baseURI, storage, secureValidation);
            if (cert != null) {
                return cert;
            }
        }
        final Object[] exArgs2 = { (element != null && element.getNodeType() == 1) ? element.getTagName() : "null" };
        throw new KeyResolverException("utils.resolver.noClass", exArgs2);
    }
    
    public static void register(final String className) throws ClassNotFoundException, IllegalAccessException, InstantiationException {
        JavaUtils.checkRegisterPermission();
        final KeyResolverSpi keyResolverSpi = (KeyResolverSpi)ClassLoaderUtils.loadClass(className, KeyResolver.class).newInstance();
        register(keyResolverSpi, false);
    }
    
    public static void registerAtStart(final String className) {
        JavaUtils.checkRegisterPermission();
        KeyResolverSpi keyResolverSpi = null;
        Exception ex = null;
        try {
            keyResolverSpi = (KeyResolverSpi)ClassLoaderUtils.loadClass(className, KeyResolver.class).newInstance();
            register(keyResolverSpi, true);
        }
        catch (final ClassNotFoundException | IllegalAccessException | InstantiationException e) {
            ex = e;
        }
        if (ex != null) {
            throw (IllegalArgumentException)new IllegalArgumentException("Invalid KeyResolver class name").initCause(ex);
        }
    }
    
    public static void register(final KeyResolverSpi keyResolverSpi, final boolean start) {
        JavaUtils.checkRegisterPermission();
        if (start) {
            KeyResolver.resolverList.add(0, keyResolverSpi);
        }
        else {
            KeyResolver.resolverList.add(keyResolverSpi);
        }
    }
    
    public static void registerClassNames(final List<String> classNames) throws ClassNotFoundException, IllegalAccessException, InstantiationException {
        JavaUtils.checkRegisterPermission();
        final List<KeyResolverSpi> keyResolverList = new ArrayList<KeyResolverSpi>(classNames.size());
        for (final String className : classNames) {
            final KeyResolverSpi keyResolverSpi = (KeyResolverSpi)ClassLoaderUtils.loadClass(className, KeyResolver.class).newInstance();
            keyResolverList.add(keyResolverSpi);
        }
        KeyResolver.resolverList.addAll(keyResolverList);
    }
    
    public static void registerDefaultResolvers() {
        if (KeyResolver.defaultResolversAdded.compareAndSet(false, true)) {
            final List<KeyResolverSpi> keyResolverList = new ArrayList<KeyResolverSpi>();
            keyResolverList.add(new RSAKeyValueResolver());
            keyResolverList.add(new DSAKeyValueResolver());
            keyResolverList.add(new X509CertificateResolver());
            keyResolverList.add(new X509SKIResolver());
            keyResolverList.add(new RetrievalMethodResolver());
            keyResolverList.add(new X509SubjectNameResolver());
            keyResolverList.add(new X509IssuerSerialResolver());
            keyResolverList.add(new DEREncodedKeyValueResolver());
            keyResolverList.add(new KeyInfoReferenceResolver());
            keyResolverList.add(new X509DigestResolver());
            keyResolverList.add(new ECKeyValueResolver());
            KeyResolver.resolverList.addAll(keyResolverList);
        }
    }
    
    public static Iterator<KeyResolverSpi> iterator() {
        return new ResolverIterator(KeyResolver.resolverList);
    }
    
    static {
        LOG = LoggerFactory.getLogger((Class)KeyResolver.class);
        KeyResolver.resolverList = new CopyOnWriteArrayList<KeyResolverSpi>();
        defaultResolversAdded = new AtomicBoolean();
    }
    
    static class ResolverIterator implements Iterator<KeyResolverSpi>
    {
        private List<KeyResolverSpi> res;
        private Iterator<KeyResolverSpi> it;
        
        public ResolverIterator(final List<KeyResolverSpi> list) {
            this.res = list;
            this.it = this.res.iterator();
        }
        
        @Override
        public boolean hasNext() {
            return this.it.hasNext();
        }
        
        @Override
        public KeyResolverSpi next() {
            final KeyResolverSpi resolver = this.it.next();
            if (resolver == null) {
                throw new RuntimeException("utils.resolver.noClass");
            }
            return resolver;
        }
        
        @Override
        public void remove() {
            throw new UnsupportedOperationException("Can't remove resolvers using the iterator");
        }
    }
}
