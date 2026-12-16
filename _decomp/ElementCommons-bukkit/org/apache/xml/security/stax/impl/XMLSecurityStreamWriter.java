// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.impl;

import java.util.Iterator;
import java.util.ArrayList;
import java.util.Collections;
import javax.xml.stream.events.EntityDeclaration;
import javax.xml.namespace.QName;
import org.apache.xml.security.stax.ext.stax.XMLSecNamespace;
import org.apache.xml.security.stax.ext.stax.XMLSecAttribute;
import java.util.List;
import org.apache.xml.security.stax.ext.stax.XMLSecEventFactory;
import org.apache.xml.security.exceptions.XMLSecurityException;
import javax.xml.stream.XMLStreamException;
import org.apache.xml.security.stax.ext.stax.XMLSecEvent;
import javax.xml.namespace.NamespaceContext;
import org.apache.xml.security.stax.ext.SecurePart;
import org.apache.xml.security.stax.ext.OutputProcessorChain;
import javax.xml.stream.XMLStreamWriter;

public class XMLSecurityStreamWriter implements XMLStreamWriter
{
    private final OutputProcessorChain outputProcessorChain;
    private Element elementStack;
    private Element openStartElement;
    private NSContext namespaceContext;
    private boolean endDocumentWritten;
    private boolean haveToWriteEndElement;
    private SecurePart signEntireRequestPart;
    private SecurePart encryptEntireRequestPart;
    
    public XMLSecurityStreamWriter(final OutputProcessorChain outputProcessorChain) {
        this.namespaceContext = new NSContext(null);
        this.endDocumentWritten = false;
        this.haveToWriteEndElement = false;
        this.outputProcessorChain = outputProcessorChain;
    }
    
    private void chainProcessEvent(final XMLSecEvent xmlSecEvent) throws XMLStreamException {
        try {
            this.outputProcessorChain.reset();
            this.outputProcessorChain.processEvent(xmlSecEvent);
        }
        catch (final XMLSecurityException e) {
            throw new XMLStreamException(e);
        }
        catch (final XMLStreamException e2) {
            final String msg = e2.getMessage();
            if (msg != null && msg.contains("Trying to declare prefix xmlns (illegal as per NS 1.1 #4)")) {
                throw new XMLStreamException("If you hit this exception this most probably meansyou are using the javax.xml.transform.stax.StAXResult. Don't use it. It is buggy as hell.", e2);
            }
            throw e2;
        }
    }
    
    private void outputOpenStartElement() throws XMLStreamException {
        if (this.openStartElement != null) {
            this.chainProcessEvent(XMLSecEventFactory.createXmlSecStartElement(this.openStartElement.getQName(), this.openStartElement.getAttributes(), this.openStartElement.getNamespaces()));
            this.openStartElement = null;
        }
        if (this.haveToWriteEndElement) {
            this.haveToWriteEndElement = false;
            this.writeEndElement();
        }
    }
    
    private String getNamespacePrefix(final String namespaceURI) {
        if (this.elementStack == null) {
            return this.namespaceContext.getPrefix(namespaceURI);
        }
        return this.elementStack.getNamespaceContext().getPrefix(namespaceURI);
    }
    
    @Override
    public void writeStartElement(final String localName) throws XMLStreamException {
        this.writeStartElement("", localName, "");
    }
    
    @Override
    public void writeStartElement(final String namespaceURI, final String localName) throws XMLStreamException {
        this.writeStartElement(this.getNamespacePrefix(namespaceURI), localName, namespaceURI);
    }
    
    @Override
    public void writeStartElement(final String prefix, final String localName, final String namespaceURI) throws XMLStreamException {
        this.outputOpenStartElement();
        Element element;
        if (this.elementStack == null) {
            element = new Element(this.elementStack, this.namespaceContext, namespaceURI, localName, prefix);
            if (this.signEntireRequestPart != null) {
                this.signEntireRequestPart.setName(new QName(namespaceURI, localName, prefix));
                this.outputProcessorChain.getSecurityContext().putAsMap("signatureParts", this.signEntireRequestPart.getName(), this.signEntireRequestPart);
            }
            if (this.encryptEntireRequestPart != null) {
                this.encryptEntireRequestPart.setName(new QName(namespaceURI, localName, prefix));
                this.outputProcessorChain.getSecurityContext().putAsMap("encryptionParts", this.encryptEntireRequestPart.getName(), this.encryptEntireRequestPart);
            }
        }
        else {
            element = new Element(this.elementStack, namespaceURI, localName, prefix);
        }
        this.elementStack = element;
        this.openStartElement = element;
    }
    
