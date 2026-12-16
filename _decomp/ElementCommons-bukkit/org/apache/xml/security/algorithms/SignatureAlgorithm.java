// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.algorithms;

import java.util.concurrent.ConcurrentHashMap;
import org.slf4j.LoggerFactory;
import org.apache.xml.security.algorithms.implementations.SignatureECDSA;
import org.apache.xml.security.algorithms.implementations.IntegrityHmac;
import org.apache.xml.security.algorithms.implementations.SignatureBaseRSA;
import org.apache.xml.security.algorithms.implementations.SignatureDSA;
import org.apache.xml.security.utils.ClassLoaderUtils;
import org.apache.xml.security.exceptions.AlgorithmAlreadyRegisteredException;
import org.apache.xml.security.utils.JavaUtils;
import java.security.SecureRandom;
import java.security.Key;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import org.apache.xml.security.signature.XMLSignatureException;
import org.w3c.dom.Attr;
import org.w3c.dom.Element;
import java.security.spec.AlgorithmParameterSpec;
import org.apache.xml.security.exceptions.XMLSecurityException;
import java.security.Provider;
import org.w3c.dom.Document;
import java.util.Map;
import org.slf4j.Logger;

public class SignatureAlgorithm extends Algorithm
{
    private static final Logger LOG;
    private static Map<String, Class<? extends SignatureAlgorithmSpi>> algorithmHash;
    private final SignatureAlgorithmSpi signatureAlgorithmSpi;
    private final String algorithmURI;
    
    public SignatureAlgorithm(final Document doc, final String algorithmURI) throws XMLSecurityException {
        this(doc, algorithmURI, null);
    }
    
    public SignatureAlgorithm(final Document doc, final String algorithmURI, final Provider provider) throws XMLSecurityException {
        this(doc, algorithmURI, provider, null);
    }
    
    public SignatureAlgorithm(final Document doc, final String algorithmURI, final Provider provider, final AlgorithmParameterSpec parameterSpec) throws XMLSecurityException {
        super(doc, algorithmURI);
        this.algorithmURI = algorithmURI;
        this.signatureAlgorithmSpi = getSignatureAlgorithmSpi(algorithmURI, provider);
        if (parameterSpec != null) {
            this.signatureAlgorithmSpi.engineSetParameter(parameterSpec);
            this.signatureAlgorithmSpi.engineAddContextToElement(this.getElement());
        }
    }
    
    public SignatureAlgorithm(final Document doc, final String algorithmURI, final int hmacOutputLength) throws XMLSecurityException {
        this(doc, algorithmURI, hmacOutputLength, null);
    }
    
    public SignatureAlgorithm(final Document doc, final String algorithmURI, final int hmacOutputLength, final Provider provider) throws XMLSecurityException {
        super(doc, algorithmURI);
        this.algorithmURI = algorithmURI;
        (this.signatureAlgorithmSpi = getSignatureAlgorithmSpi(algorithmURI, provider)).engineSetHMACOutputLength(hmacOutputLength);
        this.signatureAlgorithmSpi.engineAddContextToElement(this.getElement());
    }
    
    public SignatureAlgorithm(final Element element, final String baseURI) throws XMLSecurityException {
        this(element, baseURI, true, null);
    }
    
    public SignatureAlgorithm(final Element element, final String baseURI, final Provider provider) throws XMLSecurityException {
        this(element, baseURI, true, provider);
    }
    
    public SignatureAlgorithm(final Element element, final String baseURI, final boolean secureValidation) throws XMLSecurityException {
        this(element, baseURI, secureValidation, null);
    }
    
    public SignatureAlgorithm(final Element element, final String baseURI, final boolean secureValidation, final Provider provider) throws XMLSecurityException {
        super(element, baseURI);
        this.algorithmURI = this.getURI();
        final Attr attr = element.getAttributeNodeNS(null, "Id");
        if (attr != null) {
            element.setIdAttributeNode(attr, true);
        }
        if (secureValidation && ("http://www.w3.org/2001/04/xmldsig-more#hmac-md5".equals(this.algorithmURI) || "http://www.w3.org/2001/04/xmldsig-more#rsa-md5".equals(this.algorithmURI))) {
            final Object[] exArgs = { this.algorithmURI };
            throw new XMLSecurityException("signature.signatureAlgorithm", exArgs);
        }
        (this.signatureAlgorithmSpi = getSignatureAlgorithmSpi(this.algorithmURI, provider)).engineGetContextFromElement(this.getElement());
    }
    
