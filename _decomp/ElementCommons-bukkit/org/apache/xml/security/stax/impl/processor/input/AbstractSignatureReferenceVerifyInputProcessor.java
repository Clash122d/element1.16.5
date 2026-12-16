// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.impl.processor.input;

import org.apache.xml.security.stax.ext.stax.XMLSecEndElement;
import org.apache.xml.security.stax.config.ConfigurationProperties;
import org.slf4j.LoggerFactory;
import org.apache.xml.security.utils.XMLUtils;
import java.util.Map;
import java.util.HashMap;
import org.apache.xml.security.binding.excc14n.InclusiveNamespaces;
import org.apache.xml.security.binding.xmldsig.TransformType;
import org.apache.xml.security.stax.impl.transformer.canonicalizer.Canonicalizer20010315_OmitCommentsTransformer;
import java.security.NoSuchProviderException;
import java.security.NoSuchAlgorithmException;
import java.security.MessageDigest;
import org.apache.xml.security.stax.securityEvent.SecurityEvent;
import org.apache.xml.security.stax.ext.XMLSecurityConstants;
import org.apache.xml.security.stax.securityEvent.AlgorithmSuiteSecurityEvent;
import org.apache.xml.security.algorithms.JCEMapper;
import org.apache.xml.security.stax.ext.InboundSecurityContext;
import org.apache.xml.security.stax.ext.Transformer;
import org.apache.xml.security.stax.impl.util.DigestOutputStream;
import java.io.IOException;
import org.apache.xml.security.stax.ext.XMLSecurityUtils;
import java.io.OutputStream;
import org.apache.xml.security.utils.UnsyncBufferedOutputStream;
import java.io.BufferedInputStream;
import java.io.InputStream;
import java.lang.reflect.Method;
import java.lang.reflect.InvocationTargetException;
import java.util.Collections;
import javax.xml.namespace.QName;
import org.apache.xml.security.stax.ext.stax.XMLSecStartElement;
import org.apache.xml.security.stax.ext.InputProcessor;
import javax.xml.stream.XMLStreamException;
import org.apache.xml.security.stax.ext.stax.XMLSecEvent;
import java.util.Iterator;
import org.apache.xml.security.stax.config.ResourceResolverMapper;
import org.apache.xml.security.stax.impl.util.IDGenerator;
import java.util.ArrayList;
import org.apache.xml.security.exceptions.XMLSecurityException;
import org.apache.xml.security.stax.ext.XMLSecurityProperties;
import org.apache.xml.security.stax.ext.InputProcessorChain;
import org.apache.xml.security.binding.xmldsig.ReferenceType;
import org.apache.xml.security.stax.ext.ResourceResolver;
import org.apache.xml.security.stax.impl.util.KeyValue;
import java.util.List;
import org.apache.xml.security.stax.securityToken.InboundSecurityToken;
import org.apache.xml.security.binding.xmldsig.SignatureType;
import org.slf4j.Logger;
import org.apache.xml.security.stax.ext.AbstractInputProcessor;

public abstract class AbstractSignatureReferenceVerifyInputProcessor extends AbstractInputProcessor
{
    private static final transient Logger LOG;
    protected static final Integer maximumAllowedReferencesPerManifest;
    protected static final Integer maximumAllowedTransformsPerReference;
    protected static final Boolean doNotThrowExceptionForManifests;
    protected static final Boolean allowNotSameDocumentReferences;
    private final SignatureType signatureType;
    private final InboundSecurityToken inboundSecurityToken;
    private final List<KeyValue<ResourceResolver, ReferenceType>> sameDocumentReferences;
    private final List<KeyValue<ResourceResolver, ReferenceType>> externalReferences;
    private final List<ReferenceType> processedReferences;
    
