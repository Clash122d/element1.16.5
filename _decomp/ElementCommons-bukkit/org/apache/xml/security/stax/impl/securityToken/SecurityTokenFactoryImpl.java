// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.impl.securityToken;

import java.io.InputStream;
import java.io.IOException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import org.apache.xml.security.utils.UnsyncByteArrayInputStream;
import org.apache.xml.security.utils.RFC2253Parser;
import org.apache.xml.security.binding.xmldsig.X509IssuerSerialType;
import java.security.cert.X509Certificate;
import org.apache.xml.security.binding.xmldsig11.ECKeyValueType;
import org.apache.xml.security.binding.xmldsig.DSAKeyValueType;
import org.apache.xml.security.binding.xmldsig.RSAKeyValueType;
import java.util.Map;
import java.security.PublicKey;
import java.security.Key;
import org.apache.xml.security.stax.impl.util.IDGenerator;
import org.apache.xml.security.exceptions.XMLSecurityException;
import org.apache.xml.security.binding.xmldsig.KeyValueType;
import org.apache.xml.security.stax.ext.XMLSecurityUtils;
import org.apache.xml.security.stax.ext.XMLSecurityConstants;
import org.apache.xml.security.binding.xmldsig.X509DataType;
import org.apache.xml.security.stax.securityToken.InboundSecurityToken;
import org.apache.xml.security.stax.ext.InboundSecurityContext;
import org.apache.xml.security.stax.ext.XMLSecurityProperties;
import org.apache.xml.security.stax.securityToken.SecurityTokenConstants;
import org.apache.xml.security.binding.xmldsig.KeyInfoType;
import org.apache.xml.security.stax.securityToken.SecurityTokenFactory;

public class SecurityTokenFactoryImpl extends SecurityTokenFactory
{
    @Override
    public InboundSecurityToken getSecurityToken(final KeyInfoType keyInfoType, final SecurityTokenConstants.KeyUsage keyUsage, final XMLSecurityProperties securityProperties, final InboundSecurityContext inboundSecurityContext) throws XMLSecurityException {
        if (keyInfoType != null) {
            final X509DataType x509DataType = XMLSecurityUtils.getQNameType(keyInfoType.getContent(), XMLSecurityConstants.TAG_dsig_X509Data);
            if (x509DataType != null) {
                return getSecurityToken(x509DataType, securityProperties, inboundSecurityContext, keyUsage);
            }
            final KeyValueType keyValueType = XMLSecurityUtils.getQNameType(keyInfoType.getContent(), XMLSecurityConstants.TAG_dsig_KeyValue);
            if (keyValueType != null) {
                return getSecurityToken(keyValueType, securityProperties, inboundSecurityContext, keyUsage);
            }
            final String keyName = XMLSecurityUtils.getQNameType(keyInfoType.getContent(), XMLSecurityConstants.TAG_dsig_KeyName);
            if (keyName != null) {
                final KeyNameSecurityToken token = this.getSecurityToken(keyName, securityProperties, inboundSecurityContext, keyUsage);
                return token;
            }
        }
        if (SecurityTokenConstants.KeyUsage_Signature_Verification.equals(keyUsage) && securityProperties.getSignatureVerificationKey() != null) {
            return this.getDefaultSecurityToken(securityProperties, inboundSecurityContext, keyUsage);
        }
        if (SecurityTokenConstants.KeyUsage_Decryption.equals(keyUsage) && securityProperties.getDecryptionKey() != null) {
            return this.getDefaultSecurityToken(securityProperties, inboundSecurityContext, keyUsage);
        }
        throw new XMLSecurityException("stax.noKey", new Object[] { keyUsage });
    }
    
    private InboundSecurityToken getDefaultSecurityToken(final XMLSecurityProperties securityProperties, final InboundSecurityContext inboundSecurityContext, final SecurityTokenConstants.KeyUsage keyUsage) {
        final AbstractInboundSecurityToken token = new AbstractInboundSecurityToken(inboundSecurityContext, IDGenerator.generateID(null), SecurityTokenConstants.KeyIdentifier_NoKeyInfo, false) {
            @Override
            public SecurityTokenConstants.TokenType getTokenType() {
                return SecurityTokenConstants.DefaultToken;
            }
        };
        setTokenKey(securityProperties, keyUsage, token);
        return token;
    }
    
