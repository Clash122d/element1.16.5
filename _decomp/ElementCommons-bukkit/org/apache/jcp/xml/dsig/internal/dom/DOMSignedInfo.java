// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.jcp.xml.dsig.internal.dom;

import org.slf4j.LoggerFactory;
import java.util.Iterator;
import javax.xml.crypto.dom.DOMCryptoContext;
import java.io.IOException;
import javax.xml.crypto.dsig.TransformException;
import javax.xml.crypto.dsig.XMLSignatureException;
import java.io.ByteArrayInputStream;
import org.apache.xml.security.utils.XMLUtils;
import javax.xml.crypto.Data;
import java.io.OutputStream;
import org.apache.xml.security.utils.UnsyncBufferedOutputStream;
import java.io.ByteArrayOutputStream;
import javax.xml.crypto.MarshalException;
import org.w3c.dom.Node;
import java.security.Provider;
import javax.xml.crypto.XMLCryptoContext;
import java.util.Collections;
import java.util.Collection;
import java.util.ArrayList;
import java.io.InputStream;
import org.w3c.dom.Element;
import org.w3c.dom.Document;
import javax.xml.crypto.dsig.SignatureMethod;
import javax.xml.crypto.dsig.CanonicalizationMethod;
import javax.xml.crypto.dsig.Reference;
import java.util.List;
import org.slf4j.Logger;
import javax.xml.crypto.dsig.SignedInfo;

public final class DOMSignedInfo extends DOMStructure implements SignedInfo
{
    public static final int MAXIMUM_REFERENCE_COUNT = 30;
    private static final Logger LOG;
    private static final String ALGO_ID_SIGNATURE_NOT_RECOMMENDED_RSA_MD5 = "http://www.w3.org/2001/04/xmldsig-more#rsa-md5";
    private static final String ALGO_ID_MAC_HMAC_NOT_RECOMMENDED_MD5 = "http://www.w3.org/2001/04/xmldsig-more#hmac-md5";
    private List<Reference> references;
    private CanonicalizationMethod canonicalizationMethod;
    private SignatureMethod signatureMethod;
    private String id;
    private Document ownerDoc;
    private Element localSiElem;
    private InputStream canonData;
    
    public DOMSignedInfo(final CanonicalizationMethod cm, final SignatureMethod sm, final List<? extends Reference> references) {
        if (cm == null || sm == null || references == null) {
            throw new NullPointerException();
        }
        this.canonicalizationMethod = cm;
        this.signatureMethod = sm;
        this.references = Collections.unmodifiableList((List<? extends Reference>)new ArrayList<Reference>(references));
        if (this.references.isEmpty()) {
            throw new IllegalArgumentException("list of references must contain at least one entry");
        }
        for (int i = 0, size = this.references.size(); i < size; ++i) {
            final Object obj = this.references.get(i);
            if (!(obj instanceof Reference)) {
                throw new ClassCastException("list of references contains an illegal type");
            }
        }
    }
    
    public DOMSignedInfo(final CanonicalizationMethod cm, final SignatureMethod sm, final List<? extends Reference> references, final String id) {
        this(cm, sm, references);
        this.id = id;
    }
    
    public DOMSignedInfo(final Element siElem, final XMLCryptoContext context, final Provider provider) throws MarshalException {
        this.localSiElem = siElem;
        this.ownerDoc = siElem.getOwnerDocument();
        this.id = DOMUtils.getAttributeValue(siElem, "Id");
        final Element cmElem = DOMUtils.getFirstChildElement(siElem, "CanonicalizationMethod", "http://www.w3.org/2000/09/xmldsig#");
        this.canonicalizationMethod = new DOMCanonicalizationMethod(cmElem, context, provider);
        final Element smElem = DOMUtils.getNextSiblingElement(cmElem, "SignatureMethod", "http://www.w3.org/2000/09/xmldsig#");
        this.signatureMethod = DOMSignatureMethod.unmarshal(smElem);
        final boolean secVal = Utils.secureValidation(context);
        final String signatureMethodAlgorithm = this.signatureMethod.getAlgorithm();
        if (secVal && ("http://www.w3.org/2001/04/xmldsig-more#hmac-md5".equals(signatureMethodAlgorithm) || "http://www.w3.org/2001/04/xmldsig-more#rsa-md5".equals(signatureMethodAlgorithm))) {
            throw new MarshalException("It is forbidden to use algorithm " + this.signatureMethod + " when secure validation is enabled");
        }
        final ArrayList<Reference> refList = new ArrayList<Reference>(5);
        Element refElem = DOMUtils.getNextSiblingElement(smElem, "Reference", "http://www.w3.org/2000/09/xmldsig#");
        refList.add(new DOMReference(refElem, context, provider));
        for (refElem = DOMUtils.getNextSiblingElement(refElem); refElem != null; refElem = DOMUtils.getNextSiblingElement(refElem)) {
            final String name = refElem.getLocalName();
            final String namespace = refElem.getNamespaceURI();
            if (!"Reference".equals(name) || !"http://www.w3.org/2000/09/xmldsig#".equals(namespace)) {
                throw new MarshalException("Invalid element name: " + namespace + ":" + name + ", expected Reference");
            }
            refList.add(new DOMReference(refElem, context, provider));
            if (secVal && refList.size() > 30) {
                final String error = "A maxiumum of 30 references per Manifest are allowed with secure validation";
                throw new MarshalException(error);
            }
        }
        this.references = Collections.unmodifiableList((List<? extends Reference>)refList);
    }
    
