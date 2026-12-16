// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.ext.stax;

import org.apache.xml.security.stax.impl.stax.XMLSecAttributeImpl;
import org.apache.xml.security.stax.impl.stax.XMLSecEntityDeclarationImpl;
import java.util.Arrays;
import java.util.Collection;
import javax.xml.namespace.QName;
import javax.xml.stream.XMLStreamException;
import java.util.List;
import org.apache.xml.security.stax.impl.stax.XMLSecDTDImpl;
import javax.xml.stream.events.EntityDeclaration;
import org.apache.xml.security.stax.impl.stax.XMLSecEntityReferenceImpl;
import org.apache.xml.security.stax.impl.stax.XMLSecEndDocumentImpl;
import org.apache.xml.security.stax.impl.stax.XMLSecStartDocumentImpl;
import org.apache.xml.security.stax.impl.stax.XMLSecCommentImpl;
import org.apache.xml.security.stax.impl.stax.XMLSecCharactersImpl;
import org.apache.xml.security.stax.impl.stax.XMLSecProcessingInstructionImpl;
import org.apache.xml.security.stax.impl.stax.XMLSecEndElementImpl;
import org.apache.xml.security.stax.impl.stax.XMLSecStartElementImpl;
import org.apache.xml.security.stax.impl.stax.XMLSecNamespaceImpl;
import java.util.ArrayList;
import javax.xml.stream.XMLStreamReader;

public final class XMLSecEventFactory
{
    private XMLSecEventFactory() {
    }
    
    public static XMLSecEvent allocate(final XMLStreamReader xmlStreamReader, final XMLSecStartElement parentXMLSecStartElement) throws XMLStreamException {
        switch (xmlStreamReader.getEventType()) {
            case 1: {
                List<XMLSecAttribute> comparableAttributes = null;
                final int attributeCount = xmlStreamReader.getAttributeCount();
                if (attributeCount > 0) {
                    comparableAttributes = new ArrayList<XMLSecAttribute>(attributeCount);
                    for (int i = 0; i < attributeCount; ++i) {
                        comparableAttributes.add(createXMLSecAttribute(xmlStreamReader.getAttributeName(i), xmlStreamReader.getAttributeValue(i)));
                    }
                }
                List<XMLSecNamespace> comparableNamespaces = null;
                final int namespaceCount = xmlStreamReader.getNamespaceCount();
                if (namespaceCount > 0) {
                    comparableNamespaces = new ArrayList<XMLSecNamespace>(namespaceCount);
                    for (int j = 0; j < namespaceCount; ++j) {
                        comparableNamespaces.add(XMLSecNamespaceImpl.getInstance(xmlStreamReader.getNamespacePrefix(j), xmlStreamReader.getNamespaceURI(j)));
                    }
                }
                return new XMLSecStartElementImpl(xmlStreamReader.getName(), comparableAttributes, comparableNamespaces, parentXMLSecStartElement);
            }
            case 2: {
                return new XMLSecEndElementImpl(xmlStreamReader.getName(), parentXMLSecStartElement);
            }
            case 3: {
                return new XMLSecProcessingInstructionImpl(xmlStreamReader.getPITarget(), xmlStreamReader.getPIData(), parentXMLSecStartElement);
            }
            case 4: {
                final char[] text = new char[xmlStreamReader.getTextLength()];
                xmlStreamReader.getTextCharacters(0, text, 0, xmlStreamReader.getTextLength());
                return new XMLSecCharactersImpl(text, false, false, xmlStreamReader.isWhiteSpace(), parentXMLSecStartElement);
            }
            case 5: {
                return new XMLSecCommentImpl(xmlStreamReader.getText(), parentXMLSecStartElement);
            }
            case 6: {
                return new XMLSecCharactersImpl(xmlStreamReader.getText(), false, true, xmlStreamReader.isWhiteSpace(), parentXMLSecStartElement);
            }
            case 7: {
                final String systemId = (xmlStreamReader.getLocation() != null) ? xmlStreamReader.getLocation().getSystemId() : null;
                return new XMLSecStartDocumentImpl(systemId, xmlStreamReader.getCharacterEncodingScheme(), xmlStreamReader.standaloneSet() ? Boolean.valueOf(xmlStreamReader.isStandalone()) : null, xmlStreamReader.getVersion());
            }
            case 8: {
                return new XMLSecEndDocumentImpl();
            }
            case 9: {
                return new XMLSecEntityReferenceImpl(xmlStreamReader.getLocalName(), null, parentXMLSecStartElement);
            }
            case 10: {
                throw new UnsupportedOperationException("Attribute event not supported");
            }
            case 11: {
                return new XMLSecDTDImpl(xmlStreamReader.getText(), parentXMLSecStartElement);
            }
            case 12: {
                return new XMLSecCharactersImpl(xmlStreamReader.getText(), false, false, xmlStreamReader.isWhiteSpace(), parentXMLSecStartElement);
            }
            case 13: {
                throw new UnsupportedOperationException("Namespace event not supported");
            }
            case 14: {
                throw new UnsupportedOperationException("NotationDeclaration event not supported");
            }
            case 15: {
                throw new UnsupportedOperationException("Entity declaration event not supported");
            }
            default: {
                throw new IllegalArgumentException("Unknown XML event occurred");
            }
        }
    }
    
