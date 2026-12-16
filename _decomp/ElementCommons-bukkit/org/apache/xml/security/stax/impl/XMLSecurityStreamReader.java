// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.impl;

import javax.xml.stream.events.ProcessingInstruction;
import javax.xml.stream.Location;
import javax.xml.stream.events.Comment;
import javax.xml.stream.events.DTD;
import javax.xml.stream.events.EntityReference;
import javax.xml.namespace.NamespaceContext;
import org.apache.xml.security.stax.ext.stax.XMLSecNamespace;
import javax.xml.stream.events.Namespace;
import java.util.Iterator;
import org.apache.xml.security.stax.ext.stax.XMLSecAttribute;
import javax.xml.stream.events.Attribute;
import javax.xml.namespace.QName;
import org.apache.xml.security.stax.ext.stax.XMLSecStartElement;
import org.apache.xml.security.exceptions.XMLSecurityException;
import javax.xml.stream.XMLStreamException;
import javax.xml.stream.events.StartDocument;
import org.apache.xml.security.stax.ext.XMLSecurityProperties;
import org.apache.xml.security.stax.ext.stax.XMLSecEvent;
import org.apache.xml.security.stax.ext.InputProcessorChain;
import javax.xml.stream.XMLStreamReader;

public class XMLSecurityStreamReader implements XMLStreamReader
{
    private final InputProcessorChain inputProcessorChain;
    private XMLSecEvent currentXMLSecEvent;
    private final boolean skipDocumentEvents;
    private String version;
    private boolean standalone;
    private boolean standaloneSet;
    private String characterEncodingScheme;
    private static final String ERR_STATE_NOT_ELEM = "Current state not START_ELEMENT or END_ELEMENT";
    private static final String ERR_STATE_NOT_STELEM = "Current state not START_ELEMENT";
    private static final String ERR_STATE_NOT_PI = "Current state not PROCESSING_INSTRUCTION";
    private static final int MASK_GET_TEXT = 6768;
    
    public XMLSecurityStreamReader(final InputProcessorChain inputProcessorChain, final XMLSecurityProperties securityProperties) {
        this.inputProcessorChain = inputProcessorChain;
        this.skipDocumentEvents = securityProperties.isSkipDocumentEvents();
    }
    
    @Override
    public Object getProperty(final String name) throws IllegalArgumentException {
        if ("javax.xml.stream.isNamespaceAware".equals(name)) {
            return true;
        }
        return null;
    }
    
    @Override
    public int next() throws XMLStreamException {
        int eventType;
        try {
            this.inputProcessorChain.reset();
            this.currentXMLSecEvent = this.inputProcessorChain.processEvent();
            eventType = this.currentXMLSecEvent.getEventType();
            if (eventType == 7) {
                final StartDocument startDocument = (StartDocument)this.currentXMLSecEvent;
                this.version = startDocument.getVersion();
                if (startDocument.encodingSet()) {
                    this.characterEncodingScheme = startDocument.getCharacterEncodingScheme();
                }
                this.standalone = startDocument.isStandalone();
                this.standaloneSet = startDocument.standaloneSet();
                if (this.skipDocumentEvents) {
                    this.currentXMLSecEvent = this.inputProcessorChain.processEvent();
                    eventType = this.currentXMLSecEvent.getEventType();
                }
            }
        }
        catch (final XMLSecurityException e) {
            throw new XMLStreamException(e);
        }
        return eventType;
    }
    
    private XMLSecEvent getCurrentEvent() {
        return this.currentXMLSecEvent;
    }
    
    @Override
    public void require(final int type, final String namespaceURI, final String localName) throws XMLStreamException {
        final XMLSecEvent xmlSecEvent = this.getCurrentEvent();
        if (xmlSecEvent.getEventType() != type) {
            throw new XMLStreamException("Event type mismatch");
        }
        if (localName != null) {
            if (xmlSecEvent.getEventType() != 1 && xmlSecEvent.getEventType() != 2 && xmlSecEvent.getEventType() != 9) {
                throw new XMLStreamException("Expected non-null local name, but current token not a START_ELEMENT, END_ELEMENT or ENTITY_REFERENCE (was " + xmlSecEvent.getEventType() + ")");
            }
            final String n = this.getLocalName();
            if (!n.equals(localName)) {
                throw new XMLStreamException("Expected local name '" + localName + "'; current local name '" + n + "'.");
            }
        }
        if (namespaceURI != null) {
            if (xmlSecEvent.getEventType() != 1 && xmlSecEvent.getEventType() != 2) {
                throw new XMLStreamException("Expected non-null NS URI, but current token not a START_ELEMENT or END_ELEMENT (was " + xmlSecEvent.getEventType() + ")");
            }
            final String uri = this.getNamespaceURI();
            if (namespaceURI.length() == 0) {
                if (uri != null && uri.length() > 0) {
                    throw new XMLStreamException("Expected empty namespace, instead have '" + uri + "'.");
                }
            }
            else if (!namespaceURI.equals(uri)) {
                throw new XMLStreamException("Expected namespace '" + namespaceURI + "'; have '" + uri + "'.");
            }
        }
    }
    