    @Override
    public CanonicalizationMethod getCanonicalizationMethod() {
        return this.canonicalizationMethod;
    }
    
    @Override
    public SignatureMethod getSignatureMethod() {
        return this.signatureMethod;
    }
    
    @Override
    public String getId() {
        return this.id;
    }
    
    @Override
    public List<Reference> getReferences() {
        return this.references;
    }
    
    @Override
    public InputStream getCanonicalizedData() {
        return this.canonData;
    }
    
    public void canonicalize(final XMLCryptoContext context, final ByteArrayOutputStream bos) throws XMLSignatureException {
        if (context == null) {
            throw new NullPointerException("context cannot be null");
        }
        final DOMSubTreeData subTree = new DOMSubTreeData(this.localSiElem, true);
        try {
            final OutputStream os = new UnsyncBufferedOutputStream(bos);
            Throwable t = null;
            try {
                ((DOMCanonicalizationMethod)this.canonicalizationMethod).canonicalize(subTree, context, os);
                os.flush();
                final byte[] signedInfoBytes = bos.toByteArray();
                if (DOMSignedInfo.LOG.isDebugEnabled()) {
                    DOMSignedInfo.LOG.debug("Canonicalized SignedInfo:");
                    final StringBuilder sb = new StringBuilder(signedInfoBytes.length);
                    for (int i = 0; i < signedInfoBytes.length; ++i) {
                        sb.append((char)signedInfoBytes[i]);
                    }
                    DOMSignedInfo.LOG.debug(sb.toString());
                    DOMSignedInfo.LOG.debug("Data to be signed/verified:" + XMLUtils.encodeToString(signedInfoBytes));
                }
                this.canonData = new ByteArrayInputStream(signedInfoBytes);
            }
            catch (final Throwable t2) {
                t = t2;
                throw t2;
            }
            finally {
                if (t != null) {
                    try {
                        os.close();
                    }
                    catch (final Throwable exception) {
                        t.addSuppressed(exception);
                    }
                }
                else {
                    os.close();
                }
            }
        }
        catch (final TransformException te) {
            throw new XMLSignatureException(te);
        }
        catch (final IOException e) {
            DOMSignedInfo.LOG.debug(e.getMessage(), (Throwable)e);
        }
    }
    
    @Override
    public void marshal(final Node parent, final String dsPrefix, final DOMCryptoContext context) throws MarshalException {
        this.ownerDoc = DOMUtils.getOwnerDocument(parent);
        final Element siElem = DOMUtils.createElement(this.ownerDoc, "SignedInfo", "http://www.w3.org/2000/09/xmldsig#", dsPrefix);
        final DOMCanonicalizationMethod dcm = (DOMCanonicalizationMethod)this.canonicalizationMethod;
        dcm.marshal(siElem, dsPrefix, context);
        ((DOMStructure)this.signatureMethod).marshal(siElem, dsPrefix, context);
        for (final Reference reference : this.references) {
            ((DOMReference)reference).marshal(siElem, dsPrefix, context);
        }
        DOMUtils.setAttributeID(siElem, "Id", this.id);
        parent.appendChild(siElem);
        this.localSiElem = siElem;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof SignedInfo)) {
            return false;
        }
        final SignedInfo osi = (SignedInfo)o;
        final boolean idEqual = (this.id == null) ? (osi.getId() == null) : this.id.equals(osi.getId());
        return this.canonicalizationMethod.equals(osi.getCanonicalizationMethod()) && this.signatureMethod.equals(osi.getSignatureMethod()) && this.references.equals(osi.getReferences()) && idEqual;
    }
    
    public static List<Reference> getSignedInfoReferences(final SignedInfo si) {
        return si.getReferences();
    }
    
    @Override
    public int hashCode() {
        int result = 17;
        if (this.id != null) {
            result = 31 * result + this.id.hashCode();
        }
        result = 31 * result + this.canonicalizationMethod.hashCode();
        result = 31 * result + this.signatureMethod.hashCode();
        result = 31 * result + this.references.hashCode();
        return result;
    }
    
    static {
        LOG = LoggerFactory.getLogger((Class)DOMSignedInfo.class);
    }
}
