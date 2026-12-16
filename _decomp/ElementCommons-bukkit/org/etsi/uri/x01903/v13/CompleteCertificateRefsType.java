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
import org.apache.xmlbeans.XmlID;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CompleteCertificateRefsType extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("completecertificaterefstype07datype");
    
    CertIDListType getCertRefs();
    
    void setCertRefs(final CertIDListType p0);
    
    CertIDListType addNewCertRefs();
    
    String getId();
    
    XmlID xgetId();
    
    boolean isSetId();
    
    void setId(final String p0);
    
    void xsetId(final XmlID p0);
    
    void unsetId();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CompleteCertificateRefsType newInstance() {
            return (CompleteCertificateRefsType)getTypeLoader().newInstance(CompleteCertificateRefsType.type, null);
        }
        
        public static CompleteCertificateRefsType newInstance(final XmlOptions options) {
            return (CompleteCertificateRefsType)getTypeLoader().newInstance(CompleteCertificateRefsType.type, options);
        }
        
        public static CompleteCertificateRefsType parse(final String xmlAsString) throws XmlException {
            return (CompleteCertificateRefsType)getTypeLoader().parse(xmlAsString, CompleteCertificateRefsType.type, null);
        }
        
        public static CompleteCertificateRefsType parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CompleteCertificateRefsType)getTypeLoader().parse(xmlAsString, CompleteCertificateRefsType.type, options);
        }
        
        public static CompleteCertificateRefsType parse(final File file) throws XmlException, IOException {
            return (CompleteCertificateRefsType)getTypeLoader().parse(file, CompleteCertificateRefsType.type, null);
        }
        
        public static CompleteCertificateRefsType parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CompleteCertificateRefsType)getTypeLoader().parse(file, CompleteCertificateRefsType.type, options);
        }
        
        public static CompleteCertificateRefsType parse(final URL u) throws XmlException, IOException {
            return (CompleteCertificateRefsType)getTypeLoader().parse(u, CompleteCertificateRefsType.type, null);
        }
        
        public static CompleteCertificateRefsType parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CompleteCertificateRefsType)getTypeLoader().parse(u, CompleteCertificateRefsType.type, options);
        }
        
        public static CompleteCertificateRefsType parse(final InputStream is) throws XmlException, IOException {
            return (CompleteCertificateRefsType)getTypeLoader().parse(is, CompleteCertificateRefsType.type, null);
        }
        
        public static CompleteCertificateRefsType parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CompleteCertificateRefsType)getTypeLoader().parse(is, CompleteCertificateRefsType.type, options);
        }
        
        public static CompleteCertificateRefsType parse(final Reader r) throws XmlException, IOException {
            return (CompleteCertificateRefsType)getTypeLoader().parse(r, CompleteCertificateRefsType.type, null);
        }
        
        public static CompleteCertificateRefsType parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CompleteCertificateRefsType)getTypeLoader().parse(r, CompleteCertificateRefsType.type, options);
        }
        
        public static CompleteCertificateRefsType parse(final XMLStreamReader sr) throws XmlException {
            return (CompleteCertificateRefsType)getTypeLoader().parse(sr, CompleteCertificateRefsType.type, null);
        }
        
        public static CompleteCertificateRefsType parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CompleteCertificateRefsType)getTypeLoader().parse(sr, CompleteCertificateRefsType.type, options);
        }
        
        public static CompleteCertificateRefsType parse(final Node node) throws XmlException {
            return (CompleteCertificateRefsType)getTypeLoader().parse(node, CompleteCertificateRefsType.type, null);
        }
        
        public static CompleteCertificateRefsType parse(final Node node, final XmlOptions options) throws XmlException {
            return (CompleteCertificateRefsType)getTypeLoader().parse(node, CompleteCertificateRefsType.type, options);
        }
        
        private Factory() {
        }
    }
}
