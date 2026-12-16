// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.keys.content;

import java.security.GeneralSecurityException;
import java.security.Key;
import java.security.spec.InvalidKeySpecException;
import java.security.NoSuchAlgorithmException;
import java.security.spec.KeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.security.KeyFactory;
import java.security.PublicKey;
import org.w3c.dom.Document;
import org.apache.xml.security.exceptions.XMLSecurityException;
import org.w3c.dom.Element;
import org.apache.xml.security.utils.Signature11ElementProxy;

public class DEREncodedKeyValue extends Signature11ElementProxy implements KeyInfoContent
{
    private static final String[] supportedKeyTypes;
    
    public DEREncodedKeyValue(final Element element, final String baseURI) throws XMLSecurityException {
        super(element, baseURI);
    }
    
    public DEREncodedKeyValue(final Document doc, final PublicKey publicKey) throws XMLSecurityException {
        super(doc);
        this.addBase64Text(this.getEncodedDER(publicKey));
    }
    
    public DEREncodedKeyValue(final Document doc, final byte[] encodedKey) {
        super(doc);
        this.addBase64Text(encodedKey);
    }
    
    public void setId(final String id) {
        this.setLocalIdAttribute("Id", id);
    }
    
    public String getId() {
        return this.getLocalAttribute("Id");
    }
    
    @Override
    public String getBaseLocalName() {
        return "DEREncodedKeyValue";
    }
    
    public PublicKey getPublicKey() throws XMLSecurityException {
        final byte[] encodedKey = this.getBytesFromTextChild();
        for (final String keyType : DEREncodedKeyValue.supportedKeyTypes) {
            try {
                final KeyFactory keyFactory = KeyFactory.getInstance(keyType);
                final X509EncodedKeySpec keySpec = new X509EncodedKeySpec(encodedKey);
                final PublicKey publicKey = keyFactory.generatePublic(keySpec);
                if (publicKey != null) {
                    return publicKey;
                }
            }
            catch (final NoSuchAlgorithmException | InvalidKeySpecException ex) {}
        }
        throw new XMLSecurityException("DEREncodedKeyValue.UnsupportedEncodedKey");
    }
    
    protected byte[] getEncodedDER(final PublicKey publicKey) throws XMLSecurityException {
        try {
            final KeyFactory keyFactory = KeyFactory.getInstance(publicKey.getAlgorithm());
            final X509EncodedKeySpec keySpec = keyFactory.getKeySpec(publicKey, X509EncodedKeySpec.class);
            return keySpec.getEncoded();
        }
        catch (final NoSuchAlgorithmException | InvalidKeySpecException e) {
            final Object[] exArgs = { publicKey.getAlgorithm(), publicKey.getFormat(), publicKey.getClass().getName() };
            throw new XMLSecurityException(e, "DEREncodedKeyValue.UnsupportedPublicKey", exArgs);
        }
    }
    
    static {
        supportedKeyTypes = new String[] { "RSA", "DSA", "EC" };
    }
}
