// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.signature;

import org.slf4j.LoggerFactory;
import javax.crypto.SecretKey;
import org.apache.xml.security.keys.content.X509Data;
import org.apache.xml.security.transforms.Transforms;
import java.security.cert.X509Certificate;
import org.apache.xml.security.utils.resolver.ResourceResolverSpi;
import org.apache.xml.security.algorithms.SignatureAlgorithm;
import java.io.IOException;
import java.io.OutputStream;
import org.apache.xml.security.utils.UnsyncBufferedOutputStream;
import org.apache.xml.security.utils.SignerOutputStream;
import org.apache.xml.security.utils.I18n;
import java.security.PublicKey;
import java.security.Key;
import org.w3c.dom.Text;
import org.w3c.dom.Attr;
import org.w3c.dom.Node;
import org.apache.xml.security.utils.XMLUtils;
import org.apache.xml.security.utils.ElementProxy;
import org.apache.xml.security.exceptions.XMLSecurityException;
import java.security.spec.AlgorithmParameterSpec;
import java.security.Provider;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.apache.xml.security.keys.KeyInfo;
import org.slf4j.Logger;
import org.apache.xml.security.utils.SignatureElementProxy;

public final class XMLSignature extends SignatureElementProxy
{
    public static final String ALGO_ID_MAC_HMAC_SHA1 = "http://www.w3.org/2000/09/xmldsig#hmac-sha1";
    public static final String ALGO_ID_SIGNATURE_DSA = "http://www.w3.org/2000/09/xmldsig#dsa-sha1";
    public static final String ALGO_ID_SIGNATURE_DSA_SHA256 = "http://www.w3.org/2009/xmldsig11#dsa-sha256";
    public static final String ALGO_ID_SIGNATURE_RSA = "http://www.w3.org/2000/09/xmldsig#rsa-sha1";
    public static final String ALGO_ID_SIGNATURE_RSA_SHA1 = "http://www.w3.org/2000/09/xmldsig#rsa-sha1";
    public static final String ALGO_ID_SIGNATURE_NOT_RECOMMENDED_RSA_MD5 = "http://www.w3.org/2001/04/xmldsig-more#rsa-md5";
    public static final String ALGO_ID_SIGNATURE_RSA_RIPEMD160 = "http://www.w3.org/2001/04/xmldsig-more#rsa-ripemd160";
    public static final String ALGO_ID_SIGNATURE_RSA_SHA224 = "http://www.w3.org/2001/04/xmldsig-more#rsa-sha224";
    public static final String ALGO_ID_SIGNATURE_RSA_SHA256 = "http://www.w3.org/2001/04/xmldsig-more#rsa-sha256";
    public static final String ALGO_ID_SIGNATURE_RSA_SHA384 = "http://www.w3.org/2001/04/xmldsig-more#rsa-sha384";
    public static final String ALGO_ID_SIGNATURE_RSA_SHA512 = "http://www.w3.org/2001/04/xmldsig-more#rsa-sha512";
    public static final String ALGO_ID_SIGNATURE_RSA_SHA1_MGF1 = "http://www.w3.org/2007/05/xmldsig-more#sha1-rsa-MGF1";
    public static final String ALGO_ID_SIGNATURE_RSA_SHA224_MGF1 = "http://www.w3.org/2007/05/xmldsig-more#sha224-rsa-MGF1";
    public static final String ALGO_ID_SIGNATURE_RSA_SHA256_MGF1 = "http://www.w3.org/2007/05/xmldsig-more#sha256-rsa-MGF1";
    public static final String ALGO_ID_SIGNATURE_RSA_SHA384_MGF1 = "http://www.w3.org/2007/05/xmldsig-more#sha384-rsa-MGF1";
    public static final String ALGO_ID_SIGNATURE_RSA_SHA512_MGF1 = "http://www.w3.org/2007/05/xmldsig-more#sha512-rsa-MGF1";
    public static final String ALGO_ID_SIGNATURE_RSA_SHA3_224_MGF1 = "http://www.w3.org/2007/05/xmldsig-more#sha3-224-rsa-MGF1";
    public static final String ALGO_ID_SIGNATURE_RSA_SHA3_256_MGF1 = "http://www.w3.org/2007/05/xmldsig-more#sha3-256-rsa-MGF1";
    public static final String ALGO_ID_SIGNATURE_RSA_SHA3_384_MGF1 = "http://www.w3.org/2007/05/xmldsig-more#sha3-384-rsa-MGF1";
    public static final String ALGO_ID_SIGNATURE_RSA_SHA3_512_MGF1 = "http://www.w3.org/2007/05/xmldsig-more#sha3-512-rsa-MGF1";
    public static final String ALGO_ID_MAC_HMAC_NOT_RECOMMENDED_MD5 = "http://www.w3.org/2001/04/xmldsig-more#hmac-md5";
    public static final String ALGO_ID_MAC_HMAC_RIPEMD160 = "http://www.w3.org/2001/04/xmldsig-more#hmac-ripemd160";
    public static final String ALGO_ID_MAC_HMAC_SHA224 = "http://www.w3.org/2001/04/xmldsig-more#hmac-sha224";
    public static final String ALGO_ID_MAC_HMAC_SHA256 = "http://www.w3.org/2001/04/xmldsig-more#hmac-sha256";
    public static final String ALGO_ID_MAC_HMAC_SHA384 = "http://www.w3.org/2001/04/xmldsig-more#hmac-sha384";
    public static final String ALGO_ID_MAC_HMAC_SHA512 = "http://www.w3.org/2001/04/xmldsig-more#hmac-sha512";
    public static final String ALGO_ID_SIGNATURE_ECDSA_SHA1 = "http://www.w3.org/2001/04/xmldsig-more#ecdsa-sha1";
    public static final String ALGO_ID_SIGNATURE_ECDSA_SHA224 = "http://www.w3.org/2001/04/xmldsig-more#ecdsa-sha224";
    public static final String ALGO_ID_SIGNATURE_ECDSA_SHA256 = "http://www.w3.org/2001/04/xmldsig-more#ecdsa-sha256";
    public static final String ALGO_ID_SIGNATURE_ECDSA_SHA384 = "http://www.w3.org/2001/04/xmldsig-more#ecdsa-sha384";
    public static final String ALGO_ID_SIGNATURE_ECDSA_SHA512 = "http://www.w3.org/2001/04/xmldsig-more#ecdsa-sha512";
    public static final String ALGO_ID_SIGNATURE_ECDSA_RIPEMD160 = "http://www.w3.org/2007/05/xmldsig-more#ecdsa-ripemd160";
    public static final String ALGO_ID_SIGNATURE_RSA_PSS = "http://www.w3.org/2007/05/xmldsig-more#rsa-pss";
    private static final Logger LOG;
    private final SignedInfo signedInfo;
    private KeyInfo keyInfo;
    private boolean followManifestsDuringValidation;
    private Element signatureValueElement;
    private static final int MODE_SIGN = 0;
    private static final int MODE_VERIFY = 1;
    private int state;
    
