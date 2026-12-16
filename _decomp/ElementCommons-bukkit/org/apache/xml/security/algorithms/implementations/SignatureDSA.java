// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.algorithms.implementations;

import org.slf4j.LoggerFactory;
import java.security.SecureRandom;
import java.security.interfaces.DSAKey;
import java.security.Key;
import java.io.IOException;
import java.security.SignatureException;
import org.apache.xml.security.utils.JavaUtils;
import org.apache.xml.security.utils.XMLUtils;
import java.security.InvalidAlgorithmParameterException;
import java.security.spec.AlgorithmParameterSpec;
import java.security.GeneralSecurityException;
import java.security.NoSuchProviderException;
import java.security.NoSuchAlgorithmException;
import org.apache.xml.security.algorithms.JCEMapper;
import org.apache.xml.security.signature.XMLSignatureException;
import java.security.Provider;
import java.security.Signature;
import org.slf4j.Logger;
import org.apache.xml.security.algorithms.SignatureAlgorithmSpi;

public class SignatureDSA extends SignatureAlgorithmSpi
{
    public static final String URI = "http://www.w3.org/2000/09/xmldsig#dsa-sha1";
    private static final Logger LOG;
    private final Signature signatureAlgorithm;
    private int size;
    
    @Override
    protected String engineGetURI() {
        return "http://www.w3.org/2000/09/xmldsig#dsa-sha1";
    }
    
    public SignatureDSA() throws XMLSignatureException {
        this(null);
    }
    
    public SignatureDSA(final Provider provider) throws XMLSignatureException {
        final String algorithmID = JCEMapper.translateURItoJCEID(this.engineGetURI());
        SignatureDSA.LOG.debug("Created SignatureDSA using {}", (Object)algorithmID);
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
            if (SignatureDSA.LOG.isDebugEnabled()) {
                SignatureDSA.LOG.debug("Called DSA.verify() on " + XMLUtils.encodeToString(signature));
            }
            final byte[] jcebytes = JavaUtils.convertDsaXMLDSIGtoASN1(signature, this.size / 8);
            return this.signatureAlgorithm.verify(jcebytes);
        }
        catch (final SignatureException | IOException ex) {
            throw new XMLSignatureException(ex);
        }
    }
    
    @Override
    protected void engineInitVerify(final Key publicKey) throws XMLSignatureException {
        SignatureAlgorithmSpi.engineInitVerify(publicKey, this.signatureAlgorithm);
        this.size = ((DSAKey)publicKey).getParams().getQ().bitLength();
    }
    
    @Override
    protected byte[] engineSign() throws XMLSignatureException {
        try {
            final byte[] jcebytes = this.signatureAlgorithm.sign();
            return JavaUtils.convertDsaASN1toXMLDSIG(jcebytes, this.size / 8);
        }
        catch (final IOException | SignatureException ex) {
            throw new XMLSignatureException(ex);
        }
    }
    
    @Override
    protected void engineInitSign(final Key privateKey, final SecureRandom secureRandom) throws XMLSignatureException {
        SignatureAlgorithmSpi.engineInitSign(privateKey, secureRandom, this.signatureAlgorithm);
        this.size = ((DSAKey)privateKey).getParams().getQ().bitLength();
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
        throw new XMLSignatureException("algorithms.CannotUseAlgorithmParameterSpecOnDSA");
    }
    
    static {
        LOG = LoggerFactory.getLogger((Class)SignatureDSA.class);
    }
    
    public static class SHA256 extends SignatureDSA
    {
        public SHA256() throws XMLSignatureException {
        }
        
        public SHA256(final Provider provider) throws XMLSignatureException {
            super(provider);
        }
        
        public String engineGetURI() {
            return "http://www.w3.org/2009/xmldsig11#dsa-sha256";
        }
    }
}
