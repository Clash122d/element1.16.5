// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.ext;

import java.security.NoSuchAlgorithmException;
import javax.crypto.KeyGenerator;
import org.apache.xml.security.algorithms.JCEMapper;
import java.security.cert.X509Certificate;
import java.security.Key;
import org.apache.xml.security.stax.securityToken.OutboundSecurityToken;
import org.apache.xml.security.stax.securityToken.SecurityTokenProvider;
import java.security.PublicKey;
import org.apache.xml.security.stax.impl.securityToken.GenericOutboundSecurityToken;
import org.apache.xml.security.stax.securityToken.SecurityTokenConstants;
import org.apache.xml.security.stax.impl.util.IDGenerator;
import java.security.PrivateKey;
import java.util.List;
import java.util.Iterator;
import org.apache.xml.security.stax.impl.XMLSecurityStreamWriter;
import org.apache.xml.security.stax.impl.processor.output.FinalOutputProcessor;
import org.apache.xml.security.stax.impl.processor.output.XMLEncryptOutputProcessor;
import org.apache.xml.security.stax.impl.processor.output.XMLSignatureOutputProcessor;
import org.apache.xml.security.stax.impl.OutputProcessorChainImpl;
import org.apache.xml.security.stax.impl.DocumentContextImpl;
import org.apache.xml.security.stax.impl.OutboundSecurityContextImpl;
import org.apache.xml.security.exceptions.XMLSecurityException;
import org.apache.xml.security.stax.securityEvent.SecurityEventListener;
import javax.xml.stream.XMLStreamWriter;
import java.io.OutputStream;

public class OutboundXMLSec
{
    private final XMLSecurityProperties securityProperties;
    
    public OutboundXMLSec(final XMLSecurityProperties securityProperties) {
        this.securityProperties = securityProperties;
    }
    
    public XMLStreamWriter processOutMessage(final OutputStream outputStream, final String encoding) throws XMLSecurityException {
        return this.processOutMessage((Object)outputStream, encoding, null);
    }
    
    public XMLStreamWriter processOutMessage(final XMLStreamWriter xmlStreamWriter, final String encoding) throws XMLSecurityException {
        return this.processOutMessage((Object)xmlStreamWriter, encoding, null);
    }
    
    public XMLStreamWriter processOutMessage(final OutputStream outputStream, final String encoding, final SecurityEventListener eventListener) throws XMLSecurityException {
        return this.processOutMessage((Object)outputStream, encoding, eventListener);
    }
    
    public XMLStreamWriter processOutMessage(final XMLStreamWriter xmlStreamWriter, final String encoding, final SecurityEventListener eventListener) throws XMLSecurityException {
        return this.processOutMessage((Object)xmlStreamWriter, encoding, eventListener);
    }
    
    private XMLStreamWriter processOutMessage(final Object output, final String encoding, final SecurityEventListener eventListener) throws XMLSecurityException {
        final OutboundSecurityContextImpl outboundSecurityContext = new OutboundSecurityContextImpl();
        if (eventListener != null) {
            outboundSecurityContext.addSecurityEventListener(eventListener);
        }
        final DocumentContextImpl documentContext = new DocumentContextImpl();
        documentContext.setEncoding(encoding);
        final OutputProcessorChainImpl outputProcessorChain = new OutputProcessorChainImpl(outboundSecurityContext, documentContext);
        SecurePart signEntireRequestPart = null;
        SecurePart encryptEntireRequestPart = null;
        for (final XMLSecurityConstants.Action action : this.securityProperties.getActions()) {
            if (XMLSecurityConstants.SIGNATURE.equals(action)) {
                final XMLSignatureOutputProcessor signatureOutputProcessor = new XMLSignatureOutputProcessor();
                this.initializeOutputProcessor(outputProcessorChain, signatureOutputProcessor, action);
                this.configureSignatureKeys(outboundSecurityContext);
                final List<SecurePart> signatureParts = this.securityProperties.getSignatureSecureParts();
                for (final SecurePart securePart : signatureParts) {
                    if (securePart.getIdToSecure() == null && securePart.getName() != null) {
                        outputProcessorChain.getSecurityContext().putAsMap("signatureParts", securePart.getName(), securePart);
                    }
                    else if (securePart.getIdToSecure() != null) {
                        outputProcessorChain.getSecurityContext().putAsMap("signatureParts", securePart.getIdToSecure(), securePart);
                    }
                    else if (securePart.getExternalReference() != null) {
                        outputProcessorChain.getSecurityContext().putAsMap("signatureParts", securePart.getExternalReference(), securePart);
                    }
                    else {
                        if (!securePart.isSecureEntireRequest()) {
                            continue;
                        }
                        signEntireRequestPart = securePart;
                    }
                }
            }
            else {
                if (!XMLSecurityConstants.ENCRYPTION.equals(action)) {
                    continue;
                }
                final XMLEncryptOutputProcessor encryptOutputProcessor = new XMLEncryptOutputProcessor();
                this.initializeOutputProcessor(outputProcessorChain, encryptOutputProcessor, action);
                this.configureEncryptionKeys(outboundSecurityContext);
                final List<SecurePart> encryptionParts = this.securityProperties.getEncryptionSecureParts();
                for (final SecurePart securePart : encryptionParts) {
                    if (securePart.getIdToSecure() == null && securePart.getName() != null) {
                        outputProcessorChain.getSecurityContext().putAsMap("encryptionParts", securePart.getName(), securePart);
                    }
                    else if (securePart.getIdToSecure() != null) {
                        outputProcessorChain.getSecurityContext().putAsMap("encryptionParts", securePart.getIdToSecure(), securePart);
                    }
                    else {
                        if (!securePart.isSecureEntireRequest()) {
                            continue;
                        }
                        encryptEntireRequestPart = securePart;
                    }
                }
            }
        }
        if (output instanceof OutputStream) {
            final FinalOutputProcessor finalOutputProcessor = new FinalOutputProcessor((OutputStream)output, encoding);
            this.initializeOutputProcessor(outputProcessorChain, finalOutputProcessor, null);
        }
        else {
            if (!(output instanceof XMLStreamWriter)) {
                throw new IllegalArgumentException(output + " is not supported as output");
            }
            final FinalOutputProcessor finalOutputProcessor = new FinalOutputProcessor((XMLStreamWriter)output);
            this.initializeOutputProcessor(outputProcessorChain, finalOutputProcessor, null);
        }
        final XMLSecurityStreamWriter streamWriter = new XMLSecurityStreamWriter(outputProcessorChain);
        streamWriter.setSignEntireRequestPart(signEntireRequestPart);
        streamWriter.setEncryptEntireRequestPart(encryptEntireRequestPart);
        return streamWriter;
    }
    
