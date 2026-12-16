// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.impl;

import javax.xml.namespace.NamespaceContext;
import javax.xml.stream.XMLEventReader;
import org.apache.xml.security.stax.ext.stax.XMLSecCharacters;
import org.apache.xml.security.stax.ext.stax.XMLSecNamespace;
import java.util.List;
import javax.xml.namespace.QName;
import org.apache.xml.security.stax.ext.stax.XMLSecStartElement;
import javax.xml.stream.XMLStreamException;
import javax.xml.stream.events.DTD;
import javax.xml.stream.events.Attribute;
import javax.xml.stream.events.EntityReference;
import javax.xml.stream.events.StartDocument;
import javax.xml.stream.events.Comment;
import javax.xml.stream.events.ProcessingInstruction;
import org.apache.xml.security.stax.ext.stax.XMLSecAttribute;
import javax.xml.stream.events.Namespace;
import org.apache.xml.security.stax.ext.stax.XMLSecEvent;
import javax.xml.stream.events.XMLEvent;
import javax.xml.stream.XMLStreamWriter;
import javax.xml.stream.XMLEventWriter;

public class XMLSecurityEventWriter implements XMLEventWriter
{
    private final XMLStreamWriter xmlStreamWriter;
    
    public XMLSecurityEventWriter(final XMLStreamWriter xmlStreamWriter) {
        this.xmlStreamWriter = xmlStreamWriter;
    }
    
    @Override
    public void add(final XMLEvent event) throws XMLStreamException {
        if (!(event instanceof XMLSecEvent)) {
            throw new IllegalArgumentException("XMLEvent must be an instance of XMLSecEvent");
        }
        final XMLSecEvent xmlSecEvent = (XMLSecEvent)event;
        switch (xmlSecEvent.getEventType()) {
            case 1: {
                final XMLSecStartElement xmlSecStartElement = xmlSecEvent.asStartElement();
                final QName n = xmlSecStartElement.getName();
                this.xmlStreamWriter.writeStartElement(n.getPrefix(), n.getLocalPart(), n.getNamespaceURI());
                final List<XMLSecNamespace> xmlSecNamespaces = xmlSecStartElement.getOnElementDeclaredNamespaces();
                for (int i = 0; i < xmlSecNamespaces.size(); ++i) {
                    final Namespace namespace = xmlSecNamespaces.get(i);
                    this.add(namespace);
                }
                final List<XMLSecAttribute> xmlSecAttributes = xmlSecStartElement.getOnElementDeclaredAttributes();
                for (int j = 0; j < xmlSecAttributes.size(); ++j) {
                    final XMLSecAttribute xmlSecAttribute = xmlSecAttributes.get(j);
                    this.add(xmlSecAttribute);
                }
                break;
            }
            case 2: {
                this.xmlStreamWriter.writeEndElement();
                break;
            }
            case 3: {
                final ProcessingInstruction pi = (ProcessingInstruction)xmlSecEvent;
                this.xmlStreamWriter.writeProcessingInstruction(pi.getTarget(), pi.getData());
                break;
            }
            case 4: {
                final XMLSecCharacters characters = xmlSecEvent.asCharacters();
                if (!characters.isCData()) {
                    final char[] text = characters.getText();
                    this.xmlStreamWriter.writeCharacters(text, 0, text.length);
                    break;
                }
                this.xmlStreamWriter.writeCData(characters.getData());
                break;
            }
            case 5: {
                this.xmlStreamWriter.writeComment(((Comment)xmlSecEvent).getText());
                break;
            }
            case 7: {
                final StartDocument startDocument = (StartDocument)xmlSecEvent;
                if (!startDocument.encodingSet()) {
                    this.xmlStreamWriter.writeStartDocument(startDocument.getVersion());
                    break;
                }
                this.xmlStreamWriter.writeStartDocument(startDocument.getCharacterEncodingScheme(), startDocument.getVersion());
                break;
            }
            case 8: {
                this.xmlStreamWriter.writeEndDocument();
                break;
            }
            case 9: {
                this.xmlStreamWriter.writeEntityRef(((EntityReference)xmlSecEvent).getName());
                break;
            }
            case 10: {
                final Attribute attribute = (Attribute)xmlSecEvent;
                final QName name = attribute.getName();
                this.xmlStreamWriter.writeAttribute(name.getPrefix(), name.getNamespaceURI(), name.getLocalPart(), attribute.getValue());
                break;
            }
            case 11: {
                this.xmlStreamWriter.writeDTD(((DTD)xmlSecEvent).getDocumentTypeDeclaration());
                break;
            }
            case 12: {
                this.xmlStreamWriter.writeCData(xmlSecEvent.asCharacters().getData());
                break;
            }
            case 13: {
                final Namespace ns = (Namespace)xmlSecEvent;
                this.xmlStreamWriter.writeNamespace(ns.getPrefix(), ns.getNamespaceURI());
                break;
            }
            default: {
                throw new XMLStreamException("Illegal event");
            }
        }
    }
    
    @Override
    public void add(final XMLEventReader reader) throws XMLStreamException {
        while (reader.hasNext()) {
            this.add(reader.nextEvent());
        }
    }
    
    @Override
    public void close() throws XMLStreamException {
        this.xmlStreamWriter.close();
    }
    
    @Override
    public void flush() throws XMLStreamException {
        this.xmlStreamWriter.flush();
    }
    
    @Override
    public NamespaceContext getNamespaceContext() {
        return this.xmlStreamWriter.getNamespaceContext();
    }
    
    @Override
    public String getPrefix(final String uri) throws XMLStreamException {
        return this.xmlStreamWriter.getPrefix(uri);
    }
    
    @Override
    public void setDefaultNamespace(final String uri) throws XMLStreamException {
        this.xmlStreamWriter.setDefaultNamespace(uri);
    }
    
    @Override
    public void setNamespaceContext(final NamespaceContext namespaceContext) throws XMLStreamException {
        this.xmlStreamWriter.setNamespaceContext(namespaceContext);
    }
    
    @Override
    public void setPrefix(final String prefix, final String uri) throws XMLStreamException {
        this.xmlStreamWriter.setPrefix(prefix, uri);
    }
}
