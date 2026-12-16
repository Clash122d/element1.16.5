// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.ext;

import org.w3c.dom.Node;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Text;
import org.w3c.dom.Attr;
import org.w3c.dom.Element;
import javax.xml.stream.events.Attribute;
import java.util.Map;
import org.apache.xml.security.stax.ext.stax.XMLSecCharacters;
import org.apache.xml.security.stax.ext.stax.XMLSecEndElement;
import java.util.ArrayList;
import org.apache.xml.security.stax.ext.stax.XMLSecEvent;
import org.apache.xml.security.stax.ext.stax.XMLSecEventFactory;
import javax.xml.namespace.QName;
import org.apache.xml.security.stax.ext.stax.XMLSecNamespace;
import org.apache.xml.security.stax.ext.stax.XMLSecAttribute;
import java.util.List;
import org.apache.xml.security.stax.ext.stax.XMLSecStartElement;
import javax.xml.stream.XMLStreamException;
import java.util.Collections;
import java.util.HashSet;
import org.apache.xml.security.exceptions.XMLSecurityException;
import java.util.Set;

public abstract class AbstractOutputProcessor implements OutputProcessor
{
    protected XMLSecurityProperties securityProperties;
    protected XMLSecurityConstants.Action action;
    private XMLSecurityConstants.Phase phase;
    private Set<Object> beforeProcessors;
    private Set<Object> afterProcessors;
    
    protected AbstractOutputProcessor() throws XMLSecurityException {
        this.phase = XMLSecurityConstants.Phase.PROCESSING;
    }
    
    @Override
    public void setXMLSecurityProperties(final XMLSecurityProperties xmlSecurityProperties) {
        this.securityProperties = xmlSecurityProperties;
    }
    
    @Override
    public void setAction(final XMLSecurityConstants.Action action) {
        this.action = action;
    }
    
    @Override
    public void init(final OutputProcessorChain outputProcessorChain) throws XMLSecurityException {
        outputProcessorChain.addProcessor(this);
    }
    
    @Override
    public XMLSecurityConstants.Phase getPhase() {
        return this.phase;
    }
    
    public void setPhase(final XMLSecurityConstants.Phase phase) {
        this.phase = phase;
    }
    
    @Override
    public void addBeforeProcessor(final Object processor) {
        if (this.beforeProcessors == null) {
            this.beforeProcessors = new HashSet<Object>();
        }
        this.beforeProcessors.add(processor);
    }
    
    @Override
    public Set<Object> getBeforeProcessors() {
        if (this.beforeProcessors == null) {
            return Collections.emptySet();
        }
        return this.beforeProcessors;
    }
    
    @Override
    public void addAfterProcessor(final Object processor) {
        if (this.afterProcessors == null) {
            this.afterProcessors = new HashSet<Object>();
        }
        this.afterProcessors.add(processor);
    }
    
    @Override
    public Set<Object> getAfterProcessors() {
        if (this.afterProcessors == null) {
            return Collections.emptySet();
        }
        return this.afterProcessors;
    }
    
    public XMLSecurityProperties getSecurityProperties() {
        return this.securityProperties;
    }
    
    public XMLSecurityConstants.Action getAction() {
        return this.action;
    }
    
    @Override
    public void doFinal(final OutputProcessorChain outputProcessorChain) throws XMLStreamException, XMLSecurityException {
        outputProcessorChain.doFinal();
    }
    
    public XMLSecStartElement addAttributes(final XMLSecStartElement xmlSecStartElement, final List<XMLSecAttribute> attributeList) throws XMLStreamException {
        final List<XMLSecNamespace> declaredNamespaces = xmlSecStartElement.getOnElementDeclaredNamespaces();
        for (int i = 0; i < attributeList.size(); ++i) {
            final XMLSecAttribute xmlSecAttribute = attributeList.get(i);
            xmlSecStartElement.addAttribute(xmlSecAttribute);
            final QName attributeName = xmlSecAttribute.getName();
            if (attributeName.getNamespaceURI() != null && !"".equals(attributeName.getNamespaceURI()) && !declaredNamespaces.contains(xmlSecAttribute.getAttributeNamespace())) {
                xmlSecStartElement.addNamespace(xmlSecAttribute.getAttributeNamespace());
            }
        }
        return xmlSecStartElement;
    }
    
    public void createStartElementAndOutputAsEvent(final OutputProcessorChain outputProcessorChain, final QName element, final List<XMLSecNamespace> namespaces, final List<XMLSecAttribute> attributes) throws XMLStreamException, XMLSecurityException {
        final XMLSecStartElement xmlSecStartElement = XMLSecEventFactory.createXmlSecStartElement(element, attributes, namespaces);
        this.outputAsEvent(outputProcessorChain, xmlSecStartElement);
    }
    
