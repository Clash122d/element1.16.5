// 
// Decompiled by Procyon v0.6.0
// 

package org.etsi.uri.x01903.v13;

import org.w3c.dom.Node;
import javax.xml.stream.XMLStreamReader;
import java.io.Reader;
import java.io.InputStream;
import java.net.URL;
import java.io.IOException;
import java.io.File;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlOptions;
import org.apache.poi.schemas.ooxml.system.ooxml.TypeSystemHolder;
import org.apache.xmlbeans.XmlAnyURI;
import org.w3.x2000.x09.xmldsig.X509IssuerSerialType;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CertIDType extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("certidtypee64dtype");
    
    DigestAlgAndValueType getCertDigest();
    
    void setCertDigest(final DigestAlgAndValueType p0);
    
    DigestAlgAndValueType addNewCertDigest();
    
    X509IssuerSerialType getIssuerSerial();
    
    void setIssuerSerial(final X509IssuerSerialType p0);
    
    X509IssuerSerialType addNewIssuerSerial();
    
    String getURI();
    
    XmlAnyURI xgetURI();
    
    boolean isSetURI();
    
    void setURI(final String p0);
    
    void xsetURI(final XmlAnyURI p0);
    
    void unsetURI();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CertIDType newInstance() {
            return (CertIDType)getTypeLoader().newInstance(CertIDType.type, null);
        }
        
        public static CertIDType newInstance(final XmlOptions options) {
            return (CertIDType)getTypeLoader().newInstance(CertIDType.type, options);
        }
        
        public static CertIDType parse(final String xmlAsString) throws XmlException {
            return (CertIDType)getTypeLoader().parse(xmlAsString, CertIDType.type, null);
        }
        
        public static CertIDType parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CertIDType)getTypeLoader().parse(xmlAsString, CertIDType.type, options);
        }
        
        public static CertIDType parse(final File file) throws XmlException, IOException {
            return (CertIDType)getTypeLoader().parse(file, CertIDType.type, null);
        }
        
        public static CertIDType parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CertIDType)getTypeLoader().parse(file, CertIDType.type, options);
        }
        
        public static CertIDType parse(final URL u) throws XmlException, IOException {
            return (CertIDType)getTypeLoader().parse(u, CertIDType.type, null);
        }
        
        public static CertIDType parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CertIDType)getTypeLoader().parse(u, CertIDType.type, options);
        }
        
        public static CertIDType parse(final InputStream is) throws XmlException, IOException {
            return (CertIDType)getTypeLoader().parse(is, CertIDType.type, null);
        }
        
        public static CertIDType parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CertIDType)getTypeLoader().parse(is, CertIDType.type, options);
        }
        
        public static CertIDType parse(final Reader r) throws XmlException, IOException {
            return (CertIDType)getTypeLoader().parse(r, CertIDType.type, null);
        }
        
        public static CertIDType parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CertIDType)getTypeLoader().parse(r, CertIDType.type, options);
        }
        
        public static CertIDType parse(final XMLStreamReader sr) throws XmlException {
            return (CertIDType)getTypeLoader().parse(sr, CertIDType.type, null);
        }
        
        public static CertIDType parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CertIDType)getTypeLoader().parse(sr, CertIDType.type, options);
        }
        
        public static CertIDType parse(final Node node) throws XmlException {
            return (CertIDType)getTypeLoader().parse(node, CertIDType.type, null);
        }
        
        public static CertIDType parse(final Node node, final XmlOptions options) throws XmlException {
            return (CertIDType)getTypeLoader().parse(node, CertIDType.type, options);
        }
        
        private Factory() {
        }
    }
}
