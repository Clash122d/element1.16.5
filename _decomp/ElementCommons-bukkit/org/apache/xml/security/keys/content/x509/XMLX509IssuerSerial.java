// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.keys.content.x509;

import org.slf4j.LoggerFactory;
import org.apache.xml.security.utils.RFC2253Parser;
import java.security.cert.X509Certificate;
import java.math.BigInteger;
import org.w3c.dom.Document;
import org.apache.xml.security.exceptions.XMLSecurityException;
import org.w3c.dom.Element;
import org.slf4j.Logger;
import org.apache.xml.security.utils.SignatureElementProxy;

public class XMLX509IssuerSerial extends SignatureElementProxy implements XMLX509DataContent
{
    private static final Logger LOG;
    
    public XMLX509IssuerSerial(final Element element, final String baseURI) throws XMLSecurityException {
        super(element, baseURI);
    }
    
    public XMLX509IssuerSerial(final Document doc, final String x509IssuerName, final BigInteger x509SerialNumber) {
        super(doc);
        this.addReturnToSelf();
        this.addTextElement(x509IssuerName, "X509IssuerName");
        this.addTextElement(x509SerialNumber.toString(), "X509SerialNumber");
    }
    
    public XMLX509IssuerSerial(final Document doc, final String x509IssuerName, final String x509SerialNumber) {
        this(doc, x509IssuerName, new BigInteger(x509SerialNumber));
    }
    
    public XMLX509IssuerSerial(final Document doc, final String x509IssuerName, final int x509SerialNumber) {
        this(doc, x509IssuerName, new BigInteger(Integer.toString(x509SerialNumber)));
    }
    
    public XMLX509IssuerSerial(final Document doc, final X509Certificate x509certificate) {
        this(doc, x509certificate.getIssuerX500Principal().getName(), x509certificate.getSerialNumber());
    }
    
    public BigInteger getSerialNumber() {
        final String text = this.getTextFromChildElement("X509SerialNumber", "http://www.w3.org/2000/09/xmldsig#");
        XMLX509IssuerSerial.LOG.debug("X509SerialNumber text: {}", (Object)text);
        return new BigInteger(text);
    }
    
    public int getSerialNumberInteger() {
        return this.getSerialNumber().intValue();
    }
    
    public String getIssuerName() {
        return RFC2253Parser.normalize(this.getTextFromChildElement("X509IssuerName", "http://www.w3.org/2000/09/xmldsig#"));
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (!(obj instanceof XMLX509IssuerSerial)) {
            return false;
        }
        final XMLX509IssuerSerial other = (XMLX509IssuerSerial)obj;
        return this.getSerialNumber().equals(other.getSerialNumber()) && this.getIssuerName().equals(other.getIssuerName());
    }
    
    @Override
    public int hashCode() {
        int result = 17;
        result = 31 * result + this.getSerialNumber().hashCode();
        result = 31 * result + this.getIssuerName().hashCode();
        return result;
    }
    
    @Override
    public String getBaseLocalName() {
        return "X509IssuerSerial";
    }
    
    static {
        LOG = LoggerFactory.getLogger((Class)XMLX509IssuerSerial.class);
    }
}
