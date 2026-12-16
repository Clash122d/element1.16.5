// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.jcp.xml.dsig.internal.dom;

import org.w3c.dom.Document;
import javax.xml.crypto.dom.DOMCryptoContext;
import javax.xml.crypto.MarshalException;
import org.w3c.dom.Node;
import org.w3c.dom.Element;
import javax.security.auth.x500.X500Principal;
import java.math.BigInteger;
import javax.xml.crypto.dsig.keyinfo.X509IssuerSerial;

public final class DOMX509IssuerSerial extends DOMStructure implements X509IssuerSerial
{
    private final String issuerName;
    private final BigInteger serialNumber;
    
    public DOMX509IssuerSerial(final String issuerName, final BigInteger serialNumber) {
        if (issuerName == null) {
            throw new NullPointerException("issuerName cannot be null");
        }
        if (serialNumber == null) {
            throw new NullPointerException("serialNumber cannot be null");
        }
        new X500Principal(issuerName);
        this.issuerName = issuerName;
        this.serialNumber = serialNumber;
    }
    
    public DOMX509IssuerSerial(final Element isElem) throws MarshalException {
        final Element iNElem = DOMUtils.getFirstChildElement(isElem, "X509IssuerName", "http://www.w3.org/2000/09/xmldsig#");
        final Element sNElem = DOMUtils.getNextSiblingElement(iNElem, "X509SerialNumber", "http://www.w3.org/2000/09/xmldsig#");
        this.issuerName = iNElem.getFirstChild().getNodeValue();
        this.serialNumber = new BigInteger(sNElem.getFirstChild().getNodeValue());
    }
    
    @Override
    public String getIssuerName() {
        return this.issuerName;
    }
    
    @Override
    public BigInteger getSerialNumber() {
        return this.serialNumber;
    }
    
    @Override
    public void marshal(final Node parent, final String dsPrefix, final DOMCryptoContext context) throws MarshalException {
        final Document ownerDoc = DOMUtils.getOwnerDocument(parent);
        final Element isElem = DOMUtils.createElement(ownerDoc, "X509IssuerSerial", "http://www.w3.org/2000/09/xmldsig#", dsPrefix);
        final Element inElem = DOMUtils.createElement(ownerDoc, "X509IssuerName", "http://www.w3.org/2000/09/xmldsig#", dsPrefix);
        final Element snElem = DOMUtils.createElement(ownerDoc, "X509SerialNumber", "http://www.w3.org/2000/09/xmldsig#", dsPrefix);
        inElem.appendChild(ownerDoc.createTextNode(this.issuerName));
        snElem.appendChild(ownerDoc.createTextNode(this.serialNumber.toString()));
        isElem.appendChild(inElem);
        isElem.appendChild(snElem);
        parent.appendChild(isElem);
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof X509IssuerSerial)) {
            return false;
        }
        final X509IssuerSerial ois = (X509IssuerSerial)obj;
        return this.issuerName.equals(ois.getIssuerName()) && this.serialNumber.equals(ois.getSerialNumber());
    }
    
    @Override
    public int hashCode() {
        int result = 17;
        result = 31 * result + this.issuerName.hashCode();
        result = 31 * result + this.serialNumber.hashCode();
        return result;
    }
}
