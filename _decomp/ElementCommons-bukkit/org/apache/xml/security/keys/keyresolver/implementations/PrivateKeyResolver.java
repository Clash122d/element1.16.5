// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.keys.keyresolver.implementations;

import org.slf4j.LoggerFactory;
import java.util.Arrays;
import java.security.cert.CertificateEncodingException;
import java.security.cert.Certificate;
import java.util.Enumeration;
import org.apache.xml.security.keys.content.x509.XMLX509Certificate;
import org.apache.xml.security.keys.content.x509.XMLX509SubjectName;
import org.apache.xml.security.keys.content.x509.XMLX509IssuerSerial;
import org.apache.xml.security.keys.content.x509.XMLX509SKI;
import java.security.KeyStoreException;
import org.apache.xml.security.exceptions.XMLSecurityException;
import org.apache.xml.security.keys.content.X509Data;
import java.security.Key;
import java.security.PrivateKey;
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

public class PrivateKeyResolver extends KeyResolverSpi
{
    private static final Logger LOG;
    private final KeyStore keyStore;
    private final char[] password;
    
    public PrivateKeyResolver(final KeyStore keyStore, final char[] password) {
        this.keyStore = keyStore;
        this.password = password;
    }
    
    @Override
    protected boolean engineCanResolve(final Element element, final String baseURI, final StorageResolver storage) {
        return XMLUtils.elementIsInSignatureSpace(element, "X509Data") || XMLUtils.elementIsInSignatureSpace(element, "KeyName");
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
        return null;
    }
    
    public PrivateKey engineResolvePrivateKey(final Element element, final String baseURI, final StorageResolver storage, final boolean secureValidation) throws KeyResolverException {
        if (XMLUtils.elementIsInSignatureSpace(element, "X509Data")) {
            final PrivateKey privKey = this.resolveX509Data(element, baseURI);
            if (privKey != null) {
                return privKey;
            }
        }
        else if (XMLUtils.elementIsInSignatureSpace(element, "KeyName")) {
            PrivateKeyResolver.LOG.debug("Can I resolve KeyName?");
            final String keyName = element.getFirstChild().getNodeValue();
            try {
                final Key key = this.keyStore.getKey(keyName, this.password);
                if (key instanceof PrivateKey) {
                    return (PrivateKey)key;
                }
            }
            catch (final Exception e) {
                PrivateKeyResolver.LOG.debug("Cannot recover the key", (Throwable)e);
            }
        }
        return null;
    }
    
    private PrivateKey resolveX509Data(final Element element, final String baseURI) {
        PrivateKeyResolver.LOG.debug("Can I resolve X509Data?");
        try {
            final X509Data x509Data = new X509Data(element, baseURI);
            for (int len = x509Data.lengthSKI(), i = 0; i < len; ++i) {
                final XMLX509SKI x509SKI = x509Data.itemSKI(i);
                final PrivateKey privKey = this.resolveX509SKI(x509SKI);
                if (privKey != null) {
                    return privKey;
                }
            }
            for (int len = x509Data.lengthIssuerSerial(), i = 0; i < len; ++i) {
                final XMLX509IssuerSerial x509Serial = x509Data.itemIssuerSerial(i);
                final PrivateKey privKey = this.resolveX509IssuerSerial(x509Serial);
                if (privKey != null) {
                    return privKey;
                }
            }
            for (int len = x509Data.lengthSubjectName(), i = 0; i < len; ++i) {
                final XMLX509SubjectName x509SubjectName = x509Data.itemSubjectName(i);
                final PrivateKey privKey = this.resolveX509SubjectName(x509SubjectName);
                if (privKey != null) {
                    return privKey;
                }
            }
            for (int len = x509Data.lengthCertificate(), i = 0; i < len; ++i) {
                final XMLX509Certificate x509Cert = x509Data.itemCertificate(i);
                final PrivateKey privKey = this.resolveX509Certificate(x509Cert);
                if (privKey != null) {
                    return privKey;
                }
            }
        }
        catch (final XMLSecurityException e) {
            PrivateKeyResolver.LOG.debug("XMLSecurityException", (Throwable)e);
        }
        catch (final KeyStoreException e2) {
            PrivateKeyResolver.LOG.debug("KeyStoreException", (Throwable)e2);
        }
        return null;
    }
    
