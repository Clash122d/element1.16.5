// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.internal.stax;

import javax.xml.stream.events.EndElement;
import java.util.ArrayList;
import javax.xml.stream.events.Namespace;
import javax.xml.stream.events.Attribute;
import java.util.List;
import java.util.Iterator;
import javax.xml.namespace.QName;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.xsd.MappingXsdSupport;
import javax.xml.stream.events.StartElement;
import javax.xml.stream.XMLStreamException;
import javax.xml.stream.events.XMLEvent;
import javax.xml.stream.XMLEventReader;
import javax.xml.stream.XMLEventFactory;
import javax.xml.stream.util.EventReaderDelegate;

public class JpaOrmXmlEventReader extends EventReaderDelegate
{
    private static final String ROOT_ELEMENT_NAME = "entity-mappings";
    private static final String VERSION_ATTRIBUTE_NAME = "version";
    private final XMLEventFactory xmlEventFactory;
    
    public JpaOrmXmlEventReader(final XMLEventReader reader) {
        this(reader, XMLEventFactory.newInstance());
    }
    
    public JpaOrmXmlEventReader(final XMLEventReader reader, final XMLEventFactory xmlEventFactory) {
        super(reader);
        this.xmlEventFactory = xmlEventFactory;
    }
    
    @Override
    public XMLEvent peek() throws XMLStreamException {
        return this.wrap(super.peek());
    }
    
    @Override
    public XMLEvent nextEvent() throws XMLStreamException {
        return this.wrap(super.nextEvent());
    }
    
    private XMLEvent wrap(final XMLEvent event) {
        if (event != null) {
            if (event.isStartElement()) {
                return this.wrap(event.asStartElement());
            }
            if (event.isEndElement()) {
                return this.wrap(event.asEndElement());
            }
        }
        return event;
    }
    
    private StartElement wrap(final StartElement startElement) {
        final List<Attribute> newElementAttributeList = this.mapAttributes(startElement);
        final List<Namespace> newNamespaceList = this.mapNamespaces(startElement);
        this.xmlEventFactory.setLocation(startElement.getLocation());
        final XMLEventFactory xmlEventFactory = this.xmlEventFactory;
        final MappingXsdSupport instance = MappingXsdSupport.INSTANCE;
        return xmlEventFactory.createStartElement(new QName(MappingXsdSupport.latestJpaDescriptor().getNamespaceUri(), startElement.getName().getLocalPart()), newElementAttributeList.iterator(), newNamespaceList.iterator());
    }
    
    private List<Attribute> mapAttributes(final StartElement startElement) {
        final List<Attribute> mappedAttributes = new ArrayList<Attribute>();
        final Iterator<Attribute> existingAttributesIterator = this.existingXmlAttributesIterator(startElement);
        while (existingAttributesIterator.hasNext()) {
            final Attribute originalAttribute = existingAttributesIterator.next();
            final Attribute attributeToUse = this.mapAttribute(startElement, originalAttribute);
            mappedAttributes.add(attributeToUse);
        }
        return mappedAttributes;
    }
    
    private Iterator<Attribute> existingXmlAttributesIterator(final StartElement startElement) {
        return startElement.getAttributes();
    }
    
    private Attribute mapAttribute(final StartElement startElement, final Attribute originalAttribute) {
        if (!"entity-mappings".equals(startElement.getName().getLocalPart()) || !"version".equals(originalAttribute.getName().getLocalPart())) {
            return originalAttribute;
        }
        final String specifiedVersion = originalAttribute.getValue();
        if (!MappingXsdSupport.isValidJpaVersion(specifiedVersion)) {
            throw new BadVersionException(specifiedVersion);
        }
        return this.xmlEventFactory.createAttribute("version", MappingXsdSupport.latestJpaDescriptor().getVersion());
    }
    
    private List<Namespace> mapNamespaces(final StartElement startElement) {
        return this.mapNamespaces(this.existingXmlNamespacesIterator(startElement));
    }
    
    private List<Namespace> mapNamespaces(final Iterator<Namespace> originalNamespaceIterator) {
        final List<Namespace> mappedNamespaces = new ArrayList<Namespace>();
        while (originalNamespaceIterator.hasNext()) {
            final Namespace originalNamespace = originalNamespaceIterator.next();
            final Namespace mappedNamespace = this.mapNamespace(originalNamespace);
            mappedNamespaces.add(mappedNamespace);
        }
        if (mappedNamespaces.isEmpty()) {
            final List<Namespace> list = mappedNamespaces;
            final XMLEventFactory xmlEventFactory = this.xmlEventFactory;
            final MappingXsdSupport instance = MappingXsdSupport.INSTANCE;
            list.add(xmlEventFactory.createNamespace(MappingXsdSupport.latestJpaDescriptor().getNamespaceUri()));
        }
        return mappedNamespaces;
    }
    
    private Iterator<Namespace> existingXmlNamespacesIterator(final StartElement startElement) {
        return startElement.getNamespaces();
    }
    
    private Namespace mapNamespace(final Namespace originalNamespace) {
        if (MappingXsdSupport.shouldBeMappedToLatestJpaDescriptor(originalNamespace.getNamespaceURI())) {
            final XMLEventFactory xmlEventFactory = this.xmlEventFactory;
            final String prefix = originalNamespace.getPrefix();
            final MappingXsdSupport instance = MappingXsdSupport.INSTANCE;
            return xmlEventFactory.createNamespace(prefix, MappingXsdSupport.latestJpaDescriptor().getNamespaceUri());
        }
        return originalNamespace;
    }
    
    private XMLEvent wrap(final EndElement endElement) {
        final List<Namespace> targetNamespaces = this.mapNamespaces(this.existingXmlNamespacesIterator(endElement));
        this.xmlEventFactory.setLocation(endElement.getLocation());
        final XMLEventFactory xmlEventFactory = this.xmlEventFactory;
        final MappingXsdSupport instance = MappingXsdSupport.INSTANCE;
        return xmlEventFactory.createEndElement(new QName(MappingXsdSupport.latestJpaDescriptor().getNamespaceUri(), endElement.getName().getLocalPart()), targetNamespaces.iterator());
    }
    
    private Iterator<Namespace> existingXmlNamespacesIterator(final EndElement endElement) {
        return endElement.getNamespaces();
    }
    
    public static class BadVersionException extends RuntimeException
    {
        private final String requestedVersion;
        
        public BadVersionException(final String requestedVersion) {
            this.requestedVersion = requestedVersion;
        }
        
        public String getRequestedVersion() {
            return this.requestedVersion;
        }
    }
}
