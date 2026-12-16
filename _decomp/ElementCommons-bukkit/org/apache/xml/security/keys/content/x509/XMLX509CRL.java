// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.keys.content.x509;

import org.w3c.dom.Document;
import org.apache.xml.security.exceptions.XMLSecurityException;
import org.w3c.dom.Element;
import org.apache.xml.security.utils.SignatureElementProxy;

public class XMLX509CRL extends SignatureElementProxy implements XMLX509DataContent
{
    public XMLX509CRL(final Element element, final String baseURI) throws XMLSecurityException {
        super(element, baseURI);
    }
    
    public XMLX509CRL(final Document doc, final byte[] crlBytes) {
        super(doc);
        this.addBase64Text(crlBytes);
    }
    
    public byte[] getCRLBytes() throws XMLSecurityException {
        return this.getBytesFromTextChild();
    }
    
    @Override
    public String getBaseLocalName() {
        return "X509CRL";
    }
}
