// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.jcp.xml.dsig.internal.dom;

import org.slf4j.LoggerFactory;
import java.security.AccessController;
import java.util.Set;
import org.apache.xml.security.c14n.CanonicalizationException;
import java.io.IOException;
import javax.xml.crypto.dsig.TransformException;
import javax.xml.crypto.dsig.TransformService;
import javax.xml.crypto.NodeSetData;
import org.apache.xml.security.signature.XMLSignatureInput;
import javax.xml.crypto.OctetStreamData;
import java.io.OutputStream;
import org.apache.xml.security.utils.UnsyncBufferedOutputStream;
import org.apache.jcp.xml.dsig.internal.DigesterOutputStream;
import java.security.NoSuchAlgorithmException;
import javax.xml.crypto.URIDereferencer;
import javax.xml.crypto.URIReferenceException;
import javax.xml.crypto.URIReference;
import java.util.Arrays;
import javax.xml.crypto.dsig.XMLValidateContext;
import javax.xml.crypto.dsig.XMLSignatureException;
import javax.xml.crypto.dsig.XMLSignContext;
import java.util.Iterator;
import org.w3c.dom.Document;
import javax.xml.crypto.dom.DOMCryptoContext;
import org.apache.xml.security.utils.XMLUtils;
import javax.xml.crypto.MarshalException;
import org.w3c.dom.Node;
import javax.xml.crypto.XMLCryptoContext;
import java.net.URISyntaxException;
import java.net.URI;
import java.util.Collections;
import java.util.Collection;
import java.util.ArrayList;
import java.security.Provider;
import java.security.MessageDigest;
import java.io.InputStream;
import org.w3c.dom.Element;
import org.w3c.dom.Attr;
import javax.xml.crypto.Data;
import javax.xml.crypto.dsig.Transform;
import java.util.List;
import javax.xml.crypto.dsig.DigestMethod;
import org.slf4j.Logger;
import javax.xml.crypto.dom.DOMURIReference;
import javax.xml.crypto.dsig.Reference;

public final class DOMReference extends DOMStructure implements Reference, DOMURIReference
{
    public static final int MAXIMUM_TRANSFORM_COUNT = 5;
    private static boolean useC14N11;
    private static final Logger LOG;
    private final DigestMethod digestMethod;
    private final String id;
    private final List<Transform> transforms;
    private List<Transform> allTransforms;
    private final Data appliedTransformData;
    private Attr here;
    private final String uri;
    private final String type;
    private byte[] digestValue;
    private byte[] calcDigestValue;
    private Element refElem;
    private boolean digested;
    private boolean validated;
    private boolean validationStatus;
    private Data derefData;
    private InputStream dis;
    private MessageDigest md;
    private Provider provider;
    
    public DOMReference(final String uri, final String type, final DigestMethod dm, final List<? extends Transform> transforms, final String id, final Provider provider) {
        this(uri, type, dm, null, null, transforms, id, null, provider);
    }
    
    public DOMReference(final String uri, final String type, final DigestMethod dm, final List<? extends Transform> appliedTransforms, final Data result, final List<? extends Transform> transforms, final String id, final Provider provider) {
        this(uri, type, dm, appliedTransforms, result, transforms, id, null, provider);
    }
    
    public DOMReference(final String uri, final String type, final DigestMethod dm, final List<? extends Transform> appliedTransforms, final Data result, final List<? extends Transform> transforms, final String id, final byte[] digestValue, final Provider provider) {
        this.digested = false;
        this.validated = false;
        if (dm == null) {
            throw new NullPointerException("DigestMethod must be non-null");
        }
        if (appliedTransforms == null) {
            this.allTransforms = new ArrayList<Transform>();
        }
        else {
            this.allTransforms = new ArrayList<Transform>(appliedTransforms);
            for (int i = 0, size = this.allTransforms.size(); i < size; ++i) {
                if (!(this.allTransforms.get(i) instanceof Transform)) {
                    throw new ClassCastException("appliedTransforms[" + i + "] is not a valid type");
                }
            }
        }
        if (transforms == null) {
            this.transforms = Collections.emptyList();
        }
        else {
            this.transforms = new ArrayList<Transform>(transforms);
            for (int i = 0, size = this.transforms.size(); i < size; ++i) {
                if (!(this.transforms.get(i) instanceof Transform)) {
                    throw new ClassCastException("transforms[" + i + "] is not a valid type");
                }
            }
            this.allTransforms.addAll(this.transforms);
        }
        this.digestMethod = dm;
        this.uri = uri;
        if (uri != null && !uri.isEmpty()) {
            try {
                new URI(uri);
            }
            catch (final URISyntaxException e) {
                throw new IllegalArgumentException(e.getMessage());
            }
        }
        this.type = type;
        this.id = id;
        if (digestValue != null) {
            this.digestValue = digestValue.clone();
            this.digested = true;
        }
        this.appliedTransformData = result;
        this.provider = provider;
    }
    
