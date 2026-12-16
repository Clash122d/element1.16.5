// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.signature;

import org.apache.xml.security.transforms.params.InclusiveNamespaces;
import javax.crypto.spec.SecretKeySpec;
import javax.crypto.SecretKey;
import java.io.IOException;
import org.apache.xml.security.c14n.InvalidCanonicalizerException;
import org.apache.xml.security.c14n.CanonicalizationException;
import java.io.OutputStream;
import java.io.ByteArrayOutputStream;
import org.apache.xml.security.c14n.Canonicalizer;
import org.w3c.dom.Node;
import org.apache.xml.security.utils.XMLUtils;
import java.security.spec.AlgorithmParameterSpec;
import java.security.Provider;
import org.apache.xml.security.exceptions.XMLSecurityException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.apache.xml.security.algorithms.SignatureAlgorithm;

public class SignedInfo extends Manifest
{
    private final SignatureAlgorithm signatureAlgorithm;
    private byte[] c14nizedBytes;
    private Element c14nMethod;
    private Element signatureMethod;
    
    public SignedInfo(final Document doc) throws XMLSecurityException {
        this(doc, "http://www.w3.org/2000/09/xmldsig#dsa-sha1", "http://www.w3.org/TR/2001/REC-xml-c14n-20010315");
    }
    
    public SignedInfo(final Document doc, final String signatureMethodURI, final String canonicalizationMethodURI) throws XMLSecurityException {
        this(doc, signatureMethodURI, 0, canonicalizationMethodURI, null, null);
    }
    
    public SignedInfo(final Document doc, final String signatureMethodURI, final String canonicalizationMethodURI, final Provider provider) throws XMLSecurityException {
        this(doc, signatureMethodURI, 0, canonicalizationMethodURI, provider, null);
    }
    
    public SignedInfo(final Document doc, final String signatureMethodURI, final int hMACOutputLength, final String canonicalizationMethodURI) throws XMLSecurityException {
        this(doc, signatureMethodURI, hMACOutputLength, canonicalizationMethodURI, null, null);
    }
    
    public SignedInfo(final Document doc, final String signatureMethodURI, final int hMACOutputLength, final String canonicalizationMethodURI, final Provider provider, final AlgorithmParameterSpec spec) throws XMLSecurityException {
        super(doc);
        (this.c14nMethod = XMLUtils.createElementInSignatureSpace(this.getDocument(), "CanonicalizationMethod")).setAttributeNS(null, "Algorithm", canonicalizationMethodURI);
        this.appendSelf(this.c14nMethod);
        this.addReturnToSelf();
        if (hMACOutputLength > 0) {
            this.signatureAlgorithm = new SignatureAlgorithm(this.getDocument(), signatureMethodURI, hMACOutputLength, provider);
        }
        else {
            this.signatureAlgorithm = new SignatureAlgorithm(this.getDocument(), signatureMethodURI, provider, spec);
        }
        this.appendSelf(this.signatureMethod = this.signatureAlgorithm.getElement());
        this.addReturnToSelf();
    }
    
    public SignedInfo(final Document doc, final Element signatureMethodElem, final Element canonicalizationMethodElem) throws XMLSecurityException {
        this(doc, signatureMethodElem, canonicalizationMethodElem, null);
    }
    
    public SignedInfo(final Document doc, final Element signatureMethodElem, final Element canonicalizationMethodElem, final Provider provider) throws XMLSecurityException {
        super(doc);
        this.appendSelf(this.c14nMethod = canonicalizationMethodElem);
        this.addReturnToSelf();
        this.signatureAlgorithm = new SignatureAlgorithm(signatureMethodElem, null, provider);
        this.appendSelf(this.signatureMethod = this.signatureAlgorithm.getElement());
        this.addReturnToSelf();
    }
    
    public SignedInfo(final Element element, final String baseURI) throws XMLSecurityException {
        this(element, baseURI, true, null);
    }
    
    public SignedInfo(final Element element, final String baseURI, final boolean secureValidation) throws XMLSecurityException {
        this(element, baseURI, secureValidation, null);
    }
    
