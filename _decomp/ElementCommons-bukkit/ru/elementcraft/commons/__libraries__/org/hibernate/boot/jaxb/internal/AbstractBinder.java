// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.internal;

import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.Unmarshaller;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.JAXBException;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.ValidationEventHandler;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.JAXBContext;
import javax.xml.validation.Schema;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import javax.xml.stream.events.XMLEvent;
import javax.xml.stream.XMLResolver;
import javax.xml.stream.events.StartElement;
import javax.xml.transform.Source;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.internal.stax.BufferedXMLEventReader;
import javax.xml.stream.XMLEventReader;
import javax.xml.stream.XMLStreamException;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.spi.Binding;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.Origin;
import java.io.InputStream;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.ResourceStreamLocator;
import javax.xml.stream.XMLInputFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.internal.stax.LocalXmlResourceResolver;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.spi.Binder;

public abstract class AbstractBinder<T> implements Binder<T>
{
    private static final Logger log;
    private final LocalXmlResourceResolver xmlResourceResolver;
    private XMLInputFactory staxFactory;
    
    protected AbstractBinder(final ResourceStreamLocator resourceStreamLocator) {
        this.xmlResourceResolver = new LocalXmlResourceResolver(resourceStreamLocator);
    }
    
    public abstract boolean isValidationEnabled();
    
    @Override
    public <X extends T> Binding<X> bind(final InputStream stream, final Origin origin) {
        final XMLEventReader eventReader = this.createReader(stream, origin);
        try {
            return this.doBind(eventReader, origin);
        }
        finally {
            try {
                eventReader.close();
            }
            catch (final XMLStreamException e) {
                AbstractBinder.log.debug("Unable to close StAX reader", e);
            }
        }
    }
    
    protected XMLEventReader createReader(final InputStream stream, final Origin origin) {
        try {
            final XMLEventReader staxReader = this.staxFactory().createXMLEventReader(stream);
            return new BufferedXMLEventReader(staxReader, 100);
        }
        catch (final XMLStreamException e) {
            throw new MappingException("Unable to create StAX reader", e, origin);
        }
    }
    
    @Override
    public <X extends T> Binding<X> bind(final Source source, final Origin origin) {
        final XMLEventReader eventReader = this.createReader(source, origin);
        return this.doBind(eventReader, origin);
    }
    
    protected XMLEventReader createReader(final Source source, final Origin origin) {
        try {
            final XMLEventReader staxReader = this.staxFactory().createXMLEventReader(source);
            return new BufferedXMLEventReader(staxReader, 100);
        }
        catch (final XMLStreamException e) {
            throw new MappingException("Unable to create StAX reader", e, origin);
        }
    }
    
    private <X extends T> Binding<X> doBind(final XMLEventReader eventReader, final Origin origin) {
        try {
            final StartElement rootElementStartEvent = this.seekRootElementStartEvent(eventReader, origin);
            return this.doBind(eventReader, rootElementStartEvent, origin);
        }
        finally {
            try {
                eventReader.close();
            }
            catch (final Exception e) {
                AbstractBinder.log.debug("Unable to close StAX reader", e);
            }
        }
    }
    
    private XMLInputFactory staxFactory() {
        if (this.staxFactory == null) {
            this.staxFactory = this.buildStaxFactory();
        }
        return this.staxFactory;
    }
    
    private XMLInputFactory buildStaxFactory() {
        final XMLInputFactory staxFactory = XMLInputFactory.newInstance();
        staxFactory.setXMLResolver(this.xmlResourceResolver);
        return staxFactory;
    }
    
    protected StartElement seekRootElementStartEvent(final XMLEventReader staxEventReader, final Origin origin) {
        XMLEvent rootElementStartEvent;
        try {
            for (rootElementStartEvent = staxEventReader.peek(); rootElementStartEvent != null && !rootElementStartEvent.isStartElement(); rootElementStartEvent = staxEventReader.peek()) {
                staxEventReader.nextEvent();
            }
        }
        catch (final Exception e) {
            throw new MappingException("Error accessing StAX stream", e, origin);
        }
        if (rootElementStartEvent == null) {
            throw new MappingException("Could not locate root element", origin);
        }
        return rootElementStartEvent.asStartElement();
    }
    
    protected abstract <X extends T> Binding<X> doBind(final XMLEventReader p0, final StartElement p1, final Origin p2);
    
    protected static boolean hasNamespace(final StartElement startElement) {
        return StringHelper.isNotEmpty(startElement.getName().getNamespaceURI());
    }
    
    protected <X extends T> X jaxb(final XMLEventReader reader, final Schema xsd, final JAXBContext jaxbContext, final Origin origin) {
        final ContextProvidingValidationEventHandler handler = new ContextProvidingValidationEventHandler();
        try {
            final Unmarshaller unmarshaller = jaxbContext.createUnmarshaller();
            if (this.isValidationEnabled()) {
                unmarshaller.setSchema(xsd);
            }
            else {
                unmarshaller.setSchema(null);
            }
            unmarshaller.setEventHandler(handler);
            return (X)unmarshaller.unmarshal(reader);
        }
        catch (final JAXBException e) {
            throw new MappingException("Unable to perform unmarshalling at line number " + handler.getLineNumber() + " and column " + handler.getColumnNumber() + ". Message: " + handler.getMessage(), (Throwable)e, origin);
        }
    }
    
    static {
        log = Logger.getLogger(AbstractBinder.class);
    }
}