    private KeyNameSecurityToken getSecurityToken(final String keyName, final XMLSecurityProperties securityProperties, final InboundSecurityContext inboundSecurityContext, final SecurityTokenConstants.KeyUsage keyUsage) throws XMLSecurityException {
        final KeyNameSecurityToken token = new KeyNameSecurityToken(keyName, inboundSecurityContext);
        if (SecurityTokenConstants.KeyUsage_Signature_Verification.equals(keyUsage) && securityProperties.getSignatureVerificationKey() == null) {
            final Map<String, Key> keyNameMap = securityProperties.getKeyNameMap();
            final Key key = keyNameMap.get(keyName);
            if (key == null) {
                throw new XMLSecurityException("stax.keyNotFoundForName", new Object[] { keyName });
            }
            if (!(key instanceof PublicKey)) {
                throw new XMLSecurityException("stax.keyTypeNotSupported", new Object[] { key.getClass().getSimpleName() });
            }
            token.setPublicKey((PublicKey)key);
        }
        setTokenKey(securityProperties, keyUsage, token);
        return token;
    }
    
    private static InboundSecurityToken getSecurityToken(final KeyValueType keyValueType, final XMLSecurityProperties securityProperties, final InboundSecurityContext inboundSecurityContext, final SecurityTokenConstants.KeyUsage keyUsage) throws XMLSecurityException {
        final RSAKeyValueType rsaKeyValueType = XMLSecurityUtils.getQNameType(keyValueType.getContent(), XMLSecurityConstants.TAG_dsig_RSAKeyValue);
        if (rsaKeyValueType != null) {
            final RsaKeyValueSecurityToken token = new RsaKeyValueSecurityToken(rsaKeyValueType, inboundSecurityContext);
            setTokenKey(securityProperties, keyUsage, token);
            return token;
        }
        final DSAKeyValueType dsaKeyValueType = XMLSecurityUtils.getQNameType(keyValueType.getContent(), XMLSecurityConstants.TAG_dsig_DSAKeyValue);
        if (dsaKeyValueType != null) {
            final DsaKeyValueSecurityToken token2 = new DsaKeyValueSecurityToken(dsaKeyValueType, inboundSecurityContext);
            setTokenKey(securityProperties, keyUsage, token2);
            return token2;
        }
        final ECKeyValueType ecKeyValueType = XMLSecurityUtils.getQNameType(keyValueType.getContent(), XMLSecurityConstants.TAG_dsig11_ECKeyValue);
        if (ecKeyValueType != null) {
            final ECKeyValueSecurityToken token3 = new ECKeyValueSecurityToken(ecKeyValueType, inboundSecurityContext);
            setTokenKey(securityProperties, keyUsage, token3);
            return token3;
        }
        throw new XMLSecurityException("stax.unsupportedKeyValue");
    }
    
