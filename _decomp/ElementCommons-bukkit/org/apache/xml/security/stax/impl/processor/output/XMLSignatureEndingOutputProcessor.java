// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.impl.processor.output;

import java.util.ArrayList;
import org.apache.xml.security.stax.impl.SignaturePartDef;
import java.util.Iterator;
import java.security.cert.X509Certificate;
import org.apache.xml.security.stax.ext.stax.XMLSecAttribute;
import java.util.List;
import org.apache.xml.security.stax.ext.XMLSecurityConstants;
import org.apache.xml.security.stax.securityToken.SecurityTokenConstants;
import org.apache.xml.security.stax.ext.AbstractOutputProcessor;
import org.apache.xml.security.stax.ext.XMLSecurityUtils;
import org.apache.xml.security.stax.securityToken.OutboundSecurityToken;
import javax.xml.namespace.QName;
import org.apache.xml.security.stax.ext.stax.XMLSecEvent;
import java.util.Deque;
import javax.xml.stream.XMLStreamException;
import org.apache.xml.security.stax.securityEvent.SecurityEvent;
import org.apache.xml.security.stax.securityEvent.SignatureValueSecurityEvent;
import org.apache.xml.security.stax.ext.OutputProcessorChain;
import org.apache.xml.security.stax.ext.stax.XMLSecStartElement;
import org.apache.xml.security.stax.impl.algorithms.SignatureAlgorithm;
import org.apache.xml.security.exceptions.XMLSecurityException;

public class XMLSignatureEndingOutputProcessor extends AbstractSignatureEndingOutputProcessor
{
    private SignedInfoProcessor signedInfoProcessor;
    
    public XMLSignatureEndingOutputProcessor(final XMLSignatureOutputProcessor signatureOutputProcessor) throws XMLSecurityException {
        super(signatureOutputProcessor);
        this.addAfterProcessor(XMLSignatureOutputProcessor.class.getName());
    }
    
    @Override
    protected SignedInfoProcessor newSignedInfoProcessor(final SignatureAlgorithm signatureAlgorithm, final String signatureId, final XMLSecStartElement xmlSecStartElement, final OutputProcessorChain outputProcessorChain) throws XMLSecurityException {
        (this.signedInfoProcessor = new SignedInfoProcessor(signatureAlgorithm, signatureId, xmlSecStartElement)).setXMLSecurityProperties(this.getSecurityProperties());
        this.signedInfoProcessor.setAction(this.getAction());
        this.signedInfoProcessor.addAfterProcessor(XMLSignatureEndingOutputProcessor.class.getName());
        this.signedInfoProcessor.init(outputProcessorChain);
        return this.signedInfoProcessor;
    }
    
    @Override
    public void processHeaderEvent(final OutputProcessorChain outputProcessorChain) throws XMLStreamException, XMLSecurityException {
        super.processHeaderEvent(outputProcessorChain);
        final SignatureValueSecurityEvent signatureValueSecurityEvent = new SignatureValueSecurityEvent();
        signatureValueSecurityEvent.setSignatureValue(this.signedInfoProcessor.getSignatureValue());
        signatureValueSecurityEvent.setCorrelationID(this.signedInfoProcessor.getSignatureId());
        outputProcessorChain.getSecurityContext().registerSecurityEvent(signatureValueSecurityEvent);
    }
    
    @Override
    protected void flushBufferAndCallbackAfterHeader(final OutputProcessorChain outputProcessorChain, final Deque<XMLSecEvent> xmlSecEventDeque) throws XMLStreamException, XMLSecurityException {
        XMLSecEvent xmlSecEvent;
        for (xmlSecEvent = xmlSecEventDeque.pop(); !xmlSecEvent.isStartElement(); xmlSecEvent = xmlSecEventDeque.pop()) {
            outputProcessorChain.reset();
            outputProcessorChain.processEvent(xmlSecEvent);
        }
        outputProcessorChain.reset();
        outputProcessorChain.processEvent(xmlSecEvent);
        int depth = 0;
        final QName signaturePositionQName = this.getSecurityProperties().getSignaturePositionQName();
        final boolean start = this.getSecurityProperties().isSignaturePositionStart();
        if (signaturePositionQName != null) {
            while (!xmlSecEventDeque.isEmpty() && (!start || !xmlSecEvent.isStartElement() || !xmlSecEvent.asStartElement().getName().equals(signaturePositionQName)) && (start || !xmlSecEvent.isEndElement() || !xmlSecEvent.asEndElement().getName().equals(signaturePositionQName))) {
                xmlSecEvent = xmlSecEventDeque.pop();
                if (xmlSecEvent.isStartElement()) {
                    ++depth;
                }
                else if (xmlSecEvent.isEndElement() && --depth < 0) {
                    xmlSecEventDeque.push(xmlSecEvent);
                    break;
                }
                outputProcessorChain.reset();
                outputProcessorChain.processEvent(xmlSecEvent);
            }
        }
        else {
            int signaturePosition = this.getSecurityProperties().getSignaturePosition();
            if (signaturePosition < 0) {
                signaturePosition = 0;
            }
            int position = 0;
            while (position != signaturePosition) {
                xmlSecEvent = xmlSecEventDeque.pop();
                if (xmlSecEvent.isStartElement()) {
                    ++depth;
                }
                else if (xmlSecEvent.isEndElement()) {
                    if (--depth == 0) {
                        ++position;
                    }
                    else if (depth < 0) {
                        xmlSecEventDeque.push(xmlSecEvent);
                        break;
                    }
                }
                outputProcessorChain.reset();
                outputProcessorChain.processEvent(xmlSecEvent);
            }
        }
        super.flushBufferAndCallbackAfterHeader(outputProcessorChain, xmlSecEventDeque);
    }
    
