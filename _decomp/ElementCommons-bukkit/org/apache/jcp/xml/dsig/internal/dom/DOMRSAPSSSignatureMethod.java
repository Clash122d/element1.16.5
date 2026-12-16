// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.jcp.xml.dsig.internal.dom;

import org.slf4j.LoggerFactory;
import javax.xml.crypto.dom.DOMCryptoContext;
import java.security.PrivateKey;
import javax.xml.crypto.dsig.XMLSignContext;
import java.security.SignatureException;
import java.io.IOException;
import java.io.ByteArrayOutputStream;
import javax.xml.crypto.XMLCryptoContext;
import org.apache.jcp.xml.dsig.internal.SignerOutputStream;
import java.security.spec.PSSParameterSpec;
import java.security.spec.MGF1ParameterSpec;
import java.security.NoSuchAlgorithmException;
import java.security.Provider;
import java.security.InvalidKeyException;
import java.security.PublicKey;
import javax.xml.crypto.dsig.XMLValidateContext;
import javax.xml.crypto.dsig.SignedInfo;
import java.security.Key;
import org.apache.xml.security.utils.XMLUtils;
import org.w3c.dom.Text;
import org.w3c.dom.Document;
import org.apache.xml.security.signature.XMLSignatureException;
import org.w3c.dom.DOMException;
import org.apache.xml.security.algorithms.implementations.SignatureBaseRSA;
import javax.xml.crypto.MarshalException;
import org.w3c.dom.Node;
import org.w3c.dom.Element;
import java.security.InvalidAlgorithmParameterException;
import java.security.spec.AlgorithmParameterSpec;
import java.security.Signature;
import javax.xml.crypto.dsig.spec.SignatureMethodParameterSpec;
import org.slf4j.Logger;

public abstract class DOMRSAPSSSignatureMethod extends AbstractDOMSignatureMethod
{
    private static final String DOM_SIGNATURE_PROVIDER = "org.jcp.xml.dsig.internal.dom.SignatureProvider";
    private static final Logger LOG;
    private final SignatureMethodParameterSpec params;
    private Signature signature;
    static final String RSA_PSS = "http://www.w3.org/2007/05/xmldsig-more#rsa-pss";
    private int trailerField;
    private int saltLength;
    private String digestName;
    
    DOMRSAPSSSignatureMethod(AlgorithmParameterSpec params) throws InvalidAlgorithmParameterException {
        this.trailerField = 1;
        this.saltLength = 32;
        this.digestName = "SHA-256";
        if (params != null && !(params instanceof SignatureMethodParameterSpec)) {
            throw new InvalidAlgorithmParameterException("params must be of type SignatureMethodParameterSpec");
        }
        if (params == null) {
            params = this.getDefaultParameterSpec();
        }
        this.checkParams((SignatureMethodParameterSpec)params);
        this.params = (SignatureMethodParameterSpec)params;
    }
    
    DOMRSAPSSSignatureMethod(final Element smElem) throws MarshalException {
        this.trailerField = 1;
        this.saltLength = 32;
        this.digestName = "SHA-256";
        final Element paramsElem = DOMUtils.getFirstChildElement(smElem);
        if (paramsElem != null) {
            this.params = this.unmarshalParams(paramsElem);
        }
        else {
            this.params = this.getDefaultParameterSpec();
        }
        try {
            this.checkParams(this.params);
        }
        catch (final InvalidAlgorithmParameterException iape) {
            throw new MarshalException(iape);
        }
    }
    
    @Override
    void checkParams(final SignatureMethodParameterSpec params) throws InvalidAlgorithmParameterException {
        if (params != null) {
            if (!(params instanceof RSAPSSParameterSpec)) {
                throw new InvalidAlgorithmParameterException("params must be of type RSAPSSParameterSpec");
            }
            if (((RSAPSSParameterSpec)params).getTrailerField() > 0) {
                this.trailerField = ((RSAPSSParameterSpec)params).getTrailerField();
                DOMRSAPSSSignatureMethod.LOG.debug("Setting trailerField from RSAPSSParameterSpec to: {}", (Object)this.trailerField);
            }
            if (((RSAPSSParameterSpec)params).getSaltLength() > 0) {
                this.saltLength = ((RSAPSSParameterSpec)params).getSaltLength();
                DOMRSAPSSSignatureMethod.LOG.debug("Setting saltLength from RSAPSSParameterSpec to: {}", (Object)this.saltLength);
            }
            if (((RSAPSSParameterSpec)params).getDigestName() != null) {
                this.digestName = ((RSAPSSParameterSpec)params).getDigestName();
                DOMRSAPSSSignatureMethod.LOG.debug("Setting digestName from RSAPSSParameterSpec to: {}", (Object)this.digestName);
            }
        }
    }
    
    @Override
    public final AlgorithmParameterSpec getParameterSpec() {
        return this.params;
    }
    
