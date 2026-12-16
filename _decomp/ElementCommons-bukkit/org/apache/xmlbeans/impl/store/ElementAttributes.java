// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlbeans.impl.store;

import org.w3c.dom.Node;
import org.w3c.dom.NamedNodeMap;

final class ElementAttributes implements NamedNodeMap
{
    private ElementXobj _elementXobj;
    
    ElementAttributes(final ElementXobj elementXobj) {
        this._elementXobj = elementXobj;
    }
    
    @Override
    public int getLength() {
        return DomImpl._attributes_getLength(this._elementXobj);
    }
    
    @Override
    public Node getNamedItem(final String name) {
        return DomImpl._attributes_getNamedItem(this._elementXobj, name);
    }
    
    @Override
    public Node getNamedItemNS(final String namespaceURI, final String localName) {
        return DomImpl._attributes_getNamedItemNS(this._elementXobj, namespaceURI, localName);
    }
    
    @Override
    public Node item(final int index) {
        return DomImpl._attributes_item(this._elementXobj, index);
    }
    
    @Override
    public Node removeNamedItem(final String name) {
        return DomImpl._attributes_removeNamedItem(this._elementXobj, name);
    }
    
    @Override
    public Node removeNamedItemNS(final String namespaceURI, final String localName) {
        return DomImpl._attributes_removeNamedItemNS(this._elementXobj, namespaceURI, localName);
    }
    
    @Override
    public Node setNamedItem(final Node arg) {
        return DomImpl._attributes_setNamedItem(this._elementXobj, arg);
    }
    
    @Override
    public Node setNamedItemNS(final Node arg) {
        return DomImpl._attributes_setNamedItemNS(this._elementXobj, arg);
    }
}
