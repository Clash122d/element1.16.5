// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.impl.processor.input;

import org.slf4j.LoggerFactory;
import java.security.MessageDigest;
import org.apache.xml.security.stax.securityEvent.EncryptedKeyTokenSecurityEvent;
import java.io.Serializable;
import java.util.Iterator;
import java.util.Base64;
import org.apache.xml.security.binding.xop.Include;
import org.apache.xml.security.binding.xmlenc.CipherValueType;
import org.apache.xml.security.stax.securityToken.SecurityToken;
import java.security.GeneralSecurityException;
import org.apache.xml.security.utils.XMLUtils;
import java.security.NoSuchProviderException;
import java.security.InvalidKeyException;
import java.security.InvalidAlgorithmParameterException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.NoSuchPaddingException;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.spec.OAEPParameterSpec;
import org.apache.xml.security.binding.xmlenc11.MGFType;
import java.security.spec.MGF1ParameterSpec;
import javax.crypto.spec.PSource;
import org.apache.xml.security.stax.securityEvent.SecurityEvent;
import org.apache.xml.security.stax.securityEvent.AlgorithmSuiteSecurityEvent;
import org.apache.xml.security.stax.ext.XMLSecurityUtils;
import org.apache.xml.security.binding.xmldsig.DigestMethodType;
import javax.crypto.Cipher;
import org.apache.xml.security.binding.xmldsig.KeyInfoType;
import org.apache.xml.security.stax.securityToken.SecurityTokenFactory;
import javax.crypto.spec.SecretKeySpec;
import org.apache.xml.security.algorithms.JCEMapper;
import java.security.Key;
import org.apache.xml.security.stax.ext.XMLSecurityConstants;
import org.apache.xml.security.stax.securityToken.SecurityTokenConstants;
import org.apache.xml.security.stax.ext.InboundSecurityContext;
import org.apache.xml.security.stax.impl.securityToken.AbstractInboundSecurityToken;
import org.apache.xml.security.stax.securityToken.InboundSecurityToken;
import org.apache.xml.security.stax.securityToken.SecurityTokenProvider;
import org.apache.xml.security.stax.impl.util.IDGenerator;
import org.apache.xml.security.exceptions.XMLSecurityException;
import javax.xml.bind.JAXBElement;
import org.apache.xml.security.binding.xmlenc.EncryptedKeyType;
import org.apache.xml.security.stax.ext.stax.XMLSecEvent;
import java.util.Deque;
import org.apache.xml.security.stax.ext.XMLSecurityProperties;
import org.apache.xml.security.stax.ext.InputProcessorChain;
import org.slf4j.Logger;
import org.apache.xml.security.stax.ext.AbstractInputSecurityHeaderHandler;

public class XMLEncryptedKeyInputHandler extends AbstractInputSecurityHeaderHandler
{
    private static final transient Logger LOG;
    
    @Override
    public void handle(final InputProcessorChain inputProcessorChain, final XMLSecurityProperties securityProperties, final Deque<XMLSecEvent> eventQueue, final Integer index) throws XMLSecurityException {
        final EncryptedKeyType encryptedKeyType = (EncryptedKeyType)this.parseStructure(eventQueue, index, securityProperties).getValue();
        final XMLSecEvent responsibleXMLSecStartXMLEvent = this.getResponsibleStartXMLEvent(eventQueue, index);
        this.handle(inputProcessorChain, encryptedKeyType, responsibleXMLSecStartXMLEvent, securityProperties);
    }
    
