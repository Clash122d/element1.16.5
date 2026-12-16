// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.jcp.xml.dsig.internal.dom;

import org.slf4j.LoggerFactory;
import javax.xml.crypto.dom.DOMCryptoContext;
import javax.xml.crypto.dsig.XMLSignContext;
import java.security.SignatureException;
import java.security.MessageDigest;
import java.io.ByteArrayOutputStream;
import javax.xml.crypto.XMLCryptoContext;
import org.apache.jcp.xml.dsig.internal.MacOutputStream;
import java.security.NoSuchAlgorithmException;
import javax.xml.crypto.dsig.XMLSignatureException;
import java.security.Provider;
import java.security.InvalidKeyException;
import javax.crypto.SecretKey;
import javax.xml.crypto.dsig.XMLValidateContext;
import javax.xml.crypto.dsig.SignedInfo;
import java.security.Key;
import org.w3c.dom.Document;
import javax.xml.crypto.dsig.spec.HMACParameterSpec;
import javax.xml.crypto.MarshalException;
import org.w3c.dom.Node;
import org.w3c.dom.Element;
import java.security.InvalidAlgorithmParameterException;
import java.security.spec.AlgorithmParameterSpec;
import javax.xml.crypto.dsig.spec.SignatureMethodParameterSpec;
import javax.crypto.Mac;
import org.slf4j.Logger;

public abstract class DOMHMACSignatureMethod extends AbstractDOMSignatureMethod
{
    private static final String DOM_SIGNATURE_PROVIDER = "org.jcp.xml.dsig.internal.dom.MacProvider";
    private static final Logger LOG;
    static final String HMAC_SHA224 = "http://www.w3.org/2001/04/xmldsig-more#hmac-sha224";
    static final String HMAC_SHA256 = "http://www.w3.org/2001/04/xmldsig-more#hmac-sha256";
    static final String HMAC_SHA384 = "http://www.w3.org/2001/04/xmldsig-more#hmac-sha384";
    static final String HMAC_SHA512 = "http://www.w3.org/2001/04/xmldsig-more#hmac-sha512";
    static final String HMAC_RIPEMD160 = "http://www.w3.org/2001/04/xmldsig-more#hmac-ripemd160";
    private Mac hmac;
    private int outputLength;
    private boolean outputLengthSet;
    private SignatureMethodParameterSpec params;
    
    DOMHMACSignatureMethod(final AlgorithmParameterSpec params) throws InvalidAlgorithmParameterException {
        this.checkParams((SignatureMethodParameterSpec)params);
        this.params = (SignatureMethodParameterSpec)params;
    }
    
    DOMHMACSignatureMethod(final Element smElem) throws MarshalException {
        final Element paramsElem = DOMUtils.getFirstChildElement(smElem);
        if (paramsElem != null) {
            this.params = this.unmarshalParams(paramsElem);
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
            if (!(params instanceof HMACParameterSpec)) {
                throw new InvalidAlgorithmParameterException("params must be of type HMACParameterSpec");
            }
            this.outputLength = ((HMACParameterSpec)params).getOutputLength();
            this.outputLengthSet = true;
            DOMHMACSignatureMethod.LOG.debug("Setting outputLength from HMACParameterSpec to: {}", (Object)this.outputLength);
        }
    }
    
    @Override
    public final AlgorithmParameterSpec getParameterSpec() {
        return this.params;
    }
    
    @Override
    SignatureMethodParameterSpec unmarshalParams(final Element paramsElem) throws MarshalException {
        try {
            this.outputLength = Integer.parseInt(paramsElem.getFirstChild().getNodeValue());
        }
        catch (final NumberFormatException ex) {
            throw new MarshalException("Invalid output length supplied: " + paramsElem.getFirstChild().getNodeValue());
        }
        this.outputLengthSet = true;
        DOMHMACSignatureMethod.LOG.debug("unmarshalled outputLength: {}", (Object)this.outputLength);
        return new HMACParameterSpec(this.outputLength);
    }
    
    @Override
    void marshalParams(final Element parent, final String prefix) throws MarshalException {
        final Document ownerDoc = DOMUtils.getOwnerDocument(parent);
        final Element hmacElem = DOMUtils.createElement(ownerDoc, "HMACOutputLength", "http://www.w3.org/2000/09/xmldsig#", prefix);
        hmacElem.appendChild(ownerDoc.createTextNode(String.valueOf(this.outputLength)));
        parent.appendChild(hmacElem);
    }
    
    @Override
    boolean verify(final Key key, final SignedInfo si, final byte[] sig, final XMLValidateContext context) throws InvalidKeyException, SignatureException, XMLSignatureException {
        if (key == null || si == null || sig == null) {
            throw new NullPointerException();
        }
        if (!(key instanceof SecretKey)) {
            throw new InvalidKeyException("key must be SecretKey");
        }
        if (this.hmac == null) {
            try {
                final Provider p = (Provider)context.getProperty("org.jcp.xml.dsig.internal.dom.MacProvider");
                this.hmac = ((p == null) ? Mac.getInstance(this.getJCAAlgorithm()) : Mac.getInstance(this.getJCAAlgorithm(), p));
            }
            catch (final NoSuchAlgorithmException nsae) {
                throw new XMLSignatureException(nsae);
            }
        }
        if (this.outputLengthSet && this.outputLength < this.getDigestLength()) {
            throw new XMLSignatureException("HMACOutputLength must not be less than " + this.getDigestLength());
        }
        this.hmac.init(key);
        ((DOMSignedInfo)si).canonicalize(context, new MacOutputStream(this.hmac));
        final byte[] result = this.hmac.doFinal();
        return MessageDigest.isEqual(sig, result);
    }
    
