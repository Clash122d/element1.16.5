// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.ext;

import javax.xml.stream.XMLStreamException;
import org.apache.xml.security.stax.ext.stax.XMLSecEvent;
import java.util.Set;
import org.apache.xml.security.exceptions.XMLSecurityException;

public interface OutputProcessor
{
    void setXMLSecurityProperties(final XMLSecurityProperties p0);
    
    void setAction(final XMLSecurityConstants.Action p0);
    
    void init(final OutputProcessorChain p0) throws XMLSecurityException;
    
    void addBeforeProcessor(final Object p0);
    
    Set<Object> getBeforeProcessors();
    
    void addAfterProcessor(final Object p0);
    
    Set<Object> getAfterProcessors();
    
    XMLSecurityConstants.Phase getPhase();
    
    void processEvent(final XMLSecEvent p0, final OutputProcessorChain p1) throws XMLStreamException, XMLSecurityException;
    
    void doFinal(final OutputProcessorChain p0) throws XMLStreamException, XMLSecurityException;
}
