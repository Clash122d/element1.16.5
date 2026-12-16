// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.impl.processor.input;

import org.apache.xml.security.stax.config.ConfigurationProperties;
import java.util.NoSuchElementException;
import org.apache.xml.security.stax.ext.stax.XMLSecEventFactory;
import org.apache.xml.security.exceptions.XMLSecurityException;
import javax.xml.stream.XMLStreamException;
import org.apache.xml.security.stax.ext.stax.XMLSecEvent;
import org.apache.xml.security.stax.ext.InputProcessorChain;
import org.apache.xml.security.stax.ext.XMLSecurityConstants;
import org.apache.xml.security.stax.ext.XMLSecurityProperties;
import org.apache.xml.security.stax.ext.stax.XMLSecStartElement;
import javax.xml.stream.XMLStreamReader;
import org.apache.xml.security.stax.ext.AbstractInputProcessor;

public class XMLEventReaderInputProcessor extends AbstractInputProcessor
{
    private static final Integer maximumAllowedXMLStructureDepth;
    private int currentXMLStructureDepth;
    private final XMLStreamReader xmlStreamReader;
    private XMLSecStartElement parentXmlSecStartElement;
    private boolean EOF;
    
    public XMLEventReaderInputProcessor(final XMLSecurityProperties securityProperties, final XMLStreamReader xmlStreamReader) {
        super(securityProperties);
        this.EOF = false;
        this.setPhase(XMLSecurityConstants.Phase.PREPROCESSING);
        this.xmlStreamReader = xmlStreamReader;
    }
    
    @Override
    public XMLSecEvent processHeaderEvent(final InputProcessorChain inputProcessorChain) throws XMLStreamException, XMLSecurityException {
        return this.processEventInternal();
    }
    
    @Override
    public XMLSecEvent processEvent(final InputProcessorChain inputProcessorChain) throws XMLStreamException, XMLSecurityException {
        return this.processEventInternal();
    }
    
    private XMLSecEvent processEventInternal() throws XMLStreamException {
        final XMLSecEvent xmlSecEvent = XMLSecEventFactory.allocate(this.xmlStreamReader, this.parentXmlSecStartElement);
        if (1 == xmlSecEvent.getEventType()) {
            ++this.currentXMLStructureDepth;
            if (this.currentXMLStructureDepth > XMLEventReaderInputProcessor.maximumAllowedXMLStructureDepth) {
                final XMLSecurityException xmlSecurityException = new XMLSecurityException("secureProcessing.MaximumAllowedXMLStructureDepth", new Object[] { XMLEventReaderInputProcessor.maximumAllowedXMLStructureDepth });
                throw new XMLStreamException(xmlSecurityException);
            }
            this.parentXmlSecStartElement = (XMLSecStartElement)xmlSecEvent;
        }
        else if (2 == xmlSecEvent.getEventType()) {
            --this.currentXMLStructureDepth;
            if (this.parentXmlSecStartElement != null) {
                this.parentXmlSecStartElement = this.parentXmlSecStartElement.getParentXMLSecStartElement();
            }
        }
        if (this.xmlStreamReader.hasNext()) {
            this.xmlStreamReader.next();
        }
        else {
            if (this.EOF) {
                throw new NoSuchElementException();
            }
            this.EOF = true;
        }
        return xmlSecEvent;
    }
    
    @Override
    public void doFinal(final InputProcessorChain inputProcessorChain) throws XMLStreamException, XMLSecurityException {
    }
    
    static {
        maximumAllowedXMLStructureDepth = Integer.valueOf(ConfigurationProperties.getProperty("MaximumAllowedXMLStructureDepth"));
    }
}
