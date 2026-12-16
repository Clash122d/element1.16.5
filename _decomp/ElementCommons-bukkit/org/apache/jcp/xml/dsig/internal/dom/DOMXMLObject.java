// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.jcp.xml.dsig.internal.dom;

import java.util.Iterator;
import org.w3c.dom.Document;
import javax.xml.crypto.dom.DOMCryptoContext;
import javax.xml.crypto.MarshalException;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.Attr;
import java.security.Provider;
import javax.xml.crypto.XMLCryptoContext;
import java.util.Collection;
import java.util.ArrayList;
import java.util.Collections;
import org.w3c.dom.Element;
import javax.xml.crypto.XMLStructure;
import java.util.List;
import javax.xml.crypto.dsig.XMLObject;

public final class DOMXMLObject extends DOMStructure implements XMLObject
{
    private final String id;
    private final String mimeType;
    private final String encoding;
    private final List<XMLStructure> content;
    private Element objectElem;
    
    public DOMXMLObject(final List<? extends XMLStructure> content, final String id, final String mimeType, final String encoding) {
        if (content == null || content.isEmpty()) {
            this.content = Collections.emptyList();
        }
        else {
            this.content = Collections.unmodifiableList((List<? extends XMLStructure>)new ArrayList<XMLStructure>(content));
            for (int i = 0, size = this.content.size(); i < size; ++i) {
                if (!(this.content.get(i) instanceof XMLStructure)) {
                    throw new ClassCastException("content[" + i + "] is not a valid type");
                }
            }
        }
        this.id = id;
        this.mimeType = mimeType;
        this.encoding = encoding;
    }
    
    public DOMXMLObject(final Element objElem, final XMLCryptoContext context, final Provider provider) throws MarshalException {
        this.encoding = DOMUtils.getAttributeValue(objElem, "Encoding");
        final Attr attr = objElem.getAttributeNodeNS(null, "Id");
        if (attr != null) {
            this.id = attr.getValue();
            objElem.setIdAttributeNode(attr, true);
        }
        else {
            this.id = null;
        }
        this.mimeType = DOMUtils.getAttributeValue(objElem, "MimeType");
        final List<XMLStructure> newContent = new ArrayList<XMLStructure>();
        for (Node firstChild = objElem.getFirstChild(); firstChild != null; firstChild = firstChild.getNextSibling()) {
            if (firstChild.getNodeType() == 1) {
                final Element childElem = (Element)firstChild;
                final String tag = childElem.getLocalName();
                final String namespace = childElem.getNamespaceURI();
                if ("Manifest".equals(tag) && "http://www.w3.org/2000/09/xmldsig#".equals(namespace)) {
                    newContent.add(new DOMManifest(childElem, context, provider));
                }
                else if ("SignatureProperties".equals(tag) && "http://www.w3.org/2000/09/xmldsig#".equals(namespace)) {
                    newContent.add(new DOMSignatureProperties(childElem));
                }
                else if ("X509Data".equals(tag) && "http://www.w3.org/2000/09/xmldsig#".equals(namespace)) {
                    newContent.add(new DOMX509Data(childElem));
                }
                else {
                    newContent.add(new javax.xml.crypto.dom.DOMStructure(firstChild));
                }
            }
            else {
                newContent.add(new javax.xml.crypto.dom.DOMStructure(firstChild));
            }
        }
        final NamedNodeMap nnm = objElem.getAttributes();
        for (int idx = 0; idx < nnm.getLength(); ++idx) {
            final Node nsDecl = nnm.item(idx);
            if (DOMUtils.isNamespace(nsDecl)) {
                newContent.add(new javax.xml.crypto.dom.DOMStructure(nsDecl));
            }
        }
        if (newContent.isEmpty()) {
            this.content = Collections.emptyList();
        }
        else {
            this.content = Collections.unmodifiableList((List<? extends XMLStructure>)newContent);
        }
        this.objectElem = objElem;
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
    public String getMimeType() {
        return this.mimeType;
    }
    
    @Override
    public String getEncoding() {
        return this.encoding;
    }
    
    @Override
    public void marshal(final Node parent, final String dsPrefix, final DOMCryptoContext context) throws MarshalException {
        final Document ownerDoc = DOMUtils.getOwnerDocument(parent);
        Element objElem = this.objectElem;
        if (objElem == null) {
            objElem = DOMUtils.createElement(ownerDoc, "Object", "http://www.w3.org/2000/09/xmldsig#", dsPrefix);
            DOMUtils.setAttributeID(objElem, "Id", this.id);
            DOMUtils.setAttribute(objElem, "MimeType", this.mimeType);
            DOMUtils.setAttribute(objElem, "Encoding", this.encoding);
            for (final XMLStructure object : this.content) {
                if (object instanceof DOMStructure) {
                    ((DOMStructure)object).marshal(objElem, dsPrefix, context);
                }
                else {
                    final javax.xml.crypto.dom.DOMStructure domObject = (javax.xml.crypto.dom.DOMStructure)object;
                    DOMUtils.appendChild(objElem, domObject.getNode());
                }
            }
        }
        parent.appendChild(objElem);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof XMLObject)) {
            return false;
        }
        final XMLObject oxo = (XMLObject)o;
        final boolean idsEqual = (this.id == null) ? (oxo.getId() == null) : this.id.equals(oxo.getId());
        final boolean encodingsEqual = (this.encoding == null) ? (oxo.getEncoding() == null) : this.encoding.equals(oxo.getEncoding());
        final boolean mimeTypesEqual = (this.mimeType == null) ? (oxo.getMimeType() == null) : this.mimeType.equals(oxo.getMimeType());
        return idsEqual && encodingsEqual && mimeTypesEqual && this.equalsContent(this.content, oxo.getContent());
    }
    
    @Override
    public int hashCode() {
        int result = 17;
        if (this.id != null) {
            result = 31 * result + this.id.hashCode();
        }
        if (this.encoding != null) {
            result = 31 * result + this.encoding.hashCode();
        }
        if (this.mimeType != null) {
            result = 31 * result + this.mimeType.hashCode();
        }
        result = 31 * result + this.content.hashCode();
        return result;
    }
}
