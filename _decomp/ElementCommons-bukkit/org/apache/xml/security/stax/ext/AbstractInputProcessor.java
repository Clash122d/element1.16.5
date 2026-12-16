// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.ext;

import javax.xml.stream.events.Attribute;
import org.apache.xml.security.stax.ext.stax.XMLSecStartElement;
import org.apache.xml.security.exceptions.XMLSecurityException;
import javax.xml.stream.XMLStreamException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public abstract class AbstractInputProcessor implements InputProcessor
{
    private final XMLSecurityProperties securityProperties;
    private XMLSecurityConstants.Phase phase;
    private Set<Object> beforeProcessors;
    private Set<Object> afterProcessors;
    
    public AbstractInputProcessor(final XMLSecurityProperties securityProperties) {
        this.phase = XMLSecurityConstants.Phase.PROCESSING;
        this.securityProperties = securityProperties;
    }
    
    @Override
    public XMLSecurityConstants.Phase getPhase() {
        return this.phase;
    }
    
    public void setPhase(final XMLSecurityConstants.Phase phase) {
        this.phase = phase;
    }
    
    @Override
    public void addBeforeProcessor(final Object processor) {
        (this.beforeProcessors = new HashSet<Object>()).add(processor);
    }
    
    @Override
    public Set<Object> getBeforeProcessors() {
        if (this.beforeProcessors == null) {
            return Collections.emptySet();
        }
        return this.beforeProcessors;
    }
    
    @Override
    public void addAfterProcessor(final Object processor) {
        (this.afterProcessors = new HashSet<Object>()).add(processor);
    }
    
    @Override
    public Set<Object> getAfterProcessors() {
        if (this.afterProcessors == null) {
            return Collections.emptySet();
        }
        return this.afterProcessors;
    }
    
    @Override
    public void doFinal(final InputProcessorChain inputProcessorChain) throws XMLStreamException, XMLSecurityException {
        inputProcessorChain.doFinal();
    }
    
    public XMLSecurityProperties getSecurityProperties() {
        return this.securityProperties;
    }
    
    public Attribute getReferenceIDAttribute(final XMLSecStartElement xmlSecStartElement) {
        return xmlSecStartElement.getAttributeByName(this.securityProperties.getIdAttributeNS());
    }
}
