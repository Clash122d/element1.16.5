// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.keys.content.keyvalues;

import java.security.GeneralSecurityException;
import java.security.spec.InvalidKeySpecException;
import java.security.NoSuchAlgorithmException;
import java.security.spec.KeySpec;
import java.security.spec.RSAPublicKeySpec;
import java.security.KeyFactory;
import java.security.PublicKey;
import org.apache.xml.security.utils.I18n;
import java.security.interfaces.RSAPublicKey;
import java.security.Key;
import java.math.BigInteger;
import org.w3c.dom.Document;
import org.apache.xml.security.exceptions.XMLSecurityException;
import org.w3c.dom.Element;
import org.apache.xml.security.utils.SignatureElementProxy;

public class RSAKeyValue extends SignatureElementProxy implements KeyValueContent
{
    public RSAKeyValue(final Element element, final String baseURI) throws XMLSecurityException {
        super(element, baseURI);
    }
    
    public RSAKeyValue(final Document doc, final BigInteger modulus, final BigInteger exponent) {
        super(doc);
        this.addReturnToSelf();
        this.addBigIntegerElement(modulus, "Modulus");
        this.addBigIntegerElement(exponent, "Exponent");
    }
    
    public RSAKeyValue(final Document doc, final Key key) throws IllegalArgumentException {
        super(doc);
        this.addReturnToSelf();
        if (key instanceof RSAPublicKey) {
            this.addBigIntegerElement(((RSAPublicKey)key).getModulus(), "Modulus");
            this.addBigIntegerElement(((RSAPublicKey)key).getPublicExponent(), "Exponent");
            return;
        }
        final Object[] exArgs = { "RSAKeyValue", key.getClass().getName() };
        throw new IllegalArgumentException(I18n.translate("KeyValue.IllegalArgument", exArgs));
    }
    
    @Override
    public PublicKey getPublicKey() throws XMLSecurityException {
        try {
            final KeyFactory rsaFactory = KeyFactory.getInstance("RSA");
            final RSAPublicKeySpec rsaKeyspec = new RSAPublicKeySpec(this.getBigIntegerFromChildElement("Modulus", "http://www.w3.org/2000/09/xmldsig#"), this.getBigIntegerFromChildElement("Exponent", "http://www.w3.org/2000/09/xmldsig#"));
            final PublicKey pk = rsaFactory.generatePublic(rsaKeyspec);
            return pk;
        }
        catch (final NoSuchAlgorithmException | InvalidKeySpecException ex) {
            throw new XMLSecurityException(ex);
        }
    }
    
    @Override
    public String getBaseLocalName() {
        return "RSAKeyValue";
    }
}