    @Override
    public void writeEmptyElement(final String localName) throws XMLStreamException {
        this.writeEmptyElement("", localName, "");
    }
    
    @Override
    public void writeEmptyElement(final String namespaceURI, final String localName) throws XMLStreamException {
        this.writeEmptyElement(this.getNamespacePrefix(namespaceURI), localName, namespaceURI);
    }
    
    @Override
    public void writeEmptyElement(final String prefix, final String localName, final String namespaceURI) throws XMLStreamException {
        this.writeStartElement(prefix, localName, namespaceURI);
        this.openStartElement.setEmptyElement(true);
        this.haveToWriteEndElement = true;
    }
    
    @Override
    public void writeEndElement() throws XMLStreamException {
        this.outputOpenStartElement();
        final Element element = this.elementStack;
        this.elementStack = this.elementStack.getParentElement();
        this.chainProcessEvent(XMLSecEventFactory.createXmlSecEndElement(element.getQName()));
    }
    
    @Override
    public void writeEndDocument() throws XMLStreamException {
        if (!this.endDocumentWritten) {
            this.outputOpenStartElement();
            while (this.elementStack != null) {
                final Element element = this.elementStack;
                this.elementStack = element.getParentElement();
                this.chainProcessEvent(XMLSecEventFactory.createXmlSecEndElement(element.getQName()));
            }
            this.chainProcessEvent(XMLSecEventFactory.createXMLSecEndDocument());
            this.endDocumentWritten = true;
        }
    }
    
    @Override
    public void close() throws XMLStreamException {
        try {
            this.writeEndDocument();
            this.outputProcessorChain.reset();
            this.outputProcessorChain.doFinal();
        }
        catch (final XMLSecurityException e) {
            throw new XMLStreamException(e);
        }
    }
    
    @Override
    public void flush() throws XMLStreamException {
    }
    
    @Override
    public void writeAttribute(final String localName, final String value) throws XMLStreamException {
        this.writeAttribute("", "", localName, value);
    }
    
    @Override
    public void writeAttribute(final String namespaceURI, final String localName, final String value) throws XMLStreamException {
        this.writeAttribute(this.getNamespacePrefix(namespaceURI), namespaceURI, localName, value);
    }
    
    @Override
    public void writeAttribute(final String prefix, final String namespaceURI, final String localName, final String value) throws XMLStreamException {
        if (this.openStartElement == null) {
            throw new XMLStreamException("No open start element.");
        }
        this.openStartElement.addAttribute(XMLSecEventFactory.createXMLSecAttribute(new QName(namespaceURI, localName, prefix), value));
    }
    
    @Override
    public void writeNamespace(final String prefix, final String namespaceURI) throws XMLStreamException {
        if (this.openStartElement == null) {
            throw new XMLStreamException("No open start element.");
        }
        this.openStartElement.addNamespace(XMLSecEventFactory.createXMLSecNamespace(prefix, namespaceURI));
    }
    
    @Override
    public void writeDefaultNamespace(final String namespaceURI) throws XMLStreamException {
        if (this.openStartElement == null) {
            throw new XMLStreamException("No open start element.");
        }
        if (this.openStartElement.getElementPrefix().equals("")) {
            this.openStartElement.setElementNamespace(namespaceURI);
            this.openStartElement.setElementPrefix("");
        }
        this.openStartElement.addNamespace(XMLSecEventFactory.createXMLSecNamespace("", namespaceURI));
    }
    
    @Override
    public void writeComment(final String data) throws XMLStreamException {
        this.outputOpenStartElement();
        this.chainProcessEvent(XMLSecEventFactory.createXMLSecComment(data));
    }
    
    @Override
    public void writeProcessingInstruction(final String target) throws XMLStreamException {
        this.writeProcessingInstruction(target, "");
    }
    
    @Override
    public void writeProcessingInstruction(final String target, final String data) throws XMLStreamException {
        this.outputOpenStartElement();
        this.chainProcessEvent(XMLSecEventFactory.createXMLSecProcessingInstruction(target, data));
    }
    
    @Override
    public void writeCData(final String data) throws XMLStreamException {
        this.outputOpenStartElement();
        this.chainProcessEvent(XMLSecEventFactory.createXMLSecCData(data));
    }
    
