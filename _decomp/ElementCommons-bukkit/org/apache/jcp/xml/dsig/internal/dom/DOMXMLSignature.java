// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.jcp.xml.dsig.internal.dom;

import javax.xml.crypto.dsig.SignatureMethod;
import org.w3c.dom.Attr;
import org.apache.xml.security.utils.XMLUtils;
import org.apache.xml.security.Init;
import org.slf4j.LoggerFactory;
import javax.xml.crypto.dsig.Transform;
import java.security.Key;
import java.util.Iterator;
import java.security.InvalidKeyException;
import javax.xml.crypto.KeySelectorException;
import javax.xml.crypto.AlgorithmMethod;
import javax.xml.crypto.KeySelector;
import java.util.HashMap;
import javax.xml.crypto.dsig.dom.DOMSignContext;
import javax.xml.crypto.dsig.XMLSignContext;
import javax.xml.crypto.dsig.XMLSignatureException;
import javax.xml.crypto.dsig.Manifest;
import javax.xml.crypto.dsig.Reference;
import javax.xml.crypto.dsig.dom.DOMValidateContext;
import javax.xml.crypto.dsig.XMLValidateContext;
import javax.xml.crypto.dom.DOMCryptoContext;
import javax.xml.crypto.MarshalException;
import org.w3c.dom.Node;
import java.security.Provider;
import javax.xml.crypto.XMLCryptoContext;
import java.util.Collection;
import java.util.ArrayList;
import java.util.Collections;
import javax.xml.crypto.XMLStructure;
import java.util.Map;
import javax.xml.crypto.KeySelectorResult;
import org.w3c.dom.Element;
import org.w3c.dom.Document;
import javax.xml.crypto.dsig.SignedInfo;
import javax.xml.crypto.dsig.XMLObject;
import java.util.List;
import javax.xml.crypto.dsig.keyinfo.KeyInfo;
import org.slf4j.Logger;
import javax.xml.crypto.dsig.XMLSignature;

public final class DOMXMLSignature extends DOMStructure implements XMLSignature
{
    private static final Logger LOG;
    private String id;
    private SignatureValue sv;
    private KeyInfo ki;
    private List<XMLObject> objects;
    private SignedInfo si;
    private Document ownerDoc;
    private Element localSigElem;
    private Element sigElem;
    private boolean validationStatus;
    private boolean validated;
    private KeySelectorResult ksr;
    private Map<String, XMLStructure> signatureIdMap;
    
    public DOMXMLSignature(final SignedInfo si, final KeyInfo ki, final List<? extends XMLObject> objs, final String id, final String signatureValueId) {
        this.ownerDoc = null;
        this.localSigElem = null;
        this.sigElem = null;
        this.validated = false;
        if (si == null) {
            throw new NullPointerException("signedInfo cannot be null");
        }
        this.si = si;
        this.id = id;
        this.sv = new DOMSignatureValue(signatureValueId);
        if (objs == null) {
            this.objects = Collections.emptyList();
        }
        else {
            this.objects = Collections.unmodifiableList((List<? extends XMLObject>)new ArrayList<XMLObject>(objs));
            for (int i = 0, size = this.objects.size(); i < size; ++i) {
                if (!(this.objects.get(i) instanceof XMLObject)) {
                    throw new ClassCastException("objs[" + i + "] is not an XMLObject");
                }
            }
        }
        this.ki = ki;
    }
    
    public DOMXMLSignature(final Element sigElem, final XMLCryptoContext context, final Provider provider) throws MarshalException {
        this.ownerDoc = null;
        this.localSigElem = null;
        this.sigElem = null;
        this.validated = false;
        this.localSigElem = sigElem;
        this.ownerDoc = this.localSigElem.getOwnerDocument();
        this.id = DOMUtils.getAttributeValue(this.localSigElem, "Id");
        final Element siElem = DOMUtils.getFirstChildElement(this.localSigElem, "SignedInfo", "http://www.w3.org/2000/09/xmldsig#");
        this.si = new DOMSignedInfo(siElem, context, provider);
        final Element sigValElem = DOMUtils.getNextSiblingElement(siElem, "SignatureValue", "http://www.w3.org/2000/09/xmldsig#");
        this.sv = new DOMSignatureValue(sigValElem);
        Element nextSibling = DOMUtils.getNextSiblingElement(sigValElem);
        if (nextSibling != null && "KeyInfo".equals(nextSibling.getLocalName()) && "http://www.w3.org/2000/09/xmldsig#".equals(nextSibling.getNamespaceURI())) {
            this.ki = new DOMKeyInfo(nextSibling, context, provider);
            nextSibling = DOMUtils.getNextSiblingElement(nextSibling);
        }
        if (nextSibling == null) {
            this.objects = Collections.emptyList();
        }
        else {
            final List<XMLObject> tempObjects = new ArrayList<XMLObject>();
            while (nextSibling != null) {
                final String name = nextSibling.getLocalName();
                final String namespace = nextSibling.getNamespaceURI();
                if (!"Object".equals(name) || !"http://www.w3.org/2000/09/xmldsig#".equals(namespace)) {
                    throw new MarshalException("Invalid element name: " + namespace + ":" + name + ", expected KeyInfo or Object");
                }
                tempObjects.add(new DOMXMLObject(nextSibling, context, provider));
                nextSibling = DOMUtils.getNextSiblingElement(nextSibling);
            }
            this.objects = Collections.unmodifiableList((List<? extends XMLObject>)tempObjects);
        }
    }
    
