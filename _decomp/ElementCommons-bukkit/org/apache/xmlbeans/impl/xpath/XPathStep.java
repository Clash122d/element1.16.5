// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlbeans.impl.xpath;

import javax.xml.namespace.QName;

class XPathStep
{
    final boolean _attr;
    final boolean _deep;
    int _flags;
    final QName _name;
    XPathStep _next;
    XPathStep _prev;
    boolean _hasBacktrack;
    XPathStep _backtrack;
    
    XPathStep(final boolean deep, final boolean attr, final QName name) {
        this._name = name;
        this._deep = deep;
        this._attr = attr;
        int flags = 0;
        if (this._deep || !this._attr) {
            flags |= 0x2;
        }
        if (this._attr) {
            flags |= 0x4;
        }
        this._flags = flags;
    }
    
    boolean isWild() {
        return this._name.getLocalPart().length() == 0;
    }
    
    boolean match(final QName name) {
        final String local = this._name.getLocalPart();
        final String nameLocal = name.getLocalPart();
        final int localLength = local.length();
        if (localLength == 0) {
            final String uri = this._name.getNamespaceURI();
            return uri.isEmpty() || uri.equals(name.getNamespaceURI());
        }
        if (localLength != nameLocal.length()) {
            return false;
        }
        final String uri = this._name.getNamespaceURI();
        final String nameUri = name.getNamespaceURI();
        return uri.length() == nameUri.length() && local.equals(nameLocal) && uri.equals(nameUri);
    }
}
