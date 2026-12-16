// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.impl.processor.output;

import org.apache.xml.security.stax.ext.OutputProcessor;
import org.apache.xml.security.utils.UnsyncBufferedOutputStream;
import org.slf4j.LoggerFactory;
import java.util.Set;
import org.apache.xml.security.stax.ext.XMLSecurityConstants;
import java.util.HashMap;
import java.util.Collection;
import org.apache.xml.security.stax.impl.transformer.TransformIdentity;
import java.security.GeneralSecurityException;
import java.security.NoSuchProviderException;
import java.security.NoSuchAlgorithmException;
import java.security.MessageDigest;
import org.apache.xml.security.algorithms.JCEMapper;
import org.apache.xml.security.stax.ext.Transformer;
import java.io.InputStream;
import org.apache.xml.security.stax.impl.util.DigestOutputStream;
import org.apache.xml.security.stax.ext.ResourceResolver;
import org.apache.xml.security.utils.XMLUtils;
import java.io.IOException;
import org.apache.xml.security.stax.ext.XMLSecurityUtils;
import org.apache.xml.security.stax.ext.stax.XMLSecStartElement;
import java.io.OutputStream;
import org.apache.xml.security.stax.config.ResourceResolverMapper;
import java.util.Iterator;
import org.apache.xml.security.stax.ext.SecurePart;
import java.util.Map;
import javax.xml.stream.XMLStreamException;
import org.apache.xml.security.stax.ext.OutputProcessorChain;
import org.apache.xml.security.stax.ext.stax.XMLSecEvent;
import org.apache.xml.security.exceptions.XMLSecurityException;
import java.util.ArrayList;
import org.apache.xml.security.stax.impl.SignaturePartDef;
import java.util.List;
import org.slf4j.Logger;
import org.apache.xml.security.stax.ext.AbstractOutputProcessor;

public abstract class AbstractSignatureOutputProcessor extends AbstractOutputProcessor
{
    private static final transient Logger LOG;
    private final List<SignaturePartDef> signaturePartDefList;
    private InternalSignatureOutputProcessor activeInternalSignatureOutputProcessor;
    
    public AbstractSignatureOutputProcessor() throws XMLSecurityException {
        this.signaturePartDefList = new ArrayList<SignaturePartDef>();
    }
    
    public List<SignaturePartDef> getSignaturePartDefList() {
        return this.signaturePartDefList;
    }
    
    @Override
    public abstract void processEvent(final XMLSecEvent p0, final OutputProcessorChain p1) throws XMLStreamException, XMLSecurityException;
    
    @Override
    public void doFinal(final OutputProcessorChain outputProcessorChain) throws XMLStreamException, XMLSecurityException {
        this.doFinalInternal(outputProcessorChain);
        super.doFinal(outputProcessorChain);
    }
    
    protected void doFinalInternal(final OutputProcessorChain outputProcessorChain) throws XMLSecurityException, XMLStreamException {
        final Map<Object, SecurePart> dynamicSecureParts = outputProcessorChain.getSecurityContext().getAsMap("signatureParts");
        if (dynamicSecureParts != null) {
            for (final Map.Entry<Object, SecurePart> securePartEntry : dynamicSecureParts.entrySet()) {
                final SecurePart securePart = securePartEntry.getValue();
                if (securePart.getExternalReference() != null) {
                    this.digestExternalReference(outputProcessorChain, securePart);
                }
            }
        }
        this.verifySignatureParts(outputProcessorChain);
    }
    
