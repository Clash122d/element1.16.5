// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.keys.keyresolver.implementations;

import org.slf4j.LoggerFactory;
import java.security.PrivateKey;
import java.security.cert.Certificate;
import java.util.Iterator;
import java.util.Arrays;
import org.apache.xml.security.keys.content.x509.XMLX509Digest;
import javax.crypto.SecretKey;
import org.apache.xml.security.keys.keyresolver.KeyResolverException;
import java.security.cert.X509Certificate;
import java.security.PublicKey;
import org.apache.xml.security.exceptions.XMLSecurityException;
import org.apache.xml.security.keys.content.X509Data;
import org.apache.xml.security.utils.XMLUtils;
import org.apache.xml.security.keys.storage.StorageResolver;
import org.w3c.dom.Element;
import org.slf4j.Logger;
import org.apache.xml.security.keys.keyresolver.KeyResolverSpi;

public class X509DigestResolver extends KeyResolverSpi
{
    private static final Logger LOG;
    
    @Override
    protected boolean engineCanResolve(final Element element, final String baseURI, final StorageResolver storage) {
        if (XMLUtils.elementIsInSignatureSpace(element, "X509Data")) {
            try {
                final X509Data x509Data = new X509Data(element, baseURI);
                return x509Data.containsDigest();
            }
            catch (final XMLSecurityException e) {
                return false;
            }
        }
        return false;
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
            return this.resolveCertificate(element, baseURI, storage);
        }
        catch (final XMLSecurityException e) {
            X509DigestResolver.LOG.debug("XMLSecurityException", (Throwable)e);
            return null;
        }
    }
    
    @Override
    protected SecretKey engineResolveSecretKey(final Element element, final String baseURI, final StorageResolver storage, final boolean secureValidation) throws KeyResolverException {
        return null;
    }
    
    private X509Certificate resolveCertificate(final Element element, final String baseURI, final StorageResolver storage) throws XMLSecurityException {
        XMLX509Digest[] x509Digests = null;
        final Element[] x509childNodes = XMLUtils.selectDs11Nodes(element.getFirstChild(), "X509Digest");
        if (x509childNodes == null || x509childNodes.length <= 0) {
            return null;
        }
        try {
            this.checkStorage(storage);
            x509Digests = new XMLX509Digest[x509childNodes.length];
            for (int i = 0; i < x509childNodes.length; ++i) {
                x509Digests[i] = new XMLX509Digest(x509childNodes[i], baseURI);
            }
            final Iterator<Certificate> storageIterator = storage.getIterator();
            while (storageIterator.hasNext()) {
                final X509Certificate cert = storageIterator.next();
                for (int j = 0; j < x509Digests.length; ++j) {
                    final XMLX509Digest keyInfoDigest = x509Digests[j];
                    final byte[] certDigestBytes = XMLX509Digest.getDigestBytesFromCert(cert, keyInfoDigest.getAlgorithm());
                    if (Arrays.equals(keyInfoDigest.getDigestBytes(), certDigestBytes)) {
                        X509DigestResolver.LOG.debug("Found certificate with: {}", (Object)cert.getSubjectX500Principal().getName());
                        return cert;
                    }
                }
            }
        }
        catch (final XMLSecurityException ex) {
            throw new KeyResolverException(ex);
        }
        return null;
    }
    
    private void checkStorage(final StorageResolver storage) throws KeyResolverException {
        if (storage == null) {
            final Object[] exArgs = { "X509Digest" };
            final KeyResolverException ex = new KeyResolverException("KeyResolver.needStorageResolver", exArgs);
            X509DigestResolver.LOG.debug("", (Throwable)ex);
            throw ex;
        }
    }
    
    @Override
    protected PrivateKey engineResolvePrivateKey(final Element element, final String baseURI, final StorageResolver storage, final boolean secureValidation) {
        return null;
    }
    
    static {
        LOG = LoggerFactory.getLogger((Class)X509DigestResolver.class);
    }
}
