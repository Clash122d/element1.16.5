// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.jcp.xml.dsig.internal.dom;

import java.util.Iterator;
import org.w3c.dom.Document;
import javax.xml.crypto.dom.DOMCryptoContext;
import javax.xml.crypto.dsig.dom.DOMSignContext;
import org.w3c.dom.Attr;
import org.w3c.dom.Node;
import javax.xml.crypto.MarshalException;
import java.security.Provider;
import javax.xml.crypto.XMLCryptoContext;
import org.w3c.dom.Element;
import java.util.Collections;
import java.util.Collection;
import java.util.ArrayList;
import javax.xml.crypto.XMLStructure;
import java.util.List;
import javax.xml.crypto.dsig.keyinfo.KeyInfo;

public final class DOMKeyInfo extends DOMStructure implements KeyInfo
{
    private final String id;
    private final List<XMLStructure> keyInfoTypes;
    
    public static List<XMLStructure> getContent(final KeyInfo ki) {
        return ki.getContent();
    }
    
    public DOMKeyInfo(final List<? extends XMLStructure> content, final String id) {
        if (content == null) {
            throw new NullPointerException("content cannot be null");
        }
        this.keyInfoTypes = Collections.unmodifiableList((List<? extends XMLStructure>)new ArrayList<XMLStructure>(content));
        if (this.keyInfoTypes.isEmpty()) {
            throw new IllegalArgumentException("content cannot be empty");
        }
        for (int i = 0, size = this.keyInfoTypes.size(); i < size; ++i) {
            if (!(this.keyInfoTypes.get(i) instanceof XMLStructure)) {
                throw new ClassCastException("content[" + i + "] is not a valid KeyInfo type");
            }
        }
        this.id = id;
    }
    
    public DOMKeyInfo(final Element kiElem, final XMLCryptoContext context, final Provider provider) throws MarshalException {
        final Attr attr = kiElem.getAttributeNodeNS(null, "Id");
        if (attr != null) {
            this.id = attr.getValue();
            kiElem.setIdAttributeNode(attr, true);
        }
        else {
            this.id = null;
        }
        final List<XMLStructure> content = new ArrayList<XMLStructure>();
        Node firstChild = kiElem.getFirstChild();
        if (firstChild == null) {
            throw new MarshalException("KeyInfo must contain at least one type");
        }
        while (firstChild != null) {
            if (firstChild.getNodeType() == 1) {
                final Element childElem = (Element)firstChild;
                final String localName = childElem.getLocalName();
                final String namespace = childElem.getNamespaceURI();
                if ("X509Data".equals(localName) && "http://www.w3.org/2000/09/xmldsig#".equals(namespace)) {
                    content.add(new DOMX509Data(childElem));
                }
                else if ("KeyName".equals(localName) && "http://www.w3.org/2000/09/xmldsig#".equals(namespace)) {
                    content.add(new DOMKeyName(childElem));
                }
                else if ("KeyValue".equals(localName) && "http://www.w3.org/2000/09/xmldsig#".equals(namespace)) {
                    content.add(DOMKeyValue.unmarshal(childElem));
                }
                else if ("RetrievalMethod".equals(localName) && "http://www.w3.org/2000/09/xmldsig#".equals(namespace)) {
                    content.add(new DOMRetrievalMethod(childElem, context, provider));
                }
                else if ("PGPData".equals(localName) && "http://www.w3.org/2000/09/xmldsig#".equals(namespace)) {
                    content.add(new DOMPGPData(childElem));
                }
                else {
                    content.add(new javax.xml.crypto.dom.DOMStructure(childElem));
                }
            }
            firstChild = firstChild.getNextSibling();
        }
        this.keyInfoTypes = Collections.unmodifiableList((List<? extends XMLStructure>)content);
    }
    
    @Override
    public String getId() {
        return this.id;
    }
    
    @Override
    public List<XMLStructure> getContent() {
        return this.keyInfoTypes;
    }
    
    @Override
    public void marshal(final XMLStructure parent, final XMLCryptoContext context) throws MarshalException {
        if (parent == null) {
            throw new NullPointerException("parent is null");
        }
        if (!(parent instanceof javax.xml.crypto.dom.DOMStructure)) {
            throw new ClassCastException("parent must be of type DOMStructure");
        }
        final Node pNode = ((javax.xml.crypto.dom.DOMStructure)parent).getNode();
        final String dsPrefix = DOMUtils.getSignaturePrefix(context);
        final Element kiElem = DOMUtils.createElement(DOMUtils.getOwnerDocument(pNode), "KeyInfo", "http://www.w3.org/2000/09/xmldsig#", dsPrefix);
        if (dsPrefix == null || dsPrefix.length() == 0) {
            kiElem.setAttributeNS("http://www.w3.org/2000/xmlns/", "xmlns", "http://www.w3.org/2000/09/xmldsig#");
        }
        else {
            kiElem.setAttributeNS("http://www.w3.org/2000/xmlns/", "xmlns:" + dsPrefix, "http://www.w3.org/2000/09/xmldsig#");
        }
        Node nextSibling = null;
        if (context instanceof DOMSignContext) {
            nextSibling = ((DOMSignContext)context).getNextSibling();
        }
        this.marshal(pNode, kiElem, nextSibling, dsPrefix, (DOMCryptoContext)context);
    }
    
    @Override
    public void marshal(final Node parent, final String dsPrefix, final DOMCryptoContext context) throws MarshalException {
        this.marshal(parent, null, dsPrefix, context);
    }
    
    public void marshal(final Node parent, final Node nextSibling, final String dsPrefix, final DOMCryptoContext context) throws MarshalException {
        final Document ownerDoc = DOMUtils.getOwnerDocument(parent);
        final Element kiElem = DOMUtils.createElement(ownerDoc, "KeyInfo", "http://www.w3.org/2000/09/xmldsig#", dsPrefix);
        this.marshal(parent, kiElem, nextSibling, dsPrefix, context);
    }
    
    private void marshal(final Node parent, final Element kiElem, final Node nextSibling, final String dsPrefix, final DOMCryptoContext context) throws MarshalException {
        for (final XMLStructure kiType : this.keyInfoTypes) {
            if (kiType instanceof DOMStructure) {
                ((DOMStructure)kiType).marshal(kiElem, dsPrefix, context);
            }
            else {
                DOMUtils.appendChild(kiElem, ((javax.xml.crypto.dom.DOMStructure)kiType).getNode());
            }
        }
        DOMUtils.setAttributeID(kiElem, "Id", this.id);
        parent.insertBefore(kiElem, nextSibling);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof KeyInfo)) {
            return false;
        }
        final KeyInfo oki = (KeyInfo)o;
        final boolean idsEqual = (this.id == null) ? (oki.getId() == null) : this.id.equals(oki.getId());
        return this.keyInfoTypes.equals(oki.getContent()) && idsEqual;
    }
    
    @Override
    public int hashCode() {
        int result = 17;
        if (this.id != null) {
            result = 31 * result + this.id.hashCode();
        }
        result = 31 * result + this.keyInfoTypes.hashCode();
        return result;
    }
}