    public XMLSignature(final Document doc, final String baseURI, final String signatureMethodURI) throws XMLSecurityException {
        this(doc, baseURI, signatureMethodURI, 0, "http://www.w3.org/TR/2001/REC-xml-c14n-20010315", null, null);
    }
    
    public XMLSignature(final Document doc, final String baseURI, final String signatureMethodURI, final Provider provider) throws XMLSecurityException {
        this(doc, baseURI, signatureMethodURI, 0, "http://www.w3.org/TR/2001/REC-xml-c14n-20010315", provider, null);
    }
    
    public XMLSignature(final Document doc, final String baseURI, final String signatureMethodURI, final int hmacOutputLength) throws XMLSecurityException {
        this(doc, baseURI, signatureMethodURI, hmacOutputLength, "http://www.w3.org/TR/2001/REC-xml-c14n-20010315", null, null);
    }
    
    public XMLSignature(final Document doc, final String baseURI, final String signatureMethodURI, final int hmacOutputLength, final Provider provider) throws XMLSecurityException {
        this(doc, baseURI, signatureMethodURI, hmacOutputLength, "http://www.w3.org/TR/2001/REC-xml-c14n-20010315", provider, null);
    }
    
    public XMLSignature(final Document doc, final String baseURI, final String signatureMethodURI, final String canonicalizationMethodURI) throws XMLSecurityException {
        this(doc, baseURI, signatureMethodURI, 0, canonicalizationMethodURI, null, null);
    }
    