    @Override
    void marshalParams(final Element parent, final String prefix) throws MarshalException {
        final Document ownerDoc = DOMUtils.getOwnerDocument(parent);
        final Element rsaPssParamsElement = ownerDoc.createElementNS("http://www.w3.org/2007/05/xmldsig-more#", "pss:RSAPSSParams");
        rsaPssParamsElement.setAttributeNS("http://www.w3.org/2000/xmlns/", "xmlns:pss", "http://www.w3.org/2007/05/xmldsig-more#");
        final Element digestMethodElement = DOMUtils.createElement(rsaPssParamsElement.getOwnerDocument(), "DigestMethod", "http://www.w3.org/2000/09/xmldsig#", prefix);
        try {
            digestMethodElement.setAttributeNS(null, "Algorithm", SignatureBaseRSA.SignatureRSASSAPSS.DigestAlgorithm.fromDigestAlgorithm(this.digestName).getXmlDigestAlgorithm());
        }
        catch (final DOMException | XMLSignatureException e) {
            throw new MarshalException("Invalid digest name supplied: " + this.digestName);
        }
        rsaPssParamsElement.appendChild(digestMethodElement);
        final Element saltLengthElement = rsaPssParamsElement.getOwnerDocument().createElementNS("http://www.w3.org/2007/05/xmldsig-more#", "pss:SaltLength");
        final Text saltLengthText = rsaPssParamsElement.getOwnerDocument().createTextNode(String.valueOf(this.saltLength));
        saltLengthElement.appendChild(saltLengthText);
        rsaPssParamsElement.appendChild(saltLengthElement);
        final Element trailerFieldElement = rsaPssParamsElement.getOwnerDocument().createElementNS("http://www.w3.org/2007/05/xmldsig-more#", "pss:TrailerField");
        final Text trailerFieldText = rsaPssParamsElement.getOwnerDocument().createTextNode(String.valueOf(this.trailerField));
        trailerFieldElement.appendChild(trailerFieldText);
        rsaPssParamsElement.appendChild(trailerFieldElement);
        parent.appendChild(rsaPssParamsElement);
    }
    
    @Override
    SignatureMethodParameterSpec unmarshalParams(final Element paramsElem) throws MarshalException {
        if (paramsElem != null) {
            final Element saltLengthNode = XMLUtils.selectNode(paramsElem.getFirstChild(), "http://www.w3.org/2007/05/xmldsig-more#", "SaltLength", 0);
            final Element trailerFieldNode = XMLUtils.selectNode(paramsElem.getFirstChild(), "http://www.w3.org/2007/05/xmldsig-more#", "TrailerField", 0);
            int trailerField = 1;
            if (trailerFieldNode != null) {
                try {
                    trailerField = Integer.parseInt(trailerFieldNode.getTextContent());
                }
                catch (final NumberFormatException ex) {
                    throw new MarshalException("Invalid trailer field supplied: " + trailerFieldNode.getTextContent());
                }
            }
            final String xmlAlgorithm = XMLUtils.selectDsNode(paramsElem.getFirstChild(), "DigestMethod", 0).getAttribute("Algorithm");
            SignatureBaseRSA.SignatureRSASSAPSS.DigestAlgorithm digestAlgorithm;
            try {
                digestAlgorithm = SignatureBaseRSA.SignatureRSASSAPSS.DigestAlgorithm.fromXmlDigestAlgorithm(xmlAlgorithm);
            }
            catch (final XMLSignatureException e) {
                throw new MarshalException("Invalid digest algorithm supplied: " + xmlAlgorithm);
            }
            final String digestName = digestAlgorithm.getDigestAlgorithm();
            final RSAPSSParameterSpec params = new RSAPSSParameterSpec();
            params.setTrailerField(trailerField);
            try {
                final int saltLength = (saltLengthNode == null) ? digestAlgorithm.getSaltLength() : Integer.parseInt(saltLengthNode.getTextContent());
                params.setSaltLength(saltLength);
            }
            catch (final NumberFormatException ex2) {
                throw new MarshalException("Invalid salt length supplied: " + saltLengthNode.getTextContent());
            }
            params.setDigestName(digestName);
            return params;
        }
        return this.getDefaultParameterSpec();
    }
    