    @Override
    public void writeDTD(final String dtd) throws XMLStreamException {
        if (this.elementStack != null) {
            throw new XMLStreamException("Not in proLOG");
        }
        this.chainProcessEvent(XMLSecEventFactory.createXMLSecDTD(dtd));
    }
    
    @Override
    public void writeEntityRef(final String name) throws XMLStreamException {
        this.outputOpenStartElement();
        this.chainProcessEvent(XMLSecEventFactory.createXMLSecEntityReference(name, XMLSecEventFactory.createXmlSecEntityDeclaration(name)));
    }
    
    @Override
    public void writeStartDocument() throws XMLStreamException {
        this.writeStartDocument(null, null);
    }
    
    @Override
    public void writeStartDocument(final String version) throws XMLStreamException {
        this.writeStartDocument(null, version);
    }
    
    @Override
    public void writeStartDocument(final String encoding, final String version) throws XMLStreamException {
        this.chainProcessEvent(XMLSecEventFactory.createXmlSecStartDocument(null, encoding, null, version));
    }
    
    @Override
    public void writeCharacters(final String text) throws XMLStreamException {
        this.outputOpenStartElement();
        this.chainProcessEvent(XMLSecEventFactory.createXmlSecCharacters(text));
    }
    
    @Override
    public void writeCharacters(final char[] text, final int start, final int len) throws XMLStreamException {
        this.outputOpenStartElement();
        this.chainProcessEvent(XMLSecEventFactory.createXmlSecCharacters(text, start, len));
    }
    
    @Override
    public String getPrefix(final String uri) throws XMLStreamException {
        return this.getNamespacePrefix(uri);
    }
    
    @Override
    public void setPrefix(final String prefix, final String uri) throws XMLStreamException {
        if (this.elementStack == null) {
            this.namespaceContext.add(prefix, uri);
        }
        else {
            this.elementStack.getNamespaceContext().add(prefix, uri);
        }
    }
    
    @Override
    public void setDefaultNamespace(final String uri) throws XMLStreamException {
        if (this.elementStack == null) {
            this.namespaceContext.add("", uri);
        }
        else {
            this.elementStack.getNamespaceContext().add("", uri);
        }
    }
    
    @Override
    public void setNamespaceContext(final NamespaceContext context) throws XMLStreamException {
        if (context == null) {
            throw new NullPointerException("context must not be null");
        }
        this.namespaceContext = new NSContext(context);
    }
    
    @Override
    public NamespaceContext getNamespaceContext() {
        if (this.elementStack == null) {
            return this.namespaceContext;
        }
        return this.elementStack.getNamespaceContext();
    }
    
    @Override
    public Object getProperty(final String name) throws IllegalArgumentException {
        throw new IllegalArgumentException("Properties not supported");
    }
    
    public SecurePart getSignEntireRequestPart() {
        return this.signEntireRequestPart;
    }
    
    public void setSignEntireRequestPart(final SecurePart signEntireRequestPart) {
        this.signEntireRequestPart = signEntireRequestPart;
    }
    
    public SecurePart getEncryptEntireRequestPart() {
        return this.encryptEntireRequestPart;
    }
    
    public void setEncryptEntireRequestPart(final SecurePart encryptEntireRequestPart) {
        this.encryptEntireRequestPart = encryptEntireRequestPart;
    }
    
    private static class Element
    {
        private Element parentElement;
        private QName qName;
        private String elementName;
        private String elementNamespace;
        private String elementPrefix;
        private boolean emptyElement;
        private List<XMLSecNamespace> namespaces;
        private List<XMLSecAttribute> attributes;
        private NSContext namespaceContext;
        
        public Element(final Element parentElement, final String elementNamespace, final String elementName, final String elementPrefix) {
            this(parentElement, null, elementNamespace, elementName, elementPrefix);
        }
        
        public Element(final Element parentElement, final NSContext namespaceContext, final String elementNamespace, final String elementName, final String elementPrefix) {
            this.namespaces = Collections.emptyList();
            this.attributes = Collections.emptyList();
            this.parentElement = parentElement;
            this.namespaceContext = namespaceContext;
            this.elementName = elementName;
            this.setElementNamespace(elementNamespace);
            this.setElementPrefix(elementPrefix);
        }
        
        private Element getParentElement() {
            return this.parentElement;
        }
        
