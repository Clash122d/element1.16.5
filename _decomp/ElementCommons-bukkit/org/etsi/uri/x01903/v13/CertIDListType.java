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
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CertIDListType extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("certidlisttype488btype");
    
    List<CertIDType> getCertList();
    
    CertIDType[] getCertArray();
    
    CertIDType getCertArray(final int p0);
    
    int sizeOfCertArray();
    
    void setCertArray(final CertIDType[] p0);
    
    void setCertArray(final int p0, final CertIDType p1);
    
    CertIDType insertNewCert(final int p0);
    
    CertIDType addNewCert();
    
    void removeCert(final int p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CertIDListType newInstance() {
            return (CertIDListType)getTypeLoader().newInstance(CertIDListType.type, null);
        }
        
        public static CertIDListType newInstance(final XmlOptions options) {
            return (CertIDListType)getTypeLoader().newInstance(CertIDListType.type, options);
        }
        
        public static CertIDListType parse(final String xmlAsString) throws XmlException {
            return (CertIDListType)getTypeLoader().parse(xmlAsString, CertIDListType.type, null);
        }
        
        public static CertIDListType parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CertIDListType)getTypeLoader().parse(xmlAsString, CertIDListType.type, options);
        }
        
        public static CertIDListType parse(final File file) throws XmlException, IOException {
            return (CertIDListType)getTypeLoader().parse(file, CertIDListType.type, null);
        }
        
        public static CertIDListType parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CertIDListType)getTypeLoader().parse(file, CertIDListType.type, options);
        }
        
        public static CertIDListType parse(final URL u) throws XmlException, IOException {
            return (CertIDListType)getTypeLoader().parse(u, CertIDListType.type, null);
        }
        
        public static CertIDListType parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CertIDListType)getTypeLoader().parse(u, CertIDListType.type, options);
        }
        
        public static CertIDListType parse(final InputStream is) throws XmlException, IOException {
            return (CertIDListType)getTypeLoader().parse(is, CertIDListType.type, null);
        }
        
        public static CertIDListType parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CertIDListType)getTypeLoader().parse(is, CertIDListType.type, options);
        }
        
        public static CertIDListType parse(final Reader r) throws XmlException, IOException {
            return (CertIDListType)getTypeLoader().parse(r, CertIDListType.type, null);
        }
        
        public static CertIDListType parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CertIDListType)getTypeLoader().parse(r, CertIDListType.type, options);
        }
        
        public static CertIDListType parse(final XMLStreamReader sr) throws XmlException {
            return (CertIDListType)getTypeLoader().parse(sr, CertIDListType.type, null);
        }
        
        public static CertIDListType parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CertIDListType)getTypeLoader().parse(sr, CertIDListType.type, options);
        }
        
        public static CertIDListType parse(final Node node) throws XmlException {
            return (CertIDListType)getTypeLoader().parse(node, CertIDListType.type, null);
        }
        
        public static CertIDListType parse(final Node node, final XmlOptions options) throws XmlException {
            return (CertIDListType)getTypeLoader().parse(node, CertIDListType.type, options);
        }
        
        private Factory() {
        }
    }
}