    @Override
    boolean verify(final Key key, final SignedInfo si, final byte[] sig, final XMLValidateContext context) throws InvalidKeyException, SignatureException, javax.xml.crypto.dsig.XMLSignatureException {
        if (key == null || si == null || sig == null) {
            throw new NullPointerException();
        }
        if (!(key instanceof PublicKey)) {
            throw new InvalidKeyException("key must be PublicKey");
        }
        if (this.signature == null) {
            try {
                final Provider p = (Provider)context.getProperty("org.jcp.xml.dsig.internal.dom.SignatureProvider");
                this.signature = ((p == null) ? Signature.getInstance(this.getJCAAlgorithm()) : Signature.getInstance(this.getJCAAlgorithm(), p));
            }
            catch (final NoSuchAlgorithmException nsae) {
                throw new javax.xml.crypto.dsig.XMLSignatureException(nsae);
            }
        }
        this.signature.initVerify((PublicKey)key);
        try {
            this.signature.setParameter(new PSSParameterSpec(this.digestName, "MGF1", new MGF1ParameterSpec(this.digestName), this.saltLength, this.trailerField));
        }
        catch (final InvalidAlgorithmParameterException e) {
            throw new javax.xml.crypto.dsig.XMLSignatureException(e);
        }
        DOMRSAPSSSignatureMethod.LOG.debug("Signature provider: {}", (Object)this.signature.getProvider());
        DOMRSAPSSSignatureMethod.LOG.debug("Verifying with key: {}", (Object)key);
        DOMRSAPSSSignatureMethod.LOG.debug("JCA Algorithm: {}", (Object)this.getJCAAlgorithm());
        DOMRSAPSSSignatureMethod.LOG.debug("Signature Bytes length: {}", (Object)sig.length);
        try {
            final SignerOutputStream outputStream = new SignerOutputStream(this.signature);
            Throwable x0 = null;
            try {
                ((DOMSignedInfo)si).canonicalize(context, outputStream);
                return this.signature.verify(sig);
            }
            catch (final Throwable t) {
                x0 = t;
                throw t;
            }
            finally {
                $closeResource(x0, outputStream);
            }
        }
        catch (final IOException ioe) {
            throw new javax.xml.crypto.dsig.XMLSignatureException(ioe);
        }
    }
    
    @Override
    byte[] sign(final Key key, final SignedInfo si, final XMLSignContext context) throws InvalidKeyException, javax.xml.crypto.dsig.XMLSignatureException {
        if (key == null || si == null) {
            throw new NullPointerException();
        }
        if (!(key instanceof PrivateKey)) {
            throw new InvalidKeyException("key must be PrivateKey");
        }
        if (this.signature == null) {
            try {
                final Provider p = (Provider)context.getProperty("org.jcp.xml.dsig.internal.dom.SignatureProvider");
                this.signature = ((p == null) ? Signature.getInstance(this.getJCAAlgorithm()) : Signature.getInstance(this.getJCAAlgorithm(), p));
            }
            catch (final NoSuchAlgorithmException nsae) {
                throw new javax.xml.crypto.dsig.XMLSignatureException(nsae);
            }
        }
        this.signature.initSign((PrivateKey)key);
        try {
            this.signature.setParameter(new PSSParameterSpec(this.digestName, "MGF1", new MGF1ParameterSpec(this.digestName), this.saltLength, this.trailerField));
        }
        catch (final InvalidAlgorithmParameterException e) {
            throw new javax.xml.crypto.dsig.XMLSignatureException(e);
        }
        DOMRSAPSSSignatureMethod.LOG.debug("Signature provider: {}", (Object)this.signature.getProvider());
        DOMRSAPSSSignatureMethod.LOG.debug("Signing with key: {}", (Object)key);
        DOMRSAPSSSignatureMethod.LOG.debug("JCA Algorithm: {}", (Object)this.getJCAAlgorithm());
        try {
            final SignerOutputStream outputStream = new SignerOutputStream(this.signature);
            Throwable x0 = null;
            try {
                ((DOMSignedInfo)si).canonicalize(context, outputStream);
                return this.signature.sign();
            }
            catch (final Throwable t) {
                x0 = t;
                throw t;
            }
            finally {
                $closeResource(x0, outputStream);
            }
        }
        catch (final SignatureException | IOException e2) {
            throw new javax.xml.crypto.dsig.XMLSignatureException(e2);
        }
    }
    
    @Override
    boolean paramsEqual(final AlgorithmParameterSpec spec) {
        return this.getParameterSpec().equals(spec);
    }
    
    private SignatureMethodParameterSpec getDefaultParameterSpec() {
        final RSAPSSParameterSpec params = new RSAPSSParameterSpec();
        params.setTrailerField(this.trailerField);
        params.setSaltLength(this.saltLength);
        params.setDigestName(this.digestName);
        return params;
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
        LOG = LoggerFactory.getLogger((Class)DOMRSAPSSSignatureMethod.class);
    }
    
    static final class RSAPSS extends DOMRSAPSSSignatureMethod
    {
        RSAPSS(final AlgorithmParameterSpec params) throws InvalidAlgorithmParameterException {
            super(params);
        }
        
        RSAPSS(final Element dmElem) throws MarshalException {
            super(dmElem);
        }
        
        @Override
        public String getAlgorithm() {
            return "http://www.w3.org/2007/05/xmldsig-more#rsa-pss";
        }
        
        @Override
        String getJCAAlgorithm() {
            return "RSASSA-PSS";
        }
        
        @Override
        Type getAlgorithmType() {
            return Type.RSA;
        }
    }
}
