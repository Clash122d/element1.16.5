// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.keys.keyresolver.implementations;

import org.slf4j.LoggerFactory;
import java.security.PrivateKey;
import javax.crypto.SecretKey;
import java.security.cert.X509Certificate;
import org.apache.xml.security.exceptions.XMLSecurityException;
import org.apache.xml.security.keys.content.keyvalues.DSAKeyValue;
import java.security.PublicKey;
import org.apache.xml.security.utils.XMLUtils;
import org.apache.xml.security.keys.storage.StorageResolver;
import org.w3c.dom.Element;
import org.slf4j.Logger;
import org.apache.xml.security.keys.keyresolver.KeyResolverSpi;

public class DSAKeyValueResolver extends KeyResolverSpi
{
    private static final Logger LOG;
    
    @Override
    protected boolean engineCanResolve(final Element element, final String baseURI, final StorageResolver storage) {
        return XMLUtils.elementIsInSignatureSpace(element, "KeyValue") || XMLUtils.elementIsInSignatureSpace(element, "DSAKeyValue");
    }
    
    @Override
    protected PublicKey engineResolvePublicKey(final Element element, final String baseURI, final StorageResolver storage, final boolean secureValidation) {
        if (element == null) {
            return null;
        }
        Element dsaKeyElement = null;
        final boolean isKeyValue = XMLUtils.elementIsInSignatureSpace(element, "KeyValue");
        if (isKeyValue) {
            dsaKeyElement = XMLUtils.selectDsNode(element.getFirstChild(), "DSAKeyValue", 0);
        }
        else if (XMLUtils.elementIsInSignatureSpace(element, "DSAKeyValue")) {
            dsaKeyElement = element;
        }
        if (dsaKeyElement == null) {
            return null;
        }
        try {
            final DSAKeyValue dsaKeyValue = new DSAKeyValue(dsaKeyElement, baseURI);
            final PublicKey pk = dsaKeyValue.getPublicKey();
            return pk;
        }
        catch (final XMLSecurityException ex) {
            DSAKeyValueResolver.LOG.debug(ex.getMessage(), (Throwable)ex);
            return null;
        }
    }
    
    @Override
    protected X509Certificate engineResolveX509Certificate(final Element element, final String baseURI, final StorageResolver storage, final boolean secureValidation) {
        return null;
    }
    
    @Override
    protected SecretKey engineResolveSecretKey(final Element element, final String baseURI, final StorageResolver storage, final boolean secureValidation) {
        return null;
    }
    
    @Override
    protected PrivateKey engineResolvePrivateKey(final Element element, final String baseURI, final StorageResolver storage, final boolean secureValidation) {
        return null;
    }
    
    static {
        LOG = LoggerFactory.getLogger((Class)DSAKeyValueResolver.class);
    }
}