    public DOMReference(final Element refElem, final XMLCryptoContext context, final Provider provider) throws MarshalException {
        this.digested = false;
        this.validated = false;
        final boolean secVal = Utils.secureValidation(context);
        Element nextSibling = DOMUtils.getFirstChildElement(refElem);
        final List<Transform> newTransforms = new ArrayList<Transform>(5);
        if ("Transforms".equals(nextSibling.getLocalName()) && "http://www.w3.org/2000/09/xmldsig#".equals(nextSibling.getNamespaceURI())) {
            Element transformElem = DOMUtils.getFirstChildElement(nextSibling, "Transform", "http://www.w3.org/2000/09/xmldsig#");
            newTransforms.add(new DOMTransform(transformElem, context, provider));
            for (transformElem = DOMUtils.getNextSiblingElement(transformElem); transformElem != null; transformElem = DOMUtils.getNextSiblingElement(transformElem)) {
                final String localName = transformElem.getLocalName();
                final String namespace = transformElem.getNamespaceURI();
                if (!"Transform".equals(localName) || !"http://www.w3.org/2000/09/xmldsig#".equals(namespace)) {
                    throw new MarshalException("Invalid element name: " + localName + ", expected Transform");
                }
                newTransforms.add(new DOMTransform(transformElem, context, provider));
                if (secVal && newTransforms.size() > 5) {
                    final String error = "A maxiumum of 5 transforms per Reference are allowed with secure validation";
                    throw new MarshalException(error);
                }
            }
            nextSibling = DOMUtils.getNextSiblingElement(nextSibling);
        }
        if (!"DigestMethod".equals(nextSibling.getLocalName()) && "http://www.w3.org/2000/09/xmldsig#".equals(nextSibling.getNamespaceURI())) {
            throw new MarshalException("Invalid element name: " + nextSibling.getLocalName() + ", expected DigestMethod");
        }
        final Element dmElem = nextSibling;
        this.digestMethod = DOMDigestMethod.unmarshal(dmElem);
        final String digestMethodAlgorithm = this.digestMethod.getAlgorithm();
        if (secVal && "http://www.w3.org/2001/04/xmldsig-more#md5".equals(digestMethodAlgorithm)) {
            throw new MarshalException("It is forbidden to use algorithm " + this.digestMethod + " when secure validation is enabled");
        }
        final Element dvElem = DOMUtils.getNextSiblingElement(dmElem, "DigestValue", "http://www.w3.org/2000/09/xmldsig#");
        final String content = XMLUtils.getFullTextChildrenFromNode(dvElem);
        this.digestValue = XMLUtils.decode(content);
        if (DOMUtils.getNextSiblingElement(dvElem) != null) {
            throw new MarshalException("Unexpected element after DigestValue element");
        }
        this.uri = DOMUtils.getAttributeValue(refElem, "URI");
        final Attr attr = refElem.getAttributeNodeNS(null, "Id");
        if (attr != null) {
            this.id = attr.getValue();
            refElem.setIdAttributeNode(attr, true);
        }
        else {
            this.id = null;
        }
        this.type = DOMUtils.getAttributeValue(refElem, "Type");
        this.here = refElem.getAttributeNodeNS(null, "URI");
        this.refElem = refElem;
        this.transforms = newTransforms;
        this.allTransforms = this.transforms;
        this.appliedTransformData = null;
        this.provider = provider;
    }
    
    @Override
    public DigestMethod getDigestMethod() {
        return this.digestMethod;
    }
    
    @Override
    public String getId() {
        return this.id;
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
        return Collections.unmodifiableList((List<? extends Transform>)this.allTransforms);
    }
    
