// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.impl.processor.output;

import org.apache.xml.security.stax.ext.stax.XMLSecEvent;
import java.io.IOException;
import java.util.Set;
import java.util.Map;
import java.util.Collection;
import java.util.HashMap;
import org.apache.xml.security.utils.UnsyncBufferedOutputStream;
import org.apache.xml.security.stax.ext.Transformer;
import java.io.OutputStream;
import org.apache.xml.security.stax.impl.util.SignerOutputStream;
import org.apache.xml.security.stax.ext.AbstractOutputProcessor;
import org.slf4j.LoggerFactory;
import javax.xml.stream.XMLStreamException;
import java.util.Iterator;
import java.security.Key;
import org.apache.xml.security.stax.securityToken.SecurityTokenProvider;
import java.security.GeneralSecurityException;
import org.apache.xml.security.stax.impl.algorithms.SignatureAlgorithm;
import org.apache.xml.security.stax.ext.stax.XMLSecStartElement;
import javax.security.auth.DestroyFailedException;
import javax.security.auth.Destroyable;
import org.apache.xml.security.stax.securityToken.SecurityTokenConstants;
import org.apache.xml.security.utils.XMLUtils;
import org.apache.xml.security.algorithms.implementations.SignatureBaseRSA;
import java.security.spec.PSSParameterSpec;
import org.apache.xml.security.stax.ext.XMLSecurityUtils;
import org.apache.xml.security.stax.securityToken.OutboundSecurityToken;
import java.security.NoSuchProviderException;
import java.security.NoSuchAlgorithmException;
import org.apache.xml.security.stax.impl.algorithms.SignatureAlgorithmFactory;
import java.util.Collections;
import org.apache.xml.security.stax.ext.XMLSecurityConstants;
import org.apache.xml.security.stax.impl.util.IDGenerator;
import org.apache.xml.security.stax.ext.stax.XMLSecAttribute;
import java.util.ArrayList;
import org.apache.xml.security.stax.ext.OutputProcessor;
import org.apache.xml.security.stax.ext.OutputProcessorChain;
import org.apache.xml.security.exceptions.XMLSecurityException;
import org.apache.xml.security.stax.impl.SignaturePartDef;
import java.util.List;
import org.slf4j.Logger;
import org.apache.xml.security.stax.ext.AbstractBufferingOutputProcessor;

public abstract class AbstractSignatureEndingOutputProcessor extends AbstractBufferingOutputProcessor
{
    private static final transient Logger LOG;
    private List<SignaturePartDef> signaturePartDefList;
    
    public AbstractSignatureEndingOutputProcessor(final AbstractSignatureOutputProcessor signatureOutputProcessor) throws XMLSecurityException {
        this.signaturePartDefList = signatureOutputProcessor.getSignaturePartDefList();
    }
    
