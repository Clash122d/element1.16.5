// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.jcp.xml.dsig.internal.dom;

import java.io.InputStream;
import org.apache.xml.security.utils.XMLUtils;
import java.io.ByteArrayInputStream;
import javax.xml.crypto.XMLStructure;
import javax.xml.crypto.URIDereferencer;
import javax.xml.crypto.NodeSetData;
import javax.xml.crypto.URIReferenceException;
import javax.xml.crypto.URIReference;
import javax.xml.crypto.Data;
import java.util.Iterator;
import org.w3c.dom.Document;
import javax.xml.crypto.dom.DOMCryptoContext;
import javax.xml.crypto.MarshalException;
import org.w3c.dom.Node;
import java.security.Provider;
import javax.xml.crypto.XMLCryptoContext;
import org.w3c.dom.Element;
import java.net.URISyntaxException;
import java.net.URI;
import java.util.Collection;
import java.util.ArrayList;
import java.util.Collections;
import org.w3c.dom.Attr;
import javax.xml.crypto.dsig.Transform;
import java.util.List;
import javax.xml.crypto.dom.DOMURIReference;
import javax.xml.crypto.dsig.keyinfo.RetrievalMethod;

public final class DOMRetrievalMethod extends DOMStructure implements RetrievalMethod, DOMURIReference
{
    private final List<Transform> transforms;
    private String uri;
    private String type;
    private Attr here;
    
    public DOMRetrievalMethod(final String uri, final String type, final List<? extends Transform> transforms) {
        if (uri == null) {
            throw new NullPointerException("uri cannot be null");
        }
        if (transforms == null || transforms.isEmpty()) {
            this.transforms = Collections.emptyList();
        }
        else {
            this.transforms = Collections.unmodifiableList((List<? extends Transform>)new ArrayList<Transform>(transforms));
            for (int i = 0, size = this.transforms.size(); i < size; ++i) {
                if (!(this.transforms.get(i) instanceof Transform)) {
                    throw new ClassCastException("transforms[" + i + "] is not a valid type");
                }
            }
        }
        this.uri = uri;
        if (!uri.isEmpty()) {
            try {
                new URI(uri);
            }
            catch (final URISyntaxException e) {
                throw new IllegalArgumentException(e.getMessage());
            }
        }
        this.type = type;
    }
    
    public DOMRetrievalMethod(final Element rmElem, final XMLCryptoContext context, final Provider provider) throws MarshalException {
        this.uri = DOMUtils.getAttributeValue(rmElem, "URI");
        this.type = DOMUtils.getAttributeValue(rmElem, "Type");
        this.here = rmElem.getAttributeNodeNS(null, "URI");
        final boolean secVal = Utils.secureValidation(context);
        final List<Transform> newTransforms = new ArrayList<Transform>();
        final Element transformsElem = DOMUtils.getFirstChildElement(rmElem);
        if (transformsElem != null) {
            final String localName = transformsElem.getLocalName();
            String namespace = transformsElem.getNamespaceURI();
            if (!"Transforms".equals(localName) || !"http://www.w3.org/2000/09/xmldsig#".equals(namespace)) {
                throw new MarshalException("Invalid element name: " + namespace + ":" + localName + ", expected Transforms");
            }
            for (Element transformElem = DOMUtils.getFirstChildElement(transformsElem, "Transform", "http://www.w3.org/2000/09/xmldsig#"); transformElem != null; transformElem = DOMUtils.getNextSiblingElement(transformElem)) {
                final String name = transformElem.getLocalName();
                namespace = transformElem.getNamespaceURI();
                if (!"Transform".equals(name) || !"http://www.w3.org/2000/09/xmldsig#".equals(namespace)) {
                    throw new MarshalException("Invalid element name: " + name + ", expected Transform");
                }
                newTransforms.add(new DOMTransform(transformElem, context, provider));
                if (secVal && newTransforms.size() > 5) {
                    final String error = "A maxiumum of 5 transforms per Reference are allowed with secure validation";
                    throw new MarshalException(error);
                }
            }
        }
        if (newTransforms.isEmpty()) {
            this.transforms = Collections.emptyList();
        }
        else {
            this.transforms = Collections.unmodifiableList((List<? extends Transform>)newTransforms);
        }
    }
    
