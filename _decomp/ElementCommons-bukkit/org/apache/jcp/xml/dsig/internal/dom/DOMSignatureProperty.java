// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.jcp.xml.dsig.internal.dom;

import java.util.Iterator;
import org.w3c.dom.Document;
import javax.xml.crypto.dom.DOMCryptoContext;
import org.w3c.dom.Node;
import org.w3c.dom.Attr;
import javax.xml.crypto.MarshalException;
import org.w3c.dom.Element;
import java.util.Collections;
import java.util.Collection;
import java.util.ArrayList;
import javax.xml.crypto.XMLStructure;
import java.util.List;
import javax.xml.crypto.dsig.SignatureProperty;

public final class DOMSignatureProperty extends DOMStructure implements SignatureProperty
{
    private final String id;
    private final String target;
    private final List<XMLStructure> content;
    
    public DOMSignatureProperty(final List<? extends XMLStructure> content, final String target, final String id) {
        if (target == null) {
            throw new NullPointerException("target cannot be null");
        }
        if (content == null) {
            throw new NullPointerException("content cannot be null");
        }
        if (content.isEmpty()) {
            throw new IllegalArgumentException("content cannot be empty");
        }
        this.content = Collections.unmodifiableList((List<? extends XMLStructure>)new ArrayList<XMLStructure>(content));
        for (int i = 0, size = this.content.size(); i < size; ++i) {
            if (!(this.content.get(i) instanceof XMLStructure)) {
                throw new ClassCastException("content[" + i + "] is not a valid type");
            }
        }
        this.target = target;
        this.id = id;
    }
    
    public DOMSignatureProperty(final Element propElem) throws MarshalException {
        this.target = DOMUtils.getAttributeValue(propElem, "Target");
        if (this.target == null) {
            throw new MarshalException("target cannot be null");
        }
        final Attr attr = propElem.getAttributeNodeNS(null, "Id");
        if (attr != null) {
            this.id = attr.getValue();
            propElem.setIdAttributeNode(attr, true);
        }
        else {
            this.id = null;
        }
        final List<XMLStructure> newContent = new ArrayList<XMLStructure>();
        for (Node firstChild = propElem.getFirstChild(); firstChild != null; firstChild = firstChild.getNextSibling()) {
            newContent.add(new javax.xml.crypto.dom.DOMStructure(firstChild));
        }
        if (newContent.isEmpty()) {
            throw new MarshalException("content cannot be empty");
        }
        this.content = Collections.unmodifiableList((List<? extends XMLStructure>)newContent);
    }
    
    @Override
    public List<XMLStructure> getContent() {
        return this.content;
    }
    
    @Override
    public String getId() {
        return this.id;
    }
    
    @Override
    public String getTarget() {
        return this.target;
    }
    
    @Override
    public void marshal(final Node parent, final String dsPrefix, final DOMCryptoContext context) throws MarshalException {
        final Document ownerDoc = DOMUtils.getOwnerDocument(parent);
        final Element propElem = DOMUtils.createElement(ownerDoc, "SignatureProperty", "http://www.w3.org/2000/09/xmldsig#", dsPrefix);
        DOMUtils.setAttributeID(propElem, "Id", this.id);
        DOMUtils.setAttribute(propElem, "Target", this.target);
        for (final XMLStructure property : this.content) {
            DOMUtils.appendChild(propElem, ((javax.xml.crypto.dom.DOMStructure)property).getNode());
        }
        parent.appendChild(propElem);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof SignatureProperty)) {
            return false;
        }
        final SignatureProperty osp = (SignatureProperty)o;
        final boolean idsEqual = (this.id == null) ? (osp.getId() == null) : this.id.equals(osp.getId());
        final List<XMLStructure> ospContent = osp.getContent();
        return this.equalsContent(this.content, ospContent) && this.target.equals(osp.getTarget()) && idsEqual;
    }
    
    @Override
    public int hashCode() {
        int result = 17;
        if (this.id != null) {
            result = 31 * result + this.id.hashCode();
        }
        result = 31 * result + this.target.hashCode();
        result = 31 * result + this.content.hashCode();
        return result;
    }
}
