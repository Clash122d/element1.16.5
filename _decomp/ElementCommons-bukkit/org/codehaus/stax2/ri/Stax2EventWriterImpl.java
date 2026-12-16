// 
// Decompiled by Procyon v0.6.0
// 

package org.codehaus.stax2.ri;

import javax.xml.namespace.NamespaceContext;
import javax.xml.stream.XMLEventReader;
import javax.xml.stream.events.Characters;
import java.util.Iterator;
import javax.xml.stream.events.StartElement;
import javax.xml.namespace.QName;
import javax.xml.stream.XMLStreamException;
import org.codehaus.stax2.evt.XMLEvent2;
import javax.xml.stream.events.ProcessingInstruction;
import javax.xml.stream.events.EntityReference;
import javax.xml.stream.events.DTD;
import javax.xml.stream.events.Comment;
import javax.xml.stream.events.StartDocument;
import javax.xml.stream.events.Namespace;
import javax.xml.stream.events.Attribute;
import javax.xml.stream.events.XMLEvent;
import org.codehaus.stax2.XMLStreamWriter2;
import javax.xml.stream.XMLStreamConstants;
import javax.xml.stream.XMLEventWriter;

public class Stax2EventWriterImpl implements XMLEventWriter, XMLStreamConstants
{
    protected final XMLStreamWriter2 _writer;
    
    public Stax2EventWriterImpl(final XMLStreamWriter2 sw) {
        this._writer = sw;
    }
    
    @Override
    public void add(final XMLEvent event) throws XMLStreamException {
        switch (event.getEventType()) {
            case 10: {
                final Attribute attr = (Attribute)event;
                final QName name = attr.getName();
                this._writer.writeAttribute(name.getPrefix(), name.getNamespaceURI(), name.getLocalPart(), attr.getValue());
                break;
            }
            case 8: {
                this._writer.writeEndDocument();
                break;
            }
            case 2: {
                this._writer.writeEndElement();
                break;
            }
            case 13: {
                final Namespace ns = (Namespace)event;
                this._writer.writeNamespace(ns.getPrefix(), ns.getNamespaceURI());
                break;
            }
            case 7: {
                final StartDocument sd = (StartDocument)event;
                if (!sd.encodingSet()) {
                    this._writer.writeStartDocument(sd.getVersion());
                }
                else {
                    this._writer.writeStartDocument(sd.getCharacterEncodingScheme(), sd.getVersion());
                }
                break;
            }
            case 1: {
                final StartElement se = event.asStartElement();
                final QName n = se.getName();
                this._writer.writeStartElement(n.getPrefix(), n.getLocalPart(), n.getNamespaceURI());
                Iterator<?> it = se.getNamespaces();
                while (it.hasNext()) {
                    final Namespace ns2 = (Namespace)it.next();
                    this.add(ns2);
                }
                it = se.getAttributes();
                while (it.hasNext()) {
                    final Attribute attr2 = (Attribute)it.next();
                    this.add(attr2);
                }
                break;
            }
            case 4: {
                final Characters ch = event.asCharacters();
                final String text = ch.getData();
                if (ch.isCData()) {
                    this._writer.writeCData(text);
                }
                else {
                    this._writer.writeCharacters(text);
                }
                break;
            }
            case 12: {
                this._writer.writeCData(event.asCharacters().getData());
                break;
            }
            case 5: {
                this._writer.writeComment(((Comment)event).getText());
                break;
            }
            case 11: {
                this._writer.writeDTD(((DTD)event).getDocumentTypeDeclaration());
                break;
            }
            case 9: {
                this._writer.writeEntityRef(((EntityReference)event).getName());
                break;
            }
            case 3: {
                final ProcessingInstruction pi = (ProcessingInstruction)event;
                this._writer.writeProcessingInstruction(pi.getTarget(), pi.getData());
                break;
            }
            default: {
                if (event instanceof XMLEvent2) {
                    ((XMLEvent2)event).writeUsing(this._writer);
                    break;
                }
                throw new XMLStreamException("Don't know how to output event " + event);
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
        this._writer.close();
    }
    
    @Override
    public void flush() throws XMLStreamException {
        this._writer.flush();
    }
    
    @Override
    public NamespaceContext getNamespaceContext() {
        return this._writer.getNamespaceContext();
    }
    
    @Override
    public String getPrefix(final String uri) throws XMLStreamException {
        return this._writer.getPrefix(uri);
    }
    
    @Override
    public void setDefaultNamespace(final String uri) throws XMLStreamException {
        this._writer.setDefaultNamespace(uri);
    }
    
    @Override
    public void setNamespaceContext(final NamespaceContext ctxt) throws XMLStreamException {
        this._writer.setNamespaceContext(ctxt);
    }
    
    @Override
    public void setPrefix(final String prefix, final String uri) throws XMLStreamException {
        this._writer.setPrefix(prefix, uri);
    }
}
