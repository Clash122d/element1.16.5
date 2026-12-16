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

public interface OCSPValuesType extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ocspvaluestypeb421type");
    
    List<EncapsulatedPKIDataType> getEncapsulatedOCSPValueList();
    
    EncapsulatedPKIDataType[] getEncapsulatedOCSPValueArray();
    
    EncapsulatedPKIDataType getEncapsulatedOCSPValueArray(final int p0);
    
    int sizeOfEncapsulatedOCSPValueArray();
    
    void setEncapsulatedOCSPValueArray(final EncapsulatedPKIDataType[] p0);
    
    void setEncapsulatedOCSPValueArray(final int p0, final EncapsulatedPKIDataType p1);
    
    EncapsulatedPKIDataType insertNewEncapsulatedOCSPValue(final int p0);
    
    EncapsulatedPKIDataType addNewEncapsulatedOCSPValue();
    
    void removeEncapsulatedOCSPValue(final int p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static OCSPValuesType newInstance() {
            return (OCSPValuesType)getTypeLoader().newInstance(OCSPValuesType.type, null);
        }
        
        public static OCSPValuesType newInstance(final XmlOptions options) {
            return (OCSPValuesType)getTypeLoader().newInstance(OCSPValuesType.type, options);
        }
        
        public static OCSPValuesType parse(final String xmlAsString) throws XmlException {
            return (OCSPValuesType)getTypeLoader().parse(xmlAsString, OCSPValuesType.type, null);
        }
        
        public static OCSPValuesType parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (OCSPValuesType)getTypeLoader().parse(xmlAsString, OCSPValuesType.type, options);
        }
        
        public static OCSPValuesType parse(final File file) throws XmlException, IOException {
            return (OCSPValuesType)getTypeLoader().parse(file, OCSPValuesType.type, null);
        }
        
        public static OCSPValuesType parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (OCSPValuesType)getTypeLoader().parse(file, OCSPValuesType.type, options);
        }
        
        public static OCSPValuesType parse(final URL u) throws XmlException, IOException {
            return (OCSPValuesType)getTypeLoader().parse(u, OCSPValuesType.type, null);
        }
        
        public static OCSPValuesType parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (OCSPValuesType)getTypeLoader().parse(u, OCSPValuesType.type, options);
        }
        
        public static OCSPValuesType parse(final InputStream is) throws XmlException, IOException {
            return (OCSPValuesType)getTypeLoader().parse(is, OCSPValuesType.type, null);
        }
        
        public static OCSPValuesType parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (OCSPValuesType)getTypeLoader().parse(is, OCSPValuesType.type, options);
        }
        
        public static OCSPValuesType parse(final Reader r) throws XmlException, IOException {
            return (OCSPValuesType)getTypeLoader().parse(r, OCSPValuesType.type, null);
        }
        
        public static OCSPValuesType parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (OCSPValuesType)getTypeLoader().parse(r, OCSPValuesType.type, options);
        }
        
        public static OCSPValuesType parse(final XMLStreamReader sr) throws XmlException {
            return (OCSPValuesType)getTypeLoader().parse(sr, OCSPValuesType.type, null);
        }
        
        public static OCSPValuesType parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (OCSPValuesType)getTypeLoader().parse(sr, OCSPValuesType.type, options);
        }
        
        public static OCSPValuesType parse(final Node node) throws XmlException {
            return (OCSPValuesType)getTypeLoader().parse(node, OCSPValuesType.type, null);
        }
        
        public static OCSPValuesType parse(final Node node, final XmlOptions options) throws XmlException {
            return (OCSPValuesType)getTypeLoader().parse(node, OCSPValuesType.type, options);
        }
        
        private Factory() {
        }
    }
}
