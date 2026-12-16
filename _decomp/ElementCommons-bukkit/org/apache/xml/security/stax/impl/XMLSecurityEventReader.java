// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.impl;

import java.util.NoSuchElementException;
import javax.xml.stream.XMLStreamException;
import java.util.Deque;
import javax.xml.stream.events.XMLEvent;
import org.apache.xml.security.stax.ext.stax.XMLSecEvent;
import java.util.Iterator;
import javax.xml.stream.XMLEventReader;

public class XMLSecurityEventReader implements XMLEventReader
{
    private final Iterator<XMLSecEvent> xmlSecEventIterator;
    private XMLEvent xmlSecEvent;
    
    public XMLSecurityEventReader(final Deque<XMLSecEvent> xmlSecEvents, final int fromIndex) {
        this.xmlSecEventIterator = xmlSecEvents.descendingIterator();
        int curIdx = 0;
        while (curIdx++ < fromIndex) {
            this.xmlSecEventIterator.next();
        }
    }
    
    @Override
    public XMLEvent nextEvent() throws XMLStreamException {
        if (this.xmlSecEvent != null) {
            final XMLEvent currentXMLEvent = this.xmlSecEvent;
            this.xmlSecEvent = null;
            return currentXMLEvent;
        }
        XMLEvent currentXMLEvent;
        try {
            currentXMLEvent = this.xmlSecEventIterator.next();
        }
        catch (final NoSuchElementException e) {
            throw new XMLStreamException(e);
        }
        return currentXMLEvent;
    }
    
    @Override
    public boolean hasNext() {
        return this.xmlSecEvent != null || this.xmlSecEventIterator.hasNext();
    }
    
    @Override
    public XMLEvent peek() throws XMLStreamException {
        if (this.xmlSecEvent != null) {
            return this.xmlSecEvent;
        }
        try {
            return this.xmlSecEvent = this.xmlSecEventIterator.next();
        }
        catch (final NoSuchElementException e) {
            return null;
        }
    }
    
    @Override
    public String getElementText() throws XMLStreamException {
        throw new XMLStreamException(new UnsupportedOperationException());
    }
    
    @Override
    public XMLEvent nextTag() throws XMLStreamException {
        throw new XMLStreamException(new UnsupportedOperationException());
    }
    
    @Override
    public Object getProperty(final String name) throws IllegalArgumentException {
        throw new IllegalArgumentException(new UnsupportedOperationException());
    }
    
    @Override
    public void close() throws XMLStreamException {
    }
    
    @Override
    public Object next() {
        try {
            return this.nextEvent();
        }
        catch (final XMLStreamException e) {
            throw new NoSuchElementException(e.getMessage());
        }
    }
    
    @Override
    public void remove() {
        throw new UnsupportedOperationException();
    }
}