    private static InboundSecurityToken getSecurityToken(final X509DataType x509DataType, final XMLSecurityProperties securityProperties, final InboundSecurityContext inboundSecurityContext, final SecurityTokenConstants.KeyUsage keyUsage) throws XMLSecurityException {
        final byte[] certBytes = XMLSecurityUtils.getQNameType(x509DataType.getX509IssuerSerialOrX509SKIOrX509SubjectName(), XMLSecurityConstants.TAG_dsig_X509Certificate);
        if (certBytes != null) {
            final X509Certificate cert = getCertificateFromBytes(certBytes);
            SecurityTokenConstants.TokenType tokenType = SecurityTokenConstants.X509V3Token;
            if (cert.getVersion() == 1) {
                tokenType = SecurityTokenConstants.X509V1Token;
            }
            final X509SecurityToken token = new X509SecurityToken(tokenType, inboundSecurityContext, IDGenerator.generateID(null), SecurityTokenConstants.KeyIdentifier_X509KeyIdentifier, true);
            token.setX509Certificates(new X509Certificate[] { cert });
            setTokenKey(securityProperties, keyUsage, token);
            return token;
        }
        final X509IssuerSerialType issuerSerialType = XMLSecurityUtils.getQNameType(x509DataType.getX509IssuerSerialOrX509SKIOrX509SubjectName(), XMLSecurityConstants.TAG_dsig_X509IssuerSerial);
        if (issuerSerialType != null) {
            if (issuerSerialType.getX509IssuerName() == null || issuerSerialType.getX509SerialNumber() == null || (SecurityTokenConstants.KeyUsage_Signature_Verification.equals(keyUsage) && securityProperties.getSignatureVerificationKey() == null) || (SecurityTokenConstants.KeyUsage_Decryption.equals(keyUsage) && securityProperties.getDecryptionKey() == null)) {
                throw new XMLSecurityException("stax.noKey", new Object[] { keyUsage });
            }
            final X509IssuerSerialSecurityToken token2 = new X509IssuerSerialSecurityToken(SecurityTokenConstants.X509V3Token, inboundSecurityContext, IDGenerator.generateID(null));
            token2.setIssuerName(issuerSerialType.getX509IssuerName());
            token2.setSerialNumber(issuerSerialType.getX509SerialNumber());
            setTokenKey(securityProperties, keyUsage, token2);
            return token2;
        }
        else {
            final byte[] skiBytes = XMLSecurityUtils.getQNameType(x509DataType.getX509IssuerSerialOrX509SKIOrX509SubjectName(), XMLSecurityConstants.TAG_dsig_X509SKI);
            if (skiBytes != null) {
                if ((SecurityTokenConstants.KeyUsage_Signature_Verification.equals(keyUsage) && securityProperties.getSignatureVerificationKey() == null) || (SecurityTokenConstants.KeyUsage_Decryption.equals(keyUsage) && securityProperties.getDecryptionKey() == null)) {
                    throw new XMLSecurityException("stax.noKey", new Object[] { keyUsage });
                }
                final X509SKISecurityToken token3 = new X509SKISecurityToken(SecurityTokenConstants.X509V3Token, inboundSecurityContext, IDGenerator.generateID(null));
                token3.setSkiBytes(skiBytes);
                setTokenKey(securityProperties, keyUsage, token3);
                return token3;
            }
            else {
                final String subjectName = XMLSecurityUtils.getQNameType(x509DataType.getX509IssuerSerialOrX509SKIOrX509SubjectName(), XMLSecurityConstants.TAG_dsig_X509SubjectName);
                if (subjectName == null) {
                    throw new XMLSecurityException("stax.noKey", new Object[] { keyUsage });
                }
                if ((SecurityTokenConstants.KeyUsage_Signature_Verification.equals(keyUsage) && securityProperties.getSignatureVerificationKey() == null) || (SecurityTokenConstants.KeyUsage_Decryption.equals(keyUsage) && securityProperties.getDecryptionKey() == null)) {
                    throw new XMLSecurityException("stax.noKey", new Object[] { keyUsage });
                }
                final String normalizedSubjectName = RFC2253Parser.normalize(subjectName);
                final X509SubjectNameSecurityToken token4 = new X509SubjectNameSecurityToken(SecurityTokenConstants.X509V3Token, inboundSecurityContext, IDGenerator.generateID(null));
                token4.setSubjectName(normalizedSubjectName);
                setTokenKey(securityProperties, keyUsage, token4);
                return token4;
            }
        }
    }
    
    private static void setTokenKey(final XMLSecurityProperties securityProperties, final SecurityTokenConstants.KeyUsage keyUsage, final AbstractInboundSecurityToken token) {
        Key key = null;
        if (SecurityTokenConstants.KeyUsage_Signature_Verification.equals(keyUsage)) {
            key = securityProperties.getSignatureVerificationKey();
        }
        else if (SecurityTokenConstants.KeyUsage_Decryption.equals(keyUsage)) {
            key = securityProperties.getDecryptionKey();
        }
        if (key instanceof PublicKey && !SecurityTokenConstants.KeyValueToken.equals(token.getTokenType())) {
            token.setPublicKey((PublicKey)key);
        }
        else {
            token.setSecretKey("", key);
        }
    }
    
    private static X509Certificate getCertificateFromBytes(final byte[] data) throws XMLSecurityException {
        try {
            final InputStream in = new UnsyncByteArrayInputStream(data);
            Throwable t = null;
            try {
                final CertificateFactory factory = CertificateFactory.getInstance("X.509");
                return (X509Certificate)factory.generateCertificate(in);
            }
            catch (final Throwable t2) {
                t = t2;
                throw t2;
            }
            finally {
                if (t != null) {
                    try {
                        in.close();
                    }
                    catch (final Throwable exception) {
                        t.addSuppressed(exception);
                    }
                }
                else {
                    in.close();
                }
            }
        }
        catch (final CertificateException | IOException e) {
            throw new XMLSecurityException(e);
        }
    }
}