    public AbstractSignatureReferenceVerifyInputProcessor(final InputProcessorChain inputProcessorChain, final SignatureType signatureType, final InboundSecurityToken inboundSecurityToken, final XMLSecurityProperties securityProperties) throws XMLSecurityException {
        super(securityProperties);
        this.signatureType = signatureType;
        this.inboundSecurityToken = inboundSecurityToken;
        final List<ReferenceType> referencesTypeList = signatureType.getSignedInfo().getReference();
        if (referencesTypeList.size() > AbstractSignatureReferenceVerifyInputProcessor.maximumAllowedReferencesPerManifest) {
            throw new XMLSecurityException("secureProcessing.MaximumAllowedReferencesPerManifest", new Object[] { referencesTypeList.size(), AbstractSignatureReferenceVerifyInputProcessor.maximumAllowedReferencesPerManifest });
        }
        this.sameDocumentReferences = new ArrayList<KeyValue<ResourceResolver, ReferenceType>>(referencesTypeList.size());
        this.externalReferences = new ArrayList<KeyValue<ResourceResolver, ReferenceType>>(referencesTypeList.size());
        this.processedReferences = new ArrayList<ReferenceType>(referencesTypeList.size());
        for (final ReferenceType referenceType : referencesTypeList) {
            if (!AbstractSignatureReferenceVerifyInputProcessor.doNotThrowExceptionForManifests && "http://www.w3.org/2000/09/xmldsig#Manifest".equals(referenceType.getType())) {
                throw new XMLSecurityException("secureProcessing.DoNotThrowExceptionForManifests");
            }
            if (referenceType.getURI() == null) {
                throw new XMLSecurityException("stax.emptyReferenceURI");
            }
            if (referenceType.getId() == null) {
                referenceType.setId(IDGenerator.generateID(null));
            }
            final ResourceResolver resourceResolver = ResourceResolverMapper.getResourceResolver(referenceType.getURI(), inputProcessorChain.getDocumentContext().getBaseURI());
            if (resourceResolver.isSameDocumentReference()) {
                this.sameDocumentReferences.add(new KeyValue<ResourceResolver, ReferenceType>(resourceResolver, referenceType));
            }
            else {
                if (!AbstractSignatureReferenceVerifyInputProcessor.allowNotSameDocumentReferences) {
                    throw new XMLSecurityException("secureProcessing.AllowNotSameDocumentReferences");
                }
                this.externalReferences.add(new KeyValue<ResourceResolver, ReferenceType>(resourceResolver, referenceType));
            }
        }
    }
    
    public SignatureType getSignatureType() {
        return this.signatureType;
    }
    
    public List<ReferenceType> getProcessedReferences() {
        return this.processedReferences;
    }
    
    public InboundSecurityToken getInboundSecurityToken() {
        return this.inboundSecurityToken;
    }
    
    @Override
    public XMLSecEvent processHeaderEvent(final InputProcessorChain inputProcessorChain) throws XMLStreamException, XMLSecurityException {
        return inputProcessorChain.processHeaderEvent();
    }
    
    @Override
    public XMLSecEvent processEvent(final InputProcessorChain inputProcessorChain) throws XMLStreamException, XMLSecurityException {
        final XMLSecEvent xmlSecEvent = inputProcessorChain.processEvent();
        if (1 == xmlSecEvent.getEventType()) {
            final XMLSecStartElement xmlSecStartElement = xmlSecEvent.asStartElement();
            final List<ReferenceType> referenceTypes = this.resolvesResource(xmlSecStartElement);
            if (!referenceTypes.isEmpty()) {
                for (int i = 0; i < referenceTypes.size(); ++i) {
                    final ReferenceType referenceType = referenceTypes.get(i);
                    if (this.processedReferences.contains(referenceType)) {
                        throw new XMLSecurityException("signature.Verification.MultipleIDs", new Object[] { referenceType.getURI() });
                    }
                    final InternalSignatureReferenceVerifier internalSignatureReferenceVerifier = this.getSignatureReferenceVerifier(this.getSecurityProperties(), inputProcessorChain, referenceType, xmlSecStartElement);
                    if (!internalSignatureReferenceVerifier.isFinished()) {
                        internalSignatureReferenceVerifier.processEvent(xmlSecEvent, inputProcessorChain);
                        inputProcessorChain.addProcessor(internalSignatureReferenceVerifier);
                    }
                    this.processedReferences.add(referenceType);
                    inputProcessorChain.getDocumentContext().setIsInSignedContent(inputProcessorChain.getProcessors().indexOf(internalSignatureReferenceVerifier), internalSignatureReferenceVerifier);
                    this.processElementPath(internalSignatureReferenceVerifier.getStartElementPath(), inputProcessorChain, internalSignatureReferenceVerifier.getStartElement(), referenceType);
                }
            }
        }
        return xmlSecEvent;
    }
    
