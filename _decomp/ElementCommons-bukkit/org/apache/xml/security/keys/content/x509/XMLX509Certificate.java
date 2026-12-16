// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.keys.content.x509;

import java.util.Arrays;
import java.security.PublicKey;
import java.io.InputStream;
import java.io.IOException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.io.ByteArrayInputStream;
import java.security.cert.CertificateEncodingException;
import java.security.cert.X509Certificate;
import org.w3c.dom.Document;
import org.apache.xml.security.exceptions.XMLSecurityException;
import org.w3c.dom.Element;
import org.apache.xml.security.utils.SignatureElementProxy;

public class XMLX509Certificate extends SignatureElementProxy implements XMLX509DataContent
{
    public static final String JCA_CERT_ID = "X.509";
    
    public XMLX509Certificate(final Element element, final String baseURI) throws XMLSecurityException {
        super(element, baseURI);
    }
    
    public XMLX509Certificate(final Document doc, final byte[] certificateBytes) {
        super(doc);
        this.addBase64Text(certificateBytes);
    }
    
    public XMLX509Certificate(final Document doc, final X509Certificate x509certificate) throws XMLSecurityException {
        super(doc);
        try {
            this.addBase64Text(x509certificate.getEncoded());
        }
        catch (final CertificateEncodingException ex) {
            throw new XMLSecurityException(ex);
        }
    }
    
    public byte[] getCertificateBytes() throws XMLSecurityException {
        return this.getBytesFromTextChild();
    }
    
    public X509Certificate getX509Certificate() throws XMLSecurityException {
        final byte[] certbytes = this.getCertificateBytes();
        try {
            final InputStream is = new ByteArrayInputStream(certbytes);
            Throwable t = null;
            try {
                final CertificateFactory certFact = CertificateFactory.getInstance("X.509");
                return (X509Certificate)certFact.generateCertificate(is);
            }
            catch (final Throwable t2) {
                t = t2;
                throw t2;
            }
            finally {
                if (t != null) {
                    try {
                        is.close();
                    }
                    catch (final Throwable exception) {
                        t.addSuppressed(exception);
                    }
                }
                else {
                    is.close();
                }
            }
        }
        catch (final CertificateException | IOException ex) {
            throw new XMLSecurityException(ex);
        }
    }
    
    public PublicKey getPublicKey() throws XMLSecurityException, IOException {
        final X509Certificate cert = this.getX509Certificate();
        if (cert != null) {
            return cert.getPublicKey();
        }
        return null;
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (!(obj instanceof XMLX509Certificate)) {
            return false;
        }
        final XMLX509Certificate other = (XMLX509Certificate)obj;
        try {
            return Arrays.equals(other.getCertificateBytes(), this.getCertificateBytes());
        }
        catch (final XMLSecurityException ex) {
            return false;
        }
    }
    
    @Override
    public int hashCode() {
        int result = 17;
        try {
            final byte[] bytes = this.getCertificateBytes();
            for (int i = 0; i < bytes.length; ++i) {
                result = 31 * result + bytes[i];
            }
        }
        catch (final XMLSecurityException e) {
            XMLX509Certificate.LOG.debug(e.getMessage(), (Throwable)e);
        }
        return result;
    }
    
    @Override
    public String getBaseLocalName() {
        return "X509Certificate";
    }
}
