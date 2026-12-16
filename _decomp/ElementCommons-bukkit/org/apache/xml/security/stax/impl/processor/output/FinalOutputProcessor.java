// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.impl.processor.output;

import javax.xml.stream.events.XMLEvent;
import org.apache.xml.security.stax.ext.OutputProcessorChain;
import org.apache.xml.security.stax.ext.stax.XMLSecEvent;
import javax.xml.stream.XMLStreamWriter;
import javax.xml.stream.XMLStreamException;
import org.apache.xml.security.exceptions.XMLSecurityException;
import org.apache.xml.security.stax.impl.XMLSecurityEventWriter;
import org.apache.xml.security.stax.ext.XMLSecurityConstants;
import java.io.OutputStream;
import javax.xml.stream.XMLEventWriter;
import org.apache.xml.security.stax.ext.AbstractOutputProcessor;

public class FinalOutputProcessor extends AbstractOutputProcessor
{
    private XMLEventWriter xmlEventWriter;
    
    public FinalOutputProcessor(final OutputStream outputStream, final String encoding) throws XMLSecurityException {
        this.setPhase(XMLSecurityConstants.Phase.POSTPROCESSING);
        try {
            this.xmlEventWriter = new XMLSecurityEventWriter(XMLSecurityConstants.xmlOutputFactory.createXMLStreamWriter(outputStream, encoding));
        }
        catch (final XMLStreamException e) {
            throw new XMLSecurityException(e);
        }
    }
    
    public FinalOutputProcessor(final XMLStreamWriter xmlStreamWriter) throws XMLSecurityException {
        this.setPhase(XMLSecurityConstants.Phase.POSTPROCESSING);
        this.xmlEventWriter = new XMLSecurityEventWriter(xmlStreamWriter);
    }
    
    @Override
    public void processEvent(final XMLSecEvent xmlSecEvent, final OutputProcessorChain outputProcessorChain) throws XMLStreamException, XMLSecurityException {
        this.xmlEventWriter.add(xmlSecEvent);
    }
    
    @Override
    public void doFinal(final OutputProcessorChain outputProcessorChain) throws XMLSecurityException {
        try {
            this.xmlEventWriter.flush();
            this.xmlEventWriter.close();
        }
        catch (final XMLStreamException e) {
            throw new XMLSecurityException(e);
        }
    }
}