    @Override
    public String getURI() {
        return this.uri;
    }
    
    @Override
    public String getType() {
        return this.type;
    }
    
    @Override
    public List<Transform> getTransforms() {
        return this.transforms;
    }
    
    @Override
    public void marshal(final Node parent, final String dsPrefix, final DOMCryptoContext context) throws MarshalException {
        final Document ownerDoc = DOMUtils.getOwnerDocument(parent);
        final Element rmElem = DOMUtils.createElement(ownerDoc, "RetrievalMethod", "http://www.w3.org/2000/09/xmldsig#", dsPrefix);
        DOMUtils.setAttribute(rmElem, "URI", this.uri);
        DOMUtils.setAttribute(rmElem, "Type", this.type);
        if (!this.transforms.isEmpty()) {
            final Element transformsElem = DOMUtils.createElement(ownerDoc, "Transforms", "http://www.w3.org/2000/09/xmldsig#", dsPrefix);
            rmElem.appendChild(transformsElem);
            for (final Transform transform : this.transforms) {
                ((DOMTransform)transform).marshal(transformsElem, dsPrefix, context);
            }
        }
        parent.appendChild(rmElem);
        this.here = rmElem.getAttributeNodeNS(null, "URI");
    }
    
    @Override
    public Node getHere() {
        return this.here;
    }
    
    @Override
    public Data dereference(final XMLCryptoContext context) throws URIReferenceException {
        if (context == null) {
            throw new NullPointerException("context cannot be null");
        }
        URIDereferencer deref = context.getURIDereferencer();
        if (deref == null) {
            deref = DOMURIDereferencer.INSTANCE;
        }
        Data data = deref.dereference(this, context);
        try {
            for (final Transform transform : this.transforms) {
                data = ((DOMTransform)transform).transform(data, context);
            }
        }
        catch (final Exception e) {
            throw new URIReferenceException(e);
        }
        if (data instanceof NodeSetData && Utils.secureValidation(context)) {
            final NodeSetData nsd = (NodeSetData)data;
            final Iterator<?> i = nsd.iterator();
            if (i.hasNext()) {
                final Node root = (Node)i.next();
                if ("RetrievalMethod".equals(root.getLocalName())) {
                    throw new URIReferenceException("It is forbidden to have one RetrievalMethod point to another when secure validation is enabled");
                }
            }
        }
        return data;
    }
    
    public XMLStructure dereferenceAsXMLStructure(final XMLCryptoContext context) throws URIReferenceException {
        final boolean secVal = Utils.secureValidation(context);
        final ApacheData data = (ApacheData)this.dereference(context);
        try {
            final InputStream is = new ByteArrayInputStream(data.getXMLSignatureInput().getBytes());
            Throwable t = null;
            try {
                final Document doc = XMLUtils.read(is, secVal);
                final Element kiElem = doc.getDocumentElement();
                if ("X509Data".equals(kiElem.getLocalName()) && "http://www.w3.org/2000/09/xmldsig#".equals(kiElem.getNamespaceURI())) {
                    return new DOMX509Data(kiElem);
                }
                return null;
            }
            catch (final Throwable t2) {
                t = t2;
                throw t2;
            }
            finally {
                if (t != null) {
                    try {
                        is.close();
                    }
                    catch (final Throwable exception) {
                        t.addSuppressed(exception);
                    }
                }
                else {
                    is.close();
                }
            }
        }
        catch (final Exception e) {
            throw new URIReferenceException(e);
        }
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RetrievalMethod)) {
            return false;
        }
        final RetrievalMethod orm = (RetrievalMethod)obj;
        final boolean typesEqual = (this.type == null) ? (orm.getType() == null) : this.type.equals(orm.getType());
        return this.uri.equals(orm.getURI()) && this.transforms.equals(orm.getTransforms()) && typesEqual;
    }
    
    @Override
    public int hashCode() {
        int result = 17;
        if (this.type != null) {
            result = 31 * result + this.type.hashCode();
        }
        result = 31 * result + this.uri.hashCode();
        result = 31 * result + this.transforms.hashCode();
        return result;
    }
}