    public void processHeaderEvent(final OutputProcessorChain outputProcessorChain) throws XMLStreamException, XMLSecurityException {
        final OutputProcessorChain subOutputProcessorChain = outputProcessorChain.createSubChain(this);
        List<XMLSecAttribute> attributes = new ArrayList<XMLSecAttribute>(1);
        String signatureId = null;
        if (this.securityProperties.isSignatureGenerateIds()) {
            attributes = new ArrayList<XMLSecAttribute>(1);
            signatureId = IDGenerator.generateID(null);
            attributes.add(this.createAttribute(XMLSecurityConstants.ATT_NULL_Id, signatureId));
        }
        else {
            attributes = Collections.emptyList();
        }
        final XMLSecStartElement signatureElement = this.createStartElementAndOutputAsEvent(subOutputProcessorChain, XMLSecurityConstants.TAG_dsig_Signature, true, attributes);
        SignatureAlgorithm signatureAlgorithm;
        try {
            signatureAlgorithm = SignatureAlgorithmFactory.getInstance().getSignatureAlgorithm(this.getSecurityProperties().getSignatureAlgorithm());
            if (this.getSecurityProperties().getAlgorithmParameterSpec() != null) {
                signatureAlgorithm.engineSetParameter(this.getSecurityProperties().getAlgorithmParameterSpec());
            }
        }
        catch (final NoSuchAlgorithmException | NoSuchProviderException e) {
            throw new XMLSecurityException(e);
        }
        final String tokenId = outputProcessorChain.getSecurityContext().get("PROP_USE_THIS_TOKEN_ID_FOR_SIGNATURE");
        if (tokenId == null) {
            throw new XMLSecurityException("stax.keyNotFound");
        }
        final SecurityTokenProvider<OutboundSecurityToken> wrappingSecurityTokenProvider = outputProcessorChain.getSecurityContext().getSecurityTokenProvider(tokenId);
        if (wrappingSecurityTokenProvider == null) {
            throw new XMLSecurityException("stax.keyNotFound");
        }
        final OutboundSecurityToken wrappingSecurityToken = wrappingSecurityTokenProvider.getSecurityToken();
        if (wrappingSecurityToken == null) {
            throw new XMLSecurityException("stax.keyNotFound");
        }
        final String sigAlgorithm = this.getSecurityProperties().getSignatureAlgorithm();
        Key key = wrappingSecurityToken.getSecretKey(sigAlgorithm);
        if ("http://www.w3.org/2000/09/xmldsig#hmac-sha1".equals(sigAlgorithm)) {
            key = XMLSecurityUtils.prepareSecretKey(sigAlgorithm, key.getEncoded());
        }
        signatureAlgorithm.engineInitSign(key);
        final SignedInfoProcessor signedInfoProcessor = this.newSignedInfoProcessor(signatureAlgorithm, signatureId, signatureElement, subOutputProcessorChain);
        this.createStartElementAndOutputAsEvent(subOutputProcessorChain, XMLSecurityConstants.TAG_dsig_SignedInfo, false, null);
        attributes = new ArrayList<XMLSecAttribute>(1);
        final String signatureCanonicalizationAlgorithm = this.getSecurityProperties().getSignatureCanonicalizationAlgorithm();
        attributes.add(this.createAttribute(XMLSecurityConstants.ATT_NULL_Algorithm, signatureCanonicalizationAlgorithm));
        this.createStartElementAndOutputAsEvent(subOutputProcessorChain, XMLSecurityConstants.TAG_dsig_CanonicalizationMethod, false, attributes);
        if (this.getSecurityProperties().isAddExcC14NInclusivePrefixes() && "http://www.w3.org/2001/10/xml-exc-c14n#".equals(signatureCanonicalizationAlgorithm)) {
            attributes = new ArrayList<XMLSecAttribute>(1);
            attributes.add(this.createAttribute(XMLSecurityConstants.ATT_NULL_PrefixList, signedInfoProcessor.getInclusiveNamespacePrefixes()));
            this.createStartElementAndOutputAsEvent(subOutputProcessorChain, XMLSecurityConstants.TAG_c14nExcl_InclusiveNamespaces, true, attributes);
            this.createEndElementAndOutputAsEvent(subOutputProcessorChain, XMLSecurityConstants.TAG_c14nExcl_InclusiveNamespaces);
        }
        this.createEndElementAndOutputAsEvent(subOutputProcessorChain, XMLSecurityConstants.TAG_dsig_CanonicalizationMethod);
        attributes = new ArrayList<XMLSecAttribute>(1);
        attributes.add(this.createAttribute(XMLSecurityConstants.ATT_NULL_Algorithm, this.getSecurityProperties().getSignatureAlgorithm()));
        this.createStartElementAndOutputAsEvent(subOutputProcessorChain, XMLSecurityConstants.TAG_dsig_SignatureMethod, false, attributes);
        if (this.getSecurityProperties().getAlgorithmParameterSpec() instanceof PSSParameterSpec) {
            final PSSParameterSpec pssParams = (PSSParameterSpec)this.getSecurityProperties().getAlgorithmParameterSpec();
            this.createStartElementAndOutputAsEvent(subOutputProcessorChain, XMLSecurityConstants.TAG_dsigmore_RSAPSSPARAMS, false, null);
            attributes = new ArrayList<XMLSecAttribute>(1);
            attributes.add(this.createAttribute(XMLSecurityConstants.ATT_NULL_Algorithm, SignatureBaseRSA.SignatureRSASSAPSS.DigestAlgorithm.fromDigestAlgorithm(pssParams.getDigestAlgorithm()).getXmlDigestAlgorithm()));
            this.createStartElementAndOutputAsEvent(subOutputProcessorChain, XMLSecurityConstants.TAG_dsig_DigestMethod, false, attributes);
            this.createEndElementAndOutputAsEvent(subOutputProcessorChain, XMLSecurityConstants.TAG_dsig_DigestMethod);
            this.createStartElementAndOutputAsEvent(subOutputProcessorChain, XMLSecurityConstants.TAG_dsigmore_SALTLENGTH, false, null);
            this.createCharactersAndOutputAsEvent(subOutputProcessorChain, String.valueOf(pssParams.getSaltLength()));
            this.createEndElementAndOutputAsEvent(subOutputProcessorChain, XMLSecurityConstants.TAG_dsigmore_SALTLENGTH);
            this.createStartElementAndOutputAsEvent(subOutputProcessorChain, XMLSecurityConstants.TAG_dsigmore_TRAILERFIELD, false, null);
            this.createCharactersAndOutputAsEvent(subOutputProcessorChain, String.valueOf(pssParams.getTrailerField()));
            this.createEndElementAndOutputAsEvent(subOutputProcessorChain, XMLSecurityConstants.TAG_dsigmore_TRAILERFIELD);
            this.createEndElementAndOutputAsEvent(subOutputProcessorChain, XMLSecurityConstants.TAG_dsigmore_RSAPSSPARAMS);
        }
        this.createEndElementAndOutputAsEvent(subOutputProcessorChain, XMLSecurityConstants.TAG_dsig_SignatureMethod);
        for (final SignaturePartDef signaturePartDef : this.signaturePartDefList) {
            String uriString;
            if (signaturePartDef.isExternalResource()) {
                uriString = signaturePartDef.getSigRefId();
            }
            else if (signaturePartDef.getSigRefId() != null) {
                if (signaturePartDef.isGenerateXPointer()) {
                    uriString = "#xpointer(id('" + signaturePartDef.getSigRefId() + "'))";
                }
                else {
                    uriString = "#" + signaturePartDef.getSigRefId();
                }
            }
            else {
                uriString = "";
            }
            attributes = new ArrayList<XMLSecAttribute>(1);
            attributes.add(this.createAttribute(XMLSecurityConstants.ATT_NULL_URI, uriString));
            this.createStartElementAndOutputAsEvent(subOutputProcessorChain, XMLSecurityConstants.TAG_dsig_Reference, false, attributes);
            this.createTransformsStructureForSignature(subOutputProcessorChain, signaturePartDef);
            attributes = new ArrayList<XMLSecAttribute>(1);
            attributes.add(this.createAttribute(XMLSecurityConstants.ATT_NULL_Algorithm, signaturePartDef.getDigestAlgo()));
            this.createStartElementAndOutputAsEvent(subOutputProcessorChain, XMLSecurityConstants.TAG_dsig_DigestMethod, false, attributes);
            this.createEndElementAndOutputAsEvent(subOutputProcessorChain, XMLSecurityConstants.TAG_dsig_DigestMethod);
            this.createStartElementAndOutputAsEvent(subOutputProcessorChain, XMLSecurityConstants.TAG_dsig_DigestValue, false, null);
            this.createCharactersAndOutputAsEvent(subOutputProcessorChain, signaturePartDef.getDigestValue());
            this.createEndElementAndOutputAsEvent(subOutputProcessorChain, XMLSecurityConstants.TAG_dsig_DigestValue);
            this.createEndElementAndOutputAsEvent(subOutputProcessorChain, XMLSecurityConstants.TAG_dsig_Reference);
        }
        this.createEndElementAndOutputAsEvent(subOutputProcessorChain, XMLSecurityConstants.TAG_dsig_SignedInfo);
        subOutputProcessorChain.removeProcessor(signedInfoProcessor);
        this.createStartElementAndOutputAsEvent(subOutputProcessorChain, XMLSecurityConstants.TAG_dsig_SignatureValue, false, null);
        final byte[] signatureValue = signedInfoProcessor.getSignatureValue();
        this.createCharactersAndOutputAsEvent(subOutputProcessorChain, XMLUtils.encodeToString(signatureValue));
        this.createEndElementAndOutputAsEvent(subOutputProcessorChain, XMLSecurityConstants.TAG_dsig_SignatureValue);
        if (this.securityProperties.isSignatureGenerateIds()) {
            attributes = new ArrayList<XMLSecAttribute>(1);
            attributes.add(this.createAttribute(XMLSecurityConstants.ATT_NULL_Id, IDGenerator.generateID(null)));
        }
        else {
            attributes = Collections.emptyList();
        }
        if (!this.getSecurityProperties().getSignatureKeyIdentifiers().contains(SecurityTokenConstants.KeyIdentifier_NoKeyInfo)) {
            this.createStartElementAndOutputAsEvent(subOutputProcessorChain, XMLSecurityConstants.TAG_dsig_KeyInfo, false, attributes);
            this.createKeyInfoStructureForSignature(subOutputProcessorChain, wrappingSecurityToken, this.getSecurityProperties().isUseSingleCert());
            this.createEndElementAndOutputAsEvent(subOutputProcessorChain, XMLSecurityConstants.TAG_dsig_KeyInfo);
        }
        this.createEndElementAndOutputAsEvent(subOutputProcessorChain, XMLSecurityConstants.TAG_dsig_Signature);
        if (key instanceof Destroyable) {
            try {
                ((Destroyable)key).destroy();
            }
            catch (final DestroyFailedException e2) {
                AbstractSignatureEndingOutputProcessor.LOG.debug("Error destroying key: {}", (Object)e2.getMessage());
            }
        }
    }
    