    protected void digestExternalReference(final OutputProcessorChain outputProcessorChain, final SecurePart securePart) throws XMLSecurityException, XMLStreamException {
        final String externalReference = securePart.getExternalReference();
        final ResourceResolver resourceResolver = ResourceResolverMapper.getResourceResolver(externalReference, outputProcessorChain.getDocumentContext().getBaseURI());
        String digestAlgo = securePart.getDigestMethod();
        if (digestAlgo == null) {
            digestAlgo = this.getSecurityProperties().getSignatureDigestAlgorithm();
        }
        final DigestOutputStream digestOutputStream = this.createMessageDigestOutputStream(digestAlgo);
        final InputStream inputStream = resourceResolver.getInputStreamFromExternalReference();
        final SignaturePartDef signaturePartDef = new SignaturePartDef();
        signaturePartDef.setSecurePart(securePart);
        signaturePartDef.setSigRefId(externalReference);
        signaturePartDef.setExternalResource(true);
        signaturePartDef.setTransforms(securePart.getTransforms());
        signaturePartDef.setDigestAlgo(digestAlgo);
        try {
            if (securePart.getTransforms() != null) {
                signaturePartDef.setExcludeVisibleC14Nprefixes(true);
                final Transformer transformer = this.buildTransformerChain(digestOutputStream, signaturePartDef, null);
                transformer.transform(inputStream);
                transformer.doFinal();
            }
            else {
                XMLSecurityUtils.copy(inputStream, digestOutputStream);
            }
            digestOutputStream.close();
        }
        catch (final IOException e) {
            throw new XMLSecurityException(e);
        }
        final String calculatedDigest = XMLUtils.encodeToString(digestOutputStream.getDigestValue());
        AbstractSignatureOutputProcessor.LOG.debug("Calculated Digest: {}", (Object)calculatedDigest);
        signaturePartDef.setDigestValue(calculatedDigest);
        this.getSignaturePartDefList().add(signaturePartDef);
    }
    
    protected void verifySignatureParts(final OutputProcessorChain outputProcessorChain) throws XMLSecurityException {
        final List<SignaturePartDef> signaturePartDefs = this.getSignaturePartDefList();
        final Map<Object, SecurePart> dynamicSecureParts = outputProcessorChain.getSecurityContext().getAsMap("signatureParts");
        if (dynamicSecureParts != null) {
        Label_0036:
            for (final Map.Entry<Object, SecurePart> securePartEntry : dynamicSecureParts.entrySet()) {
                final SecurePart securePart = securePartEntry.getValue();
                if (securePart.isRequired()) {
                    for (int i = 0; i < signaturePartDefs.size(); ++i) {
                        final SignaturePartDef signaturePartDef = signaturePartDefs.get(i);
                        if (signaturePartDef.getSecurePart() == securePart) {
                            continue Label_0036;
                        }
                    }
                    throw new XMLSecurityException("stax.signature.securePartNotFound", new Object[] { securePart.getName() });
                }
            }
        }
    }
    
    protected InternalSignatureOutputProcessor getActiveInternalSignatureOutputProcessor() {
        return this.activeInternalSignatureOutputProcessor;
    }
    
    protected void setActiveInternalSignatureOutputProcessor(final InternalSignatureOutputProcessor activeInternalSignatureOutputProcessor) {
        this.activeInternalSignatureOutputProcessor = activeInternalSignatureOutputProcessor;
    }
    
    protected DigestOutputStream createMessageDigestOutputStream(final String digestAlgorithm) throws XMLSecurityException {
        final String jceName = JCEMapper.translateURItoJCEID(digestAlgorithm);
        final String jceProvider = JCEMapper.getJCEProviderFromURI(digestAlgorithm);
        if (jceName == null) {
            throw new XMLSecurityException("algorithms.NoSuchMap", new Object[] { digestAlgorithm });
        }
        MessageDigest messageDigest;
        try {
            if (jceProvider != null) {
                messageDigest = MessageDigest.getInstance(jceName, jceProvider);
            }
            else {
                messageDigest = MessageDigest.getInstance(jceName);
            }
        }
        catch (final NoSuchAlgorithmException | NoSuchProviderException e) {
            throw new XMLSecurityException(e);
        }
        return new DigestOutputStream(messageDigest);
    }
    