    @Override
    public String getElementText() throws XMLStreamException {
        final XMLSecEvent xmlSecEvent = this.getCurrentEvent();
        if (xmlSecEvent.getEventType() != 1) {
            throw new XMLStreamException("Not positioned on a start element");
        }
        final StringBuilder stringBuilder = new StringBuilder();
        while (true) {
            final int type = this.next();
            switch (type) {
                case 2: {
                    return stringBuilder.toString();
                }
                case 3:
                case 5: {
                    continue;
                }
                case 4:
                case 6:
                case 9:
                case 12: {
                    stringBuilder.append(this.getText());
                    continue;
                }
                default: {
                    throw new XMLStreamException("Expected a text token, got " + type + ".");
                }
            }
        }
    }
    
    @Override
    public int nextTag() throws XMLStreamException {
        while (true) {
            final int next = this.next();
            switch (next) {
                case 3:
                case 5:
                case 6: {
                    continue;
                }
                case 4:
                case 12: {
                    if (this.isWhiteSpace()) {
                        continue;
                    }
                    throw new XMLStreamException("Received non-all-whitespace CHARACTERS or CDATA event in nextTag().");
                }
                case 1:
                case 2: {
                    return next;
                }
                default: {
                    throw new XMLStreamException("Received event " + next + ", instead of START_ELEMENT or END_ELEMENT.");
                }
            }
        }
    }
    
    @Override
    public boolean hasNext() throws XMLStreamException {
        return this.currentXMLSecEvent == null || this.currentXMLSecEvent.getEventType() != 8;
    }
    
    @Override
    public void close() throws XMLStreamException {
        try {
            this.inputProcessorChain.reset();
            this.inputProcessorChain.doFinal();
        }
        catch (final XMLSecurityException e) {
            throw new XMLStreamException(e);
        }
    }
    
    @Override
    public String getNamespaceURI(final String prefix) {
        final XMLSecEvent xmlSecEvent = this.getCurrentEvent();
        switch (xmlSecEvent.getEventType()) {
            case 1: {
                return xmlSecEvent.asStartElement().getNamespaceURI(prefix);
            }
            case 2: {
                final XMLSecStartElement xmlSecStartElement = xmlSecEvent.asEndElement().getParentXMLSecStartElement();
                if (xmlSecStartElement != null) {
                    return xmlSecStartElement.getNamespaceURI(prefix);
                }
                return null;
            }
            default: {
                throw new IllegalStateException("Current state not START_ELEMENT or END_ELEMENT");
            }
        }
    }
    
    @Override
    public boolean isStartElement() {
        return this.getCurrentEvent().isStartElement();
    }
    
    @Override
    public boolean isEndElement() {
        return this.getCurrentEvent().isEndElement();
    }
    
    @Override
    public boolean isCharacters() {
        return this.getCurrentEvent().isCharacters();
    }
    
    @Override
    public boolean isWhiteSpace() {
        final XMLSecEvent xmlSecEvent = this.getCurrentEvent();
        return xmlSecEvent.isCharacters() && xmlSecEvent.asCharacters().isWhiteSpace();
    }
    
    @Override
    public String getAttributeValue(final String namespaceURI, final String localName) {
        final XMLSecEvent xmlSecEvent = this.getCurrentEvent();
        if (xmlSecEvent.getEventType() != 1) {
            throw new IllegalStateException("Current state not START_ELEMENT");
        }
        final Attribute attribute = xmlSecEvent.asStartElement().getAttributeByName(new QName(namespaceURI, localName));
        if (attribute != null) {
            return attribute.getValue();
        }
        return null;
    }
    