    protected abstract void processElementPath(final List<QName> p0, final InputProcessorChain p1, final XMLSecEvent p2, final ReferenceType p3) throws XMLSecurityException;
    
    protected List<ReferenceType> resolvesResource(final XMLSecStartElement xmlSecStartElement) {
        List<ReferenceType> referenceTypes = Collections.emptyList();
        for (int i = 0; i < this.sameDocumentReferences.size(); ++i) {
            final KeyValue<ResourceResolver, ReferenceType> keyValue = this.sameDocumentReferences.get(i);
            final ResourceResolver resolver = keyValue.getKey();
            boolean resourceMatches = false;
            try {
                final Method m = resolver.getClass().getMethod("matches", XMLSecStartElement.class, QName.class);
                if (m != null && (boolean)m.invoke(resolver, xmlSecStartElement, this.getSecurityProperties().getIdAttributeNS())) {
                    if (referenceTypes == Collections.emptyList()) {
                        referenceTypes = new ArrayList<ReferenceType>();
                    }
                    referenceTypes.add(keyValue.getValue());
                    resourceMatches = true;
                }
            }
            catch (final NoSuchMethodException ex) {}
            catch (final InvocationTargetException ex2) {}
            catch (final IllegalAccessException ex3) {}
            if (!resourceMatches && keyValue.getKey().matches(xmlSecStartElement)) {
                if (referenceTypes == Collections.emptyList()) {
                    referenceTypes = new ArrayList<ReferenceType>();
                }
                referenceTypes.add(keyValue.getValue());
            }
        }
        return referenceTypes;
    }
    
    @Override
    public void doFinal(final InputProcessorChain inputProcessorChain) throws XMLStreamException, XMLSecurityException {
        inputProcessorChain.doFinal();
        for (int i = 0; i < this.sameDocumentReferences.size(); ++i) {
            final KeyValue<ResourceResolver, ReferenceType> keyValue = this.sameDocumentReferences.get(i);
            if (!this.processedReferences.contains(keyValue.getValue())) {
                throw new XMLSecurityException("stax.signature.unprocessedReferences");
            }
        }
        if (!this.externalReferences.isEmpty()) {
            for (int i = 0; i < this.externalReferences.size(); ++i) {
                final KeyValue<ResourceResolver, ReferenceType> keyValue = this.externalReferences.get(i);
                this.verifyExternalReference(inputProcessorChain, keyValue.getKey().getInputStreamFromExternalReference(), keyValue.getValue());
                this.processedReferences.add(keyValue.getValue());
            }
            for (int i = 0; i < this.externalReferences.size(); ++i) {
                final KeyValue<ResourceResolver, ReferenceType> keyValue = this.externalReferences.get(i);
                if (!this.processedReferences.contains(keyValue.getValue())) {
                    throw new XMLSecurityException("stax.signature.unprocessedReferences");
                }
            }
        }
    }
    
    protected InternalSignatureReferenceVerifier getSignatureReferenceVerifier(final XMLSecurityProperties securityProperties, final InputProcessorChain inputProcessorChain, final ReferenceType referenceType, final XMLSecStartElement startElement) throws XMLSecurityException {
        return new InternalSignatureReferenceVerifier(securityProperties, inputProcessorChain, referenceType, startElement);
    }
    
