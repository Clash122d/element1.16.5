// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.internal.stax;

import javax.xml.stream.XMLStreamException;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import javax.xml.stream.XMLEventReader;
import java.util.ListIterator;
import javax.xml.stream.events.XMLEvent;
import java.util.LinkedList;

public class BufferedXMLEventReader extends BaseXMLEventReader
{
    private final LinkedList<XMLEvent> eventBuffer;
    private int eventLimit;
    private ListIterator<XMLEvent> bufferReader;
    
    public BufferedXMLEventReader(final XMLEventReader reader) {
        super(reader);
        this.eventBuffer = new LinkedList<XMLEvent>();
    }
    
    public BufferedXMLEventReader(final XMLEventReader reader, final int eventLimit) {
        super(reader);
        this.eventBuffer = new LinkedList<XMLEvent>();
        this.eventLimit = eventLimit;
    }
    
    public List<XMLEvent> getBuffer() {
        return new ArrayList<XMLEvent>(this.eventBuffer);
    }
    
    @Override
    protected XMLEvent internalNextEvent() throws XMLStreamException {
        if (this.bufferReader != null) {
            final XMLEvent event = this.bufferReader.next();
            if (!this.bufferReader.hasNext()) {
                this.bufferReader = null;
            }
            return event;
        }
        final XMLEvent event = this.getParent().nextEvent();
        if (this.eventLimit != 0) {
            this.eventBuffer.offer(event);
            if (this.eventLimit > 0 && this.eventBuffer.size() > this.eventLimit) {
                this.eventBuffer.poll();
            }
        }
        return event;
    }
    
    @Override
    public boolean hasNext() {
        return this.bufferReader != null || super.hasNext();
    }
    
    @Override
    public XMLEvent peek() throws XMLStreamException {
        if (this.bufferReader != null) {
            final XMLEvent event = this.bufferReader.next();
            this.bufferReader.previous();
            return event;
        }
        return super.peek();
    }
    
    public void mark() {
        this.mark(-1);
    }
    
    public void mark(final int eventLimit) {
        this.eventLimit = eventLimit;
        if (this.eventLimit == 0) {
            this.eventBuffer.clear();
            this.bufferReader = null;
        }
        else if (this.eventLimit > 0) {
            int iteratorIndex = 0;
            if (this.bufferReader != null) {
                final int nextIndex = this.bufferReader.nextIndex();
                iteratorIndex = Math.max(0, nextIndex - (this.eventBuffer.size() - this.eventLimit));
            }
            while (this.eventBuffer.size() > this.eventLimit) {
                this.eventBuffer.poll();
            }
            if (this.bufferReader != null) {
                this.bufferReader = this.eventBuffer.listIterator(iteratorIndex);
            }
        }
    }
    
    public void reset() {
        if (this.eventBuffer.isEmpty()) {
            this.bufferReader = null;
        }
        else {
            this.bufferReader = this.eventBuffer.listIterator();
        }
    }
    
    @Override
    public void close() throws XMLStreamException {
        this.mark(0);
        super.close();
    }
    
    public int bufferSize() {
        return this.eventBuffer.size();
    }
    
    @Override
    public void remove() {
        if (this.bufferReader != null && this.bufferReader.hasNext()) {
            throw new IllegalStateException("Cannot remove a buffered element");
        }
        super.remove();
    }
}
