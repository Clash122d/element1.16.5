// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.algorithms;

import java.security.Provider;
import java.security.DigestException;
import java.security.GeneralSecurityException;
import java.security.NoSuchProviderException;
import java.security.NoSuchAlgorithmException;
import org.apache.xml.security.signature.XMLSignatureException;
import org.w3c.dom.Document;
import java.security.MessageDigest;

public final class MessageDigestAlgorithm extends Algorithm
{
    public static final String ALGO_ID_DIGEST_NOT_RECOMMENDED_MD5 = "http://www.w3.org/2001/04/xmldsig-more#md5";
    public static final String ALGO_ID_DIGEST_SHA1 = "http://www.w3.org/2000/09/xmldsig#sha1";
    public static final String ALGO_ID_DIGEST_SHA224 = "http://www.w3.org/2001/04/xmldsig-more#sha224";
    public static final String ALGO_ID_DIGEST_SHA256 = "http://www.w3.org/2001/04/xmlenc#sha256";
    public static final String ALGO_ID_DIGEST_SHA384 = "http://www.w3.org/2001/04/xmldsig-more#sha384";
    public static final String ALGO_ID_DIGEST_SHA512 = "http://www.w3.org/2001/04/xmlenc#sha512";
    public static final String ALGO_ID_DIGEST_RIPEMD160 = "http://www.w3.org/2001/04/xmlenc#ripemd160";
    public static final String ALGO_ID_DIGEST_WHIRLPOOL = "http://www.w3.org/2007/05/xmldsig-more#whirlpool";
    public static final String ALGO_ID_DIGEST_SHA3_224 = "http://www.w3.org/2007/05/xmldsig-more#sha3-224";
    public static final String ALGO_ID_DIGEST_SHA3_256 = "http://www.w3.org/2007/05/xmldsig-more#sha3-256";
    public static final String ALGO_ID_DIGEST_SHA3_384 = "http://www.w3.org/2007/05/xmldsig-more#sha3-384";
    public static final String ALGO_ID_DIGEST_SHA3_512 = "http://www.w3.org/2007/05/xmldsig-more#sha3-512";
    private final MessageDigest algorithm;
    
    private MessageDigestAlgorithm(final Document doc, final String algorithmURI) throws XMLSignatureException {
        super(doc, algorithmURI);
        this.algorithm = getDigestInstance(algorithmURI);
    }
    
    public static MessageDigestAlgorithm getInstance(final Document doc, final String algorithmURI) throws XMLSignatureException {
        return new MessageDigestAlgorithm(doc, algorithmURI);
    }
    
    private static MessageDigest getDigestInstance(final String algorithmURI) throws XMLSignatureException {
        final String algorithmID = JCEMapper.translateURItoJCEID(algorithmURI);
        if (algorithmID == null) {
            final Object[] exArgs = { algorithmURI };
            throw new XMLSignatureException("algorithms.NoSuchMap", exArgs);
        }
        final String provider = JCEMapper.getProviderId();
        MessageDigest md;
        try {
            if (provider == null) {
                md = MessageDigest.getInstance(algorithmID);
            }
            else {
                md = MessageDigest.getInstance(algorithmID, provider);
            }
        }
        catch (final NoSuchAlgorithmException | NoSuchProviderException ex) {
            final Object[] exArgs2 = { algorithmID, ex.getLocalizedMessage() };
            throw new XMLSignatureException("algorithms.NoSuchAlgorithm", exArgs2);
        }
        return md;
    }
    
    public MessageDigest getAlgorithm() {
        return this.algorithm;
    }
    
    public static boolean isEqual(final byte[] digesta, final byte[] digestb) {
        return MessageDigest.isEqual(digesta, digestb);
    }
    
    public byte[] digest() {
        return this.algorithm.digest();
    }
    
    public byte[] digest(final byte[] input) {
        return this.algorithm.digest(input);
    }
    
    public int digest(final byte[] buf, final int offset, final int len) throws DigestException {
        return this.algorithm.digest(buf, offset, len);
    }
    
    public String getJCEAlgorithmString() {
        return this.algorithm.getAlgorithm();
    }
    
    public Provider getJCEProvider() {
        return this.algorithm.getProvider();
    }
    
    public int getDigestLength() {
        return this.algorithm.getDigestLength();
    }
    
    public void reset() {
        this.algorithm.reset();
    }
    
    public void update(final byte[] input) {
        this.algorithm.update(input);
    }
    
    public void update(final byte input) {
        this.algorithm.update(input);
    }
    
    public void update(final byte[] buf, final int offset, final int len) {
        this.algorithm.update(buf, offset, len);
    }
    
    @Override
    public String getBaseNamespace() {
        return "http://www.w3.org/2000/09/xmldsig#";
    }
    
    @Override
    public String getBaseLocalName() {
        return "DigestMethod";
    }
}
