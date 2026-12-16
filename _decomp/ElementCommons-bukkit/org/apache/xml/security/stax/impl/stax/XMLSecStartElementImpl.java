// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.impl.stax;

import javax.xml.stream.events.StartElement;
import java.io.IOException;
import javax.xml.stream.XMLStreamException;
import java.io.Writer;
import java.util.Set;
import java.util.HashSet;
import javax.xml.namespace.NamespaceContext;
import javax.xml.stream.events.Namespace;
import javax.xml.stream.events.Attribute;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import org.apache.xml.security.stax.ext.stax.XMLSecAttribute;
import java.util.List;
import org.apache.xml.security.stax.ext.stax.XMLSecNamespace;
import javax.xml.namespace.QName;
import org.apache.xml.security.stax.ext.stax.XMLSecStartElement;

public class XMLSecStartElementImpl extends XMLSecEventBaseImpl implements XMLSecStartElement
{
    private final QName elementName;
    private XMLSecNamespace elementNamespace;
    private List<XMLSecAttribute> attributes;
    private List<XMLSecNamespace> namespaces;
    
    public XMLSecStartElementImpl(final QName elementName, final List<XMLSecAttribute> attributes, final List<XMLSecNamespace> namespaces, final XMLSecStartElement parentXmlSecStartElement) {
        this.attributes = Collections.emptyList();
        this.namespaces = Collections.emptyList();
        this.elementName = elementName;
        this.setParentXMLSecStartElement(parentXmlSecStartElement);
        if (attributes != null) {
            this.attributes = attributes;
        }
        if (namespaces != null) {
            this.namespaces = namespaces;
        }
    }
    
    public XMLSecStartElementImpl(final QName elementName, final Collection<XMLSecAttribute> attributes, final Collection<XMLSecNamespace> namespaces) {
        this.attributes = Collections.emptyList();
        this.namespaces = Collections.emptyList();
        this.elementName = elementName;
        if (attributes != null && !attributes.isEmpty()) {
            this.attributes = new ArrayList<XMLSecAttribute>(attributes);
        }
        if (namespaces != null && !namespaces.isEmpty()) {
            this.namespaces = new ArrayList<XMLSecNamespace>(namespaces);
        }
    }
    
    @Override
    public QName getName() {
        return this.elementName;
    }
    
    @Override
    public XMLSecNamespace getElementNamespace() {
        if (this.elementNamespace == null) {
            this.elementNamespace = XMLSecNamespaceImpl.getInstance(this.elementName.getPrefix(), this.elementName.getNamespaceURI());
        }
        return this.elementNamespace;
    }
    
    @Override
    public Iterator<Attribute> getAttributes() {
        if (this.attributes.isEmpty()) {
            return (Iterator<Attribute>)XMLSecEventBaseImpl.getEmptyIterator();
        }
        return (Iterator<Attribute>)this.attributes.iterator();
    }
    
    @Override
    public void getAttributesFromCurrentScope(final List<XMLSecAttribute> comparableAttributeList) {
        comparableAttributeList.addAll(this.attributes);
        if (this.parentXMLSecStartELement != null) {
            this.parentXMLSecStartELement.getAttributesFromCurrentScope(comparableAttributeList);
        }
    }
    
    @Override
    public List<XMLSecAttribute> getOnElementDeclaredAttributes() {
        return this.attributes;
    }
    
    @Override
    public void addAttribute(final XMLSecAttribute xmlSecAttribute) {
        if (this.attributes == Collections.emptyList()) {
            this.attributes = new ArrayList<XMLSecAttribute>(1);
        }
        this.attributes.add(xmlSecAttribute);
    }
    
    @Override
    public int getDocumentLevel() {
        return super.getDocumentLevel() + 1;
    }
    
    @Override
    public void getElementPath(final List<QName> list) {
        super.getElementPath(list);
        list.add(this.getName());
    }
    
    @Override
    public XMLSecStartElement getStartElementAtLevel(final int level) {
        final int thisLevel = this.getDocumentLevel();
        if (thisLevel < level) {
            return null;
        }
        if (thisLevel == level) {
            return this;
        }
        return this.parentXMLSecStartELement.getStartElementAtLevel(level);
    }
    
    @Override
    public Iterator<Namespace> getNamespaces() {
        if (this.namespaces.isEmpty()) {
            return (Iterator<Namespace>)XMLSecEventBaseImpl.getEmptyIterator();
        }
        return (Iterator<Namespace>)this.namespaces.iterator();
    }
    
    @Override
    public void getNamespacesFromCurrentScope(final List<XMLSecNamespace> comparableNamespaceList) {
        if (this.parentXMLSecStartELement != null) {
            this.parentXMLSecStartELement.getNamespacesFromCurrentScope(comparableNamespaceList);
        }
        comparableNamespaceList.addAll(this.namespaces);
    }
    