    protected void verifyExternalReference(final InputProcessorChain inputProcessorChain, final InputStream inputStream, final ReferenceType referenceType) throws XMLSecurityException, XMLStreamException {
        try {
            final BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
            Throwable x0 = null;
            try {
                final DigestOutputStream digestOutputStream = this.createMessageDigestOutputStream(referenceType, inputProcessorChain.getSecurityContext());
                Throwable x2 = null;
                try {
                    final UnsyncBufferedOutputStream bufferedDigestOutputStream = new UnsyncBufferedOutputStream(digestOutputStream);
                    Throwable x3 = null;
                    try {
                        if (referenceType.getTransforms() != null) {
                            final Transformer transformer = this.buildTransformerChain(referenceType, bufferedDigestOutputStream, inputProcessorChain, null);
                            transformer.transform(bufferedInputStream);
                            bufferedDigestOutputStream.close();
                        }
                        else {
                            XMLSecurityUtils.copy(bufferedInputStream, bufferedDigestOutputStream);
                            bufferedDigestOutputStream.close();
                        }
                        this.compareDigest(digestOutputStream.getDigestValue(), referenceType);
                    }
                    catch (final Throwable t) {
                        x3 = t;
                        throw t;
                    }
                    finally {
                        $closeResource(x3, bufferedDigestOutputStream);
                    }
                }
                catch (final Throwable t2) {
                    x2 = t2;
                    throw t2;
                }
                finally {
                    if (digestOutputStream != null) {
                        $closeResource(x2, digestOutputStream);
                    }
                }
            }
            catch (final Throwable t3) {
                x0 = t3;
                throw t3;
            }
            finally {
                $closeResource(x0, bufferedInputStream);
            }
        }
        catch (final IOException e) {
            throw new XMLSecurityException(e);
        }
    }
    
    protected DigestOutputStream createMessageDigestOutputStream(final ReferenceType referenceType, final InboundSecurityContext inboundSecurityContext) throws XMLSecurityException {
        final String digestMethodAlgorithm = referenceType.getDigestMethod().getAlgorithm();
        final String jceName = JCEMapper.translateURItoJCEID(digestMethodAlgorithm);
        final String jceProvider = JCEMapper.getJCEProviderFromURI(digestMethodAlgorithm);
        if (jceName == null) {
            throw new XMLSecurityException("algorithms.NoSuchMap", new Object[] { digestMethodAlgorithm });
        }
        final AlgorithmSuiteSecurityEvent algorithmSuiteSecurityEvent = new AlgorithmSuiteSecurityEvent();
        algorithmSuiteSecurityEvent.setAlgorithmURI(digestMethodAlgorithm);
        algorithmSuiteSecurityEvent.setAlgorithmUsage(XMLSecurityConstants.SigDig);
        algorithmSuiteSecurityEvent.setCorrelationID(referenceType.getId());
        inboundSecurityContext.registerSecurityEvent(algorithmSuiteSecurityEvent);
        MessageDigest messageDigest;
        try {
            if (jceProvider != null) {
                messageDigest = MessageDigest.getInstance(jceName, jceProvider);
            }
            else {
                messageDigest = MessageDigest.getInstance(jceName);
            }
        }
        catch (final NoSuchAlgorithmException e) {
            throw new XMLSecurityException(e);
        }
        catch (final NoSuchProviderException e2) {
            throw new XMLSecurityException(e2);
        }
        return new DigestOutputStream(messageDigest);
    }
    
