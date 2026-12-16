// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.algorithms.implementations;

import org.slf4j.LoggerFactory;
import org.w3c.dom.Text;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.apache.xml.security.utils.XMLUtils;
import org.w3c.dom.Element;
import java.security.SecureRandom;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import javax.crypto.SecretKey;
import java.security.Key;
import org.apache.xml.security.algorithms.MessageDigestAlgorithm;
import java.security.spec.AlgorithmParameterSpec;
import java.security.NoSuchAlgorithmException;
import org.apache.xml.security.algorithms.JCEMapper;
import org.apache.xml.security.signature.XMLSignatureException;
import java.security.Provider;
import javax.crypto.Mac;
import org.slf4j.Logger;
import org.apache.xml.security.algorithms.SignatureAlgorithmSpi;

public abstract class IntegrityHmac extends SignatureAlgorithmSpi
{
    private static final Logger LOG;
    private final Mac macAlgorithm;
    private HMACOutputLength hmacOutputLength;
    
    abstract int getDigestLength();
    
    public IntegrityHmac() throws XMLSignatureException {
        this(null);
    }
    
    public IntegrityHmac(final Provider provider) throws XMLSignatureException {
        final String algorithmID = JCEMapper.translateURItoJCEID(this.engineGetURI());
        IntegrityHmac.LOG.debug("Created IntegrityHmacSHA1 using {}", (Object)algorithmID);
        try {
            this.macAlgorithm = ((provider == null) ? Mac.getInstance(algorithmID) : Mac.getInstance(algorithmID, provider));
        }
        catch (final NoSuchAlgorithmException ex) {
            final Object[] exArgs = { algorithmID, ex.getLocalizedMessage() };
            throw new XMLSignatureException("algorithms.NoSuchAlgorithm", exArgs);
        }
    }
    
    @Override
    protected void engineSetParameter(final AlgorithmParameterSpec params) throws XMLSignatureException {
        throw new XMLSignatureException("empty", new Object[] { "Incorrect method call" });
    }
    
    @Override
    protected boolean engineVerify(final byte[] signature) throws XMLSignatureException {
        try {
            if (this.hmacOutputLength != null && this.hmacOutputLength.length < this.getDigestLength()) {
                IntegrityHmac.LOG.debug("HMACOutputLength must not be less than {}", (Object)this.getDigestLength());
                final Object[] exArgs = { String.valueOf(this.getDigestLength()) };
                throw new XMLSignatureException("algorithms.HMACOutputLengthMin", exArgs);
            }
            final byte[] completeResult = this.macAlgorithm.doFinal();
            return MessageDigestAlgorithm.isEqual(completeResult, signature);
        }
        catch (final IllegalStateException ex) {
            throw new XMLSignatureException(ex);
        }
    }
    
    @Override
    protected void engineInitVerify(final Key secretKey) throws XMLSignatureException {
        if (!(secretKey instanceof SecretKey)) {
            String supplied = null;
            if (secretKey != null) {
                supplied = secretKey.getClass().getName();
            }
            final String needed = SecretKey.class.getName();
            final Object[] exArgs = { supplied, needed };
            throw new XMLSignatureException("algorithms.WrongKeyForThisOperation", exArgs);
        }
        try {
            this.macAlgorithm.init(secretKey);
        }
        catch (final InvalidKeyException ex) {
            throw new XMLSignatureException(ex);
        }
    }
    
    @Override
    protected byte[] engineSign() throws XMLSignatureException {
        try {
            if (this.hmacOutputLength != null && this.hmacOutputLength.length < this.getDigestLength()) {
                IntegrityHmac.LOG.debug("HMACOutputLength must not be less than {}", (Object)this.getDigestLength());
                final Object[] exArgs = { String.valueOf(this.getDigestLength()) };
                throw new XMLSignatureException("algorithms.HMACOutputLengthMin", exArgs);
            }
            return this.macAlgorithm.doFinal();
        }
        catch (final IllegalStateException ex) {
            throw new XMLSignatureException(ex);
        }
    }
    
