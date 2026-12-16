// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.keys.keyresolver.implementations;

import org.slf4j.LoggerFactory;
import java.security.PrivateKey;
import javax.crypto.SecretKey;
import java.security.cert.X509Certificate;
import org.apache.xml.security.exceptions.XMLSecurityException;
import org.apache.xml.security.keys.content.keyvalues.ECKeyValue;
import java.security.PublicKey;
import org.apache.xml.security.utils.XMLUtils;
import org.apache.xml.security.keys.storage.StorageResolver;
import org.w3c.dom.Element;
import org.slf4j.Logger;
import org.apache.xml.security.keys.keyresolver.KeyResolverSpi;

public class ECKeyValueResolver extends KeyResolverSpi
{
    private static final Logger LOG;
    
    @Override
    protected boolean engineCanResolve(final Element element, final String baseURI, final StorageResolver storage) {
        return XMLUtils.elementIsInSignatureSpace(element, "KeyValue") || XMLUtils.elementIsInSignatureSpace(element, "ECKeyValue");
    }
    
    @Override
    protected PublicKey engineResolvePublicKey(final Element element, final String baseURI, final StorageResolver storage, final boolean secureValidation) {
        if (element == null) {
            return null;
        }
        Element ecKeyElement = null;
        final boolean isKeyValue = XMLUtils.elementIsInSignatureSpace(element, "KeyValue");
        if (isKeyValue) {
            ecKeyElement = XMLUtils.selectDs11Node(element.getFirstChild(), "ECKeyValue", 0);
        }
        else if (XMLUtils.elementIsInSignature11Space(element, "ECKeyValue")) {
            ecKeyElement = element;
        }
        if (ecKeyElement == null) {
            return null;
        }
        try {
            final ECKeyValue ecKeyValue = new ECKeyValue(ecKeyElement, baseURI);
            return ecKeyValue.getPublicKey();
        }
        catch (final XMLSecurityException ex) {
            ECKeyValueResolver.LOG.debug(ex.getMessage(), (Throwable)ex);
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
        LOG = LoggerFactory.getLogger((Class)ECKeyValueResolver.class);
    }
}
