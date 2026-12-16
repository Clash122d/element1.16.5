// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.ext;

import org.apache.xml.security.stax.ext.stax.XMLSecEvent;
import org.apache.xml.security.stax.ext.stax.XMLSecStartElement;
import org.apache.xml.security.exceptions.XMLSecurityException;
import javax.xml.stream.XMLStreamException;
import java.util.List;

public interface OutputProcessorChain extends ProcessorChain
{
    void addProcessor(final OutputProcessor p0);
    
    void removeProcessor(final OutputProcessor p0);
    
    List<OutputProcessor> getProcessors();
    
    OutboundSecurityContext getSecurityContext();
    
    DocumentContext getDocumentContext();
    
    OutputProcessorChain createSubChain(final OutputProcessor p0) throws XMLStreamException, XMLSecurityException;
    
    OutputProcessorChain createSubChain(final OutputProcessor p0, final XMLSecStartElement p1) throws XMLStreamException, XMLSecurityException;
    
    void processEvent(final XMLSecEvent p0) throws XMLStreamException, XMLSecurityException;
}
