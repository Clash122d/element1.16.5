// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.ext;

import org.slf4j.LoggerFactory;
import java.util.Iterator;
import javax.xml.stream.Location;
import org.apache.xml.security.stax.impl.XMLSecurityStreamReader;
import org.apache.xml.security.stax.impl.processor.input.LogInputProcessor;
import org.apache.xml.security.stax.impl.processor.input.XMLSecurityInputProcessor;
import org.apache.xml.security.stax.impl.processor.input.XMLEventReaderInputProcessor;
import org.apache.xml.security.stax.impl.InputProcessorChainImpl;
import java.nio.charset.StandardCharsets;
import org.apache.xml.security.stax.impl.DocumentContextImpl;
import org.apache.xml.security.stax.impl.InboundSecurityContextImpl;
import java.util.Collections;
import javax.xml.stream.XMLStreamException;
import org.apache.xml.security.stax.securityEvent.SecurityEventListener;
import org.apache.xml.security.stax.securityEvent.SecurityEvent;
import java.util.List;
import javax.xml.stream.XMLStreamReader;
import javax.xml.stream.XMLInputFactory;
import org.slf4j.Logger;

public class InboundXMLSec
{
    protected static final transient Logger LOG;
    private static final XMLInputFactory xmlInputFactory;
    private final XMLSecurityProperties securityProperties;
    
    public InboundXMLSec(final XMLSecurityProperties securityProperties) {
        this.securityProperties = securityProperties;
    }
    
    public XMLStreamReader processInMessage(final XMLStreamReader xmlStreamReader) throws XMLStreamException {
        return this.processInMessage(xmlStreamReader, null, null);
    }
    
    public XMLStreamReader processInMessage(final XMLStreamReader xmlStreamReader, List<SecurityEvent> requestSecurityEvents, final SecurityEventListener securityEventListener) throws XMLStreamException {
        if (requestSecurityEvents == null) {
            requestSecurityEvents = Collections.emptyList();
        }
        final InboundSecurityContextImpl inboundSecurityContext = new InboundSecurityContextImpl();
        inboundSecurityContext.putList(SecurityEvent.class, requestSecurityEvents);
        inboundSecurityContext.addSecurityEventListener(securityEventListener);
        inboundSecurityContext.put("XMLInputFactory", InboundXMLSec.xmlInputFactory);
        final DocumentContextImpl documentContext = new DocumentContextImpl();
        documentContext.setEncoding((xmlStreamReader.getEncoding() != null) ? xmlStreamReader.getEncoding() : StandardCharsets.UTF_8.name());
        final Location location = xmlStreamReader.getLocation();
        if (location != null) {
            documentContext.setBaseURI(location.getSystemId());
        }
        final InputProcessorChainImpl inputProcessorChain = new InputProcessorChainImpl(inboundSecurityContext, documentContext);
        inputProcessorChain.addProcessor(new XMLEventReaderInputProcessor(this.securityProperties, xmlStreamReader));
        final List<InputProcessor> additionalInputProcessors = this.securityProperties.getInputProcessorList();
        if (!additionalInputProcessors.isEmpty()) {
            for (final InputProcessor inputProcessor : additionalInputProcessors) {
                inputProcessorChain.addProcessor(inputProcessor);
            }
        }
        inputProcessorChain.addProcessor(new XMLSecurityInputProcessor(this.securityProperties));
        if (InboundXMLSec.LOG.isTraceEnabled()) {
            final LogInputProcessor logInputProcessor = new LogInputProcessor(this.securityProperties);
            logInputProcessor.addAfterProcessor(XMLSecurityInputProcessor.class.getName());
            inputProcessorChain.addProcessor(logInputProcessor);
        }
        return new XMLSecurityStreamReader(inputProcessorChain, this.securityProperties);
    }
    
    static {
        LOG = LoggerFactory.getLogger((Class)InboundXMLSec.class);
        (xmlInputFactory = XMLInputFactory.newInstance()).setProperty("javax.xml.stream.supportDTD", false);
        InboundXMLSec.xmlInputFactory.setProperty("javax.xml.stream.isSupportingExternalEntities", false);
        try {
            InboundXMLSec.xmlInputFactory.setProperty("org.codehaus.stax2.internNames", true);
            InboundXMLSec.xmlInputFactory.setProperty("org.codehaus.stax2.internNsUris", true);
            InboundXMLSec.xmlInputFactory.setProperty("org.codehaus.stax2.preserveLocation", false);
        }
        catch (final IllegalArgumentException e) {
            InboundXMLSec.LOG.debug(e.getMessage(), (Throwable)e);
        }
    }
}