    @Override
    public List<XMLSecNamespace> getOnElementDeclaredNamespaces() {
        return this.namespaces;
    }
    
    @Override
    public void addNamespace(final XMLSecNamespace xmlSecNamespace) {
        if (this.namespaces == Collections.emptyList()) {
            this.namespaces = new ArrayList<XMLSecNamespace>(1);
        }
        this.namespaces.add(xmlSecNamespace);
    }
    
    @Override
    public Attribute getAttributeByName(final QName name) {
        for (int i = 0; i < this.attributes.size(); ++i) {
            final Attribute comparableAttribute = this.attributes.get(i);
            if (name.equals(comparableAttribute.getName())) {
                return comparableAttribute;
            }
        }
        return null;
    }
    
    @Override
    public NamespaceContext getNamespaceContext() {
        return new NamespaceContext() {
            @Override
            public String getNamespaceURI(final String prefix) {
                for (int i = 0; i < XMLSecStartElementImpl.this.namespaces.size(); ++i) {
                    final Namespace comparableNamespace = XMLSecStartElementImpl.this.namespaces.get(i);
                    if (prefix.equals(comparableNamespace.getPrefix())) {
                        return comparableNamespace.getNamespaceURI();
                    }
                }
                if (XMLSecStartElementImpl.this.parentXMLSecStartELement != null) {
                    return XMLSecStartElementImpl.this.parentXMLSecStartELement.getNamespaceURI(prefix);
                }
                return null;
            }
            
            @Override
            public String getPrefix(final String namespaceURI) {
                for (int i = 0; i < XMLSecStartElementImpl.this.namespaces.size(); ++i) {
                    final Namespace comparableNamespace = XMLSecStartElementImpl.this.namespaces.get(i);
                    if (namespaceURI.equals(comparableNamespace.getNamespaceURI())) {
                        return comparableNamespace.getPrefix();
                    }
                }
                if (XMLSecStartElementImpl.this.parentXMLSecStartELement != null) {
                    return XMLSecStartElementImpl.this.parentXMLSecStartELement.getNamespaceContext().getPrefix(namespaceURI);
                }
                return null;
            }
            
            @Override
            public Iterator getPrefixes(final String namespaceURI) {
                final Set<String> prefixes = new HashSet<String>();
                final List<XMLSecNamespace> xmlSecNamespaces = new ArrayList<XMLSecNamespace>();
                XMLSecStartElementImpl.this.getNamespacesFromCurrentScope(xmlSecNamespaces);
                for (int i = 0; i < xmlSecNamespaces.size(); ++i) {
                    final Namespace xmlSecNamespace = xmlSecNamespaces.get(i);
                    if (namespaceURI.equals(xmlSecNamespace.getNamespaceURI())) {
                        prefixes.add(xmlSecNamespace.getPrefix());
                    }
                }
                return prefixes.iterator();
            }
        };
    }
    
    @Override
    public String getNamespaceURI(final String prefix) {
        for (int i = 0; i < this.namespaces.size(); ++i) {
            final Namespace comparableNamespace = this.namespaces.get(i);
            if (prefix.equals(comparableNamespace.getPrefix())) {
                return comparableNamespace.getNamespaceURI();
            }
        }
        if (this.parentXMLSecStartELement != null) {
            return this.parentXMLSecStartELement.getNamespaceURI(prefix);
        }
        return null;
    }
    
    @Override
    public int getEventType() {
        return 1;
    }
    
    @Override
    public boolean isStartElement() {
        return true;
    }
    
    @Override
    public XMLSecStartElement asStartElement() {
        return this;
    }
    
    @Override
    public void writeAsEncodedUnicode(final Writer writer) throws XMLStreamException {
        try {
            writer.write(60);
            final String prefix = this.getName().getPrefix();
            if (prefix != null && !prefix.isEmpty()) {
                writer.write(prefix);
                writer.write(58);
            }
            writer.write(this.getName().getLocalPart());
            for (final Namespace xmlSecNamespace : this.namespaces) {
                writer.write(" xmlns");
                final String nsPrefix = xmlSecNamespace.getPrefix();
                if (nsPrefix != null && !nsPrefix.isEmpty()) {
                    writer.write(58);
                    writer.write(nsPrefix);
                }
                writer.write("=\"");
                writer.write(xmlSecNamespace.getValue());
                writer.write(34);
            }
            for (final Attribute xmlSecAttribute : this.attributes) {
                writer.write(32);
                final String attrPrefix = xmlSecAttribute.getName().getPrefix();
                if (attrPrefix != null && !attrPrefix.isEmpty()) {
                    writer.write(attrPrefix);
                    writer.write(58);
                }
                writer.write(xmlSecAttribute.getName().getLocalPart());
                writer.write("=\"");
                writer.write(xmlSecAttribute.getValue());
                writer.write(34);
            }
            writer.write(62);
        }
        catch (final IOException e) {
            throw new XMLStreamException(e);
        }
    }
}