    public XMLSignature(final Document doc, final String baseURI, final String signatureMethodURI, final String canonicalizationMethodURI, final Provider provider) throws XMLSecurityException {
        this(doc, baseURI, signatureMethodURI, 0, canonicalizationMethodURI, provider, null);
    }
    
    public XMLSignature(final Document doc, final String baseURI, final String signatureMethodURI, final int hmacOutputLength, final String canonicalizationMethodURI) throws XMLSecurityException {
        this(doc, baseURI, signatureMethodURI, hmacOutputLength, canonicalizationMethodURI, null, null);
    }
    
    public XMLSignature(final Document doc, final String baseURI, final String signatureMethodURI, final int hmacOutputLength, final String canonicalizationMethodURI, final Provider provider, final AlgorithmParameterSpec spec) throws XMLSecurityException {
        super(doc);
        this.followManifestsDuringValidation = false;
        this.state = 0;
        final String xmlnsDsPrefix = ElementProxy.getDefaultPrefix("http://www.w3.org/2000/09/xmldsig#");
        if (xmlnsDsPrefix == null || xmlnsDsPrefix.length() == 0) {
            this.getElement().setAttributeNS("http://www.w3.org/2000/xmlns/", "xmlns", "http://www.w3.org/2000/09/xmldsig#");
        }
        else {
            this.getElement().setAttributeNS("http://www.w3.org/2000/xmlns/", "xmlns:" + xmlnsDsPrefix, "http://www.w3.org/2000/09/xmldsig#");
        }
        this.addReturnToSelf();
        this.baseURI = baseURI;
        this.appendSelf(this.signedInfo = new SignedInfo(this.getDocument(), signatureMethodURI, hmacOutputLength, canonicalizationMethodURI, provider, spec));
        this.addReturnToSelf();
        this.appendSelf(this.signatureValueElement = XMLUtils.createElementInSignatureSpace(this.getDocument(), "SignatureValue"));
        this.addReturnToSelf();
    }
    
    public XMLSignature(final Document doc, final String baseURI, final Element signatureMethodElem, final Element canonicalizationMethodElem) throws XMLSecurityException {
        this(doc, baseURI, signatureMethodElem, canonicalizationMethodElem, null);
    }
    
    public XMLSignature(final Document doc, final String baseURI, final Element signatureMethodElem, final Element canonicalizationMethodElem, final Provider provider) throws XMLSecurityException {
        super(doc);
        this.followManifestsDuringValidation = false;
        this.state = 0;
        final String xmlnsDsPrefix = ElementProxy.getDefaultPrefix("http://www.w3.org/2000/09/xmldsig#");
        if (xmlnsDsPrefix == null || xmlnsDsPrefix.length() == 0) {
            this.getElement().setAttributeNS("http://www.w3.org/2000/xmlns/", "xmlns", "http://www.w3.org/2000/09/xmldsig#");
        }
        else {
            this.getElement().setAttributeNS("http://www.w3.org/2000/xmlns/", "xmlns:" + xmlnsDsPrefix, "http://www.w3.org/2000/09/xmldsig#");
        }
        this.addReturnToSelf();
        this.baseURI = baseURI;
        this.appendSelf(this.signedInfo = new SignedInfo(this.getDocument(), signatureMethodElem, canonicalizationMethodElem, provider));
        this.addReturnToSelf();
        this.appendSelf(this.signatureValueElement = XMLUtils.createElementInSignatureSpace(this.getDocument(), "SignatureValue"));
        this.addReturnToSelf();
    }
    
    public XMLSignature(final Element element, final String baseURI) throws XMLSignatureException, XMLSecurityException {
        this(element, baseURI, true, null);
    }
    
