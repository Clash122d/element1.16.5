// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.signature;

import org.w3c.dom.Node;
import org.apache.xml.security.exceptions.XMLSecurityException;
import org.w3c.dom.Element;
import org.w3c.dom.Document;
import org.apache.xml.security.utils.SignatureElementProxy;

public class ObjectContainer extends SignatureElementProxy
{
    public ObjectContainer(final Document doc) {
        super(doc);
    }
    
    public ObjectContainer(final Element element, final String baseURI) throws XMLSecurityException {
        super(element, baseURI);
    }
    
    public void setId(final String Id) {
        if (Id != null) {
            this.setLocalIdAttribute("Id", Id);
        }
    }
    
    public String getId() {
        return this.getLocalAttribute("Id");
    }
    
    public void setMimeType(final String MimeType) {
        if (MimeType != null) {
            this.setLocalAttribute("MimeType", MimeType);
        }
    }
    
    public String getMimeType() {
        return this.getLocalAttribute("MimeType");
    }
    
    public void setEncoding(final String Encoding) {
        if (Encoding != null) {
            this.setLocalAttribute("Encoding", Encoding);
        }
    }
    
    public String getEncoding() {
        return this.getLocalAttribute("Encoding");
    }
    
    public Node appendChild(final Node node) {
        this.appendSelf(node);
        return node;
    }
    
    @Override
    public String getBaseLocalName() {
        return "Object";
    }
}