    protected abstract SignedInfoProcessor newSignedInfoProcessor(final SignatureAlgorithm p0, final String p1, final XMLSecStartElement p2, final OutputProcessorChain p3) throws XMLSecurityException;
    
    protected abstract void createTransformsStructureForSignature(final OutputProcessorChain p0, final SignaturePartDef p1) throws XMLStreamException, XMLSecurityException;
    
    protected abstract void createKeyInfoStructureForSignature(final OutputProcessorChain p0, final OutboundSecurityToken p1, final boolean p2) throws XMLStreamException, XMLSecurityException;
    
    static {
        LOG = LoggerFactory.getLogger((Class)AbstractSignatureEndingOutputProcessor.class);
    }
    
    protected static class SignedInfoProcessor extends AbstractOutputProcessor
    {
        private SignerOutputStream signerOutputStream;
        private OutputStream bufferedSignerOutputStream;
        private Transformer transformer;
        private byte[] signatureValue;
        private String inclusiveNamespacePrefixes;
        private SignatureAlgorithm signatureAlgorithm;
        private XMLSecStartElement xmlSecStartElement;
        private String signatureId;
        
        public SignedInfoProcessor(final SignatureAlgorithm signatureAlgorithm, final String signatureId, final XMLSecStartElement xmlSecStartElement) throws XMLSecurityException {
            this.signatureAlgorithm = signatureAlgorithm;
            this.xmlSecStartElement = xmlSecStartElement;
            this.signatureId = signatureId;
        }
        
