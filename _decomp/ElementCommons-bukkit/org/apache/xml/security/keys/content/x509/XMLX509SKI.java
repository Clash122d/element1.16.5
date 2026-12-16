// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.keys.content.x509;

import org.slf4j.LoggerFactory;
import java.util.Arrays;
import org.apache.xml.security.utils.XMLUtils;
import org.w3c.dom.Element;
import org.apache.xml.security.exceptions.XMLSecurityException;
import java.security.cert.X509Certificate;
import org.w3c.dom.Document;
import org.slf4j.Logger;
import org.apache.xml.security.utils.SignatureElementProxy;

public class XMLX509SKI extends SignatureElementProxy implements XMLX509DataContent
{
    private static final Logger LOG;
    public static final String SKI_OID = "2.5.29.14";
    
    public XMLX509SKI(final Document doc, final byte[] skiBytes) {
        super(doc);
        this.addBase64Text(skiBytes);
    }
    
    public XMLX509SKI(final Document doc, final X509Certificate x509certificate) throws XMLSecurityException {
        super(doc);
        this.addBase64Text(getSKIBytesFromCert(x509certificate));
    }
    
    public XMLX509SKI(final Element element, final String baseURI) throws XMLSecurityException {
        super(element, baseURI);
    }
    
    public byte[] getSKIBytes() throws XMLSecurityException {
        return this.getBytesFromTextChild();
    }
    
    public static byte[] getSKIBytesFromCert(final X509Certificate cert) throws XMLSecurityException {
        if (cert.getVersion() < 3) {
            final Object[] exArgs = { cert.getVersion() };
            throw new XMLSecurityException("certificate.noSki.lowVersion", exArgs);
        }
        final byte[] extensionValue = cert.getExtensionValue("2.5.29.14");
        if (extensionValue == null) {
            throw new XMLSecurityException("certificate.noSki.null");
        }
        final byte[] skidValue = new byte[extensionValue.length - 4];
        System.arraycopy(extensionValue, 4, skidValue, 0, skidValue.length);
        if (XMLX509SKI.LOG.isDebugEnabled()) {
            XMLX509SKI.LOG.debug("Base64 of SKI is " + XMLUtils.encodeToString(skidValue));
        }
        return skidValue;
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (!(obj instanceof XMLX509SKI)) {
            return false;
        }
        final XMLX509SKI other = (XMLX509SKI)obj;
        try {
            return Arrays.equals(other.getSKIBytes(), this.getSKIBytes());
        }
        catch (final XMLSecurityException ex) {
            return false;
        }
    }
    
    @Override
    public int hashCode() {
        int result = 17;
        try {
            final byte[] bytes = this.getSKIBytes();
            for (int i = 0; i < bytes.length; ++i) {
                result = 31 * result + bytes[i];
            }
        }
        catch (final XMLSecurityException e) {
            XMLX509SKI.LOG.debug(e.getMessage(), (Throwable)e);
        }
        return result;
    }
    
    @Override
    public String getBaseLocalName() {
        return "X509SKI";
    }
    
    static {
        LOG = LoggerFactory.getLogger((Class)XMLX509SKI.class);
    }
}