        private void setEmptyElement(final boolean emptyElement) {
            this.emptyElement = emptyElement;
        }
        
        private String getElementName() {
            return this.elementName;
        }
        
        private String getElementNamespace() {
            return this.elementNamespace;
        }
        
        private void setElementNamespace(final String elementNamespace) {
            if (elementNamespace == null) {
                this.elementNamespace = "";
            }
            else {
                this.elementNamespace = elementNamespace;
            }
            this.qName = null;
        }
        
        private String getElementPrefix() {
            return this.elementPrefix;
        }
        
        private void setElementPrefix(final String elementPrefix) {
            if (elementPrefix == null) {
                this.elementPrefix = "";
            }
            else {
                this.elementPrefix = elementPrefix;
            }
            this.qName = null;
        }
        
        private List<XMLSecNamespace> getNamespaces() {
            return this.namespaces;
        }
        
        private void addNamespace(final XMLSecNamespace namespace) {
            if (this.namespaces == Collections.emptyList()) {
                this.namespaces = new ArrayList<XMLSecNamespace>(1);
            }
            this.namespaces.add(namespace);
            this.getNamespaceContext().add(namespace.getPrefix(), namespace.getNamespaceURI());
        }
        
        private List<XMLSecAttribute> getAttributes() {
            return this.attributes;
        }
        
        private void addAttribute(final XMLSecAttribute attribute) {
            if (this.attributes == Collections.emptyList()) {
                this.attributes = new ArrayList<XMLSecAttribute>(1);
            }
            this.attributes.add(attribute);
        }
        
        private NSContext getNamespaceContext() {
            if (this.namespaceContext == null) {
                if (this.emptyElement) {
                    this.namespaceContext = this.parentElement.getNamespaceContext();
                }
                else if (this.parentElement != null) {
                    this.namespaceContext = new NSContext(this.parentElement.getNamespaceContext());
                }
                else {
                    this.namespaceContext = new NSContext(null);
                }
            }
            return this.namespaceContext;
        }
        
        private QName getQName() {
            if (this.qName == null) {
                this.qName = new QName(this.getElementNamespace(), this.getElementName(), this.getElementPrefix());
            }
            return this.qName;
        }
    }
    
    private static class NSContext implements NamespaceContext
    {
        private NamespaceContext parentNamespaceContext;
        private List<String> prefixNsList;
        
        NSContext(final NamespaceContext parentNamespaceContext) {
            this.prefixNsList = Collections.emptyList();
            this.parentNamespaceContext = parentNamespaceContext;
        }
        
        @Override
        public String getNamespaceURI(final String prefix) {
            for (int i = 0; i < this.prefixNsList.size(); i += 2) {
                final String s = this.prefixNsList.get(i);
                if (s.equals(prefix)) {
                    return this.prefixNsList.get(i + 1);
                }
            }
            if (this.parentNamespaceContext != null) {
                return this.parentNamespaceContext.getNamespaceURI(prefix);
            }
            return null;
        }
        
        @Override
        public String getPrefix(final String namespaceURI) {
            for (int i = 1; i < this.prefixNsList.size(); i += 2) {
                final String s = this.prefixNsList.get(i);
                if (s.equals(namespaceURI)) {
                    return this.prefixNsList.get(i - 1);
                }
            }
            if (this.parentNamespaceContext != null) {
                return this.parentNamespaceContext.getPrefix(namespaceURI);
            }
            return null;
        }
        
        @Override
        public Iterator getPrefixes(final String namespaceURI) {
            final List<String> prefixes = new ArrayList<String>(1);
            for (int i = 1; i < this.prefixNsList.size(); i += 2) {
                final String s = this.prefixNsList.get(i);
                if (s.equals(namespaceURI)) {
                    prefixes.add(this.prefixNsList.get(i - 1));
                }
            }
            if (this.parentNamespaceContext != null) {
                final Iterator<String> parentPrefixes = this.parentNamespaceContext.getPrefixes(namespaceURI);
                while (parentPrefixes.hasNext()) {
                    prefixes.add(parentPrefixes.next());
                }
            }
            return prefixes.iterator();
        }
        
        private void add(final String prefix, final String namespace) {
            if (this.prefixNsList == Collections.emptyList()) {
                this.prefixNsList = new ArrayList<String>(1);
            }
            this.prefixNsList.add(prefix);
            this.prefixNsList.add(namespace);
        }
    }
}
