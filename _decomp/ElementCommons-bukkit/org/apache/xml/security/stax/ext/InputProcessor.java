// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.ext;

import org.apache.xml.security.exceptions.XMLSecurityException;
import javax.xml.stream.XMLStreamException;
import org.apache.xml.security.stax.ext.stax.XMLSecEvent;
import java.util.Set;

public interface InputProcessor
{
    void addBeforeProcessor(final Object p0);
    
    Set<Object> getBeforeProcessors();
    
    void addAfterProcessor(final Object p0);
    
    Set<Object> getAfterProcessors();
    
    XMLSecurityConstants.Phase getPhase();
    
    XMLSecEvent processHeaderEvent(final InputProcessorChain p0) throws XMLStreamException, XMLSecurityException;
    
    XMLSecEvent processEvent(final InputProcessorChain p0) throws XMLStreamException, XMLSecurityException;
    
    void doFinal(final InputProcessorChain p0) throws XMLStreamException, XMLSecurityException;
}
