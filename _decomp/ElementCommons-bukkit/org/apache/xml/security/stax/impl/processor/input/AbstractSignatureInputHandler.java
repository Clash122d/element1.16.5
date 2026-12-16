// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.impl.processor.input;

import org.apache.xml.security.binding.xmldsig.SignatureMethodType;
import java.security.spec.MGF1ParameterSpec;
import org.apache.xml.security.algorithms.implementations.SignatureBaseRSA;
import org.apache.xml.security.binding.xmldsig.pss.RSAPSSParams;
import java.security.GeneralSecurityException;
import org.apache.xml.security.binding.xmldsig.CanonicalizationMethodType;
import java.security.spec.PSSParameterSpec;
import org.apache.xml.security.stax.impl.algorithms.SignatureAlgorithm;
import java.security.Key;
import javax.security.auth.DestroyFailedException;
import javax.security.auth.Destroyable;
import java.security.NoSuchProviderException;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import org.apache.xml.security.binding.excc14n.InclusiveNamespaces;
import org.apache.xml.security.utils.UnsyncBufferedOutputStream;
import java.security.spec.AlgorithmParameterSpec;
import org.apache.xml.security.stax.impl.algorithms.SignatureAlgorithmFactory;
import org.apache.xml.security.stax.ext.InboundSecurityContext;
import org.apache.xml.security.stax.impl.util.SignerOutputStream;
import java.util.Collections;
import java.util.HashSet;
import org.slf4j.LoggerFactory;
import javax.xml.stream.XMLStreamReader;
import java.io.InputStream;
import java.io.IOException;
import org.apache.xml.security.binding.xmldsig.SignedInfoType;
import org.apache.xml.security.stax.ext.stax.XMLSecStartElement;
import org.apache.xml.security.stax.ext.stax.XMLSecEventFactory;
import javax.xml.stream.XMLInputFactory;
import org.apache.xml.security.utils.UnsyncByteArrayInputStream;
import java.util.Map;
import java.io.OutputStream;
import org.apache.xml.security.stax.ext.Transformer;
import org.apache.xml.security.stax.ext.XMLSecurityUtils;
import org.apache.xml.security.utils.UnsyncByteArrayOutputStream;
import java.util.ArrayDeque;
import java.util.Iterator;
import javax.xml.stream.XMLStreamException;
import org.apache.xml.security.stax.ext.XMLSecurityConstants;
import org.apache.xml.security.stax.securityToken.InboundSecurityToken;
import org.apache.xml.security.stax.impl.util.IDGenerator;
import org.apache.xml.security.exceptions.XMLSecurityException;
import javax.xml.bind.JAXBElement;
import org.apache.xml.security.binding.xmldsig.SignatureType;
import org.apache.xml.security.stax.ext.stax.XMLSecEvent;
import java.util.Deque;
import org.apache.xml.security.stax.ext.XMLSecurityProperties;
import org.apache.xml.security.stax.ext.InputProcessorChain;
import java.util.Set;
import org.slf4j.Logger;
import org.apache.xml.security.stax.ext.AbstractInputSecurityHeaderHandler;

public abstract class AbstractSignatureInputHandler extends AbstractInputSecurityHeaderHandler
{
    private static final transient Logger LOG;
    private static final Set<String> C14N_ALGORITHMS;
    
    @Override
    public void handle(final InputProcessorChain inputProcessorChain, final XMLSecurityProperties securityProperties, final Deque<XMLSecEvent> eventQueue, final Integer index) throws XMLSecurityException {
        final SignatureType signatureType = (SignatureType)this.parseStructure(eventQueue, index, securityProperties).getValue();
        if (signatureType.getSignedInfo() == null) {
            throw new XMLSecurityException("stax.signature.signedInfoMissing");
        }
        if (signatureType.getSignedInfo().getSignatureMethod() == null) {
            throw new XMLSecurityException("stax.signature.signatureMethodMissing");
        }
        if (signatureType.getSignedInfo().getCanonicalizationMethod() == null) {
            throw new XMLSecurityException("stax.signature.canonicalizationMethodMissing");
        }
        if (signatureType.getSignatureValue() == null) {
            throw new XMLSecurityException("stax.signature.signatureValueMissing");
        }
        if (signatureType.getId() == null) {
            signatureType.setId(IDGenerator.generateID(null));
        }
        final InboundSecurityToken inboundSecurityToken = this.verifySignedInfo(inputProcessorChain, securityProperties, signatureType, eventQueue, index);
        this.addSignatureReferenceInputProcessorToChain(inputProcessorChain, securityProperties, signatureType, inboundSecurityToken);
    }
    
