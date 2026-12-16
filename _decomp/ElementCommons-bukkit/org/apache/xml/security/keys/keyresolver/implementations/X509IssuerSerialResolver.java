// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.keys.keyresolver.implementations;

import org.slf4j.LoggerFactory;
import java.security.PrivateKey;
import javax.crypto.SecretKey;
import java.security.cert.Certificate;
import java.util.Iterator;
import org.apache.xml.security.keys.content.x509.XMLX509IssuerSerial;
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

public class X509IssuerSerialResolver extends KeyResolverSpi
{
    private static final Logger LOG;
    
    @Override
    protected boolean engineCanResolve(final Element element, final String baseURI, final StorageResolver storage) {
        if (XMLUtils.elementIsInSignatureSpace(element, "X509Data")) {
            try {
                final X509Data x509Data = new X509Data(element, baseURI);
                return x509Data.containsIssuerSerial();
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
        X509Data x509data = null;
        try {
            x509data = new X509Data(element, baseURI);
        }
        catch (final XMLSecurityException ex) {
            return null;
        }
        if (!x509data.containsIssuerSerial()) {
            return null;
        }
        try {
            if (storage == null) {
                final Object[] exArgs = { "X509IssuerSerial" };
                final KeyResolverException ex2 = new KeyResolverException("KeyResolver.needStorageResolver", exArgs);
                X509IssuerSerialResolver.LOG.debug("", (Throwable)ex2);
                throw ex2;
            }
            final int noOfISS = x509data.lengthIssuerSerial();
            final Iterator<Certificate> storageIterator = storage.getIterator();
            while (storageIterator.hasNext()) {
                final X509Certificate cert = storageIterator.next();
                final XMLX509IssuerSerial certSerial = new XMLX509IssuerSerial(element.getOwnerDocument(), cert);
                X509IssuerSerialResolver.LOG.debug("Found Certificate Issuer: {}", (Object)certSerial.getIssuerName());
                X509IssuerSerialResolver.LOG.debug("Found Certificate Serial: {}", (Object)certSerial.getSerialNumber().toString());
                for (int i = 0; i < noOfISS; ++i) {
                    final XMLX509IssuerSerial xmliss = x509data.itemIssuerSerial(i);
                    X509IssuerSerialResolver.LOG.debug("Found Element Issuer:     {}", (Object)xmliss.getIssuerName());
                    X509IssuerSerialResolver.LOG.debug("Found Element Serial:     {}", (Object)xmliss.getSerialNumber().toString());
                    if (certSerial.equals(xmliss)) {
                        X509IssuerSerialResolver.LOG.debug("match !!! ");
                        return cert;
                    }
                    X509IssuerSerialResolver.LOG.debug("no match...");
                }
            }
            return null;
        }
        catch (final XMLSecurityException ex) {
            X509IssuerSerialResolver.LOG.debug("XMLSecurityException", (Throwable)ex);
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
        LOG = LoggerFactory.getLogger((Class)X509IssuerSerialResolver.class);
    }
}
