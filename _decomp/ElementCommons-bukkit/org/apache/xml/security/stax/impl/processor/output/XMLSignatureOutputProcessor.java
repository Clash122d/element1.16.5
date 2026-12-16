// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.impl.processor.output;

import org.slf4j.LoggerFactory;
import javax.xml.stream.XMLStreamException;
import java.util.List;
import javax.xml.stream.events.Attribute;
import org.apache.xml.security.stax.ext.SecurePart;
import org.apache.xml.security.stax.ext.stax.XMLSecStartElement;
import org.apache.xml.security.stax.ext.stax.XMLSecAttribute;
import java.util.ArrayList;
import org.apache.xml.security.stax.impl.util.IDGenerator;
import org.apache.xml.security.stax.impl.SignaturePartDef;
import org.apache.xml.security.stax.ext.stax.XMLSecEvent;
import org.apache.xml.security.stax.ext.OutputProcessorChain;
import org.apache.xml.security.exceptions.XMLSecurityException;
import org.slf4j.Logger;

public class XMLSignatureOutputProcessor extends AbstractSignatureOutputProcessor
{
    private static final transient Logger LOG;
    
    public XMLSignatureOutputProcessor() throws XMLSecurityException {
    }
    
    @Override
    public void init(final OutputProcessorChain outputProcessorChain) throws XMLSecurityException {
        super.init(outputProcessorChain);
        final XMLSignatureEndingOutputProcessor signatureEndingOutputProcessor = new XMLSignatureEndingOutputProcessor(this);
        signatureEndingOutputProcessor.setXMLSecurityProperties(this.getSecurityProperties());
        signatureEndingOutputProcessor.setAction(this.getAction());
        signatureEndingOutputProcessor.init(outputProcessorChain);
    }
    
    @Override
    public void processEvent(XMLSecEvent xmlSecEvent, final OutputProcessorChain outputProcessorChain) throws XMLStreamException, XMLSecurityException {
        if (xmlSecEvent.getEventType() == 1) {
            final XMLSecStartElement xmlSecStartElement = xmlSecEvent.asStartElement();
            if (this.getActiveInternalSignatureOutputProcessor() == null) {
                final SecurePart securePart = this.securePartMatches(xmlSecStartElement, outputProcessorChain, "signatureParts");
                if (securePart != null) {
                    XMLSignatureOutputProcessor.LOG.debug("Matched securePart for signature");
                    InternalSignatureOutputProcessor internalSignatureOutputProcessor = null;
                    final SignaturePartDef signaturePartDef = new SignaturePartDef();
                    signaturePartDef.setSecurePart(securePart);
                    signaturePartDef.setTransforms(securePart.getTransforms());
                    if (signaturePartDef.getTransforms() == null) {
                        signaturePartDef.setTransforms(new String[] { "http://www.w3.org/2001/10/xml-exc-c14n#" });
                    }
                    signaturePartDef.setExcludeVisibleC14Nprefixes(true);
                    signaturePartDef.setDigestAlgo(securePart.getDigestMethod());
                    if (signaturePartDef.getDigestAlgo() == null) {
                        signaturePartDef.setDigestAlgo(this.getSecurityProperties().getSignatureDigestAlgorithm());
                    }
                    if (this.securityProperties.isSignatureGenerateIds()) {
                        if (securePart.getIdToSecure() == null) {
                            signaturePartDef.setGenerateXPointer(securePart.isGenerateXPointer());
                            signaturePartDef.setSigRefId(IDGenerator.generateID(null));
                            final Attribute attribute = xmlSecStartElement.getAttributeByName(this.securityProperties.getIdAttributeNS());
                            if (attribute != null) {
                                signaturePartDef.setSigRefId(attribute.getValue());
                            }
                            else {
                                final List<XMLSecAttribute> attributeList = new ArrayList<XMLSecAttribute>(1);
                                attributeList.add(this.createAttribute(this.securityProperties.getIdAttributeNS(), signaturePartDef.getSigRefId()));
                                xmlSecEvent = this.addAttributes(xmlSecStartElement, attributeList);
                            }
                        }
                        else {
                            signaturePartDef.setSigRefId(securePart.getIdToSecure());
                        }
                    }
                    this.getSignaturePartDefList().add(signaturePartDef);
                    internalSignatureOutputProcessor = new InternalSignatureOutputProcessor(signaturePartDef, xmlSecStartElement);
                    internalSignatureOutputProcessor.setXMLSecurityProperties(this.getSecurityProperties());
                    internalSignatureOutputProcessor.setAction(this.getAction());
                    internalSignatureOutputProcessor.addAfterProcessor(XMLSignatureOutputProcessor.class.getName());
                    internalSignatureOutputProcessor.addBeforeProcessor(XMLSignatureEndingOutputProcessor.class.getName());
                    internalSignatureOutputProcessor.init(outputProcessorChain);
                    this.setActiveInternalSignatureOutputProcessor(internalSignatureOutputProcessor);
                }
            }
        }
        outputProcessorChain.processEvent(xmlSecEvent);
    }
    
    static {
        LOG = LoggerFactory.getLogger((Class)XMLSignatureOutputProcessor.class);
    }
}