    protected abstract void addSignatureReferenceInputProcessorToChain(final InputProcessorChain p0, final XMLSecurityProperties p1, final SignatureType p2, final InboundSecurityToken p3) throws XMLSecurityException;
    
    protected InboundSecurityToken verifySignedInfo(final InputProcessorChain inputProcessorChain, final XMLSecurityProperties securityProperties, final SignatureType signatureType, final Deque<XMLSecEvent> eventDeque, int index) throws XMLSecurityException {
        final String c14NMethod = signatureType.getSignedInfo().getCanonicalizationMethod().getAlgorithm();
        Iterator<XMLSecEvent> iterator;
        if (c14NMethod != null && AbstractSignatureInputHandler.C14N_ALGORITHMS.contains(c14NMethod)) {
            iterator = eventDeque.descendingIterator();
            for (int i = 0; i < index; ++i) {
                iterator.next();
            }
        }
        else {
            iterator = this.reparseSignedInfo(inputProcessorChain, securityProperties, signatureType, eventDeque, index).descendingIterator();
            index = 0;
        }
        final SignatureVerifier signatureVerifier = this.newSignatureVerifier(inputProcessorChain, securityProperties, signatureType);
        try {
            while (iterator.hasNext()) {
                final XMLSecEvent xmlSecEvent = iterator.next();
                if (1 == xmlSecEvent.getEventType() && xmlSecEvent.asStartElement().getName().equals(XMLSecurityConstants.TAG_dsig_SignedInfo)) {
                    signatureVerifier.processEvent(xmlSecEvent);
                    break;
                }
            }
            while (iterator.hasNext()) {
                final XMLSecEvent xmlSecEvent = iterator.next();
                signatureVerifier.processEvent(xmlSecEvent);
                if (2 == xmlSecEvent.getEventType() && xmlSecEvent.asEndElement().getName().equals(XMLSecurityConstants.TAG_dsig_SignedInfo)) {
                    break;
                }
            }
        }
        catch (final XMLStreamException e) {
            throw new XMLSecurityException(e);
        }
        signatureVerifier.doFinal();
        return signatureVerifier.getInboundSecurityToken();
    }
    
    protected Deque<XMLSecEvent> reparseSignedInfo(final InputProcessorChain inputProcessorChain, final XMLSecurityProperties securityProperties, final SignatureType signatureType, final Deque<XMLSecEvent> eventDeque, final int index) throws XMLSecurityException {
        final Deque<XMLSecEvent> signedInfoDeque = new ArrayDeque<XMLSecEvent>();
        try {
            final UnsyncByteArrayOutputStream unsynchronizedByteArrayOutputStream = new UnsyncByteArrayOutputStream();
            Throwable x0 = null;
            try {
                final Transformer transformer = XMLSecurityUtils.getTransformer(null, unsynchronizedByteArrayOutputStream, null, signatureType.getSignedInfo().getCanonicalizationMethod().getAlgorithm(), XMLSecurityConstants.DIRECTION.IN);
                final Iterator<XMLSecEvent> iterator = eventDeque.descendingIterator();
                for (int i = 0; i < index; ++i) {
                    iterator.next();
                }
                while (iterator.hasNext()) {
                    final XMLSecEvent xmlSecEvent = iterator.next();
                    if (1 == xmlSecEvent.getEventType() && xmlSecEvent.asStartElement().getName().equals(XMLSecurityConstants.TAG_dsig_SignedInfo)) {
                        transformer.transform(xmlSecEvent);
                        break;
                    }
                }
                while (iterator.hasNext()) {
                    final XMLSecEvent xmlSecEvent = iterator.next();
                    transformer.transform(xmlSecEvent);
                    if (2 == xmlSecEvent.getEventType() && xmlSecEvent.asEndElement().getName().equals(XMLSecurityConstants.TAG_dsig_SignedInfo)) {
                        break;
                    }
                }
                transformer.doFinal();
                final InputStream is = new UnsyncByteArrayInputStream(unsynchronizedByteArrayOutputStream.toByteArray());
                Throwable x2 = null;
                try {
                    final XMLStreamReader xmlStreamReader = inputProcessorChain.getSecurityContext().get("XMLInputFactory").createXMLStreamReader(is);
                    while (xmlStreamReader.hasNext()) {
                        final XMLSecEvent xmlSecEvent2 = XMLSecEventFactory.allocate(xmlStreamReader, null);
                        signedInfoDeque.push(xmlSecEvent2);
                        xmlStreamReader.next();
                    }
                    final SignedInfoType signedInfoType = (SignedInfoType)this.parseStructure(signedInfoDeque, 0, securityProperties).getValue();
                    signatureType.setSignedInfo(signedInfoType);
                    return signedInfoDeque;
                }
                catch (final Throwable t) {
                    x2 = t;
                    throw t;
                }
                finally {
                    $closeResource(x2, is);
                }
            }
            catch (final Throwable t2) {
                x0 = t2;
                throw t2;
            }
            finally {
                $closeResource(x0, unsynchronizedByteArrayOutputStream);
            }
        }
        catch (final XMLStreamException | IOException e) {
            throw new XMLSecurityException(e);
        }
    }
    
