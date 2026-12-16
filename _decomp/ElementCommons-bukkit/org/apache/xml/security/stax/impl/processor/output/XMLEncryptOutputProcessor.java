// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.impl.processor.output;

import org.slf4j.LoggerFactory;
import java.security.cert.X509Certificate;
import org.apache.xml.security.stax.ext.AbstractOutputProcessor;
import org.apache.xml.security.stax.ext.XMLSecurityUtils;
import org.apache.xml.security.stax.securityToken.SecurityTokenConstants;
import java.security.PublicKey;
import java.security.InvalidAlgorithmParameterException;
import javax.crypto.IllegalBlockSizeException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.NoSuchPaddingException;
import java.security.Key;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.spec.OAEPParameterSpec;
import java.security.spec.MGF1ParameterSpec;
import javax.crypto.spec.PSource;
import javax.crypto.Cipher;
import org.apache.xml.security.algorithms.JCEMapper;
import org.apache.xml.security.utils.XMLUtils;
import java.util.ArrayList;
import org.apache.xml.security.stax.ext.stax.XMLSecAttribute;
import java.util.List;
import org.apache.xml.security.stax.ext.XMLSecurityConstants;
import javax.xml.stream.XMLStreamException;
import org.apache.xml.security.stax.securityToken.SecurityTokenProvider;
import org.apache.xml.security.stax.ext.SecurePart;
import org.apache.xml.security.stax.ext.stax.XMLSecStartElement;
import org.apache.xml.security.stax.impl.util.IDGenerator;
import org.apache.xml.security.stax.impl.EncryptionPartDef;
import org.apache.xml.security.stax.securityToken.OutboundSecurityToken;
import org.apache.xml.security.stax.ext.OutputProcessorChain;
import org.apache.xml.security.stax.ext.stax.XMLSecEvent;
import org.apache.xml.security.exceptions.XMLSecurityException;
import org.slf4j.Logger;

public class XMLEncryptOutputProcessor extends AbstractEncryptOutputProcessor
{
    private static final transient Logger LOG;
    
    public XMLEncryptOutputProcessor() throws XMLSecurityException {
    }
    
    @Override
    public void processEvent(final XMLSecEvent xmlSecEvent, final OutputProcessorChain outputProcessorChain) throws XMLStreamException, XMLSecurityException {
        if (xmlSecEvent.getEventType() == 1) {
            final XMLSecStartElement xmlSecStartElement = xmlSecEvent.asStartElement();
            if (this.getActiveInternalEncryptionOutputProcessor() == null) {
                final SecurePart securePart = this.securePartMatches(xmlSecStartElement, outputProcessorChain, "encryptionParts");
                if (securePart != null) {
                    XMLEncryptOutputProcessor.LOG.debug("Matched encryptionPart for encryption");
                    final String tokenId = outputProcessorChain.getSecurityContext().get("PROP_USE_THIS_TOKEN_ID_FOR_ENCRYPTION");
                    final SecurityTokenProvider<OutboundSecurityToken> securityTokenProvider = outputProcessorChain.getSecurityContext().getSecurityTokenProvider(tokenId);
                    final OutboundSecurityToken securityToken = securityTokenProvider.getSecurityToken();
                    final EncryptionPartDef encryptionPartDef = new EncryptionPartDef();
                    encryptionPartDef.setSecurePart(securePart);
                    encryptionPartDef.setModifier(securePart.getModifier());
                    encryptionPartDef.setEncRefId(IDGenerator.generateID(null));
                    encryptionPartDef.setKeyId(securityTokenProvider.getId());
                    encryptionPartDef.setSymmetricKey(securityToken.getSecretKey(this.getSecurityProperties().getEncryptionSymAlgorithm()));
                    outputProcessorChain.getSecurityContext().putAsList(EncryptionPartDef.class, encryptionPartDef);
                    final AbstractInternalEncryptionOutputProcessor internalEncryptionOutputProcessor = this.createInternalEncryptionOutputProcessor(encryptionPartDef, xmlSecStartElement, outputProcessorChain.getDocumentContext().getEncoding(), (OutboundSecurityToken)securityToken.getKeyWrappingToken());
                    internalEncryptionOutputProcessor.setXMLSecurityProperties(this.getSecurityProperties());
                    internalEncryptionOutputProcessor.setAction(this.getAction());
                    internalEncryptionOutputProcessor.init(outputProcessorChain);
                    this.setActiveInternalEncryptionOutputProcessor(internalEncryptionOutputProcessor);
                }
            }
        }
        outputProcessorChain.processEvent(xmlSecEvent);
    }
    