    @Override
    public byte[] getDigestValue() {
        return (byte[])((this.digestValue == null) ? null : ((byte[])this.digestValue.clone()));
    }
    
    @Override
    public byte[] getCalculatedDigestValue() {
        return (byte[])((this.calcDigestValue == null) ? null : ((byte[])this.calcDigestValue.clone()));
    }
    
    @Override
    public void marshal(final Node parent, final String dsPrefix, final DOMCryptoContext context) throws MarshalException {
        DOMReference.LOG.debug("Marshalling Reference");
        final Document ownerDoc = DOMUtils.getOwnerDocument(parent);
        DOMUtils.setAttributeID(this.refElem = DOMUtils.createElement(ownerDoc, "Reference", "http://www.w3.org/2000/09/xmldsig#", dsPrefix), "Id", this.id);
        DOMUtils.setAttribute(this.refElem, "URI", this.uri);
        DOMUtils.setAttribute(this.refElem, "Type", this.type);
        if (!this.allTransforms.isEmpty()) {
            final Element transformsElem = DOMUtils.createElement(ownerDoc, "Transforms", "http://www.w3.org/2000/09/xmldsig#", dsPrefix);
            this.refElem.appendChild(transformsElem);
            for (final Transform transform : this.allTransforms) {
                ((DOMStructure)transform).marshal(transformsElem, dsPrefix, context);
            }
        }
        ((DOMDigestMethod)this.digestMethod).marshal(this.refElem, dsPrefix, context);
        DOMReference.LOG.debug("Adding digestValueElem");
        final Element digestValueElem = DOMUtils.createElement(ownerDoc, "DigestValue", "http://www.w3.org/2000/09/xmldsig#", dsPrefix);
        if (this.digestValue != null) {
            digestValueElem.appendChild(ownerDoc.createTextNode(XMLUtils.encodeToString(this.digestValue)));
        }
        this.refElem.appendChild(digestValueElem);
        parent.appendChild(this.refElem);
        this.here = this.refElem.getAttributeNodeNS(null, "URI");
    }
    
    public void digest(final XMLSignContext signContext) throws XMLSignatureException {
        Data data = null;
        if (this.appliedTransformData == null) {
            data = this.dereference(signContext);
        }
        else {
            data = this.appliedTransformData;
        }
        this.digestValue = this.transform(data, signContext);
        final String encodedDV = XMLUtils.encodeToString(this.digestValue);
        DOMReference.LOG.debug("Reference object uri = {}", (Object)this.uri);
        final Element digestElem = DOMUtils.getLastChildElement(this.refElem);
        if (digestElem == null) {
            throw new XMLSignatureException("DigestValue element expected");
        }
        DOMUtils.removeAllChildren(digestElem);
        digestElem.appendChild(this.refElem.getOwnerDocument().createTextNode(encodedDV));
        this.digested = true;
        DOMReference.LOG.debug("Reference digesting completed");
    }
    
    @Override
    public boolean validate(final XMLValidateContext validateContext) throws XMLSignatureException {
        if (validateContext == null) {
            throw new NullPointerException("validateContext cannot be null");
        }
        if (this.validated) {
            return this.validationStatus;
        }
        final Data data = this.dereference(validateContext);
        this.calcDigestValue = this.transform(data, validateContext);
        if (DOMReference.LOG.isDebugEnabled()) {
            DOMReference.LOG.debug("Expected digest: " + XMLUtils.encodeToString(this.digestValue));
            DOMReference.LOG.debug("Actual digest: " + XMLUtils.encodeToString(this.calcDigestValue));
        }
        this.validationStatus = Arrays.equals(this.digestValue, this.calcDigestValue);
        this.validated = true;
        return this.validationStatus;
    }
    
    @Override
    public Data getDereferencedData() {
        return this.derefData;
    }
    
    @Override
    public InputStream getDigestInputStream() {
        return this.dis;
    }
    
    private Data dereference(final XMLCryptoContext context) throws XMLSignatureException {
        Data data = null;
        URIDereferencer deref = context.getURIDereferencer();
        if (deref == null) {
            deref = DOMURIDereferencer.INSTANCE;
        }
        try {
            data = deref.dereference(this, context);
            DOMReference.LOG.debug("URIDereferencer class name: {}", (Object)deref.getClass().getName());
            DOMReference.LOG.debug("Data class name: {}", (Object)data.getClass().getName());
        }
        catch (final URIReferenceException ure) {
            throw new XMLSignatureException(ure);
        }
        return data;
    }
    
