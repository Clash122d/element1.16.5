// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.utils;

import org.apache.xml.security.exceptions.XMLSecurityException;
import org.w3c.dom.Element;
import org.w3c.dom.Document;

public abstract class Signature11ElementProxy extends ElementProxy
{
    protected Signature11ElementProxy() {
    }
    
    public Signature11ElementProxy(final Document doc) {
        if (doc == null) {
            throw new RuntimeException("Document is null");
        }
        this.setDocument(doc);
        this.setElement(XMLUtils.createElementInSignature11Space(doc, this.getBaseLocalName()));
        final String prefix = ElementProxy.getDefaultPrefix(this.getBaseNamespace());
        if (prefix == null || prefix.length() == 0) {
            this.getElement().setAttributeNS("http://www.w3.org/2000/xmlns/", "xmlns", this.getBaseNamespace());
        }
        else {
            this.getElement().setAttributeNS("http://www.w3.org/2000/xmlns/", "xmlns:" + prefix, this.getBaseNamespace());
        }
    }
    
    public Signature11ElementProxy(final Element element, final String baseURI) throws XMLSecurityException {
        super(element, baseURI);
    }
    
    @Override
    public String getBaseNamespace() {
        return "http://www.w3.org/2009/xmldsig11#";
    }
}