    public SignedInfo(final Element element, final String baseURI, final boolean secureValidation, final Provider provider) throws XMLSecurityException {
        super(element, baseURI, secureValidation);
        this.c14nMethod = XMLUtils.getNextElement(element.getFirstChild());
        if (this.c14nMethod == null || !"http://www.w3.org/2000/09/xmldsig#".equals(this.c14nMethod.getNamespaceURI()) || !"CanonicalizationMethod".equals(this.c14nMethod.getLocalName())) {
            final Object[] exArgs = { "CanonicalizationMethod", "SignedInfo" };
            throw new XMLSignatureException("xml.WrongContent", exArgs);
        }
        this.signatureMethod = XMLUtils.getNextElement(this.c14nMethod.getNextSibling());
        if (this.signatureMethod == null || !"http://www.w3.org/2000/09/xmldsig#".equals(this.signatureMethod.getNamespaceURI()) || !"SignatureMethod".equals(this.signatureMethod.getLocalName())) {
            final Object[] exArgs = { "SignatureMethod", "SignedInfo" };
            throw new XMLSignatureException("xml.WrongContent", exArgs);
        }
        this.signatureAlgorithm = new SignatureAlgorithm(this.signatureMethod, this.getBaseURI(), secureValidation, provider);
    }
    
    public boolean verify() throws MissingResourceFailureException, XMLSecurityException {
        return super.verifyReferences(false);
    }
    
    public boolean verify(final boolean followManifests) throws MissingResourceFailureException, XMLSecurityException {
        return super.verifyReferences(followManifests);
    }
    
    public byte[] getCanonicalizedOctetStream() throws CanonicalizationException, InvalidCanonicalizerException, XMLSecurityException, IOException {
        if (this.c14nizedBytes == null) {
            final Canonicalizer c14nizer = Canonicalizer.getInstance(this.getCanonicalizationMethodURI());
            final String inclusiveNamespaces = this.getInclusiveNamespaces();
            final ByteArrayOutputStream baos = new ByteArrayOutputStream();
            Throwable t = null;
            try {
                if (inclusiveNamespaces == null) {
                    c14nizer.canonicalizeSubtree(this.getElement(), baos);
                }
                else {
                    c14nizer.canonicalizeSubtree(this.getElement(), inclusiveNamespaces, baos);
                }
                this.c14nizedBytes = baos.toByteArray();
            }
            catch (final Throwable t2) {
                t = t2;
                throw t2;
            }
            finally {
                if (t != null) {
                    try {
                        baos.close();
                    }
                    catch (final Throwable exception) {
                        t.addSuppressed(exception);
                    }
                }
                else {
                    baos.close();
                }
            }
        }
        return this.c14nizedBytes.clone();
    }
    
    public void signInOctetStream(final OutputStream os) throws CanonicalizationException, InvalidCanonicalizerException, XMLSecurityException {
        if (this.c14nizedBytes == null) {
            final Canonicalizer c14nizer = Canonicalizer.getInstance(this.getCanonicalizationMethodURI());
            final String inclusiveNamespaces = this.getInclusiveNamespaces();
            if (inclusiveNamespaces == null) {
                c14nizer.canonicalizeSubtree(this.getElement(), os);
            }
            else {
                c14nizer.canonicalizeSubtree(this.getElement(), inclusiveNamespaces, os);
            }
        }
        else {
            try {
                os.write(this.c14nizedBytes);
            }
            catch (final IOException e) {
                throw new RuntimeException(e);
            }
        }
    }
    
    public String getCanonicalizationMethodURI() {
        return this.c14nMethod.getAttributeNS(null, "Algorithm");
    }
    
    public String getSignatureMethodURI() {
        final Element signatureElement = this.getSignatureMethodElement();
        if (signatureElement != null) {
            return signatureElement.getAttributeNS(null, "Algorithm");
        }
        return null;
    }
    
    public Element getSignatureMethodElement() {
        return this.signatureMethod;
    }
    
    public SecretKey createSecretKey(final byte[] secretKeyBytes) {
        return new SecretKeySpec(secretKeyBytes, this.signatureAlgorithm.getJCEAlgorithmString());
    }
    
    public SignatureAlgorithm getSignatureAlgorithm() {
        return this.signatureAlgorithm;
    }
    
    @Override
    public String getBaseLocalName() {
        return "SignedInfo";
    }
    
    public String getInclusiveNamespaces() {
        final String c14nMethodURI = this.getCanonicalizationMethodURI();
        if (!"http://www.w3.org/2001/10/xml-exc-c14n#".equals(c14nMethodURI) && !"http://www.w3.org/2001/10/xml-exc-c14n#WithComments".equals(c14nMethodURI)) {
            return null;
        }
        final Element inclusiveElement = XMLUtils.getNextElement(this.c14nMethod.getFirstChild());
        if (inclusiveElement != null) {
            try {
                final String inclusiveNamespaces = new InclusiveNamespaces(inclusiveElement, "http://www.w3.org/2001/10/xml-exc-c14n#").getInclusiveNamespaces();
                return inclusiveNamespaces;
            }
            catch (final XMLSecurityException e) {
                return null;
            }
        }
        return null;
    }
}