    public XMLSignature(final Element element, final String baseURI, final Provider provider) throws XMLSignatureException, XMLSecurityException {
        this(element, baseURI, true, provider);
    }
    
    public XMLSignature(final Element element, final String baseURI, final boolean secureValidation) throws XMLSignatureException, XMLSecurityException {
        this(element, baseURI, secureValidation, null);
    }
    
    public XMLSignature(final Element element, final String baseURI, final boolean secureValidation, final Provider provider) throws XMLSignatureException, XMLSecurityException {
        super(element, baseURI);
        this.followManifestsDuringValidation = false;
        this.state = 0;
        if (!"http://www.w3.org/2000/09/xmldsig#".equals(element.getNamespaceURI()) || !"Signature".equals(element.getLocalName())) {
            final Object[] exArgs = { element.getLocalName() };
            throw new XMLSignatureException("signature.Verification.InvalidElement", exArgs);
        }
        Element signedInfoElem = XMLUtils.getNextElement(element.getFirstChild());
        if (signedInfoElem == null || !"http://www.w3.org/2000/09/xmldsig#".equals(signedInfoElem.getNamespaceURI()) || !"SignedInfo".equals(signedInfoElem.getLocalName())) {
            final Object[] exArgs2 = { "SignedInfo", "Signature" };
            throw new XMLSignatureException("xml.WrongContent", exArgs2);
        }
        this.signedInfo = new SignedInfo(signedInfoElem, baseURI, secureValidation, provider);
        signedInfoElem = XMLUtils.getNextElement(element.getFirstChild());
        this.signatureValueElement = XMLUtils.getNextElement(signedInfoElem.getNextSibling());
        if (this.signatureValueElement == null || !"http://www.w3.org/2000/09/xmldsig#".equals(this.signatureValueElement.getNamespaceURI()) || !"SignatureValue".equals(this.signatureValueElement.getLocalName())) {
            final Object[] exArgs2 = { "SignatureValue", "Signature" };
            throw new XMLSignatureException("xml.WrongContent", exArgs2);
        }
        final Attr signatureValueAttr = this.signatureValueElement.getAttributeNodeNS(null, "Id");
        if (signatureValueAttr != null) {
            this.signatureValueElement.setIdAttributeNode(signatureValueAttr, true);
        }
        final Element keyInfoElem = XMLUtils.getNextElement(this.signatureValueElement.getNextSibling());
        Element objectElem = null;
        if (keyInfoElem != null && "http://www.w3.org/2000/09/xmldsig#".equals(keyInfoElem.getNamespaceURI()) && "KeyInfo".equals(keyInfoElem.getLocalName())) {
            (this.keyInfo = new KeyInfo(keyInfoElem, baseURI)).setSecureValidation(secureValidation);
            objectElem = XMLUtils.getNextElement(keyInfoElem.getNextSibling());
        }
        else {
            objectElem = keyInfoElem;
        }
        while (objectElem != null) {
            if (!"http://www.w3.org/2000/09/xmldsig#".equals(objectElem.getNamespaceURI()) || !"Object".equals(objectElem.getLocalName())) {
                final Object[] exArgs3 = { objectElem.getLocalName() };
                throw new XMLSignatureException("signature.Verification.InvalidElement", exArgs3);
            }
            final Attr objectAttr = objectElem.getAttributeNodeNS(null, "Id");
            if (objectAttr != null) {
                objectElem.setIdAttributeNode(objectAttr, true);
            }
            for (Node firstChild = objectElem.getFirstChild(); firstChild != null; firstChild = firstChild.getNextSibling()) {
                if (firstChild.getNodeType() == 1) {
                    final Element childElem = (Element)firstChild;
                    final String tag = childElem.getLocalName();
                    if ("Manifest".equals(tag)) {
                        new Manifest(childElem, baseURI);
                    }
                    else if ("SignatureProperties".equals(tag)) {
                        new SignatureProperties(childElem, baseURI);
                    }
                }
            }
            objectElem = XMLUtils.getNextElement(objectElem.getNextSibling());
        }
        this.state = 1;
    }
    
