// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.ext;

import org.apache.xml.security.stax.ext.stax.XMLSecEvent;
import org.apache.xml.security.exceptions.XMLSecurityException;
import javax.xml.stream.XMLStreamException;
import java.util.List;

public interface InputProcessorChain extends ProcessorChain
{
    void addProcessor(final InputProcessor p0);
    
    void removeProcessor(final InputProcessor p0);
    
    List<InputProcessor> getProcessors();
    
    InboundSecurityContext getSecurityContext();
    
    DocumentContext getDocumentContext();
    
    InputProcessorChain createSubChain(final InputProcessor p0) throws XMLStreamException, XMLSecurityException;
    
    InputProcessorChain createSubChain(final InputProcessor p0, final boolean p1) throws XMLStreamException, XMLSecurityException;
    
    XMLSecEvent processHeaderEvent() throws XMLStreamException, XMLSecurityException;
    
    XMLSecEvent processEvent() throws XMLStreamException, XMLSecurityException;
}
