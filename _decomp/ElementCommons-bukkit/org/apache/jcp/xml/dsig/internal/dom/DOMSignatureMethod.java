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
import org.apache.xml.security.algorithms.implementations.SignatureECDSA;
import org.apache.xml.security.utils.JavaUtils;
import java.security.interfaces.DSAKey;
import java.io.ByteArrayOutputStream;
import javax.xml.crypto.XMLCryptoContext;
import org.apache.jcp.xml.dsig.internal.SignerOutputStream;
import java.security.NoSuchAlgorithmException;
import javax.xml.crypto.dsig.XMLSignatureException;
import java.security.Provider;
import java.security.InvalidKeyException;
import java.security.PublicKey;
import javax.xml.crypto.dsig.XMLValidateContext;
import javax.xml.crypto.dsig.SignedInfo;
import java.security.Key;
import javax.xml.crypto.dsig.SignatureMethod;
import javax.xml.crypto.MarshalException;
import org.w3c.dom.Node;
import org.w3c.dom.Element;
import java.security.InvalidAlgorithmParameterException;
import java.security.spec.AlgorithmParameterSpec;
import java.security.Signature;
import javax.xml.crypto.dsig.spec.SignatureMethodParameterSpec;
import org.slf4j.Logger;

public abstract class DOMSignatureMethod extends AbstractDOMSignatureMethod
{
    private static final String DOM_SIGNATURE_PROVIDER = "org.jcp.xml.dsig.internal.dom.SignatureProvider";
    private static final Logger LOG;
    private SignatureMethodParameterSpec params;
    private Signature signature;
    static final String RSA_SHA224 = "http://www.w3.org/2001/04/xmldsig-more#rsa-sha224";
    static final String RSA_SHA256 = "http://www.w3.org/2001/04/xmldsig-more#rsa-sha256";
    static final String RSA_SHA384 = "http://www.w3.org/2001/04/xmldsig-more#rsa-sha384";
    static final String RSA_SHA512 = "http://www.w3.org/2001/04/xmldsig-more#rsa-sha512";
    static final String RSA_RIPEMD160 = "http://www.w3.org/2001/04/xmldsig-more#rsa-ripemd160";
    static final String ECDSA_SHA1 = "http://www.w3.org/2001/04/xmldsig-more#ecdsa-sha1";
    static final String ECDSA_SHA224 = "http://www.w3.org/2001/04/xmldsig-more#ecdsa-sha224";
    static final String ECDSA_SHA256 = "http://www.w3.org/2001/04/xmldsig-more#ecdsa-sha256";
    static final String ECDSA_SHA384 = "http://www.w3.org/2001/04/xmldsig-more#ecdsa-sha384";
    static final String ECDSA_SHA512 = "http://www.w3.org/2001/04/xmldsig-more#ecdsa-sha512";
    static final String DSA_SHA256 = "http://www.w3.org/2009/xmldsig11#dsa-sha256";
    static final String ECDSA_RIPEMD160 = "http://www.w3.org/2007/05/xmldsig-more#ecdsa-ripemd160";
    static final String RSA_SHA1_MGF1 = "http://www.w3.org/2007/05/xmldsig-more#sha1-rsa-MGF1";
    static final String RSA_SHA224_MGF1 = "http://www.w3.org/2007/05/xmldsig-more#sha224-rsa-MGF1";
    static final String RSA_SHA256_MGF1 = "http://www.w3.org/2007/05/xmldsig-more#sha256-rsa-MGF1";
    static final String RSA_SHA384_MGF1 = "http://www.w3.org/2007/05/xmldsig-more#sha384-rsa-MGF1";
    static final String RSA_SHA512_MGF1 = "http://www.w3.org/2007/05/xmldsig-more#sha512-rsa-MGF1";
    static final String RSA_RIPEMD160_MGF1 = "http://www.w3.org/2007/05/xmldsig-more#ripemd160-rsa-MGF1";
    
    DOMSignatureMethod(final AlgorithmParameterSpec params) throws InvalidAlgorithmParameterException {
        if (params != null && !(params instanceof SignatureMethodParameterSpec)) {
            throw new InvalidAlgorithmParameterException("params must be of type SignatureMethodParameterSpec");
        }
        this.checkParams((SignatureMethodParameterSpec)params);
        this.params = (SignatureMethodParameterSpec)params;
    }
    
