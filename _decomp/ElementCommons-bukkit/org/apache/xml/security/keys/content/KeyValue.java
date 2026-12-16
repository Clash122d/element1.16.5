// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.keys.content;

import org.apache.xml.security.utils.XMLUtils;
import org.apache.xml.security.exceptions.XMLSecurityException;
import org.apache.xml.security.keys.content.keyvalues.ECKeyValue;
import java.security.interfaces.ECPublicKey;
import java.security.interfaces.RSAPublicKey;
import java.security.Key;
import java.security.interfaces.DSAPublicKey;
import java.security.PublicKey;
import org.w3c.dom.Node;
import org.w3c.dom.Element;
import org.apache.xml.security.keys.content.keyvalues.RSAKeyValue;
import org.apache.xml.security.utils.ElementProxy;
import org.apache.xml.security.keys.content.keyvalues.DSAKeyValue;
import org.w3c.dom.Document;
import org.apache.xml.security.utils.SignatureElementProxy;

public class KeyValue extends SignatureElementProxy implements KeyInfoContent
{
    public KeyValue(final Document doc, final DSAKeyValue dsaKeyValue) {
        super(doc);
        this.addReturnToSelf();
        this.appendSelf(dsaKeyValue);
        this.addReturnToSelf();
    }
    
    public KeyValue(final Document doc, final RSAKeyValue rsaKeyValue) {
        super(doc);
        this.addReturnToSelf();
        this.appendSelf(rsaKeyValue);
        this.addReturnToSelf();
    }
    
    public KeyValue(final Document doc, final Element unknownKeyValue) {
        super(doc);
        this.addReturnToSelf();
        this.appendSelf(unknownKeyValue);
        this.addReturnToSelf();
    }
    
    public KeyValue(final Document doc, final PublicKey pk) {
        super(doc);
        this.addReturnToSelf();
        if (pk instanceof DSAPublicKey) {
            final DSAKeyValue dsa = new DSAKeyValue(this.getDocument(), pk);
            this.appendSelf(dsa);
            this.addReturnToSelf();
        }
        else if (pk instanceof RSAPublicKey) {
            final RSAKeyValue rsa = new RSAKeyValue(this.getDocument(), pk);
            this.appendSelf(rsa);
            this.addReturnToSelf();
        }
        else {
            if (!(pk instanceof ECPublicKey)) {
                final String error = "The given PublicKey type " + pk + " is not supported. Only DSAPublicKey and RSAPublicKey and ECPublicKey types are currently supported";
                throw new IllegalArgumentException(error);
            }
            final ECKeyValue ec = new ECKeyValue(this.getDocument(), pk);
            this.appendSelf(ec);
            this.addReturnToSelf();
        }
    }
    
    public KeyValue(final Element element, final String baseURI) throws XMLSecurityException {
        super(element, baseURI);
    }
    
    public PublicKey getPublicKey() throws XMLSecurityException {
        final Element rsa = XMLUtils.selectDsNode(this.getFirstChild(), "RSAKeyValue", 0);
        if (rsa != null) {
            final RSAKeyValue kv = new RSAKeyValue(rsa, this.baseURI);
            return kv.getPublicKey();
        }
        final Element dsa = XMLUtils.selectDsNode(this.getFirstChild(), "DSAKeyValue", 0);
        if (dsa != null) {
            final DSAKeyValue kv2 = new DSAKeyValue(dsa, this.baseURI);
            return kv2.getPublicKey();
        }
        return null;
    }
    
    @Override
    public String getBaseLocalName() {
        return "KeyValue";
    }
}