    @Override
    public int getAttributeCount() {
        final XMLSecEvent xmlSecEvent = this.getCurrentEvent();
        if (xmlSecEvent.getEventType() != 1) {
            throw new IllegalStateException("Current state not START_ELEMENT");
        }
        return xmlSecEvent.asStartElement().getOnElementDeclaredAttributes().size();
    }
    
    @Override
    public QName getAttributeName(final int index) {
        final XMLSecEvent xmlSecEvent = this.getCurrentEvent();
        if (xmlSecEvent.getEventType() != 1) {
            throw new IllegalStateException("Current state not START_ELEMENT");
        }
        return xmlSecEvent.asStartElement().getOnElementDeclaredAttributes().get(index).getName();
    }
    
    @Override
    public String getAttributeNamespace(final int index) {
        final XMLSecEvent xmlSecEvent = this.getCurrentEvent();
        if (xmlSecEvent.getEventType() != 1) {
            throw new IllegalStateException("Current state not START_ELEMENT");
        }
        return xmlSecEvent.asStartElement().getOnElementDeclaredAttributes().get(index).getAttributeNamespace().getNamespaceURI();
    }
    
    @Override
    public String getAttributeLocalName(final int index) {
        final XMLSecEvent xmlSecEvent = this.getCurrentEvent();
        if (xmlSecEvent.getEventType() != 1) {
            throw new IllegalStateException("Current state not START_ELEMENT");
        }
        return xmlSecEvent.asStartElement().getOnElementDeclaredAttributes().get(index).getName().getLocalPart();
    }
    
    @Override
    public String getAttributePrefix(final int index) {
        final XMLSecEvent xmlSecEvent = this.getCurrentEvent();
        if (xmlSecEvent.getEventType() != 1) {
            throw new IllegalStateException("Current state not START_ELEMENT");
        }
        return xmlSecEvent.asStartElement().getOnElementDeclaredAttributes().get(index).getName().getPrefix();
    }
    
    @Override
    public String getAttributeType(final int index) {
        final XMLSecEvent xmlSecEvent = this.getCurrentEvent();
        if (xmlSecEvent.getEventType() != 1) {
            throw new IllegalStateException("Current state not START_ELEMENT");
        }
        return xmlSecEvent.asStartElement().getOnElementDeclaredAttributes().get(index).getDTDType();
    }
    
    @Override
    public String getAttributeValue(final int index) {
        final XMLSecEvent xmlSecEvent = this.getCurrentEvent();
        if (xmlSecEvent.getEventType() != 1) {
            throw new IllegalStateException("Current state not START_ELEMENT");
        }
        return xmlSecEvent.asStartElement().getOnElementDeclaredAttributes().get(index).getValue();
    }
    
    @Override
    public boolean isAttributeSpecified(final int index) {
        final XMLSecEvent xmlSecEvent = this.getCurrentEvent();
        if (xmlSecEvent.getEventType() != 1) {
            throw new IllegalStateException("Current state not START_ELEMENT");
        }
        return xmlSecEvent.asStartElement().getOnElementDeclaredAttributes().get(index).isSpecified();
    }
    
    @Override
    public int getNamespaceCount() {
        final XMLSecEvent xmlSecEvent = this.getCurrentEvent();
        switch (xmlSecEvent.getEventType()) {
            case 1: {
                return xmlSecEvent.asStartElement().getOnElementDeclaredNamespaces().size();
            }
            case 2: {
                int count = 0;
                final Iterator<Namespace> namespaceIterator = xmlSecEvent.asEndElement().getNamespaces();
                while (namespaceIterator.hasNext()) {
                    namespaceIterator.next();
                    ++count;
                }
                return count;
            }
            default: {
                throw new IllegalStateException("Current state not START_ELEMENT or END_ELEMENT");
            }
        }
    }
    
    @Override
    public String getNamespacePrefix(final int index) {
        final XMLSecEvent xmlSecEvent = this.getCurrentEvent();
        switch (xmlSecEvent.getEventType()) {
            case 1: {
                return xmlSecEvent.asStartElement().getOnElementDeclaredNamespaces().get(index).getPrefix();
            }
            case 2: {
                int count = 0;
                final Iterator<Namespace> namespaceIterator = xmlSecEvent.asEndElement().getNamespaces();
                while (namespaceIterator.hasNext()) {
                    final Namespace namespace = namespaceIterator.next();
                    if (count == index) {
                        return namespace.getPrefix();
                    }
                    ++count;
                }
                throw new ArrayIndexOutOfBoundsException(index);
            }
            default: {
                throw new IllegalStateException("Current state not START_ELEMENT or END_ELEMENT");
            }
        }
    }
    
