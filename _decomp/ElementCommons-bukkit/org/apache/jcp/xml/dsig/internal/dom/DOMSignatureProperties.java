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
import javax.xml.crypto.dsig.SignatureProperty;
import java.util.List;
import javax.xml.crypto.dsig.SignatureProperties;

public final class DOMSignatureProperties extends DOMStructure implements SignatureProperties
{
    private final String id;
    private final List<SignatureProperty> properties;
    
    public DOMSignatureProperties(final List<? extends SignatureProperty> properties, final String id) {
        if (properties == null) {
            throw new NullPointerException("properties cannot be null");
        }
        if (properties.isEmpty()) {
            throw new IllegalArgumentException("properties cannot be empty");
        }
        this.properties = Collections.unmodifiableList((List<? extends SignatureProperty>)new ArrayList<SignatureProperty>(properties));
        for (int i = 0, size = this.properties.size(); i < size; ++i) {
            if (!(this.properties.get(i) instanceof SignatureProperty)) {
                throw new ClassCastException("properties[" + i + "] is not a valid type");
            }
        }
        this.id = id;
    }
    
    public DOMSignatureProperties(final Element propsElem) throws MarshalException {
        final Attr attr = propsElem.getAttributeNodeNS(null, "Id");
        if (attr != null) {
            this.id = attr.getValue();
            propsElem.setIdAttributeNode(attr, true);
        }
        else {
            this.id = null;
        }
        final List<SignatureProperty> newProperties = new ArrayList<SignatureProperty>();
        for (Node firstChild = propsElem.getFirstChild(); firstChild != null; firstChild = firstChild.getNextSibling()) {
            if (firstChild.getNodeType() == 1) {
                final String name = firstChild.getLocalName();
                final String namespace = firstChild.getNamespaceURI();
                if (!"SignatureProperty".equals(name) || !"http://www.w3.org/2000/09/xmldsig#".equals(namespace)) {
                    throw new MarshalException("Invalid element name: " + namespace + ":" + name + ", expected SignatureProperty");
                }
                newProperties.add(new DOMSignatureProperty((Element)firstChild));
            }
        }
        if (newProperties.isEmpty()) {
            throw new MarshalException("properties cannot be empty");
        }
        this.properties = Collections.unmodifiableList((List<? extends SignatureProperty>)newProperties);
    }
    
    @Override
    public List<SignatureProperty> getProperties() {
        return this.properties;
    }
    
    @Override
    public String getId() {
        return this.id;
    }
    
    @Override
    public void marshal(final Node parent, final String dsPrefix, final DOMCryptoContext context) throws MarshalException {
        final Document ownerDoc = DOMUtils.getOwnerDocument(parent);
        final Element propsElem = DOMUtils.createElement(ownerDoc, "SignatureProperties", "http://www.w3.org/2000/09/xmldsig#", dsPrefix);
        DOMUtils.setAttributeID(propsElem, "Id", this.id);
        for (final SignatureProperty property : this.properties) {
            ((DOMSignatureProperty)property).marshal(propsElem, dsPrefix, context);
        }
        parent.appendChild(propsElem);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof SignatureProperties)) {
            return false;
        }
        final SignatureProperties osp = (SignatureProperties)o;
        final boolean idsEqual = (this.id == null) ? (osp.getId() == null) : this.id.equals(osp.getId());
        return this.properties.equals(osp.getProperties()) && idsEqual;
    }
    
    @Override
    public int hashCode() {
        int result = 17;
        if (this.id != null) {
            result = 31 * result + this.id.hashCode();
        }
        result = 31 * result + this.properties.hashCode();
        return result;
    }
}
