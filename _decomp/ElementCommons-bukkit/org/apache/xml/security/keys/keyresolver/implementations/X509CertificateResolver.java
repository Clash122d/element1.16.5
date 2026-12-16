// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.keys.keyresolver.implementations;

import org.slf4j.LoggerFactory;
import java.security.PrivateKey;
import javax.crypto.SecretKey;
import org.apache.xml.security.exceptions.XMLSecurityException;
import org.apache.xml.security.keys.content.x509.XMLX509Certificate;
import org.apache.xml.security.utils.XMLUtils;
import org.apache.xml.security.keys.keyresolver.KeyResolverException;
import java.security.cert.X509Certificate;
import java.security.PublicKey;
import org.apache.xml.security.keys.storage.StorageResolver;
import org.w3c.dom.Element;
import org.slf4j.Logger;
import org.apache.xml.security.keys.keyresolver.KeyResolverSpi;

public class X509CertificateResolver extends KeyResolverSpi
{
    private static final Logger LOG;
    
    @Override
    protected boolean engineCanResolve(final Element element, final String baseURI, final StorageResolver storage) {
        return "http://www.w3.org/2000/09/xmldsig#".equals(element.getNamespaceURI());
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
        try {
            final Element[] els = XMLUtils.selectDsNodes(element.getFirstChild(), "X509Certificate");
            if (els != null && els.length != 0) {
                for (int i = 0; i < els.length; ++i) {
                    final XMLX509Certificate xmlCert = new XMLX509Certificate(els[i], baseURI);
                    final X509Certificate cert = xmlCert.getX509Certificate();
                    if (cert != null) {
                        return cert;
                    }
                }
                return null;
            }
            final Element el = XMLUtils.selectDsNode(element.getFirstChild(), "X509Data", 0);
            if (el != null) {
                return this.engineResolveX509Certificate(el, baseURI, storage, secureValidation);
            }
            return null;
        }
        catch (final XMLSecurityException ex) {
            X509CertificateResolver.LOG.debug("Security Exception", (Throwable)ex);
            throw new KeyResolverException(ex);
        }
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
        LOG = LoggerFactory.getLogger((Class)X509CertificateResolver.class);
    }
}
