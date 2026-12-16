// 
// Decompiled by Procyon v0.6.0
// 

package org.codehaus.stax2.ri.evt;

import javax.xml.stream.events.XMLEvent;
import javax.xml.stream.XMLStreamException;
import javax.xml.stream.EventFilter;
import javax.xml.stream.XMLStreamConstants;
import org.codehaus.stax2.XMLEventReader2;

public class Stax2FilteredEventReader implements XMLEventReader2, XMLStreamConstants
{
    final XMLEventReader2 mReader;
    final EventFilter mFilter;
    
    public Stax2FilteredEventReader(final XMLEventReader2 r, final EventFilter f) {
        this.mReader = r;
        this.mFilter = f;
    }
    
    @Override
    public void close() throws XMLStreamException {
        this.mReader.close();
    }
    
    @Override
    public String getElementText() throws XMLStreamException {
        return this.mReader.getElementText();
    }
    
    @Override
    public Object getProperty(final String name) {
        return this.mReader.getProperty(name);
    }
    
    @Override
    public boolean hasNext() {
        try {
            return this.peek() != null;
        }
        catch (final XMLStreamException sex) {
            throw new RuntimeException(sex);
        }
    }
    
    @Override
    public XMLEvent nextEvent() throws XMLStreamException {
        XMLEvent evt;
        do {
            evt = this.mReader.nextEvent();
        } while (evt != null && !this.mFilter.accept(evt));
        return evt;
    }
    
    @Override
    public Object next() {
        try {
            return this.nextEvent();
        }
        catch (final XMLStreamException sex) {
            throw new RuntimeException(sex);
        }
    }
    
    @Override
    public XMLEvent nextTag() throws XMLStreamException {
        XMLEvent evt;
        do {
            evt = this.mReader.nextTag();
        } while (evt != null && !this.mFilter.accept(evt));
        return evt;
    }
    
    @Override
    public XMLEvent peek() throws XMLStreamException {
        XMLEvent evt;
        while (true) {
            evt = this.mReader.peek();
            if (evt == null || this.mFilter.accept(evt)) {
                break;
            }
            this.mReader.nextEvent();
        }
        return evt;
    }
    
    @Override
    public void remove() {
        this.mReader.remove();
    }
    
    @Override
    public boolean hasNextEvent() throws XMLStreamException {
        return this.peek() != null;
    }
    
    @Override
    public boolean isPropertySupported(final String name) {
        return this.mReader.isPropertySupported(name);
    }
    
    @Override
    public boolean setProperty(final String name, final Object value) {
        return this.mReader.setProperty(name, value);
    }
}