    @Override
    protected void engineInitSign(final Key secretKey) throws XMLSignatureException {
        this.engineInitSign(secretKey, (AlgorithmParameterSpec)null);
    }
    
    @Override
    protected void engineInitSign(final Key secretKey, final AlgorithmParameterSpec algorithmParameterSpec) throws XMLSignatureException {
        if (!(secretKey instanceof SecretKey)) {
            String supplied = null;
            if (secretKey != null) {
                supplied = secretKey.getClass().getName();
            }
            final String needed = SecretKey.class.getName();
            final Object[] exArgs = { supplied, needed };
            throw new XMLSignatureException("algorithms.WrongKeyForThisOperation", exArgs);
        }
        try {
            if (algorithmParameterSpec == null) {
                this.macAlgorithm.init(secretKey);
            }
            else {
                this.macAlgorithm.init(secretKey, algorithmParameterSpec);
            }
        }
        catch (final InvalidKeyException | InvalidAlgorithmParameterException ex) {
            throw new XMLSignatureException(ex);
        }
    }
    
    @Override
    protected void engineInitSign(final Key secretKey, final SecureRandom secureRandom) throws XMLSignatureException {
        throw new XMLSignatureException("algorithms.CannotUseSecureRandomOnMAC");
    }
    
    @Override
    protected void engineUpdate(final byte[] input) throws XMLSignatureException {
        try {
            this.macAlgorithm.update(input);
        }
        catch (final IllegalStateException ex) {
            throw new XMLSignatureException(ex);
        }
    }
    
    @Override
    protected void engineUpdate(final byte input) throws XMLSignatureException {
        try {
            this.macAlgorithm.update(input);
        }
        catch (final IllegalStateException ex) {
            throw new XMLSignatureException(ex);
        }
    }
    
    @Override
    protected void engineUpdate(final byte[] buf, final int offset, final int len) throws XMLSignatureException {
        try {
            this.macAlgorithm.update(buf, offset, len);
        }
        catch (final IllegalStateException ex) {
            throw new XMLSignatureException(ex);
        }
    }
    
    @Override
    protected String engineGetJCEAlgorithmString() {
        return this.macAlgorithm.getAlgorithm();
    }
    
    @Override
    protected String engineGetJCEProviderName() {
        return this.macAlgorithm.getProvider().getName();
    }
    
    @Override
    protected void engineSetHMACOutputLength(final int length) throws XMLSignatureException {
        this.hmacOutputLength = new HMACOutputLength(length);
    }
    
    @Override
    protected void engineGetContextFromElement(final Element element) throws XMLSignatureException {
        if (element == null) {
            throw new IllegalArgumentException("element null");
        }
        final Node n = XMLUtils.selectDsNode(element.getFirstChild(), "HMACOutputLength", 0);
        if (n != null) {
            final String hmacLength = XMLUtils.getFullTextChildrenFromNode(n);
            if (hmacLength != null && !"".equals(hmacLength)) {
                this.hmacOutputLength = new HMACOutputLength(Integer.parseInt(hmacLength));
            }
        }
    }
    
    @Override
    protected void engineAddContextToElement(final Element element) throws XMLSignatureException {
        if (element == null) {
            throw new IllegalArgumentException("null element");
        }
        if (this.hmacOutputLength != null) {
            final Document doc = element.getOwnerDocument();
            final Element HMElem = XMLUtils.createElementInSignatureSpace(doc, "HMACOutputLength");
            final Text HMText = doc.createTextNode("" + this.hmacOutputLength.length);
            HMElem.appendChild(HMText);
            XMLUtils.addReturnToElement(element);
            element.appendChild(HMElem);
            XMLUtils.addReturnToElement(element);
        }
    }
    
    static {
        LOG = LoggerFactory.getLogger((Class)IntegrityHmac.class);
    }
    
    public static class IntegrityHmacSHA1 extends IntegrityHmac
    {
        public IntegrityHmacSHA1() throws XMLSignatureException {
        }
        