    public static XMLSecStartElement createXmlSecStartElement(final QName name, final List<XMLSecAttribute> attributes, final List<XMLSecNamespace> namespaces) {
        return new XMLSecStartElementImpl(name, attributes, namespaces);
    }
    
    public static XMLSecStartElement createXmlSecStartElement(final QName name, final Collection<XMLSecAttribute> attributes, final Collection<XMLSecNamespace> namespaces) {
        return new XMLSecStartElementImpl(name, attributes, namespaces);
    }
    
    public static XMLSecEndElement createXmlSecEndElement(final QName name) {
        return new XMLSecEndElementImpl(name, null);
    }
    
    public static XMLSecStartDocument createXmlSecStartDocument(final String systemId, final String characterEncodingScheme, final Boolean standAlone, final String version) {
        return new XMLSecStartDocumentImpl(systemId, characterEncodingScheme, standAlone, version);
    }
    
    public static XMLSecEndDocument createXMLSecEndDocument() {
        return new XMLSecEndDocumentImpl();
    }
    
    public static XMLSecCharacters createXmlSecCharacters(final String data) {
        return new XMLSecCharactersImpl(data, false, false, false, null);
    }
    
    public static XMLSecCharacters createXmlSecCharacters(final char[] text) {
        return new XMLSecCharactersImpl(text, false, false, false, null);
    }
    
    public static XMLSecCharacters createXmlSecCharacters(final char[] text, final int off, final int len) {
        return new XMLSecCharactersImpl(Arrays.copyOfRange(text, off, off + len), false, false, false, null);
    }
    
    public static XMLSecComment createXMLSecComment(final String data) {
        return new XMLSecCommentImpl(data, null);
    }
    
    public static XMLSecProcessingInstruction createXMLSecProcessingInstruction(final String target, final String data) {
        return new XMLSecProcessingInstructionImpl(target, data, null);
    }
    
    public static XMLSecCharacters createXMLSecCData(final String data) {
        return new XMLSecCharactersImpl(data, true, false, false, null);
    }
    
    public static XMLSecDTD createXMLSecDTD(final String dtd) {
        return new XMLSecDTDImpl(dtd, null);
    }
    
    public static XMLSecEntityReference createXMLSecEntityReference(final String name, final EntityDeclaration entityDeclaration) {
        return new XMLSecEntityReferenceImpl(name, entityDeclaration, null);
    }
    
    public static XMLSecEntityDeclaration createXmlSecEntityDeclaration(final String name) {
        return new XMLSecEntityDeclarationImpl(name);
    }
    
    public static XMLSecAttribute createXMLSecAttribute(final QName name, final String value) {
        return new XMLSecAttributeImpl(name, value);
    }
    
    public static XMLSecNamespace createXMLSecNamespace(final String prefix, final String uri) {
        return XMLSecNamespaceImpl.getInstance(prefix, uri);
    }
}
