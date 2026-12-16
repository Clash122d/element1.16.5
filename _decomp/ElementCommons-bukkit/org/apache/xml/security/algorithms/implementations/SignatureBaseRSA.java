// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.algorithms.implementations;

import java.security.spec.MGF1ParameterSpec;
import org.w3c.dom.Text;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.apache.xml.security.utils.XMLUtils;
import org.w3c.dom.Element;
import java.security.spec.PSSParameterSpec;
import org.slf4j.LoggerFactory;
import java.security.SecureRandom;
import java.security.Key;
import java.security.SignatureException;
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

public abstract class SignatureBaseRSA extends SignatureAlgorithmSpi
{
    private static final Logger LOG;
    private final Signature signatureAlgorithm;
    
    public SignatureBaseRSA() throws XMLSignatureException {
        this(null);
    }
    
    public SignatureBaseRSA(final Provider provider) throws XMLSignatureException {
        final String algorithmID = JCEMapper.translateURItoJCEID(this.engineGetURI());
        SignatureBaseRSA.LOG.debug("Created SignatureRSA using {}", (Object)algorithmID);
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
            return this.signatureAlgorithm.verify(signature);
        }
        catch (final SignatureException ex) {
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
            return this.signatureAlgorithm.sign();
        }
        catch (final SignatureException ex) {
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
        LOG = LoggerFactory.getLogger((Class)SignatureBaseRSA.class);
    }
    
    public static class SignatureRSASHA1 extends SignatureBaseRSA
    {
        public SignatureRSASHA1() throws XMLSignatureException {
        }
        
        public SignatureRSASHA1(final Provider provider) throws XMLSignatureException {
            super(provider);
        }
        
        public String engineGetURI() {
            return "http://www.w3.org/2000/09/xmldsig#rsa-sha1";
        }
    }
    
    public static class SignatureRSASHA224 extends SignatureBaseRSA
    {
        public SignatureRSASHA224() throws XMLSignatureException {
        }
        
        public SignatureRSASHA224(final Provider provider) throws XMLSignatureException {
            super(provider);
        }
        
        public String engineGetURI() {
            return "http://www.w3.org/2001/04/xmldsig-more#rsa-sha224";
        }
    }
    
    public static class SignatureRSASHA256 extends SignatureBaseRSA
    {
        public SignatureRSASHA256() throws XMLSignatureException {
        }
        
        public SignatureRSASHA256(final Provider provider) throws XMLSignatureException {
            super(provider);
        }
        
        public String engineGetURI() {
            return "http://www.w3.org/2001/04/xmldsig-more#rsa-sha256";
        }
    }
    
    public static class SignatureRSASHA384 extends SignatureBaseRSA
    {
        public SignatureRSASHA384() throws XMLSignatureException {
        }
        
        public SignatureRSASHA384(final Provider provider) throws XMLSignatureException {
            super(provider);
        }
        
        public String engineGetURI() {
            return "http://www.w3.org/2001/04/xmldsig-more#rsa-sha384";
        }
    }
    
    public static class SignatureRSASHA512 extends SignatureBaseRSA
    {
        public SignatureRSASHA512() throws XMLSignatureException {
        }
        
        public SignatureRSASHA512(final Provider provider) throws XMLSignatureException {
            super(provider);
        }
        
        public String engineGetURI() {
            return "http://www.w3.org/2001/04/xmldsig-more#rsa-sha512";
        }
    }
    
    public static class SignatureRSARIPEMD160 extends SignatureBaseRSA
    {
        public SignatureRSARIPEMD160() throws XMLSignatureException {
        }
        
        public SignatureRSARIPEMD160(final Provider provider) throws XMLSignatureException {
            super(provider);
        }
        
        public String engineGetURI() {
            return "http://www.w3.org/2001/04/xmldsig-more#rsa-ripemd160";
        }
    }
    
    public static class SignatureRSAMD5 extends SignatureBaseRSA
    {
        public SignatureRSAMD5() throws XMLSignatureException {
        }
        
        public SignatureRSAMD5(final Provider provider) throws XMLSignatureException {
            super(provider);
        }
        
        public String engineGetURI() {
            return "http://www.w3.org/2001/04/xmldsig-more#rsa-md5";
        }
    }
    
    public static class SignatureRSASHA1MGF1 extends SignatureBaseRSA
    {
        public SignatureRSASHA1MGF1() throws XMLSignatureException {
        }
        
        public SignatureRSASHA1MGF1(final Provider provider) throws XMLSignatureException {
            super(provider);
        }
        
        public String engineGetURI() {
            return "http://www.w3.org/2007/05/xmldsig-more#sha1-rsa-MGF1";
        }
    }
    
    public static class SignatureRSASHA224MGF1 extends SignatureBaseRSA
    {
        public SignatureRSASHA224MGF1() throws XMLSignatureException {
        }
        
        public SignatureRSASHA224MGF1(final Provider provider) throws XMLSignatureException {
            super(provider);
        }
        
        public String engineGetURI() {
            return "http://www.w3.org/2007/05/xmldsig-more#sha224-rsa-MGF1";
        }
    }
    