    private PrivateKey resolveX509SKI(final XMLX509SKI x509SKI) throws XMLSecurityException, KeyStoreException {
        PrivateKeyResolver.LOG.debug("Can I resolve X509SKI?");
        final Enumeration<String> aliases = this.keyStore.aliases();
        while (aliases.hasMoreElements()) {
            final String alias = aliases.nextElement();
            if (this.keyStore.isKeyEntry(alias)) {
                final Certificate cert = this.keyStore.getCertificate(alias);
                if (!(cert instanceof X509Certificate)) {
                    continue;
                }
                final XMLX509SKI certSKI = new XMLX509SKI(x509SKI.getDocument(), (X509Certificate)cert);
                if (!certSKI.equals(x509SKI)) {
                    continue;
                }
                PrivateKeyResolver.LOG.debug("match !!! ");
                try {
                    final Key key = this.keyStore.getKey(alias, this.password);
                    if (key instanceof PrivateKey) {
                        return (PrivateKey)key;
                    }
                    continue;
                }
                catch (final Exception e) {
                    PrivateKeyResolver.LOG.debug("Cannot recover the key", (Throwable)e);
                }
            }
        }
        return null;
    }
    
    private PrivateKey resolveX509IssuerSerial(final XMLX509IssuerSerial x509Serial) throws KeyStoreException {
        PrivateKeyResolver.LOG.debug("Can I resolve X509IssuerSerial?");
        final Enumeration<String> aliases = this.keyStore.aliases();
        while (aliases.hasMoreElements()) {
            final String alias = aliases.nextElement();
            if (this.keyStore.isKeyEntry(alias)) {
                final Certificate cert = this.keyStore.getCertificate(alias);
                if (!(cert instanceof X509Certificate)) {
                    continue;
                }
                final XMLX509IssuerSerial certSerial = new XMLX509IssuerSerial(x509Serial.getDocument(), (X509Certificate)cert);
                if (!certSerial.equals(x509Serial)) {
                    continue;
                }
                PrivateKeyResolver.LOG.debug("match !!! ");
                try {
                    final Key key = this.keyStore.getKey(alias, this.password);
                    if (key instanceof PrivateKey) {
                        return (PrivateKey)key;
                    }
                    continue;
                }
                catch (final Exception e) {
                    PrivateKeyResolver.LOG.debug("Cannot recover the key", (Throwable)e);
                }
            }
        }
        return null;
    }
    
    private PrivateKey resolveX509SubjectName(final XMLX509SubjectName x509SubjectName) throws KeyStoreException {
        PrivateKeyResolver.LOG.debug("Can I resolve X509SubjectName?");
        final Enumeration<String> aliases = this.keyStore.aliases();
        while (aliases.hasMoreElements()) {
            final String alias = aliases.nextElement();
            if (this.keyStore.isKeyEntry(alias)) {
                final Certificate cert = this.keyStore.getCertificate(alias);
                if (!(cert instanceof X509Certificate)) {
                    continue;
                }
                final XMLX509SubjectName certSN = new XMLX509SubjectName(x509SubjectName.getDocument(), (X509Certificate)cert);
                if (!certSN.equals(x509SubjectName)) {
                    continue;
                }
                PrivateKeyResolver.LOG.debug("match !!! ");
                try {
                    final Key key = this.keyStore.getKey(alias, this.password);
                    if (key instanceof PrivateKey) {
                        return (PrivateKey)key;
                    }
                    continue;
                }
                catch (final Exception e) {
                    PrivateKeyResolver.LOG.debug("Cannot recover the key", (Throwable)e);
                }
            }
        }
        return null;
    }
    
    private PrivateKey resolveX509Certificate(final XMLX509Certificate x509Cert) throws XMLSecurityException, KeyStoreException {
        PrivateKeyResolver.LOG.debug("Can I resolve X509Certificate?");
        final byte[] x509CertBytes = x509Cert.getCertificateBytes();
        final Enumeration<String> aliases = this.keyStore.aliases();
        while (aliases.hasMoreElements()) {
            final String alias = aliases.nextElement();
            if (this.keyStore.isKeyEntry(alias)) {
                final Certificate cert = this.keyStore.getCertificate(alias);
                if (!(cert instanceof X509Certificate)) {
                    continue;
                }
                byte[] certBytes = null;
                try {
                    certBytes = cert.getEncoded();
                }
                catch (final CertificateEncodingException e1) {
                    PrivateKeyResolver.LOG.debug("Cannot recover the key", (Throwable)e1);
                }
                if (certBytes == null || !Arrays.equals(certBytes, x509CertBytes)) {
                    continue;
                }
                PrivateKeyResolver.LOG.debug("match !!! ");
                try {
                    final Key key = this.keyStore.getKey(alias, this.password);
                    if (key instanceof PrivateKey) {
                        return (PrivateKey)key;
                    }
                    continue;
                }
                catch (final Exception e2) {
                    PrivateKeyResolver.LOG.debug("Cannot recover the key", (Throwable)e2);
                }
            }
        }
        return null;
    }
    
    static {
        LOG = LoggerFactory.getLogger((Class)PrivateKeyResolver.class);
    }
}
