// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.keys.keyresolver.implementations;

import org.slf4j.LoggerFactory;
import java.security.PrivateKey;
import java.security.Key;
import javax.crypto.SecretKey;
import java.security.cert.X509Certificate;
import org.apache.xml.security.keys.keyresolver.KeyResolverException;
import java.security.PublicKey;
import org.apache.xml.security.utils.XMLUtils;
import org.apache.xml.security.keys.storage.StorageResolver;
import org.w3c.dom.Element;
import java.security.KeyStore;
import org.slf4j.Logger;
import org.apache.xml.security.keys.keyresolver.KeyResolverSpi;

public class SecretKeyResolver extends KeyResolverSpi
{
    private static final Logger LOG;
    private final KeyStore keyStore;
    private final char[] password;
    
    public SecretKeyResolver(final KeyStore keyStore, final char[] password) {
        this.keyStore = keyStore;
        this.password = password;
    }
    
    @Override
    protected boolean engineCanResolve(final Element element, final String baseURI, final StorageResolver storage) {
        return XMLUtils.elementIsInSignatureSpace(element, "KeyName");
    }
    
    @Override
    protected PublicKey engineResolvePublicKey(final Element element, final String baseURI, final StorageResolver storage, final boolean secureValidation) throws KeyResolverException {
        return null;
    }
    
    @Override
    protected X509Certificate engineResolveX509Certificate(final Element element, final String baseURI, final StorageResolver storage, final boolean secureValidation) throws KeyResolverException {
        return null;
    }
    
    @Override
    protected SecretKey engineResolveSecretKey(final Element element, final String baseURI, final StorageResolver storage, final boolean secureValidation) throws KeyResolverException {
        SecretKeyResolver.LOG.debug("Can I resolve {}?", (Object)element.getTagName());
        if (XMLUtils.elementIsInSignatureSpace(element, "KeyName")) {
            final String keyName = element.getFirstChild().getNodeValue();
            try {
                final Key key = this.keyStore.getKey(keyName, this.password);
                if (key instanceof SecretKey) {
                    return (SecretKey)key;
                }
            }
            catch (final Exception e) {
                SecretKeyResolver.LOG.debug("Cannot recover the key", (Throwable)e);
            }
        }
        SecretKeyResolver.LOG.debug("I can't");
        return null;
    }
    
    @Override
    protected PrivateKey engineResolvePrivateKey(final Element element, final String baseURI, final StorageResolver storage, final boolean secureValidation) {
        return null;
    }
    
    static {
        LOG = LoggerFactory.getLogger((Class)SecretKeyResolver.class);
    }
}
