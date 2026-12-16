// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.ext;

import javax.xml.stream.XMLStreamException;
import java.util.Deque;
import org.apache.xml.security.exceptions.XMLSecurityException;
import org.apache.xml.security.stax.ext.stax.XMLSecEvent;
import java.util.ArrayDeque;

public abstract class AbstractBufferingOutputProcessor extends AbstractOutputProcessor
{
    private final ArrayDeque<XMLSecEvent> xmlSecEventBuffer;
    
    protected AbstractBufferingOutputProcessor() throws XMLSecurityException {
        this.xmlSecEventBuffer = new ArrayDeque<XMLSecEvent>(100);
    }
    
    protected Deque<XMLSecEvent> getXmlSecEventBuffer() {
        return this.xmlSecEventBuffer;
    }
    
    @Override
    public void processEvent(final XMLSecEvent xmlSecEvent, final OutputProcessorChain outputProcessorChain) throws XMLStreamException, XMLSecurityException {
        this.xmlSecEventBuffer.offer(xmlSecEvent);
    }
    
    @Override
    public void doFinal(final OutputProcessorChain outputProcessorChain) throws XMLStreamException, XMLSecurityException {
        final OutputProcessorChain subOutputProcessorChain = outputProcessorChain.createSubChain(this);
        this.flushBufferAndCallbackAfterHeader(subOutputProcessorChain, this.getXmlSecEventBuffer());
        subOutputProcessorChain.doFinal();
        outputProcessorChain.removeProcessor(this);
    }
    
    protected abstract void processHeaderEvent(final OutputProcessorChain p0) throws XMLStreamException, XMLSecurityException;
    
    protected void flushBufferAndCallbackAfterHeader(final OutputProcessorChain outputProcessorChain, final Deque<XMLSecEvent> xmlSecEventDeque) throws XMLStreamException, XMLSecurityException {
        this.processHeaderEvent(outputProcessorChain);
        while (!xmlSecEventDeque.isEmpty()) {
            final XMLSecEvent xmlSecEvent = xmlSecEventDeque.pop();
            outputProcessorChain.reset();
            outputProcessorChain.processEvent(xmlSecEvent);
        }
        outputProcessorChain.reset();
    }
}