    public void setId(final String id) {
        if (id != null) {
            this.setLocalIdAttribute("Id", id);
        }
    }
    
    public String getId() {
        return this.getLocalAttribute("Id");
    }
    
    public SignedInfo getSignedInfo() {
        return this.signedInfo;
    }
    
    public byte[] getSignatureValue() throws XMLSignatureException {
        final String content = XMLUtils.getFullTextChildrenFromNode(this.signatureValueElement);
        return XMLUtils.decode(content);
    }
    
    private void setSignatureValueElement(final byte[] bytes) {
        while (this.signatureValueElement.hasChildNodes()) {
            this.signatureValueElement.removeChild(this.signatureValueElement.getFirstChild());
        }
        String base64codedValue = XMLUtils.encodeToString(bytes);
        if (base64codedValue.length() > 76 && !XMLUtils.ignoreLineBreaks()) {
            base64codedValue = "\n" + base64codedValue + "\n";
        }
        final Text t = this.createText(base64codedValue);
        this.signatureValueElement.appendChild(t);
    }
    
    public KeyInfo getKeyInfo() {
        if (this.state == 0 && this.keyInfo == null) {
            this.keyInfo = new KeyInfo(this.getDocument());
            final Element keyInfoElement = this.keyInfo.getElement();
            final Element firstObject = XMLUtils.selectDsNode(this.getElement().getFirstChild(), "Object", 0);
            if (firstObject != null) {
                this.getElement().insertBefore(keyInfoElement, firstObject);
                XMLUtils.addReturnBeforeChild(this.getElement(), firstObject);
            }
            else {
                this.appendSelf(keyInfoElement);
                this.addReturnToSelf();
            }
        }
        return this.keyInfo;
    }
    
    public void appendObject(final ObjectContainer object) throws XMLSignatureException {
        this.appendSelf(object);
        this.addReturnToSelf();
    }
    
    public ObjectContainer getObjectItem(final int i) {
        final Element objElem = XMLUtils.selectDsNode(this.getFirstChild(), "Object", i);
        try {
            return new ObjectContainer(objElem, this.baseURI);
        }
        catch (final XMLSecurityException ex) {
            return null;
        }
    }
    
    public int getObjectLength() {
        return this.length("http://www.w3.org/2000/09/xmldsig#", "Object");
    }
    
    public void sign(final Key signingKey) throws XMLSignatureException {
        if (signingKey instanceof PublicKey) {
            throw new IllegalArgumentException(I18n.translate("algorithms.operationOnlyVerification"));
        }
        final SignedInfo si = this.getSignedInfo();
        final SignatureAlgorithm sa = si.getSignatureAlgorithm();
        try {
            final SignerOutputStream output = new SignerOutputStream(sa);
            Throwable x0 = null;
            try {
                final OutputStream so = new UnsyncBufferedOutputStream(output);
                Throwable x2 = null;
                try {
                    si.generateDigestValues();
                    sa.initSign(signingKey);
                    si.signInOctetStream(so);
                    this.setSignatureValueElement(sa.sign());
                }
                catch (final Throwable t) {
                    x2 = t;
                    throw t;
                }
                finally {
                    $closeResource(x2, so);
                }
            }
            catch (final Throwable t2) {
                x0 = t2;
                throw t2;
            }
            finally {
                $closeResource(x0, output);
            }
        }
        catch (final XMLSignatureException ex) {
            throw ex;
        }
        catch (final XMLSecurityException | IOException ex2) {
            throw new XMLSignatureException(ex2);
        }
    }
    
    public void addResourceResolver(final ResourceResolverSpi resolver) {
        this.getSignedInfo().addResourceResolver(resolver);
    }
    
    public boolean checkSignatureValue(final X509Certificate cert) throws XMLSignatureException {
        if (cert != null) {
            return this.checkSignatureValue(cert.getPublicKey());
        }
        final Object[] exArgs = { "Didn't get a certificate" };
        throw new XMLSignatureException("empty", exArgs);
    }
    