    private byte[] transform(final Data dereferencedData, final XMLCryptoContext context) throws XMLSignatureException {
        if (this.md == null) {
            try {
                this.md = MessageDigest.getInstance(((DOMDigestMethod)this.digestMethod).getMessageDigestAlgorithm());
            }
            catch (final NoSuchAlgorithmException nsae) {
                throw new XMLSignatureException(nsae);
            }
        }
        this.md.reset();
        final Boolean cache = (Boolean)context.getProperty("javax.xml.crypto.dsig.cacheReference");
        DigesterOutputStream dos;
        if (cache != null && cache) {
            this.derefData = copyDerefData(dereferencedData);
            dos = new DigesterOutputStream(this.md, true);
        }
        else {
            dos = new DigesterOutputStream(this.md);
        }
        Data data = dereferencedData;
        XMLSignatureInput xi = null;
        try {
            final OutputStream os = new UnsyncBufferedOutputStream(dos);
            Throwable t2 = null;
            try {
                for (int i = 0, size = this.transforms.size(); i < size; ++i) {
                    final DOMTransform transform = this.transforms.get(i);
                    if (i < size - 1) {
                        data = transform.transform(data, context);
                    }
                    else {
                        data = transform.transform(data, context, os);
                    }
                }
                if (data != null) {
                    boolean c14n11 = DOMReference.useC14N11;
                    String c14nalg = "http://www.w3.org/TR/2001/REC-xml-c14n-20010315";
                    if (context instanceof XMLSignContext) {
                        if (!c14n11) {
                            final Boolean prop = (Boolean)context.getProperty("org.apache.xml.security.useC14N11");
                            c14n11 = (prop != null && prop);
                            if (c14n11) {
                                c14nalg = "http://www.w3.org/2006/12/xml-c14n11";
                            }
                        }
                        else {
                            c14nalg = "http://www.w3.org/2006/12/xml-c14n11";
                        }
                    }
                    if (data instanceof ApacheData) {
                        xi = ((ApacheData)data).getXMLSignatureInput();
                    }
                    else if (data instanceof OctetStreamData) {
                        xi = new XMLSignatureInput(((OctetStreamData)data).getOctetStream());
                    }
                    else {
                        if (!(data instanceof NodeSetData)) {
                            throw new XMLSignatureException("unrecognized Data type");
                        }
                        TransformService spi = null;
                        if (this.provider == null) {
                            spi = TransformService.getInstance(c14nalg, "DOM");
                        }
                        else {
                            try {
                                spi = TransformService.getInstance(c14nalg, "DOM", this.provider);
                            }
                            catch (final NoSuchAlgorithmException nsae2) {
                                spi = TransformService.getInstance(c14nalg, "DOM");
                            }
                        }
                        data = spi.transform(data, context);
                        xi = new XMLSignatureInput(((OctetStreamData)data).getOctetStream());
                    }
                    final boolean secVal = Utils.secureValidation(context);
                    xi.setSecureValidation(secVal);
                    if (context instanceof XMLSignContext && c14n11 && !xi.isOctetStream() && !xi.isOutputStreamSet()) {
                        TransformService spi2 = null;
                        if (this.provider == null) {
                            spi2 = TransformService.getInstance(c14nalg, "DOM");
                        }
                        else {
                            try {
                                spi2 = TransformService.getInstance(c14nalg, "DOM", this.provider);
                            }
                            catch (final NoSuchAlgorithmException nsae3) {
                                spi2 = TransformService.getInstance(c14nalg, "DOM");
                            }
                        }
                        final DOMTransform t = new DOMTransform(spi2);
                        Element transformsElem = null;
                        final String dsPrefix = DOMUtils.getSignaturePrefix(context);
                        if (this.allTransforms.isEmpty()) {
                            transformsElem = DOMUtils.createElement(this.refElem.getOwnerDocument(), "Transforms", "http://www.w3.org/2000/09/xmldsig#", dsPrefix);
                            this.refElem.insertBefore(transformsElem, DOMUtils.getFirstChildElement(this.refElem));
                        }
                        else {
                            transformsElem = DOMUtils.getFirstChildElement(this.refElem);
                        }
                        t.marshal(transformsElem, dsPrefix, (DOMCryptoContext)context);
                        this.allTransforms.add(t);
                        xi.updateOutputStream(os, true);
                    }
                    else {
                        xi.updateOutputStream(os);
                    }
                }
                else {
                    DOMReference.LOG.warn("The input bytes to the digest operation are null. This may be due to a problem with the Reference URI or its Transforms.");
                }
                os.flush();
                if (cache != null && cache) {
                    this.dis = dos.getInputStream();
                }
                return dos.getDigestValue();
            }
            catch (final Throwable t3) {
                t2 = t3;
                throw t3;
            }
            finally {
                if (t2 != null) {
                    try {
                        os.close();
                    }
                    catch (final Throwable exception) {
                        t2.addSuppressed(exception);
                    }
                }
                else {
                    os.close();
                }
            }
        }
        catch (final NoSuchAlgorithmException | TransformException | MarshalException | IOException | CanonicalizationException e) {
            throw new XMLSignatureException(e);
        }
        finally {
            if (xi != null && xi.getOctetStreamReal() != null) {
                try {
                    xi.getOctetStreamReal().close();
                }
                catch (final IOException e2) {
                    throw new XMLSignatureException(e2);
                }
            }
            if (dos != null) {
                try {
                    dos.close();
                }
                catch (final IOException e2) {
                    throw new XMLSignatureException(e2);
                }
            }
        }
    }
    