    protected Transformer buildTransformerChain(final OutputStream outputStream, final SignaturePartDef signaturePartDef, final XMLSecStartElement xmlSecStartElement) throws XMLSecurityException {
        final String[] transforms = signaturePartDef.getTransforms();
        if (transforms == null || transforms.length == 0) {
            final Transformer transformer = new TransformIdentity();
            transformer.setOutputStream(outputStream);
            return transformer;
        }
        Transformer parentTransformer = null;
        for (int i = transforms.length - 1; i >= 0; --i) {
            final String transform = transforms[i];
            Map<String, Object> transformerProperties = null;
            if (this.getSecurityProperties().isAddExcC14NInclusivePrefixes() && "http://www.w3.org/2001/10/xml-exc-c14n#".equals(transform)) {
                final Set<String> prefixSet = XMLSecurityUtils.getExcC14NInclusiveNamespacePrefixes(xmlSecStartElement, signaturePartDef.isExcludeVisibleC14Nprefixes());
                final StringBuilder prefixes = new StringBuilder();
                for (final String prefix : prefixSet) {
                    if (prefixes.length() != 0) {
                        prefixes.append(' ');
                    }
                    prefixes.append(prefix);
                }
                signaturePartDef.setInclusiveNamespacesPrefixes(prefixes.toString());
                final List<String> inclusiveNamespacePrefixes = new ArrayList<String>(prefixSet);
                transformerProperties = new HashMap<String, Object>();
                transformerProperties.put("inclusiveNamespacePrefixList", inclusiveNamespacePrefixes);
            }
            if (parentTransformer != null) {
                parentTransformer = XMLSecurityUtils.getTransformer(parentTransformer, null, transformerProperties, transform, XMLSecurityConstants.DIRECTION.OUT);
            }
            else {
                parentTransformer = XMLSecurityUtils.getTransformer(null, outputStream, transformerProperties, transform, XMLSecurityConstants.DIRECTION.OUT);
            }
        }
        return parentTransformer;
    }
    
    static {
        LOG = LoggerFactory.getLogger((Class)AbstractSignatureOutputProcessor.class);
    }
    
    public class InternalSignatureOutputProcessor extends AbstractOutputProcessor
    {
        private SignaturePartDef signaturePartDef;
        private XMLSecStartElement xmlSecStartElement;
        private int elementCounter;
        private OutputStream bufferedDigestOutputStream;
        private DigestOutputStream digestOutputStream;
        private Transformer transformer;
        
        public InternalSignatureOutputProcessor(final SignaturePartDef signaturePartDef, final XMLSecStartElement xmlSecStartElement) throws XMLSecurityException {
            this.addBeforeProcessor(InternalSignatureOutputProcessor.class.getName());
            this.signaturePartDef = signaturePartDef;
            this.xmlSecStartElement = xmlSecStartElement;
        }
        
        @Override
        public void init(final OutputProcessorChain outputProcessorChain) throws XMLSecurityException {
            this.digestOutputStream = AbstractSignatureOutputProcessor.this.createMessageDigestOutputStream(this.signaturePartDef.getDigestAlgo());
            this.bufferedDigestOutputStream = new UnsyncBufferedOutputStream(this.digestOutputStream);
            this.transformer = AbstractSignatureOutputProcessor.this.buildTransformerChain(this.bufferedDigestOutputStream, this.signaturePartDef, this.xmlSecStartElement);
            super.init(outputProcessorChain);
        }
        
        @Override
        public void processEvent(final XMLSecEvent xmlSecEvent, final OutputProcessorChain outputProcessorChain) throws XMLStreamException, XMLSecurityException {
            this.transformer.transform(xmlSecEvent);
            if (1 == xmlSecEvent.getEventType()) {
                ++this.elementCounter;
            }
            else if (2 == xmlSecEvent.getEventType()) {
                --this.elementCounter;
                if (this.elementCounter == 0 && xmlSecEvent.asEndElement().getName().equals(this.xmlSecStartElement.getName())) {
                    this.transformer.doFinal();
                    try {
                        this.bufferedDigestOutputStream.close();
                    }
                    catch (final IOException e) {
                        throw new XMLSecurityException(e);
                    }
                    final String calculatedDigest = XMLUtils.encodeToString(this.digestOutputStream.getDigestValue());
                    AbstractSignatureOutputProcessor.LOG.debug("Calculated Digest: {}", (Object)calculatedDigest);
                    this.signaturePartDef.setDigestValue(calculatedDigest);
                    outputProcessorChain.removeProcessor(this);
                    AbstractSignatureOutputProcessor.this.setActiveInternalSignatureOutputProcessor(null);
                }
            }
            outputProcessorChain.processEvent(xmlSecEvent);
        }
    }
}
