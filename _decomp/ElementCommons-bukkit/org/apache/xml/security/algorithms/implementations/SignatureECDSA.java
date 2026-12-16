// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.algorithms.implementations;

import org.slf4j.LoggerFactory;
import java.security.SecureRandom;
import java.security.Key;
import java.security.SignatureException;
import org.apache.xml.security.utils.XMLUtils;
import java.security.InvalidAlgorithmParameterException;
import java.security.spec.AlgorithmParameterSpec;
import java.security.GeneralSecurityException;
import java.security.NoSuchProviderException;
import java.security.NoSuchAlgorithmException;
import org.apache.xml.security.algorithms.JCEMapper;
import org.apache.xml.security.signature.XMLSignatureException;
import java.security.Provider;
import java.io.IOException;
import java.security.Signature;
import org.slf4j.Logger;
import org.apache.xml.security.algorithms.SignatureAlgorithmSpi;

public abstract class SignatureECDSA extends SignatureAlgorithmSpi
{
    private static final Logger LOG;
    private final Signature signatureAlgorithm;
    
    public static byte[] convertASN1toXMLDSIG(final byte[] asn1Bytes) throws IOException {
        return ECDSAUtils.convertASN1toXMLDSIG(asn1Bytes);
    }
    
    public static byte[] convertXMLDSIGtoASN1(final byte[] xmldsigBytes) throws IOException {
        return ECDSAUtils.convertXMLDSIGtoASN1(xmldsigBytes);
    }
    
    public SignatureECDSA() throws XMLSignatureException {
        this(null);
    }
    
    public SignatureECDSA(final Provider provider) throws XMLSignatureException {
        final String algorithmID = JCEMapper.translateURItoJCEID(this.engineGetURI());
        SignatureECDSA.LOG.debug("Created SignatureECDSA using {}", (Object)algorithmID);
        try {
            if (provider == null) {
                final String providerId = JCEMapper.getProviderId();
                if (providerId == null) {
                    this.signatureAlgorithm = Signature.getInstance(algorithmID);
                }
                else {
                    this.signatureAlgorithm = Signature.getInstance(algorithmID, providerId);
                }
            }
            else {
                this.signatureAlgorithm = Signature.getInstance(algorithmID, provider);
            }
        }
        catch (final NoSuchAlgorithmException | NoSuchProviderException ex) {
            final Object[] exArgs = { algorithmID, ex.getLocalizedMessage() };
            throw new XMLSignatureException("algorithms.NoSuchAlgorithm", exArgs);
        }
    }
    
    @Override
    protected void engineSetParameter(final AlgorithmParameterSpec params) throws XMLSignatureException {
        try {
            this.signatureAlgorithm.setParameter(params);
        }
        catch (final InvalidAlgorithmParameterException ex) {
            throw new XMLSignatureException(ex);
        }
    }
    
    @Override
    protected boolean engineVerify(final byte[] signature) throws XMLSignatureException {
        try {
            final byte[] jcebytes = convertXMLDSIGtoASN1(signature);
            if (SignatureECDSA.LOG.isDebugEnabled()) {
                SignatureECDSA.LOG.debug("Called ECDSA.verify() on " + XMLUtils.encodeToString(signature));
            }
            return this.signatureAlgorithm.verify(jcebytes);
        }
        catch (final SignatureException | IOException ex) {
            throw new XMLSignatureException(ex);
        }
    }
    
    @Override
    protected void engineInitVerify(final Key publicKey) throws XMLSignatureException {
        SignatureAlgorithmSpi.engineInitVerify(publicKey, this.signatureAlgorithm);
    }
    
    @Override
    protected byte[] engineSign() throws XMLSignatureException {
        try {
            final byte[] jcebytes = this.signatureAlgorithm.sign();
            return convertASN1toXMLDSIG(jcebytes);
        }
        catch (final SignatureException | IOException ex) {
            throw new XMLSignatureException(ex);
        }
    }
    
    @Override
    protected void engineInitSign(final Key privateKey, final SecureRandom secureRandom) throws XMLSignatureException {
        SignatureAlgorithmSpi.engineInitSign(privateKey, secureRandom, this.signatureAlgorithm);
    }
    
