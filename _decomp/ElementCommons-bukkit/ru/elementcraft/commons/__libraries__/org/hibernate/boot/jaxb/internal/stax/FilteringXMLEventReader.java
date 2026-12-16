// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.internal.stax;

import javax.xml.stream.events.EndElement;
import javax.xml.stream.events.StartElement;
import java.util.NoSuchElementException;
import javax.xml.stream.XMLStreamException;
import java.util.LinkedList;
import javax.xml.stream.XMLEventReader;
import javax.xml.stream.events.XMLEvent;
import javax.xml.namespace.QName;
import java.util.Deque;

public abstract class FilteringXMLEventReader extends BaseXMLEventReader
{
    private final Deque<QName> prunedElements;
    private XMLEvent peekedEvent;
    
    public FilteringXMLEventReader(final XMLEventReader reader) {
        super(reader);
        this.prunedElements = new LinkedList<QName>();
    }
    
    @Override
    protected final XMLEvent internalNextEvent() throws XMLStreamException {
        return this.internalNext(false);
    }
    
    @Override
    public boolean hasNext() {
        try {
            return this.peekedEvent != null || (super.hasNext() && this.peek() != null);
        }
        catch (final XMLStreamException e) {
            throw new RuntimeException(e.getMessage(), e);
        }
        catch (final NoSuchElementException e2) {
            return false;
        }
    }
    
    @Override
    public final XMLEvent peek() throws XMLStreamException {
        if (this.peekedEvent != null) {
            return this.peekedEvent;
        }
        return this.peekedEvent = this.internalNext(true);
    }
    
    protected final XMLEvent internalNext(final boolean peek) throws XMLStreamException {
        XMLEvent event = null;
        if (this.peekedEvent != null) {
            event = this.peekedEvent;
            this.peekedEvent = null;
            return event;
        }
        do {
            event = super.getParent().nextEvent();
            if (!this.prunedElements.isEmpty()) {
                if (event.isStartElement()) {
                    final StartElement startElement = event.asStartElement();
                    this.prunedElements.push(startElement.getName());
                }
                else if (event.isEndElement()) {
                    final QName startElementName = this.prunedElements.pop();
                    final EndElement endElement = event.asEndElement();
                    final QName endElementName = endElement.getName();
                    if (!startElementName.equals(endElementName)) {
                        throw new IllegalArgumentException("Malformed XMLEvent stream. Expected end element for " + startElementName + " but found end element for " + endElementName);
                    }
                }
                event = null;
            }
            else {
                final XMLEvent filteredEvent = this.filterEvent(event, peek);
                if (filteredEvent == null && event.isStartElement()) {
                    final StartElement startElement2 = event.asStartElement();
                    final QName name = startElement2.getName();
                    this.prunedElements.push(name);
                }
                event = filteredEvent;
            }
        } while (event == null);
        return event;
    }
    
    protected abstract XMLEvent filterEvent(final XMLEvent p0, final boolean p1);
}
