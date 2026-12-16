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
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CertificateValuesType extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("certificatevaluestype5c75type");
    
    List<EncapsulatedPKIDataType> getEncapsulatedX509CertificateList();
    
    EncapsulatedPKIDataType[] getEncapsulatedX509CertificateArray();
    
    EncapsulatedPKIDataType getEncapsulatedX509CertificateArray(final int p0);
    
    int sizeOfEncapsulatedX509CertificateArray();
    
    void setEncapsulatedX509CertificateArray(final EncapsulatedPKIDataType[] p0);
    
    void setEncapsulatedX509CertificateArray(final int p0, final EncapsulatedPKIDataType p1);
    
    EncapsulatedPKIDataType insertNewEncapsulatedX509Certificate(final int p0);
    
    EncapsulatedPKIDataType addNewEncapsulatedX509Certificate();
    
    void removeEncapsulatedX509Certificate(final int p0);
    
    List<AnyType> getOtherCertificateList();
    
    AnyType[] getOtherCertificateArray();
    
    AnyType getOtherCertificateArray(final int p0);
    
    int sizeOfOtherCertificateArray();
    
    void setOtherCertificateArray(final AnyType[] p0);
    
    void setOtherCertificateArray(final int p0, final AnyType p1);
    
    AnyType insertNewOtherCertificate(final int p0);
    
    AnyType addNewOtherCertificate();
    
    void removeOtherCertificate(final int p0);
    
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
        
        public static CertificateValuesType newInstance() {
            return (CertificateValuesType)getTypeLoader().newInstance(CertificateValuesType.type, null);
        }
        
        public static CertificateValuesType newInstance(final XmlOptions options) {
            return (CertificateValuesType)getTypeLoader().newInstance(CertificateValuesType.type, options);
        }
        
        public static CertificateValuesType parse(final String xmlAsString) throws XmlException {
            return (CertificateValuesType)getTypeLoader().parse(xmlAsString, CertificateValuesType.type, null);
        }
        
        public static CertificateValuesType parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CertificateValuesType)getTypeLoader().parse(xmlAsString, CertificateValuesType.type, options);
        }
        
        public static CertificateValuesType parse(final File file) throws XmlException, IOException {
            return (CertificateValuesType)getTypeLoader().parse(file, CertificateValuesType.type, null);
        }
        
        public static CertificateValuesType parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CertificateValuesType)getTypeLoader().parse(file, CertificateValuesType.type, options);
        }
        
        public static CertificateValuesType parse(final URL u) throws XmlException, IOException {
            return (CertificateValuesType)getTypeLoader().parse(u, CertificateValuesType.type, null);
        }
        
        public static CertificateValuesType parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CertificateValuesType)getTypeLoader().parse(u, CertificateValuesType.type, options);
        }
        
        public static CertificateValuesType parse(final InputStream is) throws XmlException, IOException {
            return (CertificateValuesType)getTypeLoader().parse(is, CertificateValuesType.type, null);
        }
        
        public static CertificateValuesType parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CertificateValuesType)getTypeLoader().parse(is, CertificateValuesType.type, options);
        }
        
        public static CertificateValuesType parse(final Reader r) throws XmlException, IOException {
            return (CertificateValuesType)getTypeLoader().parse(r, CertificateValuesType.type, null);
        }
        
        public static CertificateValuesType parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CertificateValuesType)getTypeLoader().parse(r, CertificateValuesType.type, options);
        }
        
        public static CertificateValuesType parse(final XMLStreamReader sr) throws XmlException {
            return (CertificateValuesType)getTypeLoader().parse(sr, CertificateValuesType.type, null);
        }
        
        public static CertificateValuesType parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CertificateValuesType)getTypeLoader().parse(sr, CertificateValuesType.type, options);
        }
        
        public static CertificateValuesType parse(final Node node) throws XmlException {
            return (CertificateValuesType)getTypeLoader().parse(node, CertificateValuesType.type, null);
        }
        
        public static CertificateValuesType parse(final Node node, final XmlOptions options) throws XmlException {
            return (CertificateValuesType)getTypeLoader().parse(node, CertificateValuesType.type, options);
        }
        
        private Factory() {
        }
    }
}