    @Override
    public String getNamespaceURI(final int index) {
        final XMLSecEvent xmlSecEvent = this.getCurrentEvent();
        if (xmlSecEvent.getEventType() != 1) {
            throw new IllegalStateException("Current state not START_ELEMENT");
        }
        return xmlSecEvent.asStartElement().getOnElementDeclaredNamespaces().get(index).getNamespaceURI();
    }
    
    @Override
    public NamespaceContext getNamespaceContext() {
        final XMLSecEvent xmlSecEvent = this.getCurrentEvent();
        if (xmlSecEvent.getEventType() != 1) {
            throw new IllegalStateException("Current state not START_ELEMENT");
        }
        return xmlSecEvent.asStartElement().getNamespaceContext();
    }
    
    @Override
    public int getEventType() {
        final XMLSecEvent xmlSecEvent = this.getCurrentEvent();
        if (xmlSecEvent == null) {
            try {
                return this.next();
            }
            catch (final XMLStreamException e) {
                throw new IllegalStateException(e);
            }
        }
        if (xmlSecEvent.isCharacters() && xmlSecEvent.asCharacters().isIgnorableWhiteSpace()) {
            return 6;
        }
        return xmlSecEvent.getEventType();
    }
    
    @Override
    public String getText() {
        final XMLSecEvent xmlSecEvent = this.getCurrentEvent();
        switch (xmlSecEvent.getEventType()) {
            case 9: {
                return ((EntityReference)xmlSecEvent).getDeclaration().getReplacementText();
            }
            case 11: {
                return ((DTD)xmlSecEvent).getDocumentTypeDeclaration();
            }
            case 5: {
                return ((Comment)xmlSecEvent).getText();
            }
            case 4:
            case 6:
            case 12: {
                return xmlSecEvent.asCharacters().getData();
            }
            default: {
                throw new IllegalStateException("Current state not TEXT");
            }
        }
    }
    
    @Override
    public char[] getTextCharacters() {
        final XMLSecEvent xmlSecEvent = this.getCurrentEvent();
        switch (xmlSecEvent.getEventType()) {
            case 9: {
                return ((EntityReference)xmlSecEvent).getDeclaration().getReplacementText().toCharArray();
            }
            case 11: {
                return ((DTD)xmlSecEvent).getDocumentTypeDeclaration().toCharArray();
            }
            case 5: {
                return ((Comment)xmlSecEvent).getText().toCharArray();
            }
            case 4:
            case 6:
            case 12: {
                return xmlSecEvent.asCharacters().getText();
            }
            default: {
                throw new IllegalStateException("Current state not TEXT");
            }
        }
    }
    
    @Override
    public int getTextCharacters(final int sourceStart, final char[] target, final int targetStart, final int length) throws XMLStreamException {
        final XMLSecEvent xmlSecEvent = this.getCurrentEvent();
        switch (xmlSecEvent.getEventType()) {
            case 9: {
                ((EntityReference)xmlSecEvent).getDeclaration().getReplacementText().getChars(sourceStart, sourceStart + length, target, targetStart);
                return length;
            }
            case 11: {
                ((DTD)xmlSecEvent).getDocumentTypeDeclaration().getChars(sourceStart, sourceStart + length, target, targetStart);
                return length;
            }
            case 5: {
                ((Comment)xmlSecEvent).getText().getChars(sourceStart, sourceStart + length, target, targetStart);
                return length;
            }
            case 4:
            case 6:
            case 12: {
                xmlSecEvent.asCharacters().getData().getChars(sourceStart, sourceStart + length, target, targetStart);
                return length;
            }
            default: {
                throw new IllegalStateException("Current state not TEXT");
            }
        }
    }
    
    @Override
    public int getTextStart() {
        return 0;
    }
    
