// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.jcp.xml.dsig.internal.dom;

import javax.xml.crypto.MarshalException;
import org.w3c.dom.Document;
import javax.xml.crypto.dom.DOMCryptoContext;
import org.w3c.dom.Node;
import org.w3c.dom.Element;
import javax.xml.crypto.dsig.keyinfo.KeyName;

public final class DOMKeyName extends DOMStructure implements KeyName
{
    private final String name;
    
    public DOMKeyName(final String name) {
        if (name == null) {
            throw new NullPointerException("name cannot be null");
        }
        this.name = name;
    }
    
    public DOMKeyName(final Element knElem) {
        this.name = knElem.getFirstChild().getNodeValue();
    }
    
    @Override
    public String getName() {
        return this.name;
    }
    
    @Override
    public void marshal(final Node parent, final String dsPrefix, final DOMCryptoContext context) throws MarshalException {
        final Document ownerDoc = DOMUtils.getOwnerDocument(parent);
        final Element knElem = DOMUtils.createElement(ownerDoc, "KeyName", "http://www.w3.org/2000/09/xmldsig#", dsPrefix);
        knElem.appendChild(ownerDoc.createTextNode(this.name));
        parent.appendChild(knElem);
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KeyName)) {
            return false;
        }
        final KeyName okn = (KeyName)obj;
        return this.name.equals(okn.getName());
    }
    
    @Override
    public int hashCode() {
        int result = 17;
        result = 31 * result + this.name.hashCode();
        return result;
    }
}
