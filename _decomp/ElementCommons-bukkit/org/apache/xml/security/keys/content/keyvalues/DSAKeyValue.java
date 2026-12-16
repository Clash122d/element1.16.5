// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.keys.content.keyvalues;

import java.security.GeneralSecurityException;
import java.security.spec.InvalidKeySpecException;
import java.security.NoSuchAlgorithmException;
import java.security.spec.KeySpec;
import java.security.KeyFactory;
import java.security.spec.DSAPublicKeySpec;
import java.security.PublicKey;
import java.security.interfaces.DSAParams;
import org.apache.xml.security.utils.I18n;
import java.security.interfaces.DSAPublicKey;
import java.security.Key;
import java.math.BigInteger;
import org.w3c.dom.Document;
import org.apache.xml.security.exceptions.XMLSecurityException;
import org.w3c.dom.Element;
import org.apache.xml.security.utils.SignatureElementProxy;

public class DSAKeyValue extends SignatureElementProxy implements KeyValueContent
{
    public DSAKeyValue(final Element element, final String baseURI) throws XMLSecurityException {
        super(element, baseURI);
    }
    
    public DSAKeyValue(final Document doc, final BigInteger P, final BigInteger Q, final BigInteger G, final BigInteger Y) {
        super(doc);
        this.addReturnToSelf();
        this.addBigIntegerElement(P, "P");
        this.addBigIntegerElement(Q, "Q");
        this.addBigIntegerElement(G, "G");
        this.addBigIntegerElement(Y, "Y");
    }
    
    public DSAKeyValue(final Document doc, final Key key) throws IllegalArgumentException {
        super(doc);
        this.addReturnToSelf();
        if (key instanceof DSAPublicKey) {
            final DSAParams params = ((DSAPublicKey)key).getParams();
            this.addBigIntegerElement(params.getP(), "P");
            this.addBigIntegerElement(params.getQ(), "Q");
            this.addBigIntegerElement(params.getG(), "G");
            this.addBigIntegerElement(((DSAPublicKey)key).getY(), "Y");
            return;
        }
        final Object[] exArgs = { "DSAKeyValue", key.getClass().getName() };
        throw new IllegalArgumentException(I18n.translate("KeyValue.IllegalArgument", exArgs));
    }
    
    @Override
    public PublicKey getPublicKey() throws XMLSecurityException {
        try {
            final DSAPublicKeySpec pkspec = new DSAPublicKeySpec(this.getBigIntegerFromChildElement("Y", "http://www.w3.org/2000/09/xmldsig#"), this.getBigIntegerFromChildElement("P", "http://www.w3.org/2000/09/xmldsig#"), this.getBigIntegerFromChildElement("Q", "http://www.w3.org/2000/09/xmldsig#"), this.getBigIntegerFromChildElement("G", "http://www.w3.org/2000/09/xmldsig#"));
            final KeyFactory dsaFactory = KeyFactory.getInstance("DSA");
            return dsaFactory.generatePublic(pkspec);
        }
        catch (final NoSuchAlgorithmException | InvalidKeySpecException ex) {
            throw new XMLSecurityException(ex);
        }
    }
    
    @Override
    public String getBaseLocalName() {
        return "DSAKeyValue";
    }
}