    @Override
    byte[] sign(final Key key, final SignedInfo si, final XMLSignContext context) throws InvalidKeyException, XMLSignatureException {
        if (key == null || si == null) {
            throw new NullPointerException();
        }
        if (!(key instanceof SecretKey)) {
            throw new InvalidKeyException("key must be SecretKey");
        }
        if (this.hmac == null) {
            try {
                final Provider p = (Provider)context.getProperty("org.jcp.xml.dsig.internal.dom.MacProvider");
                this.hmac = ((p == null) ? Mac.getInstance(this.getJCAAlgorithm()) : Mac.getInstance(this.getJCAAlgorithm(), p));
            }
            catch (final NoSuchAlgorithmException nsae) {
                throw new XMLSignatureException(nsae);
            }
        }
        if (this.outputLengthSet && this.outputLength < this.getDigestLength()) {
            throw new XMLSignatureException("HMACOutputLength must not be less than " + this.getDigestLength());
        }
        this.hmac.init(key);
        ((DOMSignedInfo)si).canonicalize(context, new MacOutputStream(this.hmac));
        return this.hmac.doFinal();
    }
    
    @Override
    boolean paramsEqual(final AlgorithmParameterSpec spec) {
        if (this.getParameterSpec() == spec) {
            return true;
        }
        if (!(spec instanceof HMACParameterSpec)) {
            return false;
        }
        final HMACParameterSpec ospec = (HMACParameterSpec)spec;
        return this.outputLength == ospec.getOutputLength();
    }
    
    @Override
    Type getAlgorithmType() {
        return Type.HMAC;
    }
    
    abstract int getDigestLength();
    
    static {
        LOG = LoggerFactory.getLogger((Class)DOMHMACSignatureMethod.class);
    }
    
    static final class SHA1 extends DOMHMACSignatureMethod
    {
        SHA1(final AlgorithmParameterSpec params) throws InvalidAlgorithmParameterException {
            super(params);
        }
        
        SHA1(final Element dmElem) throws MarshalException {
            super(dmElem);
        }
        
        @Override
        public String getAlgorithm() {
            return "http://www.w3.org/2000/09/xmldsig#hmac-sha1";
        }
        
        @Override
        String getJCAAlgorithm() {
            return "HmacSHA1";
        }
        
        @Override
        int getDigestLength() {
            return 160;
        }
    }
    
    static final class SHA224 extends DOMHMACSignatureMethod
    {
        SHA224(final AlgorithmParameterSpec params) throws InvalidAlgorithmParameterException {
            super(params);
        }
        
        SHA224(final Element dmElem) throws MarshalException {
            super(dmElem);
        }
        
        @Override
        public String getAlgorithm() {
            return "http://www.w3.org/2001/04/xmldsig-more#hmac-sha224";
        }
        
        @Override
        String getJCAAlgorithm() {
            return "HmacSHA224";
        }
        
        @Override
        int getDigestLength() {
            return 224;
        }
    }
    
    static final class SHA256 extends DOMHMACSignatureMethod
    {
        SHA256(final AlgorithmParameterSpec params) throws InvalidAlgorithmParameterException {
            super(params);
        }
        
        SHA256(final Element dmElem) throws MarshalException {
            super(dmElem);
        }
        
        @Override
        public String getAlgorithm() {
            return "http://www.w3.org/2001/04/xmldsig-more#hmac-sha256";
        }
        
        @Override
        String getJCAAlgorithm() {
            return "HmacSHA256";
        }
        
        @Override
        int getDigestLength() {
            return 256;
        }
    }
    
    static final class SHA384 extends DOMHMACSignatureMethod
    {
        SHA384(final AlgorithmParameterSpec params) throws InvalidAlgorithmParameterException {
            super(params);
        }
        
        SHA384(final Element dmElem) throws MarshalException {
            super(dmElem);
        }
        
        @Override
        public String getAlgorithm() {
            return "http://www.w3.org/2001/04/xmldsig-more#hmac-sha384";
        }
        
        @Override
        String getJCAAlgorithm() {
            return "HmacSHA384";
        }
        
        @Override
        int getDigestLength() {
            return 384;
        }
    }
    
    static final class SHA512 extends DOMHMACSignatureMethod
    {
        SHA512(final AlgorithmParameterSpec params) throws InvalidAlgorithmParameterException {
            super(params);
        }
        
        SHA512(final Element dmElem) throws MarshalException {
            super(dmElem);
        }
        
        @Override
        public String getAlgorithm() {
            return "http://www.w3.org/2001/04/xmldsig-more#hmac-sha512";
        }
        
        @Override
        String getJCAAlgorithm() {
            return "HmacSHA512";
        }
        
        @Override
        int getDigestLength() {
            return 512;
        }
    }
    
    static final class RIPEMD160 extends DOMHMACSignatureMethod
    {
        RIPEMD160(final AlgorithmParameterSpec params) throws InvalidAlgorithmParameterException {
            super(params);
        }
        
        RIPEMD160(final Element dmElem) throws MarshalException {
            super(dmElem);
        }
        
        @Override
        public String getAlgorithm() {
            return "http://www.w3.org/2001/04/xmldsig-more#hmac-ripemd160";
        }
        
        @Override
        String getJCAAlgorithm() {
            return "HMACRIPEMD160";
        }
        
        @Override
        int getDigestLength() {
            return 160;
        }
    }
}