    @Override
    public int getTextLength() {
        final XMLSecEvent xmlSecEvent = this.getCurrentEvent();
        switch (xmlSecEvent.getEventType()) {
            case 9: {
                return ((EntityReference)xmlSecEvent).getDeclaration().getReplacementText().length();
            }
            case 11: {
                return ((DTD)xmlSecEvent).getDocumentTypeDeclaration().length();
            }
            case 5: {
                return ((Comment)xmlSecEvent).getText().length();
            }
            case 4:
            case 6:
            case 12: {
                return xmlSecEvent.asCharacters().getData().length();
            }
            default: {
                throw new IllegalStateException("Current state not TEXT");
            }
        }
    }
    
    @Override
    public String getEncoding() {
        return this.inputProcessorChain.getDocumentContext().getEncoding();
    }
    
    @Override
    public boolean hasText() {
        final XMLSecEvent xmlSecEvent = this.getCurrentEvent();
        return (1 << xmlSecEvent.getEventType() & 0x1A70) != 0x0;
    }
    
    @Override
    public Location getLocation() {
        return new Location() {
            @Override
            public int getLineNumber() {
                return -1;
            }
            
            @Override
            public int getColumnNumber() {
                return -1;
            }
            
            @Override
            public int getCharacterOffset() {
                return -1;
            }
            
            @Override
            public String getPublicId() {
                return null;
            }
            
            @Override
            public String getSystemId() {
                return null;
            }
        };
    }
    
    @Override
    public QName getName() {
        final XMLSecEvent xmlSecEvent = this.getCurrentEvent();
        switch (xmlSecEvent.getEventType()) {
            case 1: {
                return xmlSecEvent.asStartElement().getName();
            }
            case 2: {
                return xmlSecEvent.asEndElement().getName();
            }
            default: {
                throw new IllegalStateException("Current state not START_ELEMENT or END_ELEMENT");
            }
        }
    }
    
    @Override
    public String getLocalName() {
        final XMLSecEvent xmlSecEvent = this.getCurrentEvent();
        switch (xmlSecEvent.getEventType()) {
            case 1: {
                return xmlSecEvent.asStartElement().getName().getLocalPart();
            }
            case 2: {
                return xmlSecEvent.asEndElement().getName().getLocalPart();
            }
            default: {
                throw new IllegalStateException("Current state not START_ELEMENT or END_ELEMENT");
            }
        }
    }
    
    @Override
    public boolean hasName() {
        final XMLSecEvent xmlSecEvent = this.getCurrentEvent();
        return xmlSecEvent.getEventType() == 1 || xmlSecEvent.getEventType() == 2;
    }
    
    @Override
    public String getNamespaceURI() {
        final XMLSecEvent xmlSecEvent = this.getCurrentEvent();
        switch (xmlSecEvent.getEventType()) {
            case 1: {
                return xmlSecEvent.asStartElement().getName().getNamespaceURI();
            }
            case 2: {
                return xmlSecEvent.asEndElement().getName().getNamespaceURI();
            }
            default: {
                throw new IllegalStateException("Current state not START_ELEMENT or END_ELEMENT");
            }
        }
    }
    
    @Override
    public String getPrefix() {
        final XMLSecEvent xmlSecEvent = this.getCurrentEvent();
        switch (xmlSecEvent.getEventType()) {
            case 1: {
                return xmlSecEvent.asStartElement().getName().getPrefix();
            }
            case 2: {
                return xmlSecEvent.asEndElement().getName().getPrefix();
            }
            default: {
                throw new IllegalStateException("Current state not START_ELEMENT or END_ELEMENT");
            }
        }
    }
    
    @Override
    public String getVersion() {
        return this.version;
    }
    
    @Override
    public boolean isStandalone() {
        return this.standalone;
    }
    
    @Override
    public boolean standaloneSet() {
        return this.standaloneSet;
    }
    
    @Override
    public String getCharacterEncodingScheme() {
        return this.characterEncodingScheme;
    }
    
    @Override
    public String getPITarget() {
        final XMLSecEvent xmlSecEvent = this.getCurrentEvent();
        if (xmlSecEvent.getEventType() != 3) {
            throw new IllegalStateException("Current state not PROCESSING_INSTRUCTION");
        }
        return ((ProcessingInstruction)xmlSecEvent).getTarget();
    }
    
    @Override
    public String getPIData() {
        final XMLSecEvent xmlSecEvent = this.getCurrentEvent();
        if (xmlSecEvent.getEventType() != 3) {
            throw new IllegalStateException("Current state not PROCESSING_INSTRUCTION");
        }
        return ((ProcessingInstruction)xmlSecEvent).getData();
    }
}
