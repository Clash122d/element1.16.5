// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.keys.content;

import org.w3c.dom.Attr;
import org.w3c.dom.Document;
import org.apache.xml.security.exceptions.XMLSecurityException;
import org.w3c.dom.Element;
import org.apache.xml.security.utils.Signature11ElementProxy;

public class KeyInfoReference extends Signature11ElementProxy implements KeyInfoContent
{
    public KeyInfoReference(final Element element, final String baseURI) throws XMLSecurityException {
        super(element, baseURI);
    }
    
    public KeyInfoReference(final Document doc, final String uri) {
        super(doc);
        this.setLocalAttribute("URI", uri);
    }
    
    public Attr getURIAttr() {
        return this.getElement().getAttributeNodeNS(null, "URI");
    }
    
    public String getURI() {
        return this.getURIAttr().getNodeValue();
    }
    
    public void setId(final String id) {
        this.setLocalIdAttribute("Id", id);
    }
    
    public String getId() {
        return this.getLocalAttribute("Id");
    }
    
    @Override
    public String getBaseLocalName() {
        return "KeyInfoReference";
    }
}
