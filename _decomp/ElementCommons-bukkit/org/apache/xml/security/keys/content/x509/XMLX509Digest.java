// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.keys.content.x509;

import java.security.MessageDigest;
import org.apache.xml.security.algorithms.JCEMapper;
import org.w3c.dom.Attr;
import java.security.cert.X509Certificate;
import org.w3c.dom.Document;
import org.apache.xml.security.exceptions.XMLSecurityException;
import org.w3c.dom.Element;
import org.apache.xml.security.utils.Signature11ElementProxy;

public class XMLX509Digest extends Signature11ElementProxy implements XMLX509DataContent
{
    public XMLX509Digest(final Element element, final String baseURI) throws XMLSecurityException {
        super(element, baseURI);
    }
    
    public XMLX509Digest(final Document doc, final byte[] digestBytes, final String algorithmURI) {
        super(doc);
        this.addBase64Text(digestBytes);
        this.setLocalAttribute("Algorithm", algorithmURI);
    }
    
    public XMLX509Digest(final Document doc, final X509Certificate x509certificate, final String algorithmURI) throws XMLSecurityException {
        super(doc);
        this.addBase64Text(getDigestBytesFromCert(x509certificate, algorithmURI));
        this.setLocalAttribute("Algorithm", algorithmURI);
    }
    
    public Attr getAlgorithmAttr() {
        return this.getElement().getAttributeNodeNS(null, "Algorithm");
    }
    
    public String getAlgorithm() {
        return this.getAlgorithmAttr().getNodeValue();
    }
    
    public byte[] getDigestBytes() throws XMLSecurityException {
        return this.getBytesFromTextChild();
    }
    
    public static byte[] getDigestBytesFromCert(final X509Certificate cert, final String algorithmURI) throws XMLSecurityException {
        final String jcaDigestAlgorithm = JCEMapper.translateURItoJCEID(algorithmURI);
        if (jcaDigestAlgorithm == null) {
            final Object[] exArgs = { algorithmURI };
            throw new XMLSecurityException("XMLX509Digest.UnknownDigestAlgorithm", exArgs);
        }
        try {
            final MessageDigest md = MessageDigest.getInstance(jcaDigestAlgorithm);
            return md.digest(cert.getEncoded());
        }
        catch (final Exception e) {
            final Object[] exArgs2 = { jcaDigestAlgorithm };
            throw new XMLSecurityException("XMLX509Digest.FailedDigest", exArgs2);
        }
    }
    
    @Override
    public String getBaseLocalName() {
        return "X509Digest";
    }
}