    private static SignatureAlgorithmSpi getSignatureAlgorithmSpi(final String algorithmURI, final Provider provider) throws XMLSignatureException {
        try {
            final Class<? extends SignatureAlgorithmSpi> implementingClass = SignatureAlgorithm.algorithmHash.get(algorithmURI);
            SignatureAlgorithm.LOG.debug("Create URI \"{}\" class \"{}\"", (Object)algorithmURI, (Object)implementingClass);
            if (implementingClass == null) {
                final Object[] exArgs = { algorithmURI };
                throw new XMLSignatureException("algorithms.NoSuchAlgorithmNoEx", exArgs);
            }
            if (provider != null) {
                try {
                    final Constructor<? extends SignatureAlgorithmSpi> constructor = implementingClass.getConstructor(Provider.class);
                    return (SignatureAlgorithmSpi)constructor.newInstance(provider);
                }
                catch (final NoSuchMethodException e) {
                    SignatureAlgorithm.LOG.warn("Class \"{}\" does not have a constructor with Provider", (Object)implementingClass);
                }
            }
            return (SignatureAlgorithmSpi)implementingClass.newInstance();
        }
        catch (final IllegalAccessException | InstantiationException | InvocationTargetException | NullPointerException ex) {
            final Object[] exArgs = { algorithmURI, ex.getMessage() };
            throw new XMLSignatureException(ex, "algorithms.NoSuchAlgorithm", exArgs);
        }
    }
    
    public byte[] sign() throws XMLSignatureException {
        return this.signatureAlgorithmSpi.engineSign();
    }
    
    public String getJCEAlgorithmString() {
        return this.signatureAlgorithmSpi.engineGetJCEAlgorithmString();
    }
    
    public String getJCEProviderName() {
        return this.signatureAlgorithmSpi.engineGetJCEProviderName();
    }
    
    public void update(final byte[] input) throws XMLSignatureException {
        this.signatureAlgorithmSpi.engineUpdate(input);
    }
    
    public void update(final byte input) throws XMLSignatureException {
        this.signatureAlgorithmSpi.engineUpdate(input);
    }
    
    public void update(final byte[] buf, final int offset, final int len) throws XMLSignatureException {
        this.signatureAlgorithmSpi.engineUpdate(buf, offset, len);
    }
    
    public void initSign(final Key signingKey) throws XMLSignatureException {
        this.signatureAlgorithmSpi.engineInitSign(signingKey);
    }
    
    public void initSign(final Key signingKey, final SecureRandom secureRandom) throws XMLSignatureException {
        this.signatureAlgorithmSpi.engineInitSign(signingKey, secureRandom);
    }
    
    public void initSign(final Key signingKey, final AlgorithmParameterSpec algorithmParameterSpec) throws XMLSignatureException {
        this.signatureAlgorithmSpi.engineInitSign(signingKey, algorithmParameterSpec);
    }
    
    public void setParameter(final AlgorithmParameterSpec params) throws XMLSignatureException {
        this.signatureAlgorithmSpi.engineSetParameter(params);
    }
    
    public void initVerify(final Key verificationKey) throws XMLSignatureException {
        this.signatureAlgorithmSpi.engineInitVerify(verificationKey);
    }
    
    public boolean verify(final byte[] signature) throws XMLSignatureException {
        return this.signatureAlgorithmSpi.engineVerify(signature);
    }
    
    public final String getURI() {
        return this.getLocalAttribute("Algorithm");
    }
    