        @Override
        public void init(final OutputProcessorChain outputProcessorChain) throws XMLSecurityException {
            this.signerOutputStream = new SignerOutputStream(this.signatureAlgorithm);
            this.bufferedSignerOutputStream = new UnsyncBufferedOutputStream(this.signerOutputStream);
            final String canonicalizationAlgorithm = this.getSecurityProperties().getSignatureCanonicalizationAlgorithm();
            Map<String, Object> transformerProperties = null;
            if (this.getSecurityProperties().isAddExcC14NInclusivePrefixes() && "http://www.w3.org/2001/10/xml-exc-c14n#".equals(canonicalizationAlgorithm)) {
                final Set<String> prefixSet = XMLSecurityUtils.getExcC14NInclusiveNamespacePrefixes(this.xmlSecStartElement, false);
                final StringBuilder prefixes = new StringBuilder();
                for (final String prefix : prefixSet) {
                    if (prefixes.length() != 0) {
                        prefixes.append(' ');
                    }
                    prefixes.append(prefix);
                }
                this.inclusiveNamespacePrefixes = prefixes.toString();
                transformerProperties = new HashMap<String, Object>(2);
                transformerProperties.put("inclusiveNamespacePrefixList", new ArrayList(prefixSet));
            }
            this.transformer = XMLSecurityUtils.getTransformer(null, this.bufferedSignerOutputStream, transformerProperties, canonicalizationAlgorithm, XMLSecurityConstants.DIRECTION.OUT);
            super.init(outputProcessorChain);
        }
        
        public byte[] getSignatureValue() throws XMLSecurityException {
            if (this.signatureValue != null) {
                return this.signatureValue;
            }
            try {
                this.transformer.doFinal();
                this.bufferedSignerOutputStream.close();
                return this.signatureValue = this.signerOutputStream.sign();
            }
            catch (final IOException | XMLStreamException e) {
                throw new XMLSecurityException(e);
            }
        }
        
        public String getSignatureId() {
            return this.signatureId;
        }
        
        public String getInclusiveNamespacePrefixes() {
            return this.inclusiveNamespacePrefixes;
        }
        
        @Override
        public void processEvent(final XMLSecEvent xmlSecEvent, final OutputProcessorChain outputProcessorChain) throws XMLStreamException, XMLSecurityException {
            this.transformer.transform(xmlSecEvent);
            outputProcessorChain.processEvent(xmlSecEvent);
        }
    }
}