    protected Transformer buildTransformerChain(final ReferenceType referenceType, final OutputStream outputStream, final InputProcessorChain inputProcessorChain, final InternalSignatureReferenceVerifier internalSignatureReferenceVerifier) throws XMLSecurityException {
        if (referenceType.getTransforms() == null || referenceType.getTransforms().getTransform().isEmpty()) {
            final AlgorithmSuiteSecurityEvent algorithmSuiteSecurityEvent = new AlgorithmSuiteSecurityEvent();
            algorithmSuiteSecurityEvent.setAlgorithmURI("http://www.w3.org/TR/2001/REC-xml-c14n-20010315");
            algorithmSuiteSecurityEvent.setAlgorithmUsage(XMLSecurityConstants.SigTransform);
            algorithmSuiteSecurityEvent.setCorrelationID(referenceType.getId());
            inputProcessorChain.getSecurityContext().registerSecurityEvent(algorithmSuiteSecurityEvent);
            final Transformer transformer = new Canonicalizer20010315_OmitCommentsTransformer();
            transformer.setOutputStream(outputStream);
            return transformer;
        }
        final List<TransformType> transformTypeList = referenceType.getTransforms().getTransform();
        if (transformTypeList.size() == 1 && "http://www.w3.org/2000/09/xmldsig#enveloped-signature".equals(transformTypeList.get(0).getAlgorithm())) {
            final TransformType transformType = new TransformType();
            transformType.setAlgorithm("http://www.w3.org/TR/2001/REC-xml-c14n-20010315");
            transformTypeList.add(transformType);
        }
        if (transformTypeList.size() > AbstractSignatureReferenceVerifyInputProcessor.maximumAllowedTransformsPerReference) {
            throw new XMLSecurityException("secureProcessing.MaximumAllowedTransformsPerReference", new Object[] { transformTypeList.size(), AbstractSignatureReferenceVerifyInputProcessor.maximumAllowedTransformsPerReference });
        }
        Transformer parentTransformer = null;
        for (int i = transformTypeList.size() - 1; i >= 0; --i) {
            final TransformType transformType2 = transformTypeList.get(i);
            final String algorithm = transformType2.getAlgorithm();
            final AlgorithmSuiteSecurityEvent algorithmSuiteSecurityEvent2 = new AlgorithmSuiteSecurityEvent();
            algorithmSuiteSecurityEvent2.setAlgorithmURI(algorithm);
            algorithmSuiteSecurityEvent2.setAlgorithmUsage(XMLSecurityConstants.SigTransform);
            algorithmSuiteSecurityEvent2.setCorrelationID(referenceType.getId());
            inputProcessorChain.getSecurityContext().registerSecurityEvent(algorithmSuiteSecurityEvent2);
            final InclusiveNamespaces inclusiveNamespacesType = XMLSecurityUtils.getQNameType(transformType2.getContent(), XMLSecurityConstants.TAG_c14nExcl_InclusiveNamespaces);
            Map<String, Object> transformerProperties = null;
            if (inclusiveNamespacesType != null) {
                transformerProperties = new HashMap<String, Object>();
                transformerProperties.put("inclusiveNamespacePrefixList", inclusiveNamespacesType.getPrefixList());
            }
            if (parentTransformer != null) {
                parentTransformer = XMLSecurityUtils.getTransformer(parentTransformer, null, transformerProperties, algorithm, XMLSecurityConstants.DIRECTION.IN);
            }
            else {
                parentTransformer = XMLSecurityUtils.getTransformer(null, outputStream, transformerProperties, algorithm, XMLSecurityConstants.DIRECTION.IN);
            }
        }
        return parentTransformer;
    }
    
