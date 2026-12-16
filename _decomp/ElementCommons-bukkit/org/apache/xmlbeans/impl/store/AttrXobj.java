// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlbeans.impl.store;

import org.w3c.dom.TypeInfo;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import javax.xml.namespace.QName;
import org.w3c.dom.Attr;

class AttrXobj extends NamedNodeXobj implements Attr
{
    AttrXobj(final Locale l, final QName name) {
        super(l, 3, 2);
        this._name = name;
    }
    
    @Override
    Xobj newNode(final Locale l) {
        return new AttrXobj(l, this._name);
    }
    
    @Override
    public Node getNextSibling() {
        return null;
    }
    
    @Override
    public String getName() {
        return DomImpl._node_getNodeName(this);
    }
    
    @Override
    public Element getOwnerElement() {
        return DomImpl._attr_getOwnerElement(this);
    }
    
    @Override
    public boolean getSpecified() {
        return DomImpl._attr_getSpecified(this);
    }
    
    @Override
    public String getValue() {
        return DomImpl._node_getNodeValue(this);
    }
    
    @Override
    public void setValue(final String value) {
        DomImpl._node_setNodeValue(this, value);
    }
    
    @Override
    public TypeInfo getSchemaTypeInfo() {
        throw new RuntimeException("DOM Level 3 Not implemented");
    }
    
    @Override
    public boolean isId() {
        return false;
    }
}