    public void handle(final InputProcessorChain inputProcessorChain, final EncryptedKeyType encryptedKeyType, final XMLSecEvent responsibleXMLSecStartXMLEvent, final XMLSecurityProperties securityProperties) throws XMLSecurityException {
        if (encryptedKeyType.getEncryptionMethod() == null) {
            throw new XMLSecurityException("stax.encryption.noEncAlgo");
        }
        if (encryptedKeyType.getId() == null) {
            encryptedKeyType.setId(IDGenerator.generateID(null));
        }
        final InboundSecurityContext inboundSecurityContext = inputProcessorChain.getSecurityContext();
        final SecurityTokenProvider<InboundSecurityToken> securityTokenProvider = new SecurityTokenProvider<InboundSecurityToken>() {
            private AbstractInboundSecurityToken securityToken;
            
            @Override
            public InboundSecurityToken getSecurityToken() throws XMLSecurityException {
                if (this.securityToken != null) {
                    return this.securityToken;
                }
                (this.securityToken = new AbstractInboundSecurityToken(inboundSecurityContext, encryptedKeyType.getId(), SecurityTokenConstants.KeyIdentifier_EncryptedKey, true) {
                    private byte[] decryptedKey;
                    private InboundSecurityToken wrappingSecurityToken;
                    
                    public Key getKey(final String algorithmURI, final XMLSecurityConstants.AlgorithmUsage algorithmUsage, final String correlationID) throws XMLSecurityException {
                        Key key = this.getSecretKey().get(algorithmURI);
                        if (key != null) {
                            return key;
                        }
                        final String algoFamily = JCEMapper.getJCEKeyAlgorithmFromURI(algorithmURI);
                        key = new SecretKeySpec(this.getSecret(this, correlationID, algorithmURI), algoFamily);
                        this.setSecretKey(algorithmURI, key);
                        return key;
                    }
                    
                    @Override
                    public InboundSecurityToken getKeyWrappingToken() throws XMLSecurityException {
                        return this.getWrappingSecurityToken(this);
                    }
                    
                    @Override
                    public SecurityTokenConstants.TokenType getTokenType() {
                        return SecurityTokenConstants.EncryptedKeyToken;
                    }
                    
                    private InboundSecurityToken getWrappingSecurityToken(final InboundSecurityToken wrappedSecurityToken) throws XMLSecurityException {
                        if (this.wrappingSecurityToken != null) {
                            return this.wrappingSecurityToken;
                        }
                        final KeyInfoType keyInfoType = encryptedKeyType.getKeyInfo();
                        (this.wrappingSecurityToken = SecurityTokenFactory.getInstance().getSecurityToken(keyInfoType, SecurityTokenConstants.KeyUsage_Decryption, securityProperties, inboundSecurityContext)).addWrappedToken(wrappedSecurityToken);
                        return this.wrappingSecurityToken;
                    }
                    
                    private byte[] getSecret(final InboundSecurityToken wrappedSecurityToken, final String correlationID, final String symmetricAlgorithmURI) throws XMLSecurityException {
                        if (this.decryptedKey != null) {
                            return this.decryptedKey;
                        }
                        final String algorithmURI = encryptedKeyType.getEncryptionMethod().getAlgorithm();
                        if (algorithmURI == null) {
                            throw new XMLSecurityException("stax.encryption.noEncAlgo");
                        }
                        final String jceName = JCEMapper.translateURItoJCEID(algorithmURI);
                        final String jceProvider = JCEMapper.getJCEProviderFromURI(algorithmURI);
                        if (jceName == null) {
                            throw new XMLSecurityException("algorithms.NoSuchMap", new Object[] { algorithmURI });
                        }
                        final InboundSecurityToken wrappingSecurityToken = this.getWrappingSecurityToken(wrappedSecurityToken);
                        Cipher cipher;
                        try {
                            XMLSecurityConstants.AlgorithmUsage algorithmUsage;
                            if (wrappingSecurityToken.isAsymmetric()) {
                                algorithmUsage = XMLSecurityConstants.Asym_Key_Wrap;
                            }
                            else {
                                algorithmUsage = XMLSecurityConstants.Sym_Key_Wrap;
                            }
                            if (jceProvider == null) {
                                cipher = Cipher.getInstance(jceName);
                            }
                            else {
                                cipher = Cipher.getInstance(jceName, jceProvider);
                            }
                            if ("http://www.w3.org/2009/xmlenc11#rsa-oaep".equals(algorithmURI) || "http://www.w3.org/2001/04/xmlenc#rsa-oaep-mgf1p".equals(algorithmURI)) {
                                final DigestMethodType digestMethodType = XMLSecurityUtils.getQNameType(encryptedKeyType.getEncryptionMethod().getContent(), XMLSecurityConstants.TAG_dsig_DigestMethod);
                                String jceDigestAlgorithm = "SHA-1";
                                if (digestMethodType != null) {
                                    final AlgorithmSuiteSecurityEvent algorithmSuiteSecurityEvent = new AlgorithmSuiteSecurityEvent();
                                    algorithmSuiteSecurityEvent.setAlgorithmURI(digestMethodType.getAlgorithm());
                                    algorithmSuiteSecurityEvent.setAlgorithmUsage(XMLSecurityConstants.EncDig);
                                    algorithmSuiteSecurityEvent.setCorrelationID(correlationID);
                                    inboundSecurityContext.registerSecurityEvent(algorithmSuiteSecurityEvent);
                                    jceDigestAlgorithm = JCEMapper.translateURItoJCEID(digestMethodType.getAlgorithm());
                                }
                                PSource.PSpecified pSource = PSource.PSpecified.DEFAULT;
                                final byte[] oaepParams = XMLSecurityUtils.getQNameType(encryptedKeyType.getEncryptionMethod().getContent(), XMLSecurityConstants.TAG_xenc_OAEPparams);
                                if (oaepParams != null) {
                                    pSource = new PSource.PSpecified(oaepParams);
                                }
                                MGF1ParameterSpec mgfParameterSpec = new MGF1ParameterSpec("SHA-1");
                                final MGFType mgfType = XMLSecurityUtils.getQNameType(encryptedKeyType.getEncryptionMethod().getContent(), XMLSecurityConstants.TAG_xenc11_MGF);
                                if (mgfType != null) {
                                    final String jceMGFAlgorithm = JCEMapper.translateURItoJCEID(mgfType.getAlgorithm());
                                    mgfParameterSpec = new MGF1ParameterSpec(jceMGFAlgorithm);
                                }
                                final OAEPParameterSpec oaepParameterSpec = new OAEPParameterSpec(jceDigestAlgorithm, "MGF1", mgfParameterSpec, pSource);
                                cipher.init(4, wrappingSecurityToken.getSecretKey(algorithmURI, algorithmUsage, correlationID), oaepParameterSpec);
                            }
                            else {
                                cipher.init(4, wrappingSecurityToken.getSecretKey(algorithmURI, algorithmUsage, correlationID));
                            }
                            if (encryptedKeyType.getCipherData() == null || encryptedKeyType.getCipherData().getCipherValue() == null || encryptedKeyType.getCipherData().getCipherValue().getContent() == null || encryptedKeyType.getCipherData().getCipherValue().getContent().isEmpty()) {
                                throw new XMLSecurityException("stax.encryption.noCipherValue");
                            }
                        }
                        catch (final NoSuchPaddingException | NoSuchAlgorithmException | InvalidAlgorithmParameterException | InvalidKeyException | NoSuchProviderException e) {
                            throw new XMLSecurityException(e);
                        }
                        final byte[] encryptedBytes = XMLEncryptedKeyInputHandler$1.this.getEncryptedBytes(encryptedKeyType.getCipherData().getCipherValue());
                        final byte[] sha1Bytes = XMLEncryptedKeyInputHandler.this.generateDigest(encryptedBytes);
                        final String sha1Identifier = XMLUtils.encodeToString(sha1Bytes);
                        super.setSha1Identifier(sha1Identifier);
                        try {
                            final Key key = cipher.unwrap(encryptedBytes, jceName, 3);
                            return this.decryptedKey = key.getEncoded();
                        }
                        catch (final IllegalStateException e2) {
                            throw new XMLSecurityException(e2);
                        }
                        catch (final Exception e3) {
                            XMLEncryptedKeyInputHandler.LOG.warn("Unwrapping of the encrypted key failed with error: " + e3.getMessage() + ". Generating a faked one to mitigate timing attacks.");
                            final int keyLength = JCEMapper.getKeyLengthFromURI(symmetricAlgorithmURI);
                            return this.decryptedKey = XMLSecurityConstants.generateBytes(keyLength / 8);
                        }
                    }
                }).setElementPath(responsibleXMLSecStartXMLEvent.getElementPath());
                this.securityToken.setXMLSecEvent(responsibleXMLSecStartXMLEvent);
                return this.securityToken;
            }
            
            private byte[] getEncryptedBytes(final CipherValueType cipherValue) throws XMLSecurityException {
                final StringBuilder sb = new StringBuilder();
                for (final Object obj : cipherValue.getContent()) {
                    if (obj instanceof String) {
                        sb.append((String)obj);
                    }
                    else {
                        if (!(obj instanceof JAXBElement)) {
                            continue;
                        }
                        final JAXBElement<?> element = (JAXBElement<?>)obj;
                        if (!XMLSecurityConstants.TAG_XOP_INCLUDE.equals(element.getName())) {
                            continue;
                        }
                        final Include include = (Include)element.getValue();
                        if (include != null && include.getHref() != null && include.getHref().startsWith("cid:")) {
                            return XMLEncryptedKeyInputHandler.this.getBytesFromAttachment(include.getHref(), securityProperties);
                        }
                        continue;
                    }
                }
                return Base64.getMimeDecoder().decode(sb.toString());
            }
            
            @Override
            public String getId() {
                return encryptedKeyType.getId();
            }
        };
        inboundSecurityContext.registerSecurityTokenProvider(encryptedKeyType.getId(), securityTokenProvider);
        final EncryptedKeyTokenSecurityEvent tokenSecurityEvent = new EncryptedKeyTokenSecurityEvent();
        tokenSecurityEvent.setSecurityToken(securityTokenProvider.getSecurityToken());
        tokenSecurityEvent.setCorrelationID(encryptedKeyType.getId());
        inboundSecurityContext.registerSecurityEvent(tokenSecurityEvent);
        if (encryptedKeyType.getReferenceList() != null) {
            this.handleReferenceList(inputProcessorChain, encryptedKeyType, securityProperties);
        }
    }
    
    private byte[] generateDigest(final byte[] inputBytes) throws XMLSecurityException {
        try {
            return MessageDigest.getInstance("SHA-1").digest(inputBytes);
        }
        catch (final NoSuchAlgorithmException e) {
            throw new XMLSecurityException(e);
        }
    }
    
    protected void handleReferenceList(final InputProcessorChain inputProcessorChain, final EncryptedKeyType encryptedKeyType, final XMLSecurityProperties securityProperties) throws XMLSecurityException {
    }
    
    protected byte[] getBytesFromAttachment(final String xopUri, final XMLSecurityProperties securityProperties) throws XMLSecurityException {
        throw new XMLSecurityException("errorMessages.NotYetImplementedException");
    }
    
    static {
        LOG = LoggerFactory.getLogger((Class)XMLEncryptedKeyInputHandler.class);
    }
}