    protected void compareDigest(final byte[] calculatedDigest, final ReferenceType referenceType) throws XMLSecurityException {
        if (AbstractSignatureReferenceVerifyInputProcessor.LOG.isDebugEnabled()) {
            AbstractSignatureReferenceVerifyInputProcessor.LOG.debug("Calculated Digest: {}", (Object)XMLUtils.encodeToString(calculatedDigest));
            AbstractSignatureReferenceVerifyInputProcessor.LOG.debug("Stored Digest: {}", (Object)XMLUtils.encodeToString(referenceType.getDigestValue()));
        }
        if (!MessageDigest.isEqual(referenceType.getDigestValue(), calculatedDigest)) {
            throw new XMLSecurityException("signature.Verification.InvalidDigestOrReference", new Object[] { referenceType.getURI() });
        }
    }
    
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
        LOG = LoggerFactory.getLogger((Class)AbstractSignatureReferenceVerifyInputProcessor.class);
        maximumAllowedReferencesPerManifest = Integer.valueOf(ConfigurationProperties.getProperty("MaximumAllowedReferencesPerManifest"));
        maximumAllowedTransformsPerReference = Integer.valueOf(ConfigurationProperties.getProperty("MaximumAllowedTransformsPerReference"));
        doNotThrowExceptionForManifests = Boolean.valueOf(ConfigurationProperties.getProperty("DoNotThrowExceptionForManifests"));
        allowNotSameDocumentReferences = Boolean.valueOf(ConfigurationProperties.getProperty("AllowNotSameDocumentReferences"));
    }
    
    public class InternalSignatureReferenceVerifier extends AbstractInputProcessor
    {
        private ReferenceType referenceType;
        private Transformer transformer;
        private DigestOutputStream digestOutputStream;
        private OutputStream bufferedDigestOutputStream;
        private List<QName> startElementPath;
        private XMLSecStartElement startElement;
        private int elementCounter;
        private boolean finished;
        
        public InternalSignatureReferenceVerifier(final XMLSecurityProperties securityProperties, final InputProcessorChain inputProcessorChain, final ReferenceType referenceType, final XMLSecStartElement startElement) throws XMLSecurityException {
            super(securityProperties);
            this.finished = false;
            this.setStartElement(startElement);
            this.setReferenceType(referenceType);
            this.digestOutputStream = AbstractSignatureReferenceVerifyInputProcessor.this.createMessageDigestOutputStream(referenceType, inputProcessorChain.getSecurityContext());
            this.bufferedDigestOutputStream = new UnsyncBufferedOutputStream(this.getDigestOutputStream());
            this.transformer = this.buildTransformerChain(referenceType, this.bufferedDigestOutputStream, inputProcessorChain);
        }
        
        public Transformer buildTransformerChain(final ReferenceType referenceType, final OutputStream outputStream, final InputProcessorChain inputProcessorChain) throws XMLSecurityException {
            return AbstractSignatureReferenceVerifyInputProcessor.this.buildTransformerChain(referenceType, outputStream, inputProcessorChain, this);
        }
        
        @Override
        public XMLSecEvent processHeaderEvent(final InputProcessorChain inputProcessorChain) throws XMLStreamException, XMLSecurityException {
            return inputProcessorChain.processHeaderEvent();
        }
        
        @Override
        public XMLSecEvent processEvent(final InputProcessorChain inputProcessorChain) throws XMLStreamException, XMLSecurityException {
            final XMLSecEvent xmlSecEvent = inputProcessorChain.processEvent();
            this.processEvent(xmlSecEvent, inputProcessorChain);
            return xmlSecEvent;
        }
        
        public void processEvent(final XMLSecEvent xmlSecEvent, final InputProcessorChain inputProcessorChain) throws XMLStreamException, XMLSecurityException {
            this.getTransformer().transform(xmlSecEvent);
            if (1 == xmlSecEvent.getEventType()) {
                ++this.elementCounter;
            }
            else if (2 == xmlSecEvent.getEventType()) {
                final XMLSecEndElement xmlSecEndElement = xmlSecEvent.asEndElement();
                --this.elementCounter;
                if (this.elementCounter == 0 && xmlSecEndElement.getName().equals(this.startElement.getName())) {
                    this.getTransformer().doFinal();
                    try {
                        this.getBufferedDigestOutputStream().close();
                    }
                    catch (final IOException e) {
                        throw new XMLSecurityException(e);
                    }
                    AbstractSignatureReferenceVerifyInputProcessor.this.compareDigest(this.getDigestOutputStream().getDigestValue(), this.getReferenceType());
                    inputProcessorChain.removeProcessor(this);
                    inputProcessorChain.getDocumentContext().unsetIsInSignedContent(this);
                    this.setFinished(true);
                }
            }
        }
        
        public boolean isFinished() {
            return this.finished;
        }
        
        public void setFinished(final boolean finished) {
            this.finished = finished;
        }
        
        public ReferenceType getReferenceType() {
            return this.referenceType;
        }
        
        public void setReferenceType(final ReferenceType referenceType) {
            this.referenceType = referenceType;
        }
        
        public Transformer getTransformer() {
            return this.transformer;
        }
        
        public void setTransformer(final Transformer transformer) {
            this.transformer = transformer;
        }
        
        public DigestOutputStream getDigestOutputStream() {
            return this.digestOutputStream;
        }
        
        public void setDigestOutputStream(final DigestOutputStream digestOutputStream) {
            this.digestOutputStream = digestOutputStream;
        }
        
        public OutputStream getBufferedDigestOutputStream() {
            return this.bufferedDigestOutputStream;
        }
        
        public void setBufferedDigestOutputStream(final OutputStream bufferedDigestOutputStream) {
            this.bufferedDigestOutputStream = bufferedDigestOutputStream;
        }
        
        public XMLSecStartElement getStartElement() {
            return this.startElement;
        }
        
        public void setStartElement(final XMLSecStartElement startElement) {
            this.startElementPath = startElement.getElementPath();
            this.startElement = startElement;
        }
        
        public List<QName> getStartElementPath() {
            return this.startElementPath;
        }
    }
}