    @Override
    public String getId() {
        return this.id;
    }
    
    @Override
    public KeyInfo getKeyInfo() {
        return this.ki;
    }
    
    @Override
    public SignedInfo getSignedInfo() {
        return this.si;
    }
    
    @Override
    public List<XMLObject> getObjects() {
        return this.objects;
    }
    
    @Override
    public SignatureValue getSignatureValue() {
        return this.sv;
    }
    
    @Override
    public KeySelectorResult getKeySelectorResult() {
        return this.ksr;
    }
    
    @Override
    public void marshal(final Node parent, final String dsPrefix, final DOMCryptoContext context) throws MarshalException {
        this.marshal(parent, null, dsPrefix, context);
    }
    
    public void marshal(final Node parent, final Node nextSibling, final String dsPrefix, final DOMCryptoContext context) throws MarshalException {
        this.ownerDoc = DOMUtils.getOwnerDocument(parent);
        this.sigElem = DOMUtils.createElement(this.ownerDoc, "Signature", "http://www.w3.org/2000/09/xmldsig#", dsPrefix);
        if (dsPrefix == null || dsPrefix.length() == 0) {
            this.sigElem.setAttributeNS("http://www.w3.org/2000/xmlns/", "xmlns", "http://www.w3.org/2000/09/xmldsig#");
        }
        else {
            this.sigElem.setAttributeNS("http://www.w3.org/2000/xmlns/", "xmlns:" + dsPrefix, "http://www.w3.org/2000/09/xmldsig#");
        }
        ((DOMSignedInfo)this.si).marshal(this.sigElem, dsPrefix, context);
        ((DOMSignatureValue)this.sv).marshal(this.sigElem, dsPrefix, context);
        if (this.ki != null) {
            ((DOMKeyInfo)this.ki).marshal(this.sigElem, null, dsPrefix, context);
        }
        for (int i = 0, size = this.objects.size(); i < size; ++i) {
            this.objects.get(i).marshal(this.sigElem, dsPrefix, context);
        }
        DOMUtils.setAttributeID(this.sigElem, "Id", this.id);
        parent.insertBefore(this.sigElem, nextSibling);
    }
    
    @Override
    public boolean validate(final XMLValidateContext vc) throws XMLSignatureException {
        if (vc == null) {
            throw new NullPointerException("validateContext is null");
        }
        if (!(vc instanceof DOMValidateContext)) {
            throw new ClassCastException("validateContext must be of type DOMValidateContext");
        }
        if (this.validated) {
            return this.validationStatus;
        }
        final boolean sigValidity = this.sv.validate(vc);
        if (!sigValidity) {
            this.validationStatus = false;
            this.validated = true;
            return this.validationStatus;
        }
        final List<Reference> refs = this.si.getReferences();
        boolean validateRefs = true;
        boolean refValid;
        for (int i = 0, size = refs.size(); validateRefs && i < size; validateRefs &= refValid, ++i) {
            final Reference ref = refs.get(i);
            refValid = ref.validate(vc);
            DOMXMLSignature.LOG.debug("Reference [{}] is valid: {}", (Object)ref.getURI(), (Object)refValid);
        }
        if (!validateRefs) {
            DOMXMLSignature.LOG.debug("Couldn't validate the References");
            this.validationStatus = false;
            this.validated = true;
            return this.validationStatus;
        }
        boolean validateMans = true;
        if (Boolean.TRUE.equals(vc.getProperty("org.jcp.xml.dsig.validateManifests"))) {
            for (int j = 0, size2 = this.objects.size(); validateMans && j < size2; ++j) {
                final XMLObject xo = this.objects.get(j);
                final List<XMLStructure> content = xo.getContent();
                for (int csize = content.size(), k = 0; validateMans && k < csize; ++k) {
                    final XMLStructure xs = content.get(k);
                    if (xs instanceof Manifest) {
                        DOMXMLSignature.LOG.debug("validating manifest");
                        final Manifest man = (Manifest)xs;
                        final List<Reference> manRefs = man.getReferences();
                        boolean refValid2;
                        for (int rsize = manRefs.size(), l = 0; validateMans && l < rsize; validateMans &= refValid2, ++l) {
                            final Reference ref2 = manRefs.get(l);
                            refValid2 = ref2.validate(vc);
                            DOMXMLSignature.LOG.debug("Manifest ref [{}] is valid: {}", (Object)ref2.getURI(), (Object)refValid2);
                        }
                    }
                }
            }
        }
        this.validationStatus = validateMans;
        this.validated = true;
        return this.validationStatus;
    }
    