    public boolean checkSignatureValue(final Key pk) throws XMLSignatureException {
        if (pk == null) {
            final Object[] exArgs = { "Didn't get a key" };
            throw new XMLSignatureException("empty", exArgs);
        }
        try {
            final SignedInfo si = this.getSignedInfo();
            final SignatureAlgorithm sa = si.getSignatureAlgorithm();
            XMLSignature.LOG.debug("signatureMethodURI = {}", (Object)sa.getAlgorithmURI());
            XMLSignature.LOG.debug("jceSigAlgorithm = {}", (Object)sa.getJCEAlgorithmString());
            XMLSignature.LOG.debug("PublicKey = {}", (Object)pk);
            byte[] sigBytes = null;
            try {
                final SignerOutputStream so = new SignerOutputStream(sa);
                Throwable x0 = null;
                try {
                    final OutputStream bos = new UnsyncBufferedOutputStream(so);
                    Throwable x2 = null;
                    try {
                        sa.initVerify(pk);
                        XMLSignature.LOG.debug("jceSigProvider = {}", (Object)sa.getJCEProviderName());
                        si.signInOctetStream(bos);
                        sigBytes = this.getSignatureValue();
                    }
                    catch (final Throwable t) {
                        x2 = t;
                        throw t;
                    }
                    finally {
                        $closeResource(x2, bos);
                    }
                }
                catch (final Throwable t2) {
                    x0 = t2;
                    throw t2;
                }
                finally {
                    $closeResource(x0, so);
                }
            }
            catch (final IOException ex) {
                XMLSignature.LOG.debug(ex.getMessage(), (Throwable)ex);
            }
            catch (final XMLSecurityException ex2) {
                throw ex2;
            }
            if (!sa.verify(sigBytes)) {
                XMLSignature.LOG.warn("Signature verification failed.");
                return false;
            }
            return si.verify(this.followManifestsDuringValidation);
        }
        catch (final XMLSignatureException ex3) {
            throw ex3;
        }
        catch (final XMLSecurityException ex4) {
            throw new XMLSignatureException(ex4);
        }
    }
    
    public void addDocument(final String referenceURI, final Transforms trans, final String digestURI, final String referenceId, final String referenceType) throws XMLSignatureException {
        this.signedInfo.addDocument(this.baseURI, referenceURI, trans, digestURI, referenceId, referenceType);
    }
    
    public void addDocument(final String referenceURI, final Transforms trans, final String digestURI) throws XMLSignatureException {
        this.signedInfo.addDocument(this.baseURI, referenceURI, trans, digestURI, null, null);
    }
    
    public void addDocument(final String referenceURI, final Transforms trans) throws XMLSignatureException {
        this.signedInfo.addDocument(this.baseURI, referenceURI, trans, "http://www.w3.org/2000/09/xmldsig#sha1", null, null);
    }
    
    public void addDocument(final String referenceURI) throws XMLSignatureException {
        this.signedInfo.addDocument(this.baseURI, referenceURI, null, "http://www.w3.org/2000/09/xmldsig#sha1", null, null);
    }
    
    public void addKeyInfo(final X509Certificate cert) throws XMLSecurityException {
        final X509Data x509data = new X509Data(this.getDocument());
        x509data.addCertificate(cert);
        this.getKeyInfo().add(x509data);
    }
    
    public void addKeyInfo(final PublicKey pk) {
        this.getKeyInfo().add(pk);
    }
    
    public SecretKey createSecretKey(final byte[] secretKeyBytes) {
        return this.getSignedInfo().createSecretKey(secretKeyBytes);
    }
    
    public void setFollowNestedManifests(final boolean followManifests) {
        this.followManifestsDuringValidation = followManifests;
    }
    
    @Override
    public String getBaseLocalName() {
        return "Signature";
    }
    
    private static /* synthetic */ void $closeResource(final Throwable x0, final AutoCloseable x1) {
        if (x0 != null) {
            try {
                x1.close();
            }
            catch (final Throwable exception) {
                x0.addSuppressed(exception);
            }
        }
        else {
            x1.close();
        }
    }
    
    static {
        LOG = LoggerFactory.getLogger((Class)XMLSignature.class);
    }
}
