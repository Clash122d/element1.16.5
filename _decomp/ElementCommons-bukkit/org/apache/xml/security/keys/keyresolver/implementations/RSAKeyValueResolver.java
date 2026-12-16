// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.keys.keyresolver.implementations;

import org.slf4j.LoggerFactory;
import java.security.PrivateKey;
import javax.crypto.SecretKey;
import java.security.cert.X509Certificate;
import org.apache.xml.security.exceptions.XMLSecurityException;
import org.apache.xml.security.keys.content.keyvalues.RSAKeyValue;
import java.security.PublicKey;
import org.apache.xml.security.utils.XMLUtils;
import org.apache.xml.security.keys.storage.StorageResolver;
import org.w3c.dom.Element;
import org.slf4j.Logger;
import org.apache.xml.security.keys.keyresolver.KeyResolverSpi;

public class RSAKeyValueResolver extends KeyResolverSpi
{
    private static final Logger LOG;
    
    @Override
    protected boolean engineCanResolve(final Element element, final String baseURI, final StorageResolver storage) {
        return XMLUtils.elementIsInSignatureSpace(element, "KeyValue") || XMLUtils.elementIsInSignatureSpace(element, "RSAKeyValue");
    }
    
    @Override
    protected PublicKey engineResolvePublicKey(final Element element, final String baseURI, final StorageResolver storage, final boolean secureValidation) {
        if (element == null) {
            return null;
        }
        RSAKeyValueResolver.LOG.debug("Can I resolve {}", (Object)element.getTagName());
        final boolean isKeyValue = XMLUtils.elementIsInSignatureSpace(element, "KeyValue");
        Element rsaKeyElement = null;
        if (isKeyValue) {
            rsaKeyElement = XMLUtils.selectDsNode(element.getFirstChild(), "RSAKeyValue", 0);
        }
        else if (XMLUtils.elementIsInSignatureSpace(element, "RSAKeyValue")) {
            rsaKeyElement = element;
        }
        if (rsaKeyElement == null) {
            return null;
        }
        try {
            final RSAKeyValue rsaKeyValue = new RSAKeyValue(rsaKeyElement, baseURI);
            return rsaKeyValue.getPublicKey();
        }
        catch (final XMLSecurityException ex) {
            RSAKeyValueResolver.LOG.debug("XMLSecurityException", (Throwable)ex);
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
        LOG = LoggerFactory.getLogger((Class)RSAKeyValueResolver.class);
    }
}