    public static class SignatureRSASHA256MGF1 extends SignatureBaseRSA
    {
        public SignatureRSASHA256MGF1() throws XMLSignatureException {
        }
        
        public SignatureRSASHA256MGF1(final Provider provider) throws XMLSignatureException {
            super(provider);
        }
        
        public String engineGetURI() {
            return "http://www.w3.org/2007/05/xmldsig-more#sha256-rsa-MGF1";
        }
    }
    
    public static class SignatureRSASHA384MGF1 extends SignatureBaseRSA
    {
        public SignatureRSASHA384MGF1() throws XMLSignatureException {
        }
        
        public SignatureRSASHA384MGF1(final Provider provider) throws XMLSignatureException {
            super(provider);
        }
        
        public String engineGetURI() {
            return "http://www.w3.org/2007/05/xmldsig-more#sha384-rsa-MGF1";
        }
    }
    
    public static class SignatureRSASHA512MGF1 extends SignatureBaseRSA
    {
        public SignatureRSASHA512MGF1() throws XMLSignatureException {
        }
        
        public SignatureRSASHA512MGF1(final Provider provider) throws XMLSignatureException {
            super(provider);
        }
        
        public String engineGetURI() {
            return "http://www.w3.org/2007/05/xmldsig-more#sha512-rsa-MGF1";
        }
    }
    
    public static class SignatureRSASHA3_224MGF1 extends SignatureBaseRSA
    {
        public SignatureRSASHA3_224MGF1() throws XMLSignatureException {
        }
        
        public SignatureRSASHA3_224MGF1(final Provider provider) throws XMLSignatureException {
            super(provider);
        }
        
        public String engineGetURI() {
            return "http://www.w3.org/2007/05/xmldsig-more#sha3-224-rsa-MGF1";
        }
    }
    
    public static class SignatureRSASHA3_256MGF1 extends SignatureBaseRSA
    {
        public SignatureRSASHA3_256MGF1() throws XMLSignatureException {
        }
        
        public SignatureRSASHA3_256MGF1(final Provider provider) throws XMLSignatureException {
            super(provider);
        }
        
        public String engineGetURI() {
            return "http://www.w3.org/2007/05/xmldsig-more#sha3-256-rsa-MGF1";
        }
    }
    
    public static class SignatureRSASHA3_384MGF1 extends SignatureBaseRSA
    {
        public SignatureRSASHA3_384MGF1() throws XMLSignatureException {
        }
        
        public SignatureRSASHA3_384MGF1(final Provider provider) throws XMLSignatureException {
            super(provider);
        }
        
        public String engineGetURI() {
            return "http://www.w3.org/2007/05/xmldsig-more#sha3-384-rsa-MGF1";
        }
    }
    
    public static class SignatureRSASHA3_512MGF1 extends SignatureBaseRSA
    {
        public SignatureRSASHA3_512MGF1() throws XMLSignatureException {
        }
        
        public SignatureRSASHA3_512MGF1(final Provider provider) throws XMLSignatureException {
            super(provider);
        }
        
        public String engineGetURI() {
            return "http://www.w3.org/2007/05/xmldsig-more#sha3-512-rsa-MGF1";
        }
    }
    
    public static class SignatureRSASSAPSS extends SignatureBaseRSA
    {
        PSSParameterSpec pssParameterSpec;
        
        public SignatureRSASSAPSS() throws XMLSignatureException {
        }
        
        public SignatureRSASSAPSS(final Provider provider) throws XMLSignatureException {
            super(provider);
        }
        
        public String engineGetURI() {
            return "http://www.w3.org/2007/05/xmldsig-more#rsa-pss";
        }
        
        @Override
        protected void engineAddContextToElement(final Element element) throws XMLSignatureException {
            if (element == null) {
                throw new IllegalArgumentException("null element");
            }
            final Document doc = element.getOwnerDocument();
            final Element rsaPssParamsElement = doc.createElementNS("http://www.w3.org/2007/05/xmldsig-more#", "pss:RSAPSSParams");
            rsaPssParamsElement.setAttributeNS("http://www.w3.org/2000/xmlns/", "xmlns:pss", "http://www.w3.org/2007/05/xmldsig-more#");
            final Element digestMethodElement = XMLUtils.createElementInSignatureSpace(rsaPssParamsElement.getOwnerDocument(), "DigestMethod");
            digestMethodElement.setAttributeNS(null, "Algorithm", DigestAlgorithm.fromDigestAlgorithm(this.pssParameterSpec.getDigestAlgorithm()).getXmlDigestAlgorithm());
            XMLUtils.addReturnToElement(rsaPssParamsElement);
            rsaPssParamsElement.appendChild(digestMethodElement);
            XMLUtils.addReturnToElement(rsaPssParamsElement);
            final Element saltLengthElement = rsaPssParamsElement.getOwnerDocument().createElementNS("http://www.w3.org/2007/05/xmldsig-more#", "pss:SaltLength");
            final Text saltLengthText = rsaPssParamsElement.getOwnerDocument().createTextNode(String.valueOf(this.pssParameterSpec.getSaltLength()));
            saltLengthElement.appendChild(saltLengthText);
            rsaPssParamsElement.appendChild(saltLengthElement);
            XMLUtils.addReturnToElement(rsaPssParamsElement);
            final Element trailerFieldElement = rsaPssParamsElement.getOwnerDocument().createElementNS("http://www.w3.org/2007/05/xmldsig-more#", "pss:TrailerField");
            final Text trailerFieldText = rsaPssParamsElement.getOwnerDocument().createTextNode(String.valueOf(this.pssParameterSpec.getTrailerField()));
            trailerFieldElement.appendChild(trailerFieldText);
            rsaPssParamsElement.appendChild(trailerFieldElement);
            XMLUtils.addReturnToElement(rsaPssParamsElement);
            XMLUtils.addReturnToElement(element);
            element.appendChild(rsaPssParamsElement);
            XMLUtils.addReturnToElement(element);
        }
        
