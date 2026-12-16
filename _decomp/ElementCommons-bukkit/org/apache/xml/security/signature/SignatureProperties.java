// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.signature;

import org.apache.xml.security.utils.ElementProxy;
import org.apache.xml.security.exceptions.XMLSecurityException;
import org.w3c.dom.Attr;
import org.apache.xml.security.utils.XMLUtils;
import org.w3c.dom.Element;
import org.w3c.dom.Document;
import org.apache.xml.security.utils.SignatureElementProxy;

public class SignatureProperties extends SignatureElementProxy
{
    public SignatureProperties(final Document doc) {
        super(doc);
        this.addReturnToSelf();
    }
    
    public SignatureProperties(final Element element, final String baseURI) throws XMLSecurityException {
        super(element, baseURI);
        final Attr attr = element.getAttributeNodeNS(null, "Id");
        if (attr != null) {
            element.setIdAttributeNode(attr, true);
        }
        final Element[] selectDsNodes;
        final Element[] propertyElems = selectDsNodes = XMLUtils.selectDsNodes(this.getFirstChild(), "SignatureProperty");
        for (final Element propertyElem : selectDsNodes) {
            final Attr propertyAttr = propertyElem.getAttributeNodeNS(null, "Id");
            if (propertyAttr != null) {
                propertyElem.setIdAttributeNode(propertyAttr, true);
            }
        }
    }
    
    public int getLength() {
        final Element[] propertyElems = XMLUtils.selectDsNodes(this.getFirstChild(), "SignatureProperty");
        return propertyElems.length;
    }
    
    public SignatureProperty item(final int i) throws XMLSignatureException {
        try {
            final Element propertyElem = XMLUtils.selectDsNode(this.getFirstChild(), "SignatureProperty", i);
            if (propertyElem == null) {
                return null;
            }
            return new SignatureProperty(propertyElem, this.baseURI);
        }
        catch (final XMLSecurityException ex) {
            throw new XMLSignatureException(ex);
        }
    }
    
    public void setId(final String Id) {
        if (Id != null) {
            this.setLocalIdAttribute("Id", Id);
        }
    }
    
    public String getId() {
        return this.getLocalAttribute("Id");
    }
    
    public void addSignatureProperty(final SignatureProperty sp) {
        this.appendSelf(sp);
        this.addReturnToSelf();
    }
    
    @Override
    public String getBaseLocalName() {
        return "SignatureProperties";
    }
}