    private void initializeOutputProcessor(final OutputProcessorChainImpl outputProcessorChain, final OutputProcessor outputProcessor, final XMLSecurityConstants.Action action) throws XMLSecurityException {
        outputProcessor.setXMLSecurityProperties(this.securityProperties);
        outputProcessor.setAction(action);
        outputProcessor.init(outputProcessorChain);
    }
    
    private void configureSignatureKeys(final OutboundSecurityContextImpl outboundSecurityContext) throws XMLSecurityException {
        final Key key = this.securityProperties.getSignatureKey();
        final X509Certificate[] x509Certificates = this.securityProperties.getSignatureCerts();
        if (key instanceof PrivateKey && (x509Certificates == null || x509Certificates.length == 0) && this.securityProperties.getSignatureVerificationKey() == null) {
            throw new XMLSecurityException("stax.signature.publicKeyOrCertificateMissing");
        }
        final String securityTokenid = IDGenerator.generateID("SIG");
        final OutboundSecurityToken securityToken = new GenericOutboundSecurityToken(securityTokenid, SecurityTokenConstants.DefaultToken, key, x509Certificates);
        if (this.securityProperties.getSignatureVerificationKey() instanceof PublicKey) {
            ((GenericOutboundSecurityToken)securityToken).setPublicKey((PublicKey)this.securityProperties.getSignatureVerificationKey());
        }
        final SecurityTokenProvider<OutboundSecurityToken> securityTokenProvider = new SecurityTokenProvider<OutboundSecurityToken>() {
            @Override
            public OutboundSecurityToken getSecurityToken() throws XMLSecurityException {
                return securityToken;
            }
            
            @Override
            public String getId() {
                return securityTokenid;
            }
        };
        outboundSecurityContext.registerSecurityTokenProvider(securityTokenid, securityTokenProvider);
        outboundSecurityContext.put("PROP_USE_THIS_TOKEN_ID_FOR_SIGNATURE", securityTokenid);
    }
    
    private void configureEncryptionKeys(final OutboundSecurityContextImpl outboundSecurityContext) throws XMLSecurityException {
        final Key transportKey = this.securityProperties.getEncryptionTransportKey();
        final X509Certificate transportCert = this.securityProperties.getEncryptionUseThisCertificate();
        X509Certificate[] transportCerts = null;
        if (transportCert != null) {
            transportCerts = new X509Certificate[] { transportCert };
        }
        final OutboundSecurityToken transportSecurityToken = new GenericOutboundSecurityToken(IDGenerator.generateID(null), SecurityTokenConstants.DefaultToken, transportKey, transportCerts);
        Key key = this.securityProperties.getEncryptionKey();
        if (key == null) {
            if (transportCert == null && transportKey == null) {
                throw new XMLSecurityException("stax.encryption.encryptionKeyMissing");
            }
            final String keyAlgorithm = JCEMapper.getJCEKeyAlgorithmFromURI(this.securityProperties.getEncryptionSymAlgorithm());
            KeyGenerator keyGen;
            try {
                keyGen = KeyGenerator.getInstance(keyAlgorithm);
            }
            catch (final NoSuchAlgorithmException e) {
                throw new XMLSecurityException(e);
            }
            if (keyAlgorithm.contains("AES")) {
                final int keyLength = JCEMapper.getKeyLengthFromURI(this.securityProperties.getEncryptionSymAlgorithm());
                keyGen.init(keyLength);
            }
            key = keyGen.generateKey();
        }
        final String securityTokenid = IDGenerator.generateID(null);
        final GenericOutboundSecurityToken securityToken = new GenericOutboundSecurityToken(securityTokenid, SecurityTokenConstants.DefaultToken, key);
        securityToken.setKeyWrappingToken(transportSecurityToken);
        final SecurityTokenProvider<OutboundSecurityToken> securityTokenProvider = new SecurityTokenProvider<OutboundSecurityToken>() {
            @Override
            public OutboundSecurityToken getSecurityToken() throws XMLSecurityException {
                return securityToken;
            }
            
            @Override
            public String getId() {
                return securityTokenid;
            }
        };
        outboundSecurityContext.registerSecurityTokenProvider(securityTokenid, securityTokenProvider);
        outboundSecurityContext.put("PROP_USE_THIS_TOKEN_ID_FOR_ENCRYPTION", securityTokenid);
    }
}
