// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.internal.stax;

import javax.xml.stream.events.EntityDeclaration;
import javax.xml.stream.events.Characters;
import javax.xml.stream.events.EntityReference;
import javax.xml.stream.XMLStreamException;
import javax.xml.stream.XMLEventReader;
import javax.xml.stream.events.XMLEvent;
import javax.xml.stream.util.EventReaderDelegate;

public abstract class BaseXMLEventReader extends EventReaderDelegate
{
    private XMLEvent previousEvent;
    
    public BaseXMLEventReader(final XMLEventReader reader) {
        super(reader);
    }
    
    protected abstract XMLEvent internalNextEvent() throws XMLStreamException;
    
    protected final XMLEvent getPreviousEvent() {
        return this.previousEvent;
    }
    
    @Override
    public final XMLEvent nextEvent() throws XMLStreamException {
        return this.previousEvent = this.internalNextEvent();
    }
    
    @Override
    public final Object next() {
        try {
            return this.nextEvent();
        }
        catch (final XMLStreamException e) {
            return null;
        }
    }
    
    @Override
    public final String getElementText() throws XMLStreamException {
        XMLEvent event = this.previousEvent;
        if (event == null) {
            throw new XMLStreamException("Must be on START_ELEMENT to read next text, element was null");
        }
        if (!event.isStartElement()) {
            throw new XMLStreamException("Must be on START_ELEMENT to read next text", event.getLocation());
        }
        final StringBuilder text = new StringBuilder();
        while (!event.isEndDocument()) {
            switch (event.getEventType()) {
                case 4:
                case 6:
                case 12: {
                    final Characters characters = event.asCharacters();
                    text.append(characters.getData());
                    break;
                }
                case 9: {
                    final EntityReference entityReference = (EntityReference)event;
                    final EntityDeclaration declaration = entityReference.getDeclaration();
                    text.append(declaration.getReplacementText());
                    break;
                }
                case 3:
                case 5: {
                    break;
                }
                default: {
                    throw new XMLStreamException("Unexpected event type '" + XMLStreamConstantsUtils.getEventName(event.getEventType()) + "' encountered. Found event: " + event, event.getLocation());
                }
            }
            event = this.nextEvent();
        }
        return text.toString();
    }
    
    @Override
    public final XMLEvent nextTag() throws XMLStreamException {
        XMLEvent event;
        for (event = this.nextEvent(); (event.isCharacters() && event.asCharacters().isWhiteSpace()) || event.isProcessingInstruction() || event.getEventType() == 5; event = this.nextEvent()) {}
        if (!event.isStartElement() && event.isEndElement()) {
            throw new XMLStreamException("Unexpected event type '" + XMLStreamConstantsUtils.getEventName(event.getEventType()) + "' encountered. Found event: " + event, event.getLocation());
        }
        return event;
    }
}
