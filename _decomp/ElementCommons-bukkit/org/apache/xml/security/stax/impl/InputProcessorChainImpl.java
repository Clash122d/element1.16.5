// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.impl;

import org.slf4j.LoggerFactory;
import java.util.Collection;
import org.apache.xml.security.exceptions.XMLSecurityException;
import javax.xml.stream.XMLStreamException;
import org.apache.xml.security.stax.ext.stax.XMLSecEvent;
import org.apache.xml.security.stax.ext.XMLSecurityConstants;
import org.apache.xml.security.stax.ext.DocumentContext;
import java.util.ArrayList;
import org.apache.xml.security.stax.ext.InboundSecurityContext;
import org.apache.xml.security.stax.ext.InputProcessor;
import java.util.List;
import org.slf4j.Logger;
import org.apache.xml.security.stax.ext.InputProcessorChain;

public class InputProcessorChainImpl implements InputProcessorChain
{
    protected static final transient Logger LOG;
    private List<InputProcessor> inputProcessors;
    private int startPos;
    private int curPos;
    private final InboundSecurityContext inboundSecurityContext;
    private final DocumentContextImpl documentContext;
    
    public InputProcessorChainImpl(final InboundSecurityContext inboundSecurityContext) {
        this(inboundSecurityContext, 0);
    }
    
    public InputProcessorChainImpl(final InboundSecurityContext inboundSecurityContext, final int startPos) {
        this(inboundSecurityContext, new DocumentContextImpl(), startPos, new ArrayList<InputProcessor>(20));
    }
    
    public InputProcessorChainImpl(final InboundSecurityContext inboundSecurityContext, final DocumentContextImpl documentContext) {
        this(inboundSecurityContext, documentContext, 0, new ArrayList<InputProcessor>(20));
    }
    
    protected InputProcessorChainImpl(final InboundSecurityContext inboundSecurityContext, final DocumentContextImpl documentContextImpl, final int startPos, final List<InputProcessor> inputProcessors) {
        this.inboundSecurityContext = inboundSecurityContext;
        this.startPos = startPos;
        this.curPos = startPos;
        this.documentContext = documentContextImpl;
        this.inputProcessors = inputProcessors;
    }
    
    @Override
    public void reset() {
        this.curPos = this.startPos;
    }
    
    @Override
    public InboundSecurityContext getSecurityContext() {
        return this.inboundSecurityContext;
    }
    
    @Override
    public DocumentContext getDocumentContext() {
        return this.documentContext;
    }
    
