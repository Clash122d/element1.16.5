// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.impl.processor.input;

import org.slf4j.LoggerFactory;
import java.io.Writer;
import java.io.StringWriter;
import org.apache.xml.security.exceptions.XMLSecurityException;
import javax.xml.stream.XMLStreamException;
import org.apache.xml.security.stax.ext.stax.XMLSecEvent;
import org.apache.xml.security.stax.ext.InputProcessorChain;
import org.apache.xml.security.stax.ext.XMLSecurityConstants;
import org.apache.xml.security.stax.ext.XMLSecurityProperties;
import org.slf4j.Logger;
import org.apache.xml.security.stax.ext.AbstractInputProcessor;

public class LogInputProcessor extends AbstractInputProcessor
{
    private static final transient Logger LOG;
    
    public LogInputProcessor(final XMLSecurityProperties securityProperties) {
        super(securityProperties);
        this.setPhase(XMLSecurityConstants.Phase.POSTPROCESSING);
    }
    
    @Override
    public XMLSecEvent processHeaderEvent(final InputProcessorChain inputProcessorChain) throws XMLStreamException, XMLSecurityException {
        return inputProcessorChain.processHeaderEvent();
    }
    
    @Override
    public XMLSecEvent processEvent(final InputProcessorChain inputProcessorChain) throws XMLStreamException, XMLSecurityException {
        final XMLSecEvent xmlSecEvent = inputProcessorChain.processEvent();
        final StringWriter stringWriter = new StringWriter();
        xmlSecEvent.writeAsEncodedUnicode(stringWriter);
        LogInputProcessor.LOG.trace(stringWriter.toString());
        return xmlSecEvent;
    }
    
    static {
        LOG = LoggerFactory.getLogger((Class)LogInputProcessor.class);
    }
}
