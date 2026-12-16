// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.jcp.xml.dsig.internal.dom;

import java.util.Iterator;
import org.w3c.dom.Document;
import javax.xml.crypto.dom.DOMCryptoContext;
import javax.xml.crypto.MarshalException;
import org.w3c.dom.Node;
import java.security.Provider;
import javax.xml.crypto.XMLCryptoContext;
import org.w3c.dom.Element;
import java.util.Collections;
import java.util.Collection;
import java.util.ArrayList;
import javax.xml.crypto.dsig.Reference;
import java.util.List;
import javax.xml.crypto.dsig.Manifest;

public final class DOMManifest extends DOMStructure implements Manifest
{
    private final List<Reference> references;
    private final String id;
    
    public DOMManifest(final List<? extends Reference> references, final String id) {
        if (references == null) {
            throw new NullPointerException("references cannot be null");
        }
        this.references = Collections.unmodifiableList((List<? extends Reference>)new ArrayList<Reference>(references));
        if (this.references.isEmpty()) {
            throw new IllegalArgumentException("list of references must contain at least one entry");
        }
        for (int i = 0, size = this.references.size(); i < size; ++i) {
            if (!(this.references.get(i) instanceof Reference)) {
                throw new ClassCastException("references[" + i + "] is not a valid type");
            }
        }
        this.id = id;
    }
    
    public DOMManifest(final Element manElem, final XMLCryptoContext context, final Provider provider) throws MarshalException {
        this.id = DOMUtils.getIdAttributeValue(manElem, "Id");
        final boolean secVal = Utils.secureValidation(context);
        Element refElem = DOMUtils.getFirstChildElement(manElem, "Reference", "http://www.w3.org/2000/09/xmldsig#");
        final List<Reference> refs = new ArrayList<Reference>();
        refs.add(new DOMReference(refElem, context, provider));
        for (refElem = DOMUtils.getNextSiblingElement(refElem); refElem != null; refElem = DOMUtils.getNextSiblingElement(refElem)) {
            final String localName = refElem.getLocalName();
            final String namespace = refElem.getNamespaceURI();
            if (!"Reference".equals(localName) || !"http://www.w3.org/2000/09/xmldsig#".equals(namespace)) {
                throw new MarshalException("Invalid element name: " + namespace + ":" + localName + ", expected Reference");
            }
            refs.add(new DOMReference(refElem, context, provider));
            if (secVal && refs.size() > 30) {
                final String error = "A maxiumum of 30 references per Manifest are allowed with secure validation";
                throw new MarshalException(error);
            }
        }
        this.references = Collections.unmodifiableList((List<? extends Reference>)refs);
    }
    
    @Override
    public String getId() {
        return this.id;
    }
    
    public static List<Reference> getManifestReferences(final Manifest mf) {
        return mf.getReferences();
    }
    
    @Override
    public List<Reference> getReferences() {
        return this.references;
    }
    
    @Override
    public void marshal(final Node parent, final String dsPrefix, final DOMCryptoContext context) throws MarshalException {
        final Document ownerDoc = DOMUtils.getOwnerDocument(parent);
        final Element manElem = DOMUtils.createElement(ownerDoc, "Manifest", "http://www.w3.org/2000/09/xmldsig#", dsPrefix);
        DOMUtils.setAttributeID(manElem, "Id", this.id);
        for (final Reference ref : this.references) {
            ((DOMReference)ref).marshal(manElem, dsPrefix, context);
        }
        parent.appendChild(manElem);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Manifest)) {
            return false;
        }
        final Manifest oman = (Manifest)o;
        final boolean idsEqual = (this.id == null) ? (oman.getId() == null) : this.id.equals(oman.getId());
        return idsEqual && this.references.equals(oman.getReferences());
    }
    
    @Override
    public int hashCode() {
        int result = 17;
        if (this.id != null) {
            result = 31 * result + this.id.hashCode();
        }
        result = 31 * result + this.references.hashCode();
        return result;
    }
}
