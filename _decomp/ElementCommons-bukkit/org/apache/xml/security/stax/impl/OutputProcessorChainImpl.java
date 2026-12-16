// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.impl;

import org.slf4j.LoggerFactory;
import org.apache.xml.security.exceptions.XMLSecurityException;
import javax.xml.stream.XMLStreamException;
import org.apache.xml.security.stax.ext.stax.XMLSecEvent;
import org.apache.xml.security.stax.ext.XMLSecurityConstants;
import org.apache.xml.security.stax.ext.DocumentContext;
import java.util.ArrayList;
import org.apache.xml.security.stax.ext.OutboundSecurityContext;
import org.apache.xml.security.stax.ext.stax.XMLSecStartElement;
import org.apache.xml.security.stax.ext.OutputProcessor;
import java.util.List;
import org.slf4j.Logger;
import org.apache.xml.security.stax.ext.OutputProcessorChain;

public class OutputProcessorChainImpl implements OutputProcessorChain
{
    protected static final transient Logger LOG;
    private List<OutputProcessor> outputProcessors;
    private int startPos;
    private int curPos;
    private XMLSecStartElement parentXmlSecStartElement;
    private final OutboundSecurityContext outboundSecurityContext;
    private final DocumentContextImpl documentContext;
    
    public OutputProcessorChainImpl(final OutboundSecurityContext outboundSecurityContext) {
        this(outboundSecurityContext, 0);
    }
    
    public OutputProcessorChainImpl(final OutboundSecurityContext outboundSecurityContext, final int startPos) {
        this(outboundSecurityContext, new DocumentContextImpl(), startPos, new ArrayList<OutputProcessor>(20));
    }
    
    public OutputProcessorChainImpl(final OutboundSecurityContext outboundSecurityContext, final DocumentContextImpl documentContext) {
        this(outboundSecurityContext, documentContext, 0, new ArrayList<OutputProcessor>(20));
    }
    
    protected OutputProcessorChainImpl(final OutboundSecurityContext outboundSecurityContext, final DocumentContextImpl documentContextImpl, final int startPos, final List<OutputProcessor> outputProcessors) {
        this.outboundSecurityContext = outboundSecurityContext;
        this.startPos = startPos;
        this.curPos = startPos;
        this.documentContext = documentContextImpl;
        this.outputProcessors = outputProcessors;
    }
    
    @Override
    public void reset() {
        this.curPos = this.startPos;
    }
    
    @Override
    public OutboundSecurityContext getSecurityContext() {
        return this.outboundSecurityContext;
    }
    
    @Override
    public DocumentContext getDocumentContext() {
        return this.documentContext;
    }
    
    @Override
    public void addProcessor(final OutputProcessor newOutputProcessor) {
        int startPhaseIdx = 0;
        int idxToInsert;
        int endPhaseIdx = idxToInsert = this.outputProcessors.size();
        final XMLSecurityConstants.Phase targetPhase = newOutputProcessor.getPhase();
        for (int i = this.outputProcessors.size() - 1; i >= 0; --i) {
            final OutputProcessor outputProcessor = this.outputProcessors.get(i);
            if (outputProcessor.getPhase().ordinal() < targetPhase.ordinal()) {
                startPhaseIdx = i + 1;
                break;
            }
        }
        for (int i = startPhaseIdx; i < this.outputProcessors.size(); ++i) {
            final OutputProcessor outputProcessor = this.outputProcessors.get(i);
            if (outputProcessor.getPhase().ordinal() > targetPhase.ordinal()) {
                endPhaseIdx = i;
                break;
            }
        }
        if (newOutputProcessor.getBeforeProcessors().isEmpty() && newOutputProcessor.getAfterProcessors().isEmpty()) {
            this.outputProcessors.add(endPhaseIdx, newOutputProcessor);
        }
        else if (newOutputProcessor.getBeforeProcessors().isEmpty()) {
            idxToInsert = endPhaseIdx;
            for (int i = endPhaseIdx - 1; i >= startPhaseIdx; --i) {
                final OutputProcessor outputProcessor = this.outputProcessors.get(i);
                if (newOutputProcessor.getAfterProcessors().contains(outputProcessor) || newOutputProcessor.getAfterProcessors().contains(outputProcessor.getClass().getName())) {
                    idxToInsert = i + 1;
                    break;
                }
            }
            this.outputProcessors.add(idxToInsert, newOutputProcessor);
        }
        else if (newOutputProcessor.getAfterProcessors().isEmpty()) {
            idxToInsert = startPhaseIdx;
            for (int i = startPhaseIdx; i < endPhaseIdx; ++i) {
                final OutputProcessor outputProcessor = this.outputProcessors.get(i);
                if (newOutputProcessor.getBeforeProcessors().contains(outputProcessor) || newOutputProcessor.getBeforeProcessors().contains(outputProcessor.getClass().getName())) {
                    idxToInsert = i;
                    break;
                }
            }
            this.outputProcessors.add(idxToInsert, newOutputProcessor);
        }
        else {
            boolean found = false;
            idxToInsert = endPhaseIdx;
            for (int j = startPhaseIdx; j < endPhaseIdx; ++j) {
                final OutputProcessor outputProcessor2 = this.outputProcessors.get(j);
                if (newOutputProcessor.getBeforeProcessors().contains(outputProcessor2) || newOutputProcessor.getBeforeProcessors().contains(outputProcessor2.getClass().getName())) {
                    idxToInsert = j;
                    found = true;
                    break;
                }
            }
            if (found) {
                this.outputProcessors.add(idxToInsert, newOutputProcessor);
            }
            else {
                for (int j = endPhaseIdx - 1; j >= startPhaseIdx; --j) {
                    final OutputProcessor outputProcessor2 = this.outputProcessors.get(j);
                    if (newOutputProcessor.getAfterProcessors().contains(outputProcessor2) || newOutputProcessor.getAfterProcessors().contains(outputProcessor2.getClass().getName())) {
                        idxToInsert = j + 1;
                        break;
                    }
                }
                this.outputProcessors.add(idxToInsert, newOutputProcessor);
            }
        }
        if (idxToInsert < this.curPos) {
            ++this.curPos;
        }
        if (OutputProcessorChainImpl.LOG.isDebugEnabled()) {
            OutputProcessorChainImpl.LOG.debug("Added {} to output chain: ", (Object)newOutputProcessor.getClass().getName());
            for (int i = 0; i < this.outputProcessors.size(); ++i) {
                final OutputProcessor outputProcessor = this.outputProcessors.get(i);
                OutputProcessorChainImpl.LOG.debug("Name: {} phase: {}", (Object)outputProcessor.getClass().getName(), (Object)outputProcessor.getPhase());
            }
        }
    }
    