    DOMSignatureMethod(final Element smElem) throws MarshalException {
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
    
    static SignatureMethod unmarshal(final Element smElem) throws MarshalException {
        final String alg = DOMUtils.getAttributeValue(smElem, "Algorithm");
        if (alg.equals("http://www.w3.org/2000/09/xmldsig#rsa-sha1")) {
            return new SHA1withRSA(smElem);
        }
        if (alg.equals("http://www.w3.org/2001/04/xmldsig-more#rsa-sha224")) {
            return new SHA224withRSA(smElem);
        }
        if (alg.equals("http://www.w3.org/2001/04/xmldsig-more#rsa-sha256")) {
            return new SHA256withRSA(smElem);
        }
        if (alg.equals("http://www.w3.org/2001/04/xmldsig-more#rsa-sha384")) {
            return new SHA384withRSA(smElem);
        }
        if (alg.equals("http://www.w3.org/2001/04/xmldsig-more#rsa-sha512")) {
            return new SHA512withRSA(smElem);
        }
        if (alg.equals("http://www.w3.org/2001/04/xmldsig-more#rsa-ripemd160")) {
            return new RIPEMD160withRSA(smElem);
        }
        if (alg.equals("http://www.w3.org/2007/05/xmldsig-more#sha1-rsa-MGF1")) {
            return new SHA1withRSAandMGF1(smElem);
        }
        if (alg.equals("http://www.w3.org/2007/05/xmldsig-more#sha224-rsa-MGF1")) {
            return new SHA224withRSAandMGF1(smElem);
        }
        if (alg.equals("http://www.w3.org/2007/05/xmldsig-more#sha256-rsa-MGF1")) {
            return new SHA256withRSAandMGF1(smElem);
        }
        if (alg.equals("http://www.w3.org/2007/05/xmldsig-more#sha384-rsa-MGF1")) {
            return new SHA384withRSAandMGF1(smElem);
        }
        if (alg.equals("http://www.w3.org/2007/05/xmldsig-more#sha512-rsa-MGF1")) {
            return new SHA512withRSAandMGF1(smElem);
        }
        if (alg.equals("http://www.w3.org/2007/05/xmldsig-more#rsa-pss")) {
            return new DOMRSAPSSSignatureMethod.RSAPSS(smElem);
        }
        if (alg.equals("http://www.w3.org/2007/05/xmldsig-more#ripemd160-rsa-MGF1")) {
            return new RIPEMD160withRSAandMGF1(smElem);
        }
        if (alg.equals("http://www.w3.org/2000/09/xmldsig#dsa-sha1")) {
            return new SHA1withDSA(smElem);
        }
        if (alg.equals("http://www.w3.org/2009/xmldsig11#dsa-sha256")) {
            return new SHA256withDSA(smElem);
        }
        if (alg.equals("http://www.w3.org/2001/04/xmldsig-more#ecdsa-sha1")) {
            return new SHA1withECDSA(smElem);
        }
        if (alg.equals("http://www.w3.org/2001/04/xmldsig-more#ecdsa-sha224")) {
            return new SHA224withECDSA(smElem);
        }
        if (alg.equals("http://www.w3.org/2001/04/xmldsig-more#ecdsa-sha256")) {
            return new SHA256withECDSA(smElem);
        }
        if (alg.equals("http://www.w3.org/2001/04/xmldsig-more#ecdsa-sha384")) {
            return new SHA384withECDSA(smElem);
        }
        if (alg.equals("http://www.w3.org/2001/04/xmldsig-more#ecdsa-sha512")) {
            return new SHA512withECDSA(smElem);
        }
        if (alg.equals("http://www.w3.org/2007/05/xmldsig-more#ecdsa-ripemd160")) {
            return new RIPEMD160withECDSA(smElem);
        }
        if (alg.equals("http://www.w3.org/2000/09/xmldsig#hmac-sha1")) {
            return new DOMHMACSignatureMethod.SHA1(smElem);
        }
        if (alg.equals("http://www.w3.org/2001/04/xmldsig-more#hmac-sha224")) {
            return new DOMHMACSignatureMethod.SHA224(smElem);
        }
        if (alg.equals("http://www.w3.org/2001/04/xmldsig-more#hmac-sha256")) {
            return new DOMHMACSignatureMethod.SHA256(smElem);
        }
        if (alg.equals("http://www.w3.org/2001/04/xmldsig-more#hmac-sha384")) {
            return new DOMHMACSignatureMethod.SHA384(smElem);
        }
        if (alg.equals("http://www.w3.org/2001/04/xmldsig-more#hmac-sha512")) {
            return new DOMHMACSignatureMethod.SHA512(smElem);
        }
        if (alg.equals("http://www.w3.org/2001/04/xmldsig-more#hmac-ripemd160")) {
            return new DOMHMACSignatureMethod.RIPEMD160(smElem);
        }
        throw new MarshalException("unsupported SignatureMethod algorithm: " + alg);
    }
    
    @Override
    public final AlgorithmParameterSpec getParameterSpec() {
        return this.params;
    }
    
    @Override
    boolean verify(final Key key, final SignedInfo si, final byte[] sig, final XMLValidateContext context) throws InvalidKeyException, SignatureException, XMLSignatureException {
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
                throw new XMLSignatureException(nsae);
            }
        }
        this.signature.initVerify((PublicKey)key);
        DOMSignatureMethod.LOG.debug("Signature provider: {}", (Object)this.signature.getProvider());
        DOMSignatureMethod.LOG.debug("Verifying with key: {}", (Object)key);
        DOMSignatureMethod.LOG.debug("JCA Algorithm: {}", (Object)this.getJCAAlgorithm());
        DOMSignatureMethod.LOG.debug("Signature Bytes length: {}", (Object)sig.length);
        try {
            final SignerOutputStream outputStream = new SignerOutputStream(this.signature);
            Throwable x0 = null;
            try {
                ((DOMSignedInfo)si).canonicalize(context, outputStream);
                final Type type = this.getAlgorithmType();
                if (type == Type.DSA) {
                    final int size = ((DSAKey)key).getParams().getQ().bitLength();
                    return this.signature.verify(JavaUtils.convertDsaXMLDSIGtoASN1(sig, size / 8));
                }
                if (type == Type.ECDSA) {
                    return this.signature.verify(SignatureECDSA.convertXMLDSIGtoASN1(sig));
                }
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
            throw new XMLSignatureException(ioe);
        }
    }
    
