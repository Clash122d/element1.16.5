// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.keys.storage;

import java.util.NoSuchElementException;
import org.slf4j.LoggerFactory;
import java.security.cert.Certificate;
import java.util.Iterator;
import org.apache.xml.security.keys.storage.implementations.SingleCertificateResolver;
import org.apache.xml.security.keys.storage.implementations.KeyStoreResolver;
import java.security.cert.X509Certificate;
import java.security.KeyStore;
import java.util.ArrayList;
import java.util.List;
import org.slf4j.Logger;

public class StorageResolver
{
    private static final Logger LOG;
    private final List<StorageResolverSpi> storageResolvers;
    
    public StorageResolver(final StorageResolverSpi resolver) {
        this.storageResolvers = new ArrayList<StorageResolverSpi>();
        this.add(resolver);
    }
    
    public StorageResolver(final KeyStore keyStore) {
        this.storageResolvers = new ArrayList<StorageResolverSpi>();
        this.add(keyStore);
    }
    
    public StorageResolver(final X509Certificate x509certificate) {
        this.storageResolvers = new ArrayList<StorageResolverSpi>();
        this.add(x509certificate);
    }
    
    public void add(final StorageResolverSpi resolver) {
        this.storageResolvers.add(resolver);
    }
    
    public void add(final KeyStore keyStore) {
        try {
            this.add(new KeyStoreResolver(keyStore));
        }
        catch (final StorageResolverException ex) {
            StorageResolver.LOG.error("Could not add KeyStore because of: ", (Throwable)ex);
        }
    }
    
    public void add(final X509Certificate x509certificate) {
        this.add(new SingleCertificateResolver(x509certificate));
    }
    
    public Iterator<Certificate> getIterator() {
        return new StorageResolverIterator(this.storageResolvers.iterator());
    }
    
    static {
        LOG = LoggerFactory.getLogger((Class)StorageResolver.class);
    }
    
    static class StorageResolverIterator implements Iterator<Certificate>
    {
        private final Iterator<StorageResolverSpi> resolvers;
        private Iterator<Certificate> currentResolver;
        
        public StorageResolverIterator(final Iterator<StorageResolverSpi> resolvers) {
            this.resolvers = resolvers;
            this.currentResolver = this.findNextResolver();
        }
        
        @Override
        public boolean hasNext() {
            if (this.currentResolver == null) {
                return false;
            }
            if (this.currentResolver.hasNext()) {
                return true;
            }
            this.currentResolver = this.findNextResolver();
            return this.currentResolver != null;
        }
        
        @Override
        public Certificate next() {
            if (this.hasNext()) {
                return this.currentResolver.next();
            }
            throw new NoSuchElementException();
        }
        
        @Override
        public void remove() {
            throw new UnsupportedOperationException("Can't remove keys from KeyStore");
        }
        
        private Iterator<Certificate> findNextResolver() {
            while (this.resolvers.hasNext()) {
                final StorageResolverSpi resolverSpi = this.resolvers.next();
                final Iterator<Certificate> iter = resolverSpi.getIterator();
                if (iter.hasNext()) {
                    return iter;
                }
            }
            return null;
        }
    }
}