    @Override
    public void removeProcessor(final OutputProcessor outputProcessor) {
        OutputProcessorChainImpl.LOG.debug("Removing processor {} from output chain", (Object)outputProcessor.getClass().getName());
        if (this.outputProcessors.indexOf(outputProcessor) <= this.curPos) {
            --this.curPos;
        }
        this.outputProcessors.remove(outputProcessor);
    }
    
    @Override
    public List<OutputProcessor> getProcessors() {
        return this.outputProcessors;
    }
    
    private void setParentXmlSecStartElement(final XMLSecStartElement xmlSecStartElement) {
        this.parentXmlSecStartElement = xmlSecStartElement;
    }
    
    @Override
    public void processEvent(final XMLSecEvent xmlSecEvent) throws XMLStreamException, XMLSecurityException {
        boolean reparent = false;
        if (this.curPos == this.startPos) {
            switch (xmlSecEvent.getEventType()) {
                case 1: {
                    if (xmlSecEvent == this.parentXmlSecStartElement) {
                        this.parentXmlSecStartElement = null;
                    }
                    xmlSecEvent.setParentXMLSecStartElement(this.parentXmlSecStartElement);
                    this.parentXmlSecStartElement = xmlSecEvent.asStartElement();
                    break;
                }
                case 2: {
                    xmlSecEvent.setParentXMLSecStartElement(this.parentXmlSecStartElement);
                    reparent = true;
                    break;
                }
                default: {
                    xmlSecEvent.setParentXMLSecStartElement(this.parentXmlSecStartElement);
                    break;
                }
            }
        }
        this.outputProcessors.get(this.curPos++).processEvent(xmlSecEvent, this);
        if (reparent && this.parentXmlSecStartElement != null) {
            this.parentXmlSecStartElement = this.parentXmlSecStartElement.getParentXMLSecStartElement();
        }
    }
    
    @Override
    public void doFinal() throws XMLStreamException, XMLSecurityException {
        this.outputProcessors.get(this.curPos++).doFinal(this);
    }
    
    @Override
    public OutputProcessorChain createSubChain(final OutputProcessor outputProcessor) throws XMLStreamException, XMLSecurityException {
        return this.createSubChain(outputProcessor, null);
    }
    
    @Override
    public OutputProcessorChain createSubChain(final OutputProcessor outputProcessor, final XMLSecStartElement parentXMLSecStartElement) throws XMLStreamException, XMLSecurityException {
        OutputProcessorChainImpl outputProcessorChain;
        try {
            outputProcessorChain = new OutputProcessorChainImpl(this.outboundSecurityContext, this.documentContext.clone(), this.outputProcessors.indexOf(outputProcessor) + 1, this.outputProcessors);
        }
        catch (final CloneNotSupportedException e) {
            throw new XMLSecurityException(e);
        }
        if (parentXMLSecStartElement != null) {
            outputProcessorChain.setParentXmlSecStartElement(parentXMLSecStartElement);
        }
        else {
            outputProcessorChain.setParentXmlSecStartElement(this.parentXmlSecStartElement);
        }
        return outputProcessorChain;
    }
    
    static {
        LOG = LoggerFactory.getLogger((Class)OutputProcessorChainImpl.class);
    }
}