        @Override
        protected void engineGetContextFromElement(final Element element) throws XMLSignatureException {
            if (this.pssParameterSpec == null) {
                super.engineGetContextFromElement(element);
                final Element rsaPssParams = XMLUtils.selectNode(element.getFirstChild(), "http://www.w3.org/2007/05/xmldsig-more#", "RSAPSSParams", 0);
                if (rsaPssParams == null) {
                    throw new XMLSignatureException("algorithms.MissingRSAPSSParams");
                }
                final Element saltLengthNode = XMLUtils.selectNode(rsaPssParams.getFirstChild(), "http://www.w3.org/2007/05/xmldsig-more#", "SaltLength", 0);
                final Element trailerFieldNode = XMLUtils.selectNode(rsaPssParams.getFirstChild(), "http://www.w3.org/2007/05/xmldsig-more#", "TrailerField", 0);
                int trailerField = 1;
                if (trailerFieldNode != null) {
                    try {
                        trailerField = Integer.parseInt(trailerFieldNode.getTextContent());
                    }
                    catch (final NumberFormatException ex) {
                        throw new XMLSignatureException("empty", new Object[] { "Invalid trailer field value supplied" });
                    }
                }
                final String xmlAlgorithm = XMLUtils.selectDsNode(rsaPssParams.getFirstChild(), "DigestMethod", 0).getAttribute("Algorithm");
                final DigestAlgorithm digestAlgorithm = DigestAlgorithm.fromXmlDigestAlgorithm(xmlAlgorithm);
                final String digestAlgorithmName = digestAlgorithm.getDigestAlgorithm();
                int saltLength = digestAlgorithm.getSaltLength();
                if (saltLengthNode != null) {
                    try {
                        saltLength = Integer.parseInt(saltLengthNode.getTextContent());
                    }
                    catch (final NumberFormatException ex2) {
                        throw new XMLSignatureException("empty", new Object[] { "Invalid salt length value supplied" });
                    }
                }
                this.engineSetParameter(new PSSParameterSpec(digestAlgorithmName, "MGF1", new MGF1ParameterSpec(digestAlgorithmName), saltLength, trailerField));
            }
        }
        
        @Override
        protected void engineSetParameter(final AlgorithmParameterSpec params) throws XMLSignatureException {
            this.pssParameterSpec = (PSSParameterSpec)params;
            super.engineSetParameter(params);
        }
        
        public enum DigestAlgorithm
        {
            SHA256("SHA-256", "http://www.w3.org/2001/04/xmlenc#sha256", 32), 
            SHA384("SHA-384", "http://www.w3.org/2001/04/xmldsig-more#sha384", 48), 
            SHA512("SHA-512", "http://www.w3.org/2001/04/xmlenc#sha512", 64);
            
            private final String xmlDigestAlgorithm;
            private final String digestAlgorithm;
            private final int saltLength;
            
            private DigestAlgorithm(final String digestAlgorithm, final String xmlDigestAlgorithm, final int saltLength) {
                this.digestAlgorithm = digestAlgorithm;
                this.xmlDigestAlgorithm = xmlDigestAlgorithm;
                this.saltLength = saltLength;
            }
            
            public String getXmlDigestAlgorithm() {
                return this.xmlDigestAlgorithm;
            }
            
            public String getDigestAlgorithm() {
                return this.digestAlgorithm;
            }
            
            public int getSaltLength() {
                return this.saltLength;
            }
            
            public static DigestAlgorithm fromXmlDigestAlgorithm(final String xmlDigestAlgorithm) throws XMLSignatureException {
                for (final DigestAlgorithm value : values()) {
                    if (value.getXmlDigestAlgorithm().equals(xmlDigestAlgorithm)) {
                        return value;
                    }
                }
                throw new XMLSignatureException();
            }
            
            public static DigestAlgorithm fromDigestAlgorithm(final String digestAlgorithm) throws XMLSignatureException {
                for (final DigestAlgorithm value : values()) {
                    if (value.getDigestAlgorithm().equals(digestAlgorithm)) {
                        return value;
                    }
                }
                throw new XMLSignatureException();
            }
        }
    }
}