    protected AbstractInternalEncryptionOutputProcessor createInternalEncryptionOutputProcessor(final EncryptionPartDef encryptionPartDef, final XMLSecStartElement startElement, final String encoding, final OutboundSecurityToken keyWrappingToken) throws XMLStreamException, XMLSecurityException {
        final AbstractInternalEncryptionOutputProcessor processor = new AbstractInternalEncryptionOutputProcessor(encryptionPartDef, startElement, encoding) {
            @Override
            protected void createKeyInfoStructure(final OutputProcessorChain outputProcessorChain) throws XMLStreamException, XMLSecurityException {
                if (keyWrappingToken == null) {
                    return;
                }
                final String encryptionKeyTransportAlgorithm = this.getSecurityProperties().getEncryptionKeyTransportAlgorithm();
                final PublicKey pubKey = keyWrappingToken.getPublicKey();
                final Key secretKey = keyWrappingToken.getSecretKey(encryptionKeyTransportAlgorithm);
                if (pubKey == null && secretKey == null) {
                    return;
                }
                this.createStartElementAndOutputAsEvent(outputProcessorChain, XMLSecurityConstants.TAG_dsig_KeyInfo, true, null);
                List<XMLSecAttribute> attributes = new ArrayList<XMLSecAttribute>(1);
                final String keyId = IDGenerator.generateID("EK");
                attributes.add(this.createAttribute(XMLSecurityConstants.ATT_NULL_Id, keyId));
                this.createStartElementAndOutputAsEvent(outputProcessorChain, XMLSecurityConstants.TAG_xenc_EncryptedKey, true, attributes);
                attributes = new ArrayList<XMLSecAttribute>(1);
                attributes.add(this.createAttribute(XMLSecurityConstants.ATT_NULL_Algorithm, encryptionKeyTransportAlgorithm));
                this.createStartElementAndOutputAsEvent(outputProcessorChain, XMLSecurityConstants.TAG_xenc_EncryptionMethod, false, attributes);
                final String encryptionKeyTransportDigestAlgorithm = this.getSecurityProperties().getEncryptionKeyTransportDigestAlgorithm();
                final String encryptionKeyTransportMGFAlgorithm = this.getSecurityProperties().getEncryptionKeyTransportMGFAlgorithm();
                if ("http://www.w3.org/2009/xmlenc11#rsa-oaep".equals(encryptionKeyTransportAlgorithm) || "http://www.w3.org/2001/04/xmlenc#rsa-oaep-mgf1p".equals(encryptionKeyTransportAlgorithm)) {
                    final byte[] oaepParams = this.getSecurityProperties().getEncryptionKeyTransportOAEPParams();
                    if (oaepParams != null) {
                        this.createStartElementAndOutputAsEvent(outputProcessorChain, XMLSecurityConstants.TAG_xenc_OAEPparams, false, null);
                        this.createCharactersAndOutputAsEvent(outputProcessorChain, XMLUtils.encodeToString(oaepParams));
                        this.createEndElementAndOutputAsEvent(outputProcessorChain, XMLSecurityConstants.TAG_xenc_OAEPparams);
                    }
                    if (encryptionKeyTransportDigestAlgorithm != null) {
                        attributes = new ArrayList<XMLSecAttribute>(1);
                        attributes.add(this.createAttribute(XMLSecurityConstants.ATT_NULL_Algorithm, encryptionKeyTransportDigestAlgorithm));
                        this.createStartElementAndOutputAsEvent(outputProcessorChain, XMLSecurityConstants.TAG_dsig_DigestMethod, true, attributes);
                        this.createEndElementAndOutputAsEvent(outputProcessorChain, XMLSecurityConstants.TAG_dsig_DigestMethod);
                    }
                    if (encryptionKeyTransportMGFAlgorithm != null) {
                        attributes = new ArrayList<XMLSecAttribute>(1);
                        attributes.add(this.createAttribute(XMLSecurityConstants.ATT_NULL_Algorithm, encryptionKeyTransportMGFAlgorithm));
                        this.createStartElementAndOutputAsEvent(outputProcessorChain, XMLSecurityConstants.TAG_xenc11_MGF, true, attributes);
                        this.createEndElementAndOutputAsEvent(outputProcessorChain, XMLSecurityConstants.TAG_xenc11_MGF);
                    }
                }
                this.createEndElementAndOutputAsEvent(outputProcessorChain, XMLSecurityConstants.TAG_xenc_EncryptionMethod);
                this.createKeyInfoStructureForEncryptedKey(outputProcessorChain, keyWrappingToken);
                this.createStartElementAndOutputAsEvent(outputProcessorChain, XMLSecurityConstants.TAG_xenc_CipherData, false, null);
                this.createStartElementAndOutputAsEvent(outputProcessorChain, XMLSecurityConstants.TAG_xenc_CipherValue, false, null);
                final String jceid = JCEMapper.translateURItoJCEID(encryptionKeyTransportAlgorithm);
                if (jceid == null) {
                    throw new XMLSecurityException("algorithms.NoSuchMap", new Object[] { encryptionKeyTransportAlgorithm });
                }
                try {
                    final Cipher cipher = Cipher.getInstance(jceid);
                    AlgorithmParameterSpec algorithmParameterSpec = null;
                    if ("http://www.w3.org/2009/xmlenc11#rsa-oaep".equals(encryptionKeyTransportAlgorithm) || "http://www.w3.org/2001/04/xmlenc#rsa-oaep-mgf1p".equals(encryptionKeyTransportAlgorithm)) {
                        String jceDigestAlgorithm = "SHA-1";
                        if (encryptionKeyTransportDigestAlgorithm != null) {
                            jceDigestAlgorithm = JCEMapper.translateURItoJCEID(encryptionKeyTransportDigestAlgorithm);
                        }
                        PSource.PSpecified pSource = PSource.PSpecified.DEFAULT;
                        final byte[] oaepParams2 = this.getSecurityProperties().getEncryptionKeyTransportOAEPParams();
                        if (oaepParams2 != null) {
                            pSource = new PSource.PSpecified(oaepParams2);
                        }
                        MGF1ParameterSpec mgfParameterSpec = new MGF1ParameterSpec("SHA-1");
                        if (encryptionKeyTransportMGFAlgorithm != null) {
                            final String jceMGFAlgorithm = JCEMapper.translateURItoJCEID(encryptionKeyTransportMGFAlgorithm);
                            mgfParameterSpec = new MGF1ParameterSpec(jceMGFAlgorithm);
                        }
                        algorithmParameterSpec = new OAEPParameterSpec(jceDigestAlgorithm, "MGF1", mgfParameterSpec, pSource);
                    }
                    if (pubKey != null) {
                        cipher.init(3, pubKey, algorithmParameterSpec);
                    }
                    else {
                        cipher.init(3, secretKey, algorithmParameterSpec);
                    }
                    final String tokenId = outputProcessorChain.getSecurityContext().get("PROP_USE_THIS_TOKEN_ID_FOR_ENCRYPTION");
                    final SecurityTokenProvider<OutboundSecurityToken> securityTokenProvider = outputProcessorChain.getSecurityContext().getSecurityTokenProvider(tokenId);
                    final OutboundSecurityToken securityToken = securityTokenProvider.getSecurityToken();
                    final Key sessionKey = securityToken.getSecretKey(this.getSecurityProperties().getEncryptionSymAlgorithm());
                    if (pubKey != null) {
                        final int blockSize = cipher.getBlockSize();
                        if (blockSize > 0 && blockSize < sessionKey.getEncoded().length) {
                            throw new XMLSecurityException("stax.unsupportedKeyTransp");
                        }
                    }
                    final byte[] encryptedEphemeralKey = cipher.wrap(sessionKey);
                    this.createCharactersAndOutputAsEvent(outputProcessorChain, XMLUtils.encodeToString(encryptedEphemeralKey));
                }
                catch (final NoSuchPaddingException e) {
                    throw new XMLSecurityException(e);
                }
                catch (final NoSuchAlgorithmException e2) {
                    throw new XMLSecurityException(e2);
                }
                catch (final InvalidKeyException e3) {
                    throw new XMLSecurityException(e3);
                }
                catch (final IllegalBlockSizeException e4) {
                    throw new XMLSecurityException(e4);
                }
                catch (final InvalidAlgorithmParameterException e5) {
                    throw new XMLSecurityException(e5);
                }
                this.createEndElementAndOutputAsEvent(outputProcessorChain, XMLSecurityConstants.TAG_xenc_CipherValue);
                this.createEndElementAndOutputAsEvent(outputProcessorChain, XMLSecurityConstants.TAG_xenc_CipherData);
                this.createEndElementAndOutputAsEvent(outputProcessorChain, XMLSecurityConstants.TAG_xenc_EncryptedKey);
                this.createEndElementAndOutputAsEvent(outputProcessorChain, XMLSecurityConstants.TAG_dsig_KeyInfo);
            }
            
            protected void createKeyInfoStructureForEncryptedKey(final OutputProcessorChain outputProcessorChain, final OutboundSecurityToken securityToken) throws XMLStreamException, XMLSecurityException {
                final SecurityTokenConstants.KeyIdentifier keyIdentifier = this.getSecurityProperties().getEncryptionKeyIdentifier();
                final X509Certificate[] x509Certificates = securityToken.getX509Certificates();
                if (x509Certificates == null) {
                    if (securityToken.getPublicKey() != null && SecurityTokenConstants.KeyIdentifier_KeyValue.equals(keyIdentifier)) {
                        this.createStartElementAndOutputAsEvent(outputProcessorChain, XMLSecurityConstants.TAG_dsig_KeyInfo, true, null);
                        XMLSecurityUtils.createKeyValueTokenStructure(this, outputProcessorChain, securityToken.getPublicKey());
                        this.createEndElementAndOutputAsEvent(outputProcessorChain, XMLSecurityConstants.TAG_dsig_KeyInfo);
                    }
                    return;
                }
                if (!SecurityTokenConstants.KeyIdentifier_NoKeyInfo.equals(keyIdentifier)) {
                    this.createStartElementAndOutputAsEvent(outputProcessorChain, XMLSecurityConstants.TAG_dsig_KeyInfo, true, null);
                    if (keyIdentifier == null || SecurityTokenConstants.KeyIdentifier_IssuerSerial.equals(keyIdentifier)) {
                        XMLSecurityUtils.createX509IssuerSerialStructure(this, outputProcessorChain, x509Certificates);
                    }
                    else if (SecurityTokenConstants.KeyIdentifier_KeyValue.equals(keyIdentifier)) {
                        XMLSecurityUtils.createKeyValueTokenStructure(this, outputProcessorChain, x509Certificates);
                    }
                    else if (SecurityTokenConstants.KeyIdentifier_SkiKeyIdentifier.equals(keyIdentifier)) {
                        XMLSecurityUtils.createX509SubjectKeyIdentifierStructure(this, outputProcessorChain, x509Certificates);
                    }
                    else if (SecurityTokenConstants.KeyIdentifier_X509KeyIdentifier.equals(keyIdentifier)) {
                        XMLSecurityUtils.createX509CertificateStructure(this, outputProcessorChain, x509Certificates);
                    }
                    else if (SecurityTokenConstants.KeyIdentifier_X509SubjectName.equals(keyIdentifier)) {
                        XMLSecurityUtils.createX509SubjectNameStructure(this, outputProcessorChain, x509Certificates);
                    }
                    else {
                        if (!SecurityTokenConstants.KeyIdentifier_KeyName.equals(keyIdentifier)) {
                            throw new XMLSecurityException("stax.unsupportedToken", new Object[] { keyIdentifier });
                        }
                        final String keyName = this.getSecurityProperties().getEncryptionKeyName();
                        XMLSecurityUtils.createKeyNameTokenStructure(this, outputProcessorChain, keyName);
                    }
                    this.createEndElementAndOutputAsEvent(outputProcessorChain, XMLSecurityConstants.TAG_dsig_KeyInfo);
                }
            }
        };
        processor.getAfterProcessors().add(XMLEncryptOutputProcessor.class.getName());
        return processor;
    }
    
    static {
        LOG = LoggerFactory.getLogger((Class)XMLEncryptOutputProcessor.class);
    }
}