        public IntegrityHmacSHA1(final Provider provider) throws XMLSignatureException {
            super(provider);
        }
        
        public String engineGetURI() {
            return "http://www.w3.org/2000/09/xmldsig#hmac-sha1";
        }
        
        @Override
        int getDigestLength() {
            return 160;
        }
    }
    
    public static class IntegrityHmacSHA224 extends IntegrityHmac
    {
        public IntegrityHmacSHA224() throws XMLSignatureException {
        }
        
        public IntegrityHmacSHA224(final Provider provider) throws XMLSignatureException {
            super(provider);
        }
        
        public String engineGetURI() {
            return "http://www.w3.org/2001/04/xmldsig-more#hmac-sha224";
        }
        
        @Override
        int getDigestLength() {
            return 224;
        }
    }
    
    public static class IntegrityHmacSHA256 extends IntegrityHmac
    {
        public IntegrityHmacSHA256() throws XMLSignatureException {
        }
        
        public IntegrityHmacSHA256(final Provider provider) throws XMLSignatureException {
            super(provider);
        }
        
        public String engineGetURI() {
            return "http://www.w3.org/2001/04/xmldsig-more#hmac-sha256";
        }
        
        @Override
        int getDigestLength() {
            return 256;
        }
    }
    
    public static class IntegrityHmacSHA384 extends IntegrityHmac
    {
        public IntegrityHmacSHA384() throws XMLSignatureException {
        }
        
        public IntegrityHmacSHA384(final Provider provider) throws XMLSignatureException {
            super(provider);
        }
        
        public String engineGetURI() {
            return "http://www.w3.org/2001/04/xmldsig-more#hmac-sha384";
        }
        
        @Override
        int getDigestLength() {
            return 384;
        }
    }
    
    public static class IntegrityHmacSHA512 extends IntegrityHmac
    {
        public IntegrityHmacSHA512() throws XMLSignatureException {
        }
        
        public IntegrityHmacSHA512(final Provider provider) throws XMLSignatureException {
            super(provider);
        }
        
        public String engineGetURI() {
            return "http://www.w3.org/2001/04/xmldsig-more#hmac-sha512";
        }
        
        @Override
        int getDigestLength() {
            return 512;
        }
    }
    
    public static class IntegrityHmacRIPEMD160 extends IntegrityHmac
    {
        public IntegrityHmacRIPEMD160() throws XMLSignatureException {
        }
        
        public IntegrityHmacRIPEMD160(final Provider provider) throws XMLSignatureException {
            super(provider);
        }
        
        public String engineGetURI() {
            return "http://www.w3.org/2001/04/xmldsig-more#hmac-ripemd160";
        }
        
        @Override
        int getDigestLength() {
            return 160;
        }
    }
    
    public static class IntegrityHmacMD5 extends IntegrityHmac
    {
        public IntegrityHmacMD5() throws XMLSignatureException {
        }
        
        public IntegrityHmacMD5(final Provider provider) throws XMLSignatureException {
            super(provider);
        }
        
        public String engineGetURI() {
            return "http://www.w3.org/2001/04/xmldsig-more#hmac-md5";
        }
        
        @Override
        int getDigestLength() {
            return 128;
        }
    }
    
    private static class HMACOutputLength
    {
        private static final int MIN_LENGTH = 128;
        private static final int MAX_LENGTH = 2048;
        private final int length;
        
        public HMACOutputLength(final int length) throws XMLSignatureException {
            this.length = length;
            if (length < 128) {
                IntegrityHmac.LOG.debug("HMACOutputLength must not be less than {}", (Object)128);
                final Object[] exArgs = { String.valueOf(128) };
                throw new XMLSignatureException("algorithms.HMACOutputLengthMin", exArgs);
            }
            if (length > 2048) {
                IntegrityHmac.LOG.debug("HMACOutputLength must not be more than {}", (Object)2048);
                final Object[] exArgs = { String.valueOf(2048) };
                throw new XMLSignatureException("algorithms.HMACOutputLengthMax", exArgs);
            }
        }
    }
}
