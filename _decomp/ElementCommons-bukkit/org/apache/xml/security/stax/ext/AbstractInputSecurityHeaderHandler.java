// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.ext;

import java.util.ArrayList;
import java.util.Iterator;
import javax.xml.namespace.QName;
import java.util.List;
import javax.xml.bind.Unmarshaller;
import javax.xml.bind.JAXBException;
import org.apache.xml.security.exceptions.XMLSecurityException;
import javax.xml.stream.XMLEventReader;
import org.apache.xml.security.stax.impl.XMLSecurityEventReader;
import org.apache.xml.security.stax.ext.stax.XMLSecEvent;
import java.util.Deque;

public abstract class AbstractInputSecurityHeaderHandler implements XMLSecurityHeaderHandler
{
    protected <T> T parseStructure(final Deque<XMLSecEvent> eventDeque, final int index, final XMLSecurityProperties securityProperties) throws XMLSecurityException {
        try {
            final Unmarshaller unmarshaller = XMLSecurityConstants.getJaxbUnmarshaller(securityProperties.isDisableSchemaValidation());
            return (T)unmarshaller.unmarshal((XMLEventReader)new XMLSecurityEventReader(eventDeque, index));
        }
        catch (final JAXBException e) {
            if (e.getCause() != null && e.getCause() instanceof Exception) {
                throw new XMLSecurityException((Exception)e.getCause());
            }
            throw new XMLSecurityException((Exception)e);
        }
    }
    
    protected List<QName> getElementPath(final Deque<XMLSecEvent> eventDeque) throws XMLSecurityException {
        final XMLSecEvent xmlSecEvent = eventDeque.peek();
        return xmlSecEvent.getElementPath();
    }
    
    protected XMLSecEvent getResponsibleStartXMLEvent(final Deque<XMLSecEvent> eventDeque, final int index) {
        final Iterator<XMLSecEvent> xmlSecEventIterator = eventDeque.descendingIterator();
        int curIdx = 0;
        while (curIdx++ < index) {
            xmlSecEventIterator.next();
        }
        return xmlSecEventIterator.next();
    }
    
    protected List<XMLSecEvent> getResponsibleXMLSecEvents(final Deque<XMLSecEvent> xmlSecEvents, final int index) {
        final List<XMLSecEvent> xmlSecEventList = new ArrayList<XMLSecEvent>();
        final Iterator<XMLSecEvent> xmlSecEventIterator = xmlSecEvents.descendingIterator();
        int curIdx = 0;
        while (curIdx++ < index && xmlSecEventIterator.hasNext()) {
            xmlSecEventIterator.next();
        }
        while (xmlSecEventIterator.hasNext()) {
            xmlSecEventList.add(xmlSecEventIterator.next());
        }
        return xmlSecEventList;
    }
}
