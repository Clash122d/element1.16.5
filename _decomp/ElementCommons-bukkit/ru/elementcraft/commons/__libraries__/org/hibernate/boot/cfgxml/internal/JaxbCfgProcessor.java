// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.cfgxml.internal;

import java.util.List;
import java.util.Iterator;
import javax.xml.namespace.QName;
import javax.xml.stream.events.Namespace;
import java.util.ArrayList;
import javax.xml.stream.XMLEventFactory;
import javax.xml.stream.util.EventReaderDelegate;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.ValidationEventLocator;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.ValidationEvent;
import java.net.URL;
import java.io.IOException;
import org.xml.sax.SAXException;
import javax.xml.transform.Source;
import javax.xml.validation.SchemaFactory;
import javax.xml.transform.stream.StreamSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.xml.XsdException;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import javax.xml.stream.events.StartElement;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.Unmarshaller;
import javax.xml.stream.events.XMLEvent;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.JAXBException;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.config.ConfigurationException;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.ValidationEventHandler;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.JAXBContext;
import javax.xml.stream.XMLResolver;
import javax.xml.stream.XMLEventReader;
import javax.xml.stream.XMLStreamException;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.cfg.spi.JaxbCfgHibernateConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.Origin;
import java.io.InputStream;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.ResourceStreamLocator;
import javax.xml.validation.Schema;
import javax.xml.stream.XMLInputFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.internal.stax.LocalXmlResourceResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoaderService;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;

public class JaxbCfgProcessor
{
    private static final Logger log;
    public static final String HIBERNATE_CONFIGURATION_URI = "http://www.hibernate.org/xsd/orm/cfg";
    private final ClassLoaderService classLoaderService;
    private final LocalXmlResourceResolver xmlResourceResolver;
    private XMLInputFactory staxFactory;
    private Schema schema;
    
    public JaxbCfgProcessor(final ClassLoaderService classLoaderService) {
        this.classLoaderService = classLoaderService;
        this.xmlResourceResolver = new LocalXmlResourceResolver(classLoaderService);
    }
    
