// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.keys.keyresolver.implementations;

import org.slf4j.LoggerFactory;
import java.security.PrivateKey;
import org.apache.xml.security.encryption.EncryptedKey;
import org.apache.xml.security.encryption.XMLEncryptionException;
import org.apache.xml.security.encryption.XMLCipher;
import javax.crypto.SecretKey;
import java.security.cert.X509Certificate;
import java.security.PublicKey;
import org.apache.xml.security.utils.XMLUtils;
import org.apache.xml.security.keys.storage.StorageResolver;
import org.w3c.dom.Element;
import java.util.Collections;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import java.security.Key;
import org.slf4j.Logger;
import org.apache.xml.security.keys.keyresolver.KeyResolverSpi;

public class EncryptedKeyResolver extends KeyResolverSpi
{
    private static final Logger LOG;
    private final Key kek;
    private final String algorithm;
    private final List<KeyResolverSpi> internalKeyResolvers;
    
    public EncryptedKeyResolver(final String algorithm, final List<KeyResolverSpi> internalKeyResolvers) {
        this(algorithm, null, internalKeyResolvers);
    }
    
    public EncryptedKeyResolver(final String algorithm, final Key kek, final List<KeyResolverSpi> internalKeyResolvers) {
        this.algorithm = algorithm;
        this.kek = kek;
        if (internalKeyResolvers != null) {
            this.internalKeyResolvers = new ArrayList<KeyResolverSpi>(internalKeyResolvers);
        }
        else {
            this.internalKeyResolvers = Collections.emptyList();
        }
    }
    
    @Override
    protected boolean engineCanResolve(final Element element, final String baseURI, final StorageResolver storage) {
        return XMLUtils.elementIsInEncryptionSpace(element, "EncryptedKey");
    }
    
    @Override
    protected PublicKey engineResolvePublicKey(final Element element, final String baseURI, final StorageResolver storage, final boolean secureValidation) {
        return null;
    }
    
    @Override
    protected X509Certificate engineResolveX509Certificate(final Element element, final String baseURI, final StorageResolver storage, final boolean secureValidation) {
        return null;
    }
    
    @Override
    protected SecretKey engineResolveSecretKey(final Element element, final String baseURI, final StorageResolver storage, final boolean secureValidation) {
        if (element == null) {
            return null;
        }
        EncryptedKeyResolver.LOG.debug("EncryptedKeyResolver - Can I resolve {}", (Object)element.getTagName());
        SecretKey key = null;
        EncryptedKeyResolver.LOG.debug("Passed an Encrypted Key");
        try {
            final XMLCipher cipher = XMLCipher.getInstance();
            cipher.init(4, this.kek);
            for (int size = this.internalKeyResolvers.size(), i = 0; i < size; ++i) {
                cipher.registerInternalKeyResolver(this.internalKeyResolvers.get(i));
            }
            final EncryptedKey ek = cipher.loadEncryptedKey(element);
            key = (SecretKey)cipher.decryptKey(ek, this.algorithm);
        }
        catch (final XMLEncryptionException e) {
            EncryptedKeyResolver.LOG.debug(e.getMessage(), (Throwable)e);
        }
        return key;
    }
    
    @Override
    protected PrivateKey engineResolvePrivateKey(final Element element, final String baseURI, final StorageResolver storage, final boolean secureValidation) {
        return null;
    }
    
    static {
        LOG = LoggerFactory.getLogger((Class)RSAKeyValueResolver.class);
    }
}
