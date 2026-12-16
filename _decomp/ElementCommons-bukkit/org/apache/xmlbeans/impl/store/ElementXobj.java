// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlbeans.impl.store;

import org.w3c.dom.TypeInfo;
import org.w3c.dom.NodeList;
import org.w3c.dom.Attr;
import org.w3c.dom.NamedNodeMap;
import javax.xml.namespace.QName;
import org.w3c.dom.Element;

class ElementXobj extends NamedNodeXobj implements Element
{
    private ElementAttributes _attributes;
    
    ElementXobj(final Locale l, final QName name) {
        super(l, 2, 1);
        this._name = name;
    }
    
    @Override
    Xobj newNode(final Locale l) {
        return new ElementXobj(l, this._name);
    }
    
    @Override
    public NamedNodeMap getAttributes() {
        if (this._attributes == null) {
            this._attributes = new ElementAttributes(this);
        }
        return this._attributes;
    }
    
    @Override
    public String getAttribute(final String name) {
        return DomImpl._element_getAttribute(this, name);
    }
    
    @Override
    public Attr getAttributeNode(final String name) {
        return DomImpl._element_getAttributeNode(this, name);
    }
    
    @Override
    public Attr getAttributeNodeNS(final String namespaceURI, final String localName) {
        return DomImpl._element_getAttributeNodeNS(this, namespaceURI, localName);
    }
    
    @Override
    public String getAttributeNS(final String namespaceURI, final String localName) {
        return DomImpl._element_getAttributeNS(this, namespaceURI, localName);
    }
    
    @Override
    public NodeList getElementsByTagName(final String name) {
        return DomImpl._element_getElementsByTagName(this, name);
    }
    
    @Override
    public NodeList getElementsByTagNameNS(final String namespaceURI, final String localName) {
        return DomImpl._element_getElementsByTagNameNS(this, namespaceURI, localName);
    }
    
    @Override
    public String getTagName() {
        return DomImpl._element_getTagName(this);
    }
    
    @Override
    public boolean hasAttribute(final String name) {
        return DomImpl._element_hasAttribute(this, name);
    }
    
    @Override
    public boolean hasAttributeNS(final String namespaceURI, final String localName) {
        return DomImpl._element_hasAttributeNS(this, namespaceURI, localName);
    }
    
    @Override
    public void removeAttribute(final String name) {
        DomImpl._element_removeAttribute(this, name);
    }
    
    @Override
    public Attr removeAttributeNode(final Attr oldAttr) {
        return DomImpl._element_removeAttributeNode(this, oldAttr);
    }
    
    @Override
    public void removeAttributeNS(final String namespaceURI, final String localName) {
        DomImpl._element_removeAttributeNS(this, namespaceURI, localName);
    }
    
    @Override
    public void setAttribute(final String name, final String value) {
        DomImpl._element_setAttribute(this, name, value);
    }
    
    @Override
    public Attr setAttributeNode(final Attr newAttr) {
        return DomImpl._element_setAttributeNode(this, newAttr);
    }
    
    @Override
    public Attr setAttributeNodeNS(final Attr newAttr) {
        return DomImpl._element_setAttributeNodeNS(this, newAttr);
    }
    
    @Override
    public void setAttributeNS(final String namespaceURI, final String qualifiedName, final String value) {
        DomImpl._element_setAttributeNS(this, namespaceURI, qualifiedName, value);
    }
    
    @Override
    public TypeInfo getSchemaTypeInfo() {
        throw new RuntimeException("DOM Level 3 Not implemented");
    }
    
    @Override
    public void setIdAttribute(final String name, final boolean isId) {
        throw new RuntimeException("DOM Level 3 Not implemented");
    }
    
    @Override
    public void setIdAttributeNS(final String namespaceURI, final String localName, final boolean isId) {
        throw new RuntimeException("DOM Level 3 Not implemented");
    }
    
    @Override
    public void setIdAttributeNode(final Attr idAttr, final boolean isId) {
        throw new RuntimeException("DOM Level 3 Not implemented");
    }
}
