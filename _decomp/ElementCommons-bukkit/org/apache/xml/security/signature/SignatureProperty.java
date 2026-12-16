// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.signature;

import org.w3c.dom.Node;
import org.apache.xml.security.exceptions.XMLSecurityException;
import org.w3c.dom.Element;
import org.w3c.dom.Document;
import org.apache.xml.security.utils.SignatureElementProxy;

public class SignatureProperty extends SignatureElementProxy
{
    public SignatureProperty(final Document doc, final String target) {
        this(doc, target, null);
    }
    
    public SignatureProperty(final Document doc, final String target, final String id) {
        super(doc);
        this.setTarget(target);
        this.setId(id);
    }
    
    public SignatureProperty(final Element element, final String baseURI) throws XMLSecurityException {
        super(element, baseURI);
    }
    
    public void setId(final String id) {
        if (id != null) {
            this.setLocalIdAttribute("Id", id);
        }
    }
    
    public String getId() {
        return this.getLocalAttribute("Id");
    }
    
    public void setTarget(final String target) {
        if (target != null) {
            this.setLocalAttribute("Target", target);
        }
    }
    
    public String getTarget() {
        return this.getLocalAttribute("Target");
    }
    
    public Node appendChild(final Node node) {
        this.appendSelf(node);
        return node;
    }
    
    @Override
    public String getBaseLocalName() {
        return "SignatureProperty";
    }
}