    public static void register(final String algorithmURI, final String implementingClass) throws AlgorithmAlreadyRegisteredException, ClassNotFoundException, XMLSignatureException {
        JavaUtils.checkRegisterPermission();
        SignatureAlgorithm.LOG.debug("Try to register {} {}", (Object)algorithmURI, (Object)implementingClass);
        final Class<? extends SignatureAlgorithmSpi> registeredClass = SignatureAlgorithm.algorithmHash.get(algorithmURI);
        if (registeredClass != null) {
            final Object[] exArgs = { algorithmURI, registeredClass };
            throw new AlgorithmAlreadyRegisteredException("algorithm.alreadyRegistered", exArgs);
        }
        try {
            final Class<? extends SignatureAlgorithmSpi> clazz = (Class<? extends SignatureAlgorithmSpi>)ClassLoaderUtils.loadClass(implementingClass, SignatureAlgorithm.class);
            SignatureAlgorithm.algorithmHash.put(algorithmURI, clazz);
        }
        catch (final NullPointerException ex) {
            final Object[] exArgs2 = { algorithmURI, ex.getMessage() };
            throw new XMLSignatureException(ex, "algorithms.NoSuchAlgorithm", exArgs2);
        }
    }
    
    public static void register(final String algorithmURI, final Class<? extends SignatureAlgorithmSpi> implementingClass) throws AlgorithmAlreadyRegisteredException, ClassNotFoundException, XMLSignatureException {
        JavaUtils.checkRegisterPermission();
        SignatureAlgorithm.LOG.debug("Try to register {} {}", (Object)algorithmURI, (Object)implementingClass);
        final Class<? extends SignatureAlgorithmSpi> registeredClass = SignatureAlgorithm.algorithmHash.get(algorithmURI);
        if (registeredClass != null) {
            final Object[] exArgs = { algorithmURI, registeredClass };
            throw new AlgorithmAlreadyRegisteredException("algorithm.alreadyRegistered", exArgs);
        }
        SignatureAlgorithm.algorithmHash.put(algorithmURI, implementingClass);
    }
    