    @Override
    protected void createKeyInfoStructureForSignature(final OutputProcessorChain outputProcessorChain, final OutboundSecurityToken securityToken, final boolean useSingleCertificate) throws XMLStreamException, XMLSecurityException {
        final X509Certificate[] x509Certificates = securityToken.getX509Certificates();
        if (x509Certificates != null) {
            if (this.getSecurityProperties().getSignatureKeyIdentifiers().isEmpty()) {
                XMLSecurityUtils.createX509IssuerSerialStructure(this, outputProcessorChain, x509Certificates);
            }
            else {
                final List<SecurityTokenConstants.KeyIdentifier> keyIdentifiers = this.getSecurityProperties().getSignatureKeyIdentifiers();
                if (keyIdentifiers.remove(SecurityTokenConstants.KeyIdentifier_KeyName)) {
                    final String keyName = this.getSecurityProperties().getSignatureKeyName();
                    XMLSecurityUtils.createKeyNameTokenStructure(this, outputProcessorChain, keyName);
                }
                if (keyIdentifiers.remove(SecurityTokenConstants.KeyIdentifier_KeyValue)) {
                    XMLSecurityUtils.createKeyValueTokenStructure(this, outputProcessorChain, x509Certificates);
                }
                if (!keyIdentifiers.isEmpty()) {
                    this.createStartElementAndOutputAsEvent(outputProcessorChain, XMLSecurityConstants.TAG_dsig_X509Data, true, null);
                    for (final SecurityTokenConstants.KeyIdentifier keyIdentifier : keyIdentifiers) {
                        if (SecurityTokenConstants.KeyIdentifier_IssuerSerial.equals(keyIdentifier)) {
                            XMLSecurityUtils.createX509IssuerSerialStructure(this, outputProcessorChain, x509Certificates, false);
                        }
                        else if (SecurityTokenConstants.KeyIdentifier_SkiKeyIdentifier.equals(keyIdentifier)) {
                            XMLSecurityUtils.createX509SubjectKeyIdentifierStructure(this, outputProcessorChain, x509Certificates, false);
                        }
                        else if (SecurityTokenConstants.KeyIdentifier_X509KeyIdentifier.equals(keyIdentifier)) {
                            XMLSecurityUtils.createX509CertificateStructure(this, outputProcessorChain, x509Certificates, false);
                        }
                        else if (SecurityTokenConstants.KeyIdentifier_X509SubjectName.equals(keyIdentifier)) {
                            XMLSecurityUtils.createX509SubjectNameStructure(this, outputProcessorChain, x509Certificates, false);
                        }
                        else {
                            if (!SecurityTokenConstants.KeyIdentifier_KeyName.equals(keyIdentifier) && !SecurityTokenConstants.KeyIdentifier_KeyValue.equals(keyIdentifier)) {
                                throw new XMLSecurityException("stax.unsupportedToken", new Object[] { keyIdentifier });
                            }
                            continue;
                        }
                    }
                    this.createEndElementAndOutputAsEvent(outputProcessorChain, XMLSecurityConstants.TAG_dsig_X509Data);
                }
            }
        }
        else if (securityToken.getPublicKey() != null) {
            XMLSecurityUtils.createKeyValueTokenStructure(this, outputProcessorChain, securityToken.getPublicKey());
        }
    }
    
    @Override
    protected void createTransformsStructureForSignature(final OutputProcessorChain subOutputProcessorChain, final SignaturePartDef signaturePartDef) throws XMLStreamException, XMLSecurityException {
        if (signaturePartDef.getTransforms() != null) {
            this.createStartElementAndOutputAsEvent(subOutputProcessorChain, XMLSecurityConstants.TAG_dsig_Transforms, false, null);
            final String[] transforms = signaturePartDef.getTransforms();
            for (int i = 0; i < transforms.length; ++i) {
                final String transform = transforms[i];
                if (this.shouldIncludeTransform(transform)) {
                    List<XMLSecAttribute> attributes = new ArrayList<XMLSecAttribute>(1);
                    attributes.add(this.createAttribute(XMLSecurityConstants.ATT_NULL_Algorithm, transform));
                    this.createStartElementAndOutputAsEvent(subOutputProcessorChain, XMLSecurityConstants.TAG_dsig_Transform, false, attributes);
                    if (this.getSecurityProperties().isAddExcC14NInclusivePrefixes()) {
                        attributes = new ArrayList<XMLSecAttribute>(1);
                        attributes.add(this.createAttribute(XMLSecurityConstants.ATT_NULL_PrefixList, signaturePartDef.getInclusiveNamespacesPrefixes()));
                        this.createStartElementAndOutputAsEvent(subOutputProcessorChain, XMLSecurityConstants.TAG_c14nExcl_InclusiveNamespaces, true, attributes);
                        this.createEndElementAndOutputAsEvent(subOutputProcessorChain, XMLSecurityConstants.TAG_c14nExcl_InclusiveNamespaces);
                    }
                    this.createEndElementAndOutputAsEvent(subOutputProcessorChain, XMLSecurityConstants.TAG_dsig_Transform);
                }
            }
            this.createEndElementAndOutputAsEvent(subOutputProcessorChain, XMLSecurityConstants.TAG_dsig_Transforms);
        }
    }
    
    private boolean shouldIncludeTransform(final String transform) {
        boolean include = true;
        if (!this.securityProperties.isSignatureIncludeDigestTransform() && !transform.equals("http://www.w3.org/2000/09/xmldsig#enveloped-signature")) {
            include = false;
        }
        return include;
    }
}
