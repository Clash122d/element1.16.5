// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.keys.storage.implementations;

import java.util.NoSuchElementException;
import java.util.Enumeration;
import java.util.Collections;
import java.util.ArrayList;
import java.util.List;
import org.slf4j.LoggerFactory;
import java.security.cert.Certificate;
import java.util.Iterator;
import java.security.KeyStoreException;
import org.apache.xml.security.keys.storage.StorageResolverException;
import java.security.KeyStore;
import org.slf4j.Logger;
import org.apache.xml.security.keys.storage.StorageResolverSpi;

public class KeyStoreResolver extends StorageResolverSpi
{
    private static final Logger LOG;
    private final KeyStore keyStore;
    
    public KeyStoreResolver(final KeyStore keyStore) throws StorageResolverException {
        this.keyStore = keyStore;
        try {
            keyStore.aliases();
        }
        catch (final KeyStoreException ex) {
            throw new StorageResolverException(ex);
        }
    }
    
    @Override
    public Iterator<Certificate> getIterator() {
        return new KeyStoreIterator(this.keyStore);
    }
    
    static {
        LOG = LoggerFactory.getLogger((Class)KeyStoreResolver.class);
    }
    
    static class KeyStoreIterator implements Iterator<Certificate>
    {
        private final List<Certificate> certs;
        private int i;
        
        public KeyStoreIterator(final KeyStore keyStore) {
            final List<Certificate> tmpCerts = new ArrayList<Certificate>();
            try {
                final Enumeration<String> aliases = keyStore.aliases();
                while (aliases.hasMoreElements()) {
                    final String alias = aliases.nextElement();
                    final Certificate cert = keyStore.getCertificate(alias);
                    if (cert != null) {
                        tmpCerts.add(cert);
                    }
                }
            }
            catch (final KeyStoreException ex) {
                KeyStoreResolver.LOG.debug("Error reading certificates: {}", (Object)ex.getMessage());
            }
            this.certs = Collections.unmodifiableList((List<? extends Certificate>)tmpCerts);
            this.i = 0;
        }
        
        @Override
        public boolean hasNext() {
            return this.i < this.certs.size();
        }
        
        @Override
        public Certificate next() {
            if (this.hasNext()) {
                return this.certs.get(this.i++);
            }
            throw new NoSuchElementException();
        }
        
        @Override
        public void remove() {
            throw new UnsupportedOperationException("Can't remove keys from KeyStore");
        }
    }
}
