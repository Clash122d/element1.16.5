// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.utils;

import org.apache.xml.security.exceptions.XMLSecurityException;
import org.w3c.dom.Element;
import org.w3c.dom.Document;

public abstract class SignatureElementProxy extends ElementProxy
{
    protected SignatureElementProxy() {
    }
    
    public SignatureElementProxy(final Document doc) {
        if (doc == null) {
            throw new RuntimeException("Document is null");
        }
        this.setDocument(doc);
        this.setElement(XMLUtils.createElementInSignatureSpace(doc, this.getBaseLocalName()));
    }
    
    public SignatureElementProxy(final Element element, final String baseURI) throws XMLSecurityException {
        super(element, baseURI);
    }
    
    @Override
    public String getBaseNamespace() {
        return "http://www.w3.org/2000/09/xmldsig#";
    }
}