    public JaxbCfgHibernateConfiguration unmarshal(final InputStream stream, final Origin origin) {
        try {
            final XMLEventReader staxReader = this.staxFactory().createXMLEventReader(stream);
            try {
                return this.unmarshal(staxReader, origin);
            }
            finally {
                try {
                    staxReader.close();
                }
                catch (final Exception ex) {}
            }
        }
        catch (final XMLStreamException e) {
            throw new HibernateException("Unable to create StAX reader", e);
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
    
    private JaxbCfgHibernateConfiguration unmarshal(XMLEventReader staxEventReader, final Origin origin) {
        XMLEvent event;
        try {
            for (event = staxEventReader.peek(); event != null && !event.isStartElement(); event = staxEventReader.peek()) {
                staxEventReader.nextEvent();
            }
        }
        catch (final Exception e) {
            throw new HibernateException("Error accessing StAX stream", e);
        }
        if (event == null) {
            throw new HibernateException("Could not locate root element");
        }
        if (!this.isNamespaced(event.asStartElement())) {
            JaxbCfgProcessor.log.debug("cfg.xml document did not define namespaces; wrapping in custom event reader to introduce namespace information");
            staxEventReader = new NamespaceAddingEventReader(staxEventReader, "http://www.hibernate.org/xsd/orm/cfg");
        }
        final ContextProvidingValidationEventHandler handler = new ContextProvidingValidationEventHandler();
        try {
            final JAXBContext jaxbContext = JAXBContext.newInstance(JaxbCfgHibernateConfiguration.class);
            final Unmarshaller unmarshaller = jaxbContext.createUnmarshaller();
            unmarshaller.setSchema(this.schema());
            unmarshaller.setEventHandler(handler);
            return (JaxbCfgHibernateConfiguration)unmarshaller.unmarshal(staxEventReader);
        }
        catch (final JAXBException e2) {
            throw new ConfigurationException("Unable to perform unmarshalling at line number " + handler.getLineNumber() + " and column " + handler.getColumnNumber() + " in " + origin.getType().name() + " " + origin.getName() + ". Message: " + handler.getMessage(), (Throwable)e2);
        }
    }
    
    private boolean isNamespaced(final StartElement startElement) {
        return StringHelper.isNotEmpty(startElement.getName().getNamespaceURI());
    }
    
    private Schema schema() {
        if (this.schema == null) {
            this.schema = this.resolveLocalSchema("ru/elementcraft/commons/__libraries__/org/hibernate/hibernate-configuration-4.0.xsd");
        }
        return this.schema;
    }
    
    private Schema resolveLocalSchema(final String schemaName) {
        return this.resolveLocalSchema(schemaName, "http://www.w3.org/2001/XMLSchema");
    }
    
    private Schema resolveLocalSchema(final String schemaName, final String schemaLanguage) {
        final URL url = this.classLoaderService.locateResource(schemaName);
        if (url == null) {
            throw new XsdException("Unable to locate schema [" + schemaName + "] via classpath", schemaName);
        }
        try {
            final InputStream schemaStream = url.openStream();
            try {
                final StreamSource source = new StreamSource(url.openStream());
                final SchemaFactory schemaFactory = SchemaFactory.newInstance(schemaLanguage);
                return schemaFactory.newSchema(source);
            }
            catch (final SAXException | IOException e) {
                throw new XsdException("Unable to load schema [" + schemaName, (Throwable)e, schemaName);
            }
            finally {
                try {
                    schemaStream.close();
                }
                catch (final IOException e2) {
                    JaxbCfgProcessor.log.debugf("Problem closing schema stream [%s]", e2.toString());
                }
            }
        }
        catch (final IOException e3) {
            throw new XsdException("Stream error handling schema url [" + url.toExternalForm(), schemaName);
        }
    }
    
    static {
        log = Logger.getLogger(JaxbCfgProcessor.class);
    }
    
    static class ContextProvidingValidationEventHandler implements ValidationEventHandler
    {
        private int lineNumber;
        private int columnNumber;
        private String message;
        
        @Override
        public boolean handleEvent(final ValidationEvent validationEvent) {
            final ValidationEventLocator locator = validationEvent.getLocator();
            this.lineNumber = locator.getLineNumber();
            this.columnNumber = locator.getColumnNumber();
            this.message = validationEvent.getMessage();
            return false;
        }
        
        public int getLineNumber() {
            return this.lineNumber;
        }
        
        public int getColumnNumber() {
            return this.columnNumber;
        }
        
        public String getMessage() {
            return this.message;
        }
    }
    
    public static class NamespaceAddingEventReader extends EventReaderDelegate
    {
        private final XMLEventFactory xmlEventFactory;
        private final String namespaceUri;
        
        public NamespaceAddingEventReader(final XMLEventReader reader, final String namespaceUri) {
            this(reader, XMLEventFactory.newInstance(), namespaceUri);
        }
        
        public NamespaceAddingEventReader(final XMLEventReader reader, final XMLEventFactory xmlEventFactory, final String namespaceUri) {
            super(reader);
            this.xmlEventFactory = xmlEventFactory;
            this.namespaceUri = namespaceUri;
        }
        
        private StartElement withNamespace(final StartElement startElement) {
            final List<Namespace> namespaces = new ArrayList<Namespace>();
            namespaces.add(this.xmlEventFactory.createNamespace("", this.namespaceUri));
            final Iterator<?> originalNamespaces = startElement.getNamespaces();
            while (originalNamespaces.hasNext()) {
                namespaces.add((Namespace)originalNamespaces.next());
            }
            return this.xmlEventFactory.createStartElement(new QName(this.namespaceUri, startElement.getName().getLocalPart()), startElement.getAttributes(), namespaces.iterator());
        }
        
        @Override
        public XMLEvent nextEvent() throws XMLStreamException {
            final XMLEvent event = super.nextEvent();
            if (event.isStartElement()) {
                return this.withNamespace(event.asStartElement());
            }
            return event;
        }
        
        @Override
        public XMLEvent peek() throws XMLStreamException {
            final XMLEvent event = super.peek();
            if (event.isStartElement()) {
                return this.withNamespace(event.asStartElement());
            }
            return event;
        }
    }
}