    @Override
    public Node getHere() {
        return this.here;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Reference)) {
            return false;
        }
        final Reference oref = (Reference)o;
        final boolean idsEqual = (this.id == null) ? (oref.getId() == null) : this.id.equals(oref.getId());
        final boolean urisEqual = (this.uri == null) ? (oref.getURI() == null) : this.uri.equals(oref.getURI());
        final boolean typesEqual = (this.type == null) ? (oref.getType() == null) : this.type.equals(oref.getType());
        final boolean digestValuesEqual = Arrays.equals(this.digestValue, oref.getDigestValue());
        return this.digestMethod.equals(oref.getDigestMethod()) && idsEqual && urisEqual && typesEqual && this.allTransforms.equals(oref.getTransforms()) && digestValuesEqual;
    }
    
    @Override
    public int hashCode() {
        int result = 17;
        if (this.id != null) {
            result = 31 * result + this.id.hashCode();
        }
        if (this.uri != null) {
            result = 31 * result + this.uri.hashCode();
        }
        if (this.type != null) {
            result = 31 * result + this.type.hashCode();
        }
        if (this.digestValue != null) {
            result = 31 * result + Arrays.hashCode(this.digestValue);
        }
        result = 31 * result + this.digestMethod.hashCode();
        result = 31 * result + this.allTransforms.hashCode();
        return result;
    }
    
    boolean isDigested() {
        return this.digested;
    }
    
    private static Data copyDerefData(final Data dereferencedData) {
        if (dereferencedData instanceof ApacheData) {
            final ApacheData ad = (ApacheData)dereferencedData;
            final XMLSignatureInput xsi = ad.getXMLSignatureInput();
            if (xsi.isNodeSet()) {
                try {
                    final Set<Node> s = xsi.getNodeSet();
                    return new NodeSetData() {
                        @Override
                        public Iterator<Node> iterator() {
                            return s.iterator();
                        }
                    };
                }
                catch (final Exception e) {
                    DOMReference.LOG.warn("cannot cache dereferenced data: " + e);
                    return null;
                }
            }
            if (xsi.isElement()) {
                return new DOMSubTreeData(xsi.getSubNode(), xsi.isExcludeComments());
            }
            if (!xsi.isOctetStream()) {
                if (!xsi.isByteArray()) {
                    return dereferencedData;
                }
            }
            try {
                return new OctetStreamData(xsi.getOctetStream(), xsi.getSourceURI(), xsi.getMIMEType());
            }
            catch (final IOException ioe) {
                DOMReference.LOG.warn("cannot cache dereferenced data: " + ioe);
                return null;
            }
        }
        return dereferencedData;
    }
    
    static {
        DOMReference.useC14N11 = AccessController.doPrivileged(() -> Boolean.getBoolean("com.sun.org.apache.xml.internal.security.useC14N11"));
        LOG = LoggerFactory.getLogger((Class)DOMReference.class);
    }
}
