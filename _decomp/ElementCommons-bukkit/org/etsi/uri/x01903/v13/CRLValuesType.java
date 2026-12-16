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

public interface CRLValuesType extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("crlvaluestype0ebbtype");
    
    List<EncapsulatedPKIDataType> getEncapsulatedCRLValueList();
    
    EncapsulatedPKIDataType[] getEncapsulatedCRLValueArray();
    
    EncapsulatedPKIDataType getEncapsulatedCRLValueArray(final int p0);
    
    int sizeOfEncapsulatedCRLValueArray();
    
    void setEncapsulatedCRLValueArray(final EncapsulatedPKIDataType[] p0);
    
    void setEncapsulatedCRLValueArray(final int p0, final EncapsulatedPKIDataType p1);
    
    EncapsulatedPKIDataType insertNewEncapsulatedCRLValue(final int p0);
    
    EncapsulatedPKIDataType addNewEncapsulatedCRLValue();
    
    void removeEncapsulatedCRLValue(final int p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CRLValuesType newInstance() {
            return (CRLValuesType)getTypeLoader().newInstance(CRLValuesType.type, null);
        }
        
        public static CRLValuesType newInstance(final XmlOptions options) {
            return (CRLValuesType)getTypeLoader().newInstance(CRLValuesType.type, options);
        }
        
        public static CRLValuesType parse(final String xmlAsString) throws XmlException {
            return (CRLValuesType)getTypeLoader().parse(xmlAsString, CRLValuesType.type, null);
        }
        
        public static CRLValuesType parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CRLValuesType)getTypeLoader().parse(xmlAsString, CRLValuesType.type, options);
        }
        
        public static CRLValuesType parse(final File file) throws XmlException, IOException {
            return (CRLValuesType)getTypeLoader().parse(file, CRLValuesType.type, null);
        }
        
        public static CRLValuesType parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CRLValuesType)getTypeLoader().parse(file, CRLValuesType.type, options);
        }
        
        public static CRLValuesType parse(final URL u) throws XmlException, IOException {
            return (CRLValuesType)getTypeLoader().parse(u, CRLValuesType.type, null);
        }
        
        public static CRLValuesType parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CRLValuesType)getTypeLoader().parse(u, CRLValuesType.type, options);
        }
        
        public static CRLValuesType parse(final InputStream is) throws XmlException, IOException {
            return (CRLValuesType)getTypeLoader().parse(is, CRLValuesType.type, null);
        }
        
        public static CRLValuesType parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CRLValuesType)getTypeLoader().parse(is, CRLValuesType.type, options);
        }
        
        public static CRLValuesType parse(final Reader r) throws XmlException, IOException {
            return (CRLValuesType)getTypeLoader().parse(r, CRLValuesType.type, null);
        }
        
        public static CRLValuesType parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CRLValuesType)getTypeLoader().parse(r, CRLValuesType.type, options);
        }
        
        public static CRLValuesType parse(final XMLStreamReader sr) throws XmlException {
            return (CRLValuesType)getTypeLoader().parse(sr, CRLValuesType.type, null);
        }
        
        public static CRLValuesType parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CRLValuesType)getTypeLoader().parse(sr, CRLValuesType.type, options);
        }
        
        public static CRLValuesType parse(final Node node) throws XmlException {
            return (CRLValuesType)getTypeLoader().parse(node, CRLValuesType.type, null);
        }
        
        public static CRLValuesType parse(final Node node, final XmlOptions options) throws XmlException {
            return (CRLValuesType)getTypeLoader().parse(node, CRLValuesType.type, options);
        }
        
        private Factory() {
        }
    }
}
