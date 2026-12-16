// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlbeans.impl.store;

import org.apache.xmlbeans.impl.soap.SOAPException;
import org.apache.xmlbeans.impl.soap.Name;
import java.util.Iterator;
import javax.xml.namespace.QName;
import org.apache.xmlbeans.impl.soap.Node;
import org.apache.xmlbeans.impl.soap.SOAPElement;

class SoapElementXobj extends ElementXobj implements SOAPElement, Node
{
    SoapElementXobj(final Locale l, final QName name) {
        super(l, name);
    }
    
    @Override
    Xobj newNode(final Locale l) {
        return new SoapElementXobj(l, this._name);
    }
    
    @Override
    public void detachNode() {
        DomImpl._soapNode_detachNode(this);
    }
    
    @Override
    public void recycleNode() {
        DomImpl._soapNode_recycleNode(this);
    }
    
    @Override
    public String getValue() {
        return DomImpl._soapNode_getValue(this);
    }
    
    @Override
    public void setValue(final String value) {
        DomImpl._soapNode_setValue(this, value);
    }
    
    @Override
    public SOAPElement getParentElement() {
        return DomImpl._soapNode_getParentElement(this);
    }
    
    @Override
    public void setParentElement(final SOAPElement p) {
        DomImpl._soapNode_setParentElement(this, p);
    }
    
    @Override
    public void removeContents() {
        DomImpl._soapElement_removeContents(this);
    }
    
    @Override
    public String getEncodingStyle() {
        return DomImpl._soapElement_getEncodingStyle(this);
    }
    
    @Override
    public void setEncodingStyle(final String encodingStyle) {
        DomImpl._soapElement_setEncodingStyle(this, encodingStyle);
    }
    
    @Override
    public boolean removeNamespaceDeclaration(final String prefix) {
        return DomImpl._soapElement_removeNamespaceDeclaration(this, prefix);
    }
    
    @Override
    public Iterator getAllAttributes() {
        return DomImpl._soapElement_getAllAttributes(this);
    }
    
    @Override
    public Iterator getChildElements() {
        return DomImpl._soapElement_getChildElements(this);
    }
    
    @Override
    public Iterator getNamespacePrefixes() {
        return DomImpl._soapElement_getNamespacePrefixes(this);
    }
    
    @Override
    public SOAPElement addAttribute(final Name name, final String value) throws SOAPException {
        return DomImpl._soapElement_addAttribute(this, name, value);
    }
    
    @Override
    public SOAPElement addChildElement(final SOAPElement oldChild) throws SOAPException {
        return DomImpl._soapElement_addChildElement(this, oldChild);
    }
    
    @Override
    public SOAPElement addChildElement(final Name name) throws SOAPException {
        return DomImpl._soapElement_addChildElement(this, name);
    }
    
    @Override
    public SOAPElement addChildElement(final String localName) throws SOAPException {
        return DomImpl._soapElement_addChildElement(this, localName);
    }
    
    @Override
    public SOAPElement addChildElement(final String localName, final String prefix) throws SOAPException {
        return DomImpl._soapElement_addChildElement(this, localName, prefix);
    }
    
    @Override
    public SOAPElement addChildElement(final String localName, final String prefix, final String uri) throws SOAPException {
        return DomImpl._soapElement_addChildElement(this, localName, prefix, uri);
    }
    
    @Override
    public SOAPElement addNamespaceDeclaration(final String prefix, final String uri) {
        return DomImpl._soapElement_addNamespaceDeclaration(this, prefix, uri);
    }
    
    @Override
    public SOAPElement addTextNode(final String data) {
        return DomImpl._soapElement_addTextNode(this, data);
    }
    
    @Override
    public String getAttributeValue(final Name name) {
        return DomImpl._soapElement_getAttributeValue(this, name);
    }
    
    @Override
    public Iterator getChildElements(final Name name) {
        return DomImpl._soapElement_getChildElements(this, name);
    }
    
    @Override
    public Name getElementName() {
        return DomImpl._soapElement_getElementName(this);
    }
    
    @Override
    public String getNamespaceURI(final String prefix) {
        return DomImpl._soapElement_getNamespaceURI(this, prefix);
    }
    
    @Override
    public Iterator getVisibleNamespacePrefixes() {
        return DomImpl._soapElement_getVisibleNamespacePrefixes(this);
    }
    
    @Override
    public boolean removeAttribute(final Name name) {
        return DomImpl._soapElement_removeAttribute(this, name);
    }
}