    @Override
    public void sign(final XMLSignContext signContext) throws MarshalException, XMLSignatureException {
        if (signContext == null) {
            throw new NullPointerException("signContext cannot be null");
        }
        final DOMSignContext context = (DOMSignContext)signContext;
        this.marshal(context.getParent(), context.getNextSibling(), DOMUtils.getSignaturePrefix(context), context);
        final List<Reference> allReferences = new ArrayList<Reference>();
        (this.signatureIdMap = new HashMap<String, XMLStructure>()).put(this.id, this);
        this.signatureIdMap.put(this.si.getId(), this.si);
        final List<Reference> refs = this.si.getReferences();
        for (final Reference ref : refs) {
            this.signatureIdMap.put(ref.getId(), ref);
        }
        for (final XMLObject obj : this.objects) {
            this.signatureIdMap.put(obj.getId(), obj);
            final List<XMLStructure> content = obj.getContent();
            for (final XMLStructure xs : content) {
                if (xs instanceof Manifest) {
                    final Manifest man = (Manifest)xs;
                    this.signatureIdMap.put(man.getId(), man);
                    final List<Reference> manRefs = man.getReferences();
                    for (final Reference ref2 : manRefs) {
                        allReferences.add(ref2);
                        this.signatureIdMap.put(ref2.getId(), ref2);
                    }
                }
            }
        }
        allReferences.addAll(refs);
        for (final Reference ref : allReferences) {
            this.digestReference((DOMReference)ref, signContext);
        }
        for (final Reference ref : allReferences) {
            if (((DOMReference)ref).isDigested()) {
                continue;
            }
            ((DOMReference)ref).digest(signContext);
        }
        Key signingKey = null;
        try {
            final KeySelectorResult keySelectorResult = signContext.getKeySelector().select(this.ki, KeySelector.Purpose.SIGN, this.si.getSignatureMethod(), signContext);
            signingKey = keySelectorResult.getKey();
            if (signingKey == null) {
                throw new XMLSignatureException("the keySelector did not find a signing key");
            }
            this.ksr = keySelectorResult;
        }
        catch (final KeySelectorException kse) {
            throw new XMLSignatureException("cannot find signing key", kse);
        }
        try {
            final byte[] val = ((AbstractDOMSignatureMethod)this.si.getSignatureMethod()).sign(signingKey, this.si, signContext);
            ((DOMSignatureValue)this.sv).setValue(val);
        }
        catch (final InvalidKeyException ike) {
            throw new XMLSignatureException(ike);
        }
        this.localSigElem = this.sigElem;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof XMLSignature)) {
            return false;
        }
        final XMLSignature osig = (XMLSignature)o;
        final boolean idEqual = (this.id == null) ? (osig.getId() == null) : this.id.equals(osig.getId());
        final boolean keyInfoEqual = (this.ki == null) ? (osig.getKeyInfo() == null) : this.ki.equals(osig.getKeyInfo());
        return idEqual && keyInfoEqual && this.sv.equals(osig.getSignatureValue()) && this.si.equals(osig.getSignedInfo()) && this.objects.equals(osig.getObjects());
    }
    
    @Override
    public int hashCode() {
        int result = 17;
        if (this.id != null) {
            result = 31 * result + this.id.hashCode();
        }
        if (this.ki != null) {
            result = 31 * result + this.ki.hashCode();
        }
        result = 31 * result + this.sv.hashCode();
        result = 31 * result + this.si.hashCode();
        result = 31 * result + this.objects.hashCode();
        return result;
    }
    
    private void digestReference(final DOMReference ref, final XMLSignContext signContext) throws XMLSignatureException {
        if (ref.isDigested()) {
            return;
        }
        final String uri = ref.getURI();
        if (Utils.sameDocumentURI(uri)) {
            final String parsedId = Utils.parseIdFromSameDocumentURI(uri);
            if (parsedId != null && this.signatureIdMap.containsKey(parsedId)) {
                final XMLStructure xs = this.signatureIdMap.get(parsedId);
                if (xs instanceof DOMReference) {
                    this.digestReference((DOMReference)xs, signContext);
                }
                else if (xs instanceof Manifest) {
                    final Manifest man = (Manifest)xs;
                    final List<Reference> manRefs = DOMManifest.getManifestReferences(man);
                    for (int i = 0, size = manRefs.size(); i < size; ++i) {
                        this.digestReference(manRefs.get(i), signContext);
                    }
                }
            }
            if (uri.length() == 0) {
                final List<Transform> transforms = ref.getTransforms();
                for (final Transform transform : transforms) {
                    final String transformAlg = transform.getAlgorithm();
                    if (transformAlg.equals("http://www.w3.org/TR/1999/REC-xpath-19991116") || transformAlg.equals("http://www.w3.org/2002/06/xmldsig-filter2")) {
                        return;
                    }
                }
            }
        }
        ref.digest(signContext);
    }
    
    static {
        LOG = LoggerFactory.getLogger((Class)DOMXMLSignature.class);
        Init.init();
    }
    
    public class DOMSignatureValue extends DOMStructure implements SignatureValue
    {
        private String id;
        private byte[] value;
        private String valueBase64;
        private Element sigValueElem;
        private boolean validated;
        private boolean validationStatus;
        
        DOMSignatureValue(final String id) {
            this.validated = false;
            this.id = id;
        }
        
        DOMSignatureValue(final Element sigValueElem) throws MarshalException {
            this.validated = false;
            final String content = XMLUtils.getFullTextChildrenFromNode(sigValueElem);
            this.value = XMLUtils.decode(content);
            final Attr attr = sigValueElem.getAttributeNodeNS(null, "Id");
            if (attr != null) {
                this.id = attr.getValue();
                sigValueElem.setIdAttributeNode(attr, true);
            }
            else {
                this.id = null;
            }
            this.sigValueElem = sigValueElem;
        }
        
        @Override
        public String getId() {
            return this.id;
        }
        
        @Override
        public byte[] getValue() {
            return (byte[])((this.value == null) ? null : ((byte[])this.value.clone()));
        }
        
        public String getEncodedValue() {
            return this.valueBase64;
        }
        
        @Override
        public boolean validate(final XMLValidateContext validateContext) throws XMLSignatureException {
            if (validateContext == null) {
                throw new NullPointerException("context cannot be null");
            }
            if (this.validated) {
                return this.validationStatus;
            }
            final SignatureMethod sm = DOMXMLSignature.this.si.getSignatureMethod();
            Key validationKey = null;
            KeySelectorResult ksResult = null;
            try {
                final KeySelector keySelector = validateContext.getKeySelector();
                if (keySelector != null) {
                    ksResult = keySelector.select(DOMXMLSignature.this.ki, KeySelector.Purpose.VERIFY, sm, validateContext);
                    if (ksResult != null) {
                        validationKey = ksResult.getKey();
                    }
                }
                if (validationKey == null) {
                    throw new XMLSignatureException("the keyselector did not find a validation key");
                }
            }
            catch (final KeySelectorException kse) {
                throw new XMLSignatureException("cannot find validation key", kse);
            }
            try {
                this.validationStatus = ((AbstractDOMSignatureMethod)sm).verify(validationKey, DOMXMLSignature.this.si, this.value, validateContext);
            }
            catch (final Exception e) {
                throw new XMLSignatureException(e);
            }
            this.validated = true;
            DOMXMLSignature.this.ksr = ksResult;
            return this.validationStatus;
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (!(o instanceof SignatureValue)) {
                return false;
            }
            final SignatureValue osv = (SignatureValue)o;
            final boolean idEqual = (this.id == null) ? (osv.getId() == null) : this.id.equals(osv.getId());
            return idEqual;
        }
        
        @Override
        public int hashCode() {
            int result = 17;
            if (this.id != null) {
                result = 31 * result + this.id.hashCode();
            }
            return result;
        }
        
        @Override
        public void marshal(final Node parent, final String dsPrefix, final DOMCryptoContext context) throws MarshalException {
            this.sigValueElem = DOMUtils.createElement(DOMXMLSignature.this.ownerDoc, "SignatureValue", "http://www.w3.org/2000/09/xmldsig#", dsPrefix);
            if (this.valueBase64 != null) {
                this.sigValueElem.appendChild(DOMXMLSignature.this.ownerDoc.createTextNode(this.valueBase64));
            }
            DOMUtils.setAttributeID(this.sigValueElem, "Id", this.id);
            parent.appendChild(this.sigValueElem);
        }
        
        void setValue(final byte[] value) {
            this.value = value;
            this.valueBase64 = XMLUtils.encodeToString(value);
            this.sigValueElem.appendChild(DOMXMLSignature.this.ownerDoc.createTextNode(this.valueBase64));
        }
    }
}
