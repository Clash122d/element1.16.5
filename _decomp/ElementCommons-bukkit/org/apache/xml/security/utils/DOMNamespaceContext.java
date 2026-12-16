// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.utils;

import java.util.Iterator;
import java.util.Objects;
import org.w3c.dom.Node;
import javax.xml.namespace.NamespaceContext;

public class DOMNamespaceContext implements NamespaceContext
{
    private Node context;
    
    public DOMNamespaceContext(final Node context) {
        this.setContext(context);
    }
    
    public void setContext(final Node context) {
        this.context = context;
    }
    
    @Override
    public String getNamespaceURI(String prefix) {
        if (prefix == null) {
            throw new IllegalArgumentException("prefix is null");
        }
        if (prefix.equals("")) {
            prefix = null;
        }
        if (this.context != null) {
            final String namespaceURI = this.context.lookupNamespaceURI(prefix);
            if (namespaceURI != null) {
                return namespaceURI;
            }
        }
        if (prefix == null) {
            return "";
        }
        if (prefix.equals("xml")) {
            return "http://www.w3.org/XML/1998/namespace";
        }
        if (prefix.equals("xmlns")) {
            return "http://www.w3.org/2000/xmlns/";
        }
        return "";
    }
    
    @Override
    public String getPrefix(String namespaceURI) {
        if (namespaceURI == null) {
            throw new IllegalArgumentException("namespace URI is null");
        }
        if (namespaceURI.equals("")) {
            namespaceURI = null;
        }
        if (this.context != null) {
            final String prefix = this.context.lookupPrefix(namespaceURI);
            if (prefix != null) {
                return prefix;
            }
            if (Objects.equals(this.context.lookupNamespaceURI(null), namespaceURI)) {
                return "";
            }
        }
        if (namespaceURI == null) {
            return (this.context.lookupNamespaceURI(null) != null) ? null : "";
        }
        if (namespaceURI.equals("http://www.w3.org/XML/1998/namespace")) {
            return "xml";
        }
        if (namespaceURI.equals("http://www.w3.org/2000/xmlns/")) {
            return "xmlns";
        }
        return null;
    }
    
    @Override
    public Iterator<String> getPrefixes(final String namespaceURI) {
        throw new UnsupportedOperationException();
    }
}
