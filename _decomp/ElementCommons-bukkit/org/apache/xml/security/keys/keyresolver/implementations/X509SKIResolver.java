// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.keys.keyresolver.implementations;

import org.slf4j.LoggerFactory;
import java.security.PrivateKey;
import javax.crypto.SecretKey;
import java.security.cert.Certificate;
import java.util.Iterator;
import org.apache.xml.security.exceptions.XMLSecurityException;
import org.apache.xml.security.keys.content.x509.XMLX509SKI;
import org.apache.xml.security.keys.keyresolver.KeyResolverException;
import java.security.cert.X509Certificate;
import java.security.PublicKey;
import org.apache.xml.security.utils.XMLUtils;
import org.apache.xml.security.keys.storage.StorageResolver;
import org.w3c.dom.Element;
import org.slf4j.Logger;
import org.apache.xml.security.keys.keyresolver.KeyResolverSpi;

public class X509SKIResolver extends KeyResolverSpi
{
    private static final Logger LOG;
    
    @Override
    protected boolean engineCanResolve(final Element element, final String baseURI, final StorageResolver storage) {
        if (!XMLUtils.elementIsInSignatureSpace(element, "X509Data")) {
            return false;
        }
        final Element[] x509childNodes = XMLUtils.selectDsNodes(element.getFirstChild(), "X509SKI");
        return x509childNodes != null && x509childNodes.length > 0;
    }
    
    @Override
    protected PublicKey engineResolvePublicKey(final Element element, final String baseURI, final StorageResolver storage, final boolean secureValidation) throws KeyResolverException {
        final X509Certificate cert = this.engineResolveX509Certificate(element, baseURI, storage, secureValidation);
        if (cert != null) {
            return cert.getPublicKey();
        }
        return null;
    }
    
    @Override
    protected X509Certificate engineResolveX509Certificate(final Element element, final String baseURI, final StorageResolver storage, final boolean secureValidation) throws KeyResolverException {
        final Element[] x509childNodes = XMLUtils.selectDsNodes(element.getFirstChild(), "X509SKI");
        if (x509childNodes == null || x509childNodes.length <= 0) {
            return null;
        }
        try {
            if (storage == null) {
                final Object[] exArgs = { "X509SKI" };
                final KeyResolverException ex = new KeyResolverException("KeyResolver.needStorageResolver", exArgs);
                X509SKIResolver.LOG.debug("", (Throwable)ex);
                throw ex;
            }
            final XMLX509SKI[] x509childObject = new XMLX509SKI[x509childNodes.length];
            for (int i = 0; i < x509childNodes.length; ++i) {
                x509childObject[i] = new XMLX509SKI(x509childNodes[i], baseURI);
            }
            final Iterator<Certificate> storageIterator = storage.getIterator();
            while (storageIterator.hasNext()) {
                final X509Certificate cert = storageIterator.next();
                final XMLX509SKI certSKI = new XMLX509SKI(element.getOwnerDocument(), cert);
                for (int j = 0; j < x509childObject.length; ++j) {
                    if (certSKI.equals(x509childObject[j])) {
                        X509SKIResolver.LOG.debug("Return PublicKey from {}", (Object)cert.getSubjectX500Principal().getName());
                        return cert;
                    }
                }
            }
        }
        catch (final XMLSecurityException ex2) {
            throw new KeyResolverException(ex2);
        }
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
        LOG = LoggerFactory.getLogger((Class)X509SKIResolver.class);
    }
}