    @Override
    protected void engineInitSign(final Key privateKey) throws XMLSignatureException {
        this.engineInitSign(privateKey, (SecureRandom)null);
    }
    
    @Override
    protected void engineUpdate(final byte[] input) throws XMLSignatureException {
        try {
            this.signatureAlgorithm.update(input);
        }
        catch (final SignatureException ex) {
            throw new XMLSignatureException(ex);
        }
    }
    
    @Override
    protected void engineUpdate(final byte input) throws XMLSignatureException {
        try {
            this.signatureAlgorithm.update(input);
        }
        catch (final SignatureException ex) {
            throw new XMLSignatureException(ex);
        }
    }
    
    @Override
    protected void engineUpdate(final byte[] buf, final int offset, final int len) throws XMLSignatureException {
        try {
            this.signatureAlgorithm.update(buf, offset, len);
        }
        catch (final SignatureException ex) {
            throw new XMLSignatureException(ex);
        }
    }
    
    @Override
    protected String engineGetJCEAlgorithmString() {
        return this.signatureAlgorithm.getAlgorithm();
    }
    
    @Override
    protected String engineGetJCEProviderName() {
        return this.signatureAlgorithm.getProvider().getName();
    }
    
    @Override
    protected void engineSetHMACOutputLength(final int HMACOutputLength) throws XMLSignatureException {
        throw new XMLSignatureException("algorithms.HMACOutputLengthOnlyForHMAC");
    }
    
    @Override
    protected void engineInitSign(final Key signingKey, final AlgorithmParameterSpec algorithmParameterSpec) throws XMLSignatureException {
        throw new XMLSignatureException("algorithms.CannotUseAlgorithmParameterSpecOnRSA");
    }
    
    static {
        LOG = LoggerFactory.getLogger((Class)SignatureECDSA.class);
    }
    
    public static class SignatureECDSASHA1 extends SignatureECDSA
    {
        public SignatureECDSASHA1() throws XMLSignatureException {
        }
        
        public SignatureECDSASHA1(final Provider provider) throws XMLSignatureException {
            super(provider);
        }
        
        public String engineGetURI() {
            return "http://www.w3.org/2001/04/xmldsig-more#ecdsa-sha1";
        }
    }
    
    public static class SignatureECDSASHA224 extends SignatureECDSA
    {
        public SignatureECDSASHA224() throws XMLSignatureException {
        }
        
        public SignatureECDSASHA224(final Provider provider) throws XMLSignatureException {
            super(provider);
        }
        
        public String engineGetURI() {
            return "http://www.w3.org/2001/04/xmldsig-more#ecdsa-sha224";
        }
    }
    
    public static class SignatureECDSASHA256 extends SignatureECDSA
    {
        public SignatureECDSASHA256() throws XMLSignatureException {
        }
        
        public SignatureECDSASHA256(final Provider provider) throws XMLSignatureException {
            super(provider);
        }
        
        public String engineGetURI() {
            return "http://www.w3.org/2001/04/xmldsig-more#ecdsa-sha256";
        }
    }
    
    public static class SignatureECDSASHA384 extends SignatureECDSA
    {
        public SignatureECDSASHA384() throws XMLSignatureException {
        }
        
        public SignatureECDSASHA384(final Provider provider) throws XMLSignatureException {
            super(provider);
        }
        
        public String engineGetURI() {
            return "http://www.w3.org/2001/04/xmldsig-more#ecdsa-sha384";
        }
    }
    
    public static class SignatureECDSASHA512 extends SignatureECDSA
    {
        public SignatureECDSASHA512() throws XMLSignatureException {
        }
        
        public SignatureECDSASHA512(final Provider provider) throws XMLSignatureException {
            super(provider);
        }
        
        public String engineGetURI() {
            return "http://www.w3.org/2001/04/xmldsig-more#ecdsa-sha512";
        }
    }
    
    public static class SignatureECDSARIPEMD160 extends SignatureECDSA
    {
        public SignatureECDSARIPEMD160() throws XMLSignatureException {
        }
        
        public SignatureECDSARIPEMD160(final Provider provider) throws XMLSignatureException {
            super(provider);
        }
        
        public String engineGetURI() {
            return "http://www.w3.org/2007/05/xmldsig-more#ecdsa-ripemd160";
        }
    }
}
