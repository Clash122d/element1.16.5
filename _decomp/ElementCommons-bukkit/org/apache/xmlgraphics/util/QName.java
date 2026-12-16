// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.util;

import java.io.Serializable;

public class QName implements Serializable
{
    private static final long serialVersionUID = -5225376740044770690L;
    private String namespaceURI;
    private String localName;
    private String prefix;
    private int hashCode;
    
    public QName(final String namespaceURI, final String prefix, final String localName) {
        if (localName == null) {
            throw new NullPointerException("Parameter localName must not be null");
        }
        if (localName.length() == 0) {
            throw new IllegalArgumentException("Parameter localName must not be empty");
        }
        this.namespaceURI = namespaceURI;
        this.prefix = prefix;
        this.localName = localName;
        this.hashCode = this.toHashString().hashCode();
    }
    
    public QName(final String namespaceURI, final String qName) {
        if (qName == null) {
            throw new NullPointerException("Parameter localName must not be null");
        }
        if (qName.length() == 0) {
            throw new IllegalArgumentException("Parameter localName must not be empty");
        }
        this.namespaceURI = namespaceURI;
        final int p = qName.indexOf(58);
        if (p > 0) {
            this.prefix = qName.substring(0, p);
            this.localName = qName.substring(p + 1);
        }
        else {
            this.prefix = null;
            this.localName = qName;
        }
        this.hashCode = this.toHashString().hashCode();
    }
    
    public String getNamespaceURI() {
        return this.namespaceURI;
    }
    
    public String getPrefix() {
        return this.prefix;
    }
    
    public String getLocalName() {
        return this.localName;
    }
    
    public String getQName() {
        return (this.getPrefix() != null) ? (this.getPrefix() + ':' + this.getLocalName()) : this.getLocalName();
    }
    
    @Override
    public int hashCode() {
        return this.hashCode;
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (obj instanceof QName) {
            final QName other = (QName)obj;
            if ((this.getNamespaceURI() == null && other.getNamespaceURI() == null) || this.getNamespaceURI().equals(other.getNamespaceURI())) {
                return this.getLocalName().equals(other.getLocalName());
            }
        }
        return false;
    }
    
    @Override
    public String toString() {
        return (this.prefix != null) ? (this.prefix + ":" + this.localName) : this.toHashString();
    }
    
    private String toHashString() {
        return (this.namespaceURI != null) ? ("{" + this.namespaceURI + "}" + this.localName) : this.localName;
    }
}