    @Override
    public synchronized void addProcessor(final InputProcessor newInputProcessor) {
        int startPhaseIdx = 0;
        int endPhaseIdx = this.inputProcessors.size();
        final XMLSecurityConstants.Phase targetPhase = newInputProcessor.getPhase();
        for (int i = this.inputProcessors.size() - 1; i >= 0; --i) {
            final InputProcessor inputProcessor = this.inputProcessors.get(i);
            if (inputProcessor.getPhase().ordinal() > targetPhase.ordinal()) {
                startPhaseIdx = i + 1;
                break;
            }
        }
        for (int i = startPhaseIdx; i < this.inputProcessors.size(); ++i) {
            final InputProcessor inputProcessor = this.inputProcessors.get(i);
            if (inputProcessor.getPhase().ordinal() < targetPhase.ordinal()) {
                endPhaseIdx = i;
                break;
            }
        }
        if (newInputProcessor.getBeforeProcessors().isEmpty() && newInputProcessor.getAfterProcessors().isEmpty()) {
            this.inputProcessors.add(startPhaseIdx, newInputProcessor);
        }
        else if (newInputProcessor.getBeforeProcessors().isEmpty()) {
            int idxToInsert = startPhaseIdx;
            for (int j = endPhaseIdx - 1; j >= startPhaseIdx; --j) {
                final InputProcessor inputProcessor2 = this.inputProcessors.get(j);
                if (newInputProcessor.getAfterProcessors().contains(inputProcessor2) || newInputProcessor.getAfterProcessors().contains(inputProcessor2.getClass().getName())) {
                    idxToInsert = j;
                    break;
                }
            }
            this.inputProcessors.add(idxToInsert, newInputProcessor);
        }
        else if (newInputProcessor.getAfterProcessors().isEmpty()) {
            int idxToInsert = endPhaseIdx;
            for (int j = startPhaseIdx; j < endPhaseIdx; ++j) {
                final InputProcessor inputProcessor2 = this.inputProcessors.get(j);
                if (newInputProcessor.getBeforeProcessors().contains(inputProcessor2) || newInputProcessor.getBeforeProcessors().contains(inputProcessor2.getClass().getName())) {
                    idxToInsert = j + 1;
                    break;
                }
            }
            this.inputProcessors.add(idxToInsert, newInputProcessor);
        }
        else {
            boolean found = false;
            int idxToInsert2 = startPhaseIdx;
            for (int k = endPhaseIdx - 1; k >= startPhaseIdx; --k) {
                final InputProcessor inputProcessor3 = this.inputProcessors.get(k);
                if (newInputProcessor.getAfterProcessors().contains(inputProcessor3) || newInputProcessor.getAfterProcessors().contains(inputProcessor3.getClass().getName())) {
                    idxToInsert2 = k;
                    found = true;
                    break;
                }
            }
            if (found) {
                this.inputProcessors.add(idxToInsert2, newInputProcessor);
            }
            else {
                for (int k = startPhaseIdx; k < endPhaseIdx; ++k) {
                    final InputProcessor inputProcessor3 = this.inputProcessors.get(k);
                    if (newInputProcessor.getBeforeProcessors().contains(inputProcessor3) || newInputProcessor.getBeforeProcessors().contains(inputProcessor3.getClass().getName())) {
                        idxToInsert2 = k + 1;
                        break;
                    }
                }
                this.inputProcessors.add(idxToInsert2, newInputProcessor);
            }
        }
        if (InputProcessorChainImpl.LOG.isDebugEnabled()) {
            InputProcessorChainImpl.LOG.debug("Added {} to input chain: ", (Object)newInputProcessor.getClass().getName());
            for (int i = 0; i < this.inputProcessors.size(); ++i) {
                final InputProcessor inputProcessor = this.inputProcessors.get(i);
                InputProcessorChainImpl.LOG.debug("Name: {} phase: {}", (Object)inputProcessor.getClass().getName(), (Object)inputProcessor.getPhase());
            }
        }
    }
    
    @Override
    public synchronized void removeProcessor(final InputProcessor inputProcessor) {
        InputProcessorChainImpl.LOG.debug("Removing processor {} from input chain", (Object)inputProcessor.getClass().getName());
        if (this.inputProcessors.indexOf(inputProcessor) <= this.curPos) {
            --this.curPos;
        }
        this.inputProcessors.remove(inputProcessor);
    }
    
    @Override
    public List<InputProcessor> getProcessors() {
        return this.inputProcessors;
    }
    
    @Override
    public XMLSecEvent processHeaderEvent() throws XMLStreamException, XMLSecurityException {
        return this.inputProcessors.get(this.curPos++).processHeaderEvent(this);
    }
    
    @Override
    public XMLSecEvent processEvent() throws XMLStreamException, XMLSecurityException {
        return this.inputProcessors.get(this.curPos++).processEvent(this);
    }
    
    @Override
    public void doFinal() throws XMLStreamException, XMLSecurityException {
        this.inputProcessors.get(this.curPos++).doFinal(this);
    }
    
    @Override
    public InputProcessorChain createSubChain(final InputProcessor inputProcessor) throws XMLStreamException, XMLSecurityException {
        return this.createSubChain(inputProcessor, true);
    }
    
    @Override
    public InputProcessorChain createSubChain(final InputProcessor inputProcessor, final boolean clone) throws XMLStreamException, XMLSecurityException {
        InputProcessorChainImpl inputProcessorChain;
        try {
            final DocumentContextImpl docContext = clone ? this.documentContext.clone() : this.documentContext;
            inputProcessorChain = new InputProcessorChainImpl(this.inboundSecurityContext, docContext, this.inputProcessors.indexOf(inputProcessor) + 1, new ArrayList<InputProcessor>(this.inputProcessors));
        }
        catch (final CloneNotSupportedException e) {
            throw new XMLSecurityException(e);
        }
        return inputProcessorChain;
    }
    
    static {
        LOG = LoggerFactory.getLogger((Class)InputProcessorChainImpl.class);
    }
}