    protected abstract SignatureVerifier newSignatureVerifier(final InputProcessorChain p0, final XMLSecurityProperties p1, final SignatureType p2) throws XMLSecurityException;
    
    private static /* synthetic */ void $closeResource(final Throwable x0, final AutoCloseable x1) {
        if (x0 != null) {
            try {
                x1.close();
            }
            catch (final Throwable exception) {
                x0.addSuppressed(exception);
            }
        }
        else {
            x1.close();
        }
    }
    
    static {
        LOG = LoggerFactory.getLogger((Class)AbstractSignatureInputHandler.class);
        final Set<String> algorithms = new HashSet<String>();
        algorithms.add("http://www.w3.org/TR/2001/REC-xml-c14n-20010315");
        algorithms.add("http://www.w3.org/TR/2001/REC-xml-c14n-20010315#WithComments");
        algorithms.add("http://www.w3.org/2001/10/xml-exc-c14n#");
        algorithms.add("http://www.w3.org/2001/10/xml-exc-c14n#WithComments");
        algorithms.add("http://www.w3.org/2006/12/xml-c14n11");
        algorithms.add("http://www.w3.org/2006/12/xml-c14n11#WithComments");
        C14N_ALGORITHMS = Collections.unmodifiableSet((Set<? extends String>)algorithms);
    }
    
    public abstract class SignatureVerifier
    {
        private final SignatureType signatureType;
        private final InboundSecurityToken inboundSecurityToken;
        private SignerOutputStream signerOutputStream;
        private OutputStream bufferedSignerOutputStream;
        private Transformer transformer;
        
        public SignatureVerifier(final SignatureType signatureType, final InboundSecurityContext inboundSecurityContext, final XMLSecurityProperties securityProperties) throws XMLSecurityException {
            this.signatureType = signatureType;
            final InboundSecurityToken inboundSecurityToken = this.retrieveSecurityToken(signatureType, securityProperties, inboundSecurityContext);
            this.createSignatureAlgorithm(this.inboundSecurityToken = inboundSecurityToken, signatureType);
        }
        
        protected abstract InboundSecurityToken retrieveSecurityToken(final SignatureType p0, final XMLSecurityProperties p1, final InboundSecurityContext p2) throws XMLSecurityException;
        
        public InboundSecurityToken getInboundSecurityToken() {
            return this.inboundSecurityToken;
        }
        