    @Override
    byte[] sign(final Key key, final SignedInfo si, final XMLSignContext context) throws InvalidKeyException, XMLSignatureException {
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
                throw new XMLSignatureException(nsae);
            }
        }
        this.signature.initSign((PrivateKey)key);
        DOMSignatureMethod.LOG.debug("Signature provider: {}", (Object)this.signature.getProvider());
        DOMSignatureMethod.LOG.debug("Signing with key: {}", (Object)key);
        DOMSignatureMethod.LOG.debug("JCA Algorithm: {}", (Object)this.getJCAAlgorithm());
        try {
            final SignerOutputStream outputStream = new SignerOutputStream(this.signature);
            Throwable x0 = null;
            try {
                ((DOMSignedInfo)si).canonicalize(context, outputStream);
                final Type type = this.getAlgorithmType();
                if (type == Type.DSA) {
                    final int size = ((DSAKey)key).getParams().getQ().bitLength();
                    return JavaUtils.convertDsaASN1toXMLDSIG(this.signature.sign(), size / 8);
                }
                if (type == Type.ECDSA) {
                    return SignatureECDSA.convertASN1toXMLDSIG(this.signature.sign());
                }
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
        catch (final SignatureException se) {
            throw new XMLSignatureException(se);
        }
        catch (final IOException ioe) {
            throw new XMLSignatureException(ioe);
        }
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
        LOG = LoggerFactory.getLogger((Class)DOMSignatureMethod.class);
    }
    
    static final class SHA1withRSA extends DOMSignatureMethod
    {
        SHA1withRSA(final AlgorithmParameterSpec params) throws InvalidAlgorithmParameterException {
            super(params);
        }
        
        SHA1withRSA(final Element dmElem) throws MarshalException {
            super(dmElem);
        }
        
        @Override
        public String getAlgorithm() {
            return "http://www.w3.org/2000/09/xmldsig#rsa-sha1";
        }
        
        @Override
        String getJCAAlgorithm() {
            return "SHA1withRSA";
        }
        
        @Override
        Type getAlgorithmType() {
            return Type.RSA;
        }
    }
    
    static final class SHA224withRSA extends DOMSignatureMethod
    {
        SHA224withRSA(final AlgorithmParameterSpec params) throws InvalidAlgorithmParameterException {
            super(params);
        }
        
        SHA224withRSA(final Element dmElem) throws MarshalException {
            super(dmElem);
        }
        
        @Override
        public String getAlgorithm() {
            return "http://www.w3.org/2001/04/xmldsig-more#rsa-sha224";
        }
        
        @Override
        String getJCAAlgorithm() {
            return "SHA224withRSA";
        }
        
        @Override
        Type getAlgorithmType() {
            return Type.RSA;
        }
    }
    
    static final class SHA256withRSA extends DOMSignatureMethod
    {
        SHA256withRSA(final AlgorithmParameterSpec params) throws InvalidAlgorithmParameterException {
            super(params);
        }
        
        SHA256withRSA(final Element dmElem) throws MarshalException {
            super(dmElem);
        }
        
        @Override
        public String getAlgorithm() {
            return "http://www.w3.org/2001/04/xmldsig-more#rsa-sha256";
        }
        
        @Override
        String getJCAAlgorithm() {
            return "SHA256withRSA";
        }
        
        @Override
        Type getAlgorithmType() {
            return Type.RSA;
        }
    }
    
    static final class SHA384withRSA extends DOMSignatureMethod
    {
        SHA384withRSA(final AlgorithmParameterSpec params) throws InvalidAlgorithmParameterException {
            super(params);
        }
        
        SHA384withRSA(final Element dmElem) throws MarshalException {
            super(dmElem);
        }
        
        @Override
        public String getAlgorithm() {
            return "http://www.w3.org/2001/04/xmldsig-more#rsa-sha384";
        }
        
        @Override
        String getJCAAlgorithm() {
            return "SHA384withRSA";
        }
        
        @Override
        Type getAlgorithmType() {
            return Type.RSA;
        }
    }
    
    static final class SHA512withRSA extends DOMSignatureMethod
    {
        SHA512withRSA(final AlgorithmParameterSpec params) throws InvalidAlgorithmParameterException {
            super(params);
        }
        
        SHA512withRSA(final Element dmElem) throws MarshalException {
            super(dmElem);
        }
        
        @Override
        public String getAlgorithm() {
            return "http://www.w3.org/2001/04/xmldsig-more#rsa-sha512";
        }
        
        @Override
        String getJCAAlgorithm() {
            return "SHA512withRSA";
        }
        
        @Override
        Type getAlgorithmType() {
            return Type.RSA;
        }
    }
    
    static final class RIPEMD160withRSA extends DOMSignatureMethod
    {
        RIPEMD160withRSA(final AlgorithmParameterSpec params) throws InvalidAlgorithmParameterException {
            super(params);
        }
        
        RIPEMD160withRSA(final Element dmElem) throws MarshalException {
            super(dmElem);
        }
        
        @Override
        public String getAlgorithm() {
            return "http://www.w3.org/2001/04/xmldsig-more#rsa-ripemd160";
        }
        
        @Override
        String getJCAAlgorithm() {
            return "RIPEMD160withRSA";
        }
        
        @Override
        Type getAlgorithmType() {
            return Type.RSA;
        }
    }
    
    static final class SHA1withRSAandMGF1 extends DOMSignatureMethod
    {
        SHA1withRSAandMGF1(final AlgorithmParameterSpec params) throws InvalidAlgorithmParameterException {
            super(params);
        }
        
        SHA1withRSAandMGF1(final Element dmElem) throws MarshalException {
            super(dmElem);
        }
        
        @Override
        public String getAlgorithm() {
            return "http://www.w3.org/2007/05/xmldsig-more#sha1-rsa-MGF1";
        }
        
        @Override
        String getJCAAlgorithm() {
            return "SHA1withRSAandMGF1";
        }
        
        @Override
        Type getAlgorithmType() {
            return Type.RSA;
        }
    }
    
    static final class SHA224withRSAandMGF1 extends DOMSignatureMethod
    {
        SHA224withRSAandMGF1(final AlgorithmParameterSpec params) throws InvalidAlgorithmParameterException {
            super(params);
        }
        
        SHA224withRSAandMGF1(final Element dmElem) throws MarshalException {
            super(dmElem);
        }
        
        @Override
        public String getAlgorithm() {
            return "http://www.w3.org/2007/05/xmldsig-more#sha224-rsa-MGF1";
        }
        
        @Override
        String getJCAAlgorithm() {
            return "SHA224withRSAandMGF1";
        }
        
        @Override
        Type getAlgorithmType() {
            return Type.RSA;
        }
    }
    
    static final class SHA256withRSAandMGF1 extends DOMSignatureMethod
    {
        SHA256withRSAandMGF1(final AlgorithmParameterSpec params) throws InvalidAlgorithmParameterException {
            super(params);
        }
        
        SHA256withRSAandMGF1(final Element dmElem) throws MarshalException {
            super(dmElem);
        }
        
        @Override
        public String getAlgorithm() {
            return "http://www.w3.org/2007/05/xmldsig-more#sha256-rsa-MGF1";
        }
        
        @Override
        String getJCAAlgorithm() {
            return "SHA256withRSAandMGF1";
        }
        
        @Override
        Type getAlgorithmType() {
            return Type.RSA;
        }
    }
    
    static final class SHA384withRSAandMGF1 extends DOMSignatureMethod
    {
        SHA384withRSAandMGF1(final AlgorithmParameterSpec params) throws InvalidAlgorithmParameterException {
            super(params);
        }
        
        SHA384withRSAandMGF1(final Element dmElem) throws MarshalException {
            super(dmElem);
        }
        
        @Override
        public String getAlgorithm() {
            return "http://www.w3.org/2007/05/xmldsig-more#sha384-rsa-MGF1";
        }
        
        @Override
        String getJCAAlgorithm() {
            return "SHA384withRSAandMGF1";
        }
        
        @Override
        Type getAlgorithmType() {
            return Type.RSA;
        }
    }
    
    static final class SHA512withRSAandMGF1 extends DOMSignatureMethod
    {
        SHA512withRSAandMGF1(final AlgorithmParameterSpec params) throws InvalidAlgorithmParameterException {
            super(params);
        }
        
        SHA512withRSAandMGF1(final Element dmElem) throws MarshalException {
            super(dmElem);
        }
        
        @Override
        public String getAlgorithm() {
            return "http://www.w3.org/2007/05/xmldsig-more#sha512-rsa-MGF1";
        }
        
        @Override
        String getJCAAlgorithm() {
            return "SHA512withRSAandMGF1";
        }
        
        @Override
        Type getAlgorithmType() {
            return Type.RSA;
        }
    }
    
    static final class RIPEMD160withRSAandMGF1 extends DOMSignatureMethod
    {
        RIPEMD160withRSAandMGF1(final AlgorithmParameterSpec params) throws InvalidAlgorithmParameterException {
            super(params);
        }
        
        RIPEMD160withRSAandMGF1(final Element dmElem) throws MarshalException {
            super(dmElem);
        }
        
        @Override
        public String getAlgorithm() {
            return "http://www.w3.org/2007/05/xmldsig-more#ripemd160-rsa-MGF1";
        }
        
        @Override
        String getJCAAlgorithm() {
            return "RIPEMD160withRSAandMGF1";
        }
        
        @Override
        Type getAlgorithmType() {
            return Type.RSA;
        }
    }
    
    static final class SHA1withDSA extends DOMSignatureMethod
    {
        SHA1withDSA(final AlgorithmParameterSpec params) throws InvalidAlgorithmParameterException {
            super(params);
        }
        
        SHA1withDSA(final Element dmElem) throws MarshalException {
            super(dmElem);
        }
        
        @Override
        public String getAlgorithm() {
            return "http://www.w3.org/2000/09/xmldsig#dsa-sha1";
        }
        
        @Override
        String getJCAAlgorithm() {
            return "SHA1withDSA";
        }
        
        @Override
        Type getAlgorithmType() {
            return Type.DSA;
        }
    }
    
    static final class SHA256withDSA extends DOMSignatureMethod
    {
        SHA256withDSA(final AlgorithmParameterSpec params) throws InvalidAlgorithmParameterException {
            super(params);
        }
        
        SHA256withDSA(final Element dmElem) throws MarshalException {
            super(dmElem);
        }
        
        @Override
        public String getAlgorithm() {
            return "http://www.w3.org/2009/xmldsig11#dsa-sha256";
        }
        
        @Override
        String getJCAAlgorithm() {
            return "SHA256withDSA";
        }
        
        @Override
        Type getAlgorithmType() {
            return Type.DSA;
        }
    }
    
    static final class SHA1withECDSA extends DOMSignatureMethod
    {
        SHA1withECDSA(final AlgorithmParameterSpec params) throws InvalidAlgorithmParameterException {
            super(params);
        }
        
        SHA1withECDSA(final Element dmElem) throws MarshalException {
            super(dmElem);
        }
        
        @Override
        public String getAlgorithm() {
            return "http://www.w3.org/2001/04/xmldsig-more#ecdsa-sha1";
        }
        
        @Override
        String getJCAAlgorithm() {
            return "SHA1withECDSA";
        }
        
        @Override
        Type getAlgorithmType() {
            return Type.ECDSA;
        }
    }
    
    static final class SHA224withECDSA extends DOMSignatureMethod
    {
        SHA224withECDSA(final AlgorithmParameterSpec params) throws InvalidAlgorithmParameterException {
            super(params);
        }
        
        SHA224withECDSA(final Element dmElem) throws MarshalException {
            super(dmElem);
        }
        
        @Override
        public String getAlgorithm() {
            return "http://www.w3.org/2001/04/xmldsig-more#ecdsa-sha224";
        }
        
        @Override
        String getJCAAlgorithm() {
            return "SHA224withECDSA";
        }
        
        @Override
        Type getAlgorithmType() {
            return Type.ECDSA;
        }
    }
    
    static final class SHA256withECDSA extends DOMSignatureMethod
    {
        SHA256withECDSA(final AlgorithmParameterSpec params) throws InvalidAlgorithmParameterException {
            super(params);
        }
        
        SHA256withECDSA(final Element dmElem) throws MarshalException {
            super(dmElem);
        }
        
        @Override
        public String getAlgorithm() {
            return "http://www.w3.org/2001/04/xmldsig-more#ecdsa-sha256";
        }
        
        @Override
        String getJCAAlgorithm() {
            return "SHA256withECDSA";
        }
        
        @Override
        Type getAlgorithmType() {
            return Type.ECDSA;
        }
    }
    
    static final class SHA384withECDSA extends DOMSignatureMethod
    {
        SHA384withECDSA(final AlgorithmParameterSpec params) throws InvalidAlgorithmParameterException {
            super(params);
        }
        
        SHA384withECDSA(final Element dmElem) throws MarshalException {
            super(dmElem);
        }
        
        @Override
        public String getAlgorithm() {
            return "http://www.w3.org/2001/04/xmldsig-more#ecdsa-sha384";
        }
        
        @Override
        String getJCAAlgorithm() {
            return "SHA384withECDSA";
        }
        
        @Override
        Type getAlgorithmType() {
            return Type.ECDSA;
        }
    }
    
    static final class SHA512withECDSA extends DOMSignatureMethod
    {
        SHA512withECDSA(final AlgorithmParameterSpec params) throws InvalidAlgorithmParameterException {
            super(params);
        }
        
        SHA512withECDSA(final Element dmElem) throws MarshalException {
            super(dmElem);
        }
        
        @Override
        public String getAlgorithm() {
            return "http://www.w3.org/2001/04/xmldsig-more#ecdsa-sha512";
        }
        
        @Override
        String getJCAAlgorithm() {
            return "SHA512withECDSA";
        }
        
        @Override
        Type getAlgorithmType() {
            return Type.ECDSA;
        }
    }
    
    static final class RIPEMD160withECDSA extends DOMSignatureMethod
    {
        RIPEMD160withECDSA(final AlgorithmParameterSpec params) throws InvalidAlgorithmParameterException {
            super(params);
        }
        
        RIPEMD160withECDSA(final Element dmElem) throws MarshalException {
            super(dmElem);
        }
        
        @Override
        public String getAlgorithm() {
            return "http://www.w3.org/2007/05/xmldsig-more#ecdsa-ripemd160";
        }
        
        @Override
        String getJCAAlgorithm() {
            return "RIPEMD160withECDSA";
        }
        
        @Override
        Type getAlgorithmType() {
            return Type.ECDSA;
        }
    }
}