    public static void registerDefaultAlgorithms() {
        SignatureAlgorithm.algorithmHash.put("http://www.w3.org/2000/09/xmldsig#dsa-sha1", SignatureDSA.class);
        SignatureAlgorithm.algorithmHash.put("http://www.w3.org/2009/xmldsig11#dsa-sha256", SignatureDSA.SHA256.class);
        SignatureAlgorithm.algorithmHash.put("http://www.w3.org/2000/09/xmldsig#rsa-sha1", SignatureBaseRSA.SignatureRSASHA1.class);
        SignatureAlgorithm.algorithmHash.put("http://www.w3.org/2000/09/xmldsig#hmac-sha1", IntegrityHmac.IntegrityHmacSHA1.class);
        SignatureAlgorithm.algorithmHash.put("http://www.w3.org/2001/04/xmldsig-more#rsa-md5", SignatureBaseRSA.SignatureRSAMD5.class);
        SignatureAlgorithm.algorithmHash.put("http://www.w3.org/2001/04/xmldsig-more#rsa-ripemd160", SignatureBaseRSA.SignatureRSARIPEMD160.class);
        SignatureAlgorithm.algorithmHash.put("http://www.w3.org/2001/04/xmldsig-more#rsa-sha224", SignatureBaseRSA.SignatureRSASHA224.class);
        SignatureAlgorithm.algorithmHash.put("http://www.w3.org/2001/04/xmldsig-more#rsa-sha256", SignatureBaseRSA.SignatureRSASHA256.class);
        SignatureAlgorithm.algorithmHash.put("http://www.w3.org/2001/04/xmldsig-more#rsa-sha384", SignatureBaseRSA.SignatureRSASHA384.class);
        SignatureAlgorithm.algorithmHash.put("http://www.w3.org/2001/04/xmldsig-more#rsa-sha512", SignatureBaseRSA.SignatureRSASHA512.class);
        SignatureAlgorithm.algorithmHash.put("http://www.w3.org/2007/05/xmldsig-more#sha1-rsa-MGF1", SignatureBaseRSA.SignatureRSASHA1MGF1.class);
        SignatureAlgorithm.algorithmHash.put("http://www.w3.org/2007/05/xmldsig-more#sha224-rsa-MGF1", SignatureBaseRSA.SignatureRSASHA224MGF1.class);
        SignatureAlgorithm.algorithmHash.put("http://www.w3.org/2007/05/xmldsig-more#sha256-rsa-MGF1", SignatureBaseRSA.SignatureRSASHA256MGF1.class);
        SignatureAlgorithm.algorithmHash.put("http://www.w3.org/2007/05/xmldsig-more#sha384-rsa-MGF1", SignatureBaseRSA.SignatureRSASHA384MGF1.class);
        SignatureAlgorithm.algorithmHash.put("http://www.w3.org/2007/05/xmldsig-more#sha512-rsa-MGF1", SignatureBaseRSA.SignatureRSASHA512MGF1.class);
        SignatureAlgorithm.algorithmHash.put("http://www.w3.org/2007/05/xmldsig-more#rsa-pss", SignatureBaseRSA.SignatureRSASSAPSS.class);
        SignatureAlgorithm.algorithmHash.put("http://www.w3.org/2007/05/xmldsig-more#sha3-224-rsa-MGF1", SignatureBaseRSA.SignatureRSASHA3_224MGF1.class);
        SignatureAlgorithm.algorithmHash.put("http://www.w3.org/2007/05/xmldsig-more#sha3-256-rsa-MGF1", SignatureBaseRSA.SignatureRSASHA3_256MGF1.class);
        SignatureAlgorithm.algorithmHash.put("http://www.w3.org/2007/05/xmldsig-more#sha3-384-rsa-MGF1", SignatureBaseRSA.SignatureRSASHA3_384MGF1.class);
        SignatureAlgorithm.algorithmHash.put("http://www.w3.org/2007/05/xmldsig-more#sha3-512-rsa-MGF1", SignatureBaseRSA.SignatureRSASHA3_512MGF1.class);
        SignatureAlgorithm.algorithmHash.put("http://www.w3.org/2001/04/xmldsig-more#ecdsa-sha1", SignatureECDSA.SignatureECDSASHA1.class);
        SignatureAlgorithm.algorithmHash.put("http://www.w3.org/2001/04/xmldsig-more#ecdsa-sha224", SignatureECDSA.SignatureECDSASHA224.class);
        SignatureAlgorithm.algorithmHash.put("http://www.w3.org/2001/04/xmldsig-more#ecdsa-sha256", SignatureECDSA.SignatureECDSASHA256.class);
        SignatureAlgorithm.algorithmHash.put("http://www.w3.org/2001/04/xmldsig-more#ecdsa-sha384", SignatureECDSA.SignatureECDSASHA384.class);
        SignatureAlgorithm.algorithmHash.put("http://www.w3.org/2001/04/xmldsig-more#ecdsa-sha512", SignatureECDSA.SignatureECDSASHA512.class);
        SignatureAlgorithm.algorithmHash.put("http://www.w3.org/2007/05/xmldsig-more#ecdsa-ripemd160", SignatureECDSA.SignatureECDSARIPEMD160.class);
        SignatureAlgorithm.algorithmHash.put("http://www.w3.org/2001/04/xmldsig-more#hmac-md5", IntegrityHmac.IntegrityHmacMD5.class);
        SignatureAlgorithm.algorithmHash.put("http://www.w3.org/2001/04/xmldsig-more#hmac-ripemd160", IntegrityHmac.IntegrityHmacRIPEMD160.class);
        SignatureAlgorithm.algorithmHash.put("http://www.w3.org/2001/04/xmldsig-more#hmac-sha224", IntegrityHmac.IntegrityHmacSHA224.class);
        SignatureAlgorithm.algorithmHash.put("http://www.w3.org/2001/04/xmldsig-more#hmac-sha256", IntegrityHmac.IntegrityHmacSHA256.class);
        SignatureAlgorithm.algorithmHash.put("http://www.w3.org/2001/04/xmldsig-more#hmac-sha384", IntegrityHmac.IntegrityHmacSHA384.class);
        SignatureAlgorithm.algorithmHash.put("http://www.w3.org/2001/04/xmldsig-more#hmac-sha512", IntegrityHmac.IntegrityHmacSHA512.class);
    }
    
    @Override
    public String getBaseNamespace() {
        return "http://www.w3.org/2000/09/xmldsig#";
    }
    
    @Override
    public String getBaseLocalName() {
        return "SignatureMethod";
    }
    
    static {
        LOG = LoggerFactory.getLogger((Class)SignatureAlgorithm.class);
        SignatureAlgorithm.algorithmHash = new ConcurrentHashMap<String, Class<? extends SignatureAlgorithmSpi>>();
    }
}