        protected void createSignatureAlgorithm(final InboundSecurityToken inboundSecurityToken, final SignatureType signatureType) throws XMLSecurityException {
            final String algorithmURI = signatureType.getSignedInfo().getSignatureMethod().getAlgorithm();
            Key verifyKey;
            if (inboundSecurityToken.isAsymmetric()) {
                verifyKey = inboundSecurityToken.getPublicKey(algorithmURI, XMLSecurityConstants.Asym_Sig, signatureType.getId());
            }
            else {
                verifyKey = inboundSecurityToken.getSecretKey(algorithmURI, XMLSecurityConstants.Sym_Sig, signatureType.getId());
                if (verifyKey != null) {
                    verifyKey = XMLSecurityUtils.prepareSecretKey(algorithmURI, verifyKey.getEncoded());
                }
            }
            if (verifyKey == null) {
                throw new XMLSecurityException("KeyInfo.nokey", new Object[] { "the inbound security token" });
            }
            try {
                final SignatureAlgorithm signatureAlgorithm = SignatureAlgorithmFactory.getInstance().getSignatureAlgorithm(algorithmURI);
                if ("http://www.w3.org/2007/05/xmldsig-more#rsa-pss".equals(algorithmURI)) {
                    final PSSParameterSpec spec = this.rsaPSSParameterSpec(signatureType);
                    signatureAlgorithm.engineSetParameter(spec);
                }
                signatureAlgorithm.engineInitVerify(verifyKey);
                this.signerOutputStream = new SignerOutputStream(signatureAlgorithm);
                this.bufferedSignerOutputStream = new UnsyncBufferedOutputStream(this.signerOutputStream);
                final CanonicalizationMethodType canonicalizationMethodType = signatureType.getSignedInfo().getCanonicalizationMethod();
                final InclusiveNamespaces inclusiveNamespacesType = XMLSecurityUtils.getQNameType(canonicalizationMethodType.getContent(), XMLSecurityConstants.TAG_c14nExcl_InclusiveNamespaces);
                Map<String, Object> transformerProperties = null;
                if (inclusiveNamespacesType != null) {
                    transformerProperties = new HashMap<String, Object>();
                    transformerProperties.put("inclusiveNamespacePrefixList", inclusiveNamespacesType.getPrefixList());
                }
                this.transformer = XMLSecurityUtils.getTransformer(null, this.bufferedSignerOutputStream, transformerProperties, canonicalizationMethodType.getAlgorithm(), XMLSecurityConstants.DIRECTION.IN);
            }
            catch (final NoSuchAlgorithmException | NoSuchProviderException e) {
                throw new XMLSecurityException(e);
            }
            if (verifyKey instanceof Destroyable) {
                try {
                    ((Destroyable)verifyKey).destroy();
                }
                catch (final DestroyFailedException e2) {
                    AbstractSignatureInputHandler.LOG.debug("Error destroying key: {}", (Object)e2.getMessage());
                }
            }
        }
        
        private PSSParameterSpec rsaPSSParameterSpec(final SignatureType signatureType) throws XMLSecurityException {
            final SignatureMethodType signatureMethod = signatureType.getSignedInfo().getSignatureMethod();
            RSAPSSParams rsapssParams = null;
            for (final Object o : signatureMethod.getContent()) {
                if (o instanceof RSAPSSParams) {
                    rsapssParams = (RSAPSSParams)o;
                    break;
                }
            }
            if (rsapssParams == null) {
                throw new XMLSecurityException("algorithms.MissingRSAPSSParams");
            }
            final String digestMethod = (rsapssParams.getDigestMethod() == null) ? SignatureBaseRSA.SignatureRSASSAPSS.DigestAlgorithm.SHA256.getXmlDigestAlgorithm() : rsapssParams.getDigestMethod().getAlgorithm();
            final String maskGenerationDigestMethod = (rsapssParams.getMaskGenerationFunction() == null) ? SignatureBaseRSA.SignatureRSASSAPSS.DigestAlgorithm.SHA256.getXmlDigestAlgorithm() : rsapssParams.getMaskGenerationFunction().getDigestMethod().getAlgorithm();
            final SignatureBaseRSA.SignatureRSASSAPSS.DigestAlgorithm digestAlgorithm = SignatureBaseRSA.SignatureRSASSAPSS.DigestAlgorithm.fromXmlDigestAlgorithm(digestMethod);
            final int saltLength = (rsapssParams.getSaltLength() == null) ? digestAlgorithm.getSaltLength() : rsapssParams.getSaltLength();
            final int trailerField = (rsapssParams.getTrailerField() == null) ? 1 : rsapssParams.getTrailerField();
            final String maskDigestAlgorithm = SignatureBaseRSA.SignatureRSASSAPSS.DigestAlgorithm.fromXmlDigestAlgorithm(maskGenerationDigestMethod).getDigestAlgorithm();
            return new PSSParameterSpec(digestAlgorithm.getDigestAlgorithm(), "MGF1", new MGF1ParameterSpec(maskDigestAlgorithm), saltLength, trailerField);
        }
        
        protected void processEvent(final XMLSecEvent xmlSecEvent) throws XMLStreamException {
            this.transformer.transform(xmlSecEvent);
        }
        
        protected void doFinal() throws XMLSecurityException {
            try {
                this.transformer.doFinal();
                this.bufferedSignerOutputStream.close();
            }
            catch (final IOException | XMLStreamException e) {
                throw new XMLSecurityException(e);
            }
            if (!this.signerOutputStream.verify(this.signatureType.getSignatureValue().getValue())) {
                throw new XMLSecurityException("errorMessages.InvalidSignatureValueException");
            }
        }
    }
}