    public XMLSecStartElement createStartElementAndOutputAsEvent(final OutputProcessorChain outputProcessorChain, final QName element, final boolean outputLocalNs, final List<XMLSecAttribute> attributes) throws XMLStreamException, XMLSecurityException {
        List<XMLSecNamespace> comparableNamespaces = Collections.emptyList();
        if (outputLocalNs) {
            comparableNamespaces = new ArrayList<XMLSecNamespace>(2);
            comparableNamespaces.add(XMLSecEventFactory.createXMLSecNamespace(element.getPrefix(), element.getNamespaceURI()));
        }
        if (attributes != null) {
            for (int i = 0; i < attributes.size(); ++i) {
                final XMLSecAttribute xmlSecAttribute = attributes.get(i);
                final QName attributeName = xmlSecAttribute.getName();
                final String attributeNamePrefix = attributeName.getPrefix();
                if (attributeNamePrefix == null || !attributeNamePrefix.isEmpty()) {
                    if (!comparableNamespaces.contains(xmlSecAttribute.getAttributeNamespace())) {
                        if (comparableNamespaces == Collections.emptyList()) {
                            comparableNamespaces = new ArrayList<XMLSecNamespace>(1);
                        }
                        comparableNamespaces.add(xmlSecAttribute.getAttributeNamespace());
                    }
                }
            }
        }
        final XMLSecStartElement xmlSecStartElement = XMLSecEventFactory.createXmlSecStartElement(element, attributes, comparableNamespaces);
        this.outputAsEvent(outputProcessorChain, xmlSecStartElement);
        return xmlSecStartElement;
    }
    
    public XMLSecEndElement createEndElement(final QName element) {
        return XMLSecEventFactory.createXmlSecEndElement(element);
    }
    
    public void createEndElementAndOutputAsEvent(final OutputProcessorChain outputProcessorChain, final QName element) throws XMLStreamException, XMLSecurityException {
        this.outputAsEvent(outputProcessorChain, this.createEndElement(element));
    }
    
    public void createCharactersAndOutputAsEvent(final OutputProcessorChain outputProcessorChain, final String characters) throws XMLStreamException, XMLSecurityException {
        this.outputAsEvent(outputProcessorChain, this.createCharacters(characters));
    }
    
    public void createCharactersAndOutputAsEvent(final OutputProcessorChain outputProcessorChain, final char[] text) throws XMLStreamException, XMLSecurityException {
        this.outputAsEvent(outputProcessorChain, this.createCharacters(text));
    }
    
    public XMLSecCharacters createCharacters(final String characters) {
        return XMLSecEventFactory.createXmlSecCharacters(characters);
    }
    
    public XMLSecCharacters createCharacters(final char[] text) {
        return XMLSecEventFactory.createXmlSecCharacters(text);
    }
    
    public XMLSecAttribute createAttribute(final QName attribute, final String attributeValue) {
        return XMLSecEventFactory.createXMLSecAttribute(attribute, attributeValue);
    }
    
    public XMLSecNamespace createNamespace(final String prefix, final String uri) {
        return XMLSecEventFactory.createXMLSecNamespace(prefix, uri);
    }
    
    protected void outputAsEvent(final OutputProcessorChain outputProcessorChain, final XMLSecEvent xmlSecEvent) throws XMLStreamException, XMLSecurityException {
        outputProcessorChain.reset();
        outputProcessorChain.processEvent(xmlSecEvent);
    }
    
    protected SecurePart securePartMatches(final XMLSecStartElement xmlSecStartElement, final OutputProcessorChain outputProcessorChain, final String dynamicParts) {
        final Map<Object, SecurePart> dynamicSecureParts = outputProcessorChain.getSecurityContext().getAsMap(dynamicParts);
        return this.securePartMatches(xmlSecStartElement, dynamicSecureParts);
    }
    
    protected SecurePart securePartMatches(final XMLSecStartElement xmlSecStartElement, final Map<Object, SecurePart> secureParts) {
        SecurePart securePart = null;
        if (secureParts != null) {
            securePart = secureParts.get(xmlSecStartElement.getName());
            if (securePart == null) {
                final Attribute attribute = xmlSecStartElement.getAttributeByName(this.securityProperties.getIdAttributeNS());
                if (attribute != null) {
                    securePart = secureParts.get(attribute.getValue());
                }
            }
        }
        return securePart;
    }
    
    protected void outputDOMElement(final Element element, final OutputProcessorChain outputProcessorChain) throws XMLStreamException, XMLSecurityException {
        final NamedNodeMap namedNodeMap = element.getAttributes();
        final List<XMLSecAttribute> attributes = new ArrayList<XMLSecAttribute>(namedNodeMap.getLength());
        final List<XMLSecNamespace> namespaces = new ArrayList<XMLSecNamespace>(namedNodeMap.getLength());
        for (int i = 0; i < namedNodeMap.getLength(); ++i) {
            final Attr attribute = (Attr)namedNodeMap.item(i);
            if (attribute.getPrefix() == null) {
                attributes.add(this.createAttribute(new QName(attribute.getNamespaceURI(), attribute.getLocalName()), attribute.getValue()));
            }
            else if ("xmlns".equals(attribute.getPrefix()) || "xmlns".equals(attribute.getLocalName())) {
                namespaces.add(this.createNamespace(attribute.getLocalName(), attribute.getValue()));
            }
            else {
                attributes.add(this.createAttribute(new QName(attribute.getNamespaceURI(), attribute.getLocalName(), attribute.getPrefix()), attribute.getValue()));
            }
        }
        final QName elementName = new QName(element.getNamespaceURI(), element.getLocalName(), element.getPrefix());
        this.createStartElementAndOutputAsEvent(outputProcessorChain, elementName, namespaces, attributes);
        for (Node childNode = element.getFirstChild(); childNode != null; childNode = childNode.getNextSibling()) {
            if (1 == childNode.getNodeType()) {
                this.outputDOMElement((Element)childNode, outputProcessorChain);
            }
            else if (3 == childNode.getNodeType()) {
                this.createCharactersAndOutputAsEvent(outputProcessorChain, ((Text)childNode).getData());
            }
        }
        this.createEndElementAndOutputAsEvent(outputProcessorChain, elementName);
    }
}
