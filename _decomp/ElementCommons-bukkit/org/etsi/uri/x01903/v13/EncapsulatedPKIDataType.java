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
import org.apache.xmlbeans.XmlID;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlBase64Binary;

public interface EncapsulatedPKIDataType extends XmlBase64Binary
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("encapsulatedpkidatatype4081type");
    
    String getId();
    
    XmlID xgetId();
    
    boolean isSetId();
    
    void setId(final String p0);
    
    void xsetId(final XmlID p0);
    
    void unsetId();
    
    String getEncoding();
    
    XmlAnyURI xgetEncoding();
    
    boolean isSetEncoding();
    
    void setEncoding(final String p0);
    
    void xsetEncoding(final XmlAnyURI p0);
    
    void unsetEncoding();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static EncapsulatedPKIDataType newInstance() {
            return (EncapsulatedPKIDataType)getTypeLoader().newInstance(EncapsulatedPKIDataType.type, null);
        }
        
        public static EncapsulatedPKIDataType newInstance(final XmlOptions options) {
            return (EncapsulatedPKIDataType)getTypeLoader().newInstance(EncapsulatedPKIDataType.type, options);
        }
        
        public static EncapsulatedPKIDataType parse(final String xmlAsString) throws XmlException {
            return (EncapsulatedPKIDataType)getTypeLoader().parse(xmlAsString, EncapsulatedPKIDataType.type, null);
        }
        
        public static EncapsulatedPKIDataType parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (EncapsulatedPKIDataType)getTypeLoader().parse(xmlAsString, EncapsulatedPKIDataType.type, options);
        }
        
        public static EncapsulatedPKIDataType parse(final File file) throws XmlException, IOException {
            return (EncapsulatedPKIDataType)getTypeLoader().parse(file, EncapsulatedPKIDataType.type, null);
        }
        
        public static EncapsulatedPKIDataType parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (EncapsulatedPKIDataType)getTypeLoader().parse(file, EncapsulatedPKIDataType.type, options);
        }
        
        public static EncapsulatedPKIDataType parse(final URL u) throws XmlException, IOException {
            return (EncapsulatedPKIDataType)getTypeLoader().parse(u, EncapsulatedPKIDataType.type, null);
        }
        
        public static EncapsulatedPKIDataType parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (EncapsulatedPKIDataType)getTypeLoader().parse(u, EncapsulatedPKIDataType.type, options);
        }
        
        public static EncapsulatedPKIDataType parse(final InputStream is) throws XmlException, IOException {
            return (EncapsulatedPKIDataType)getTypeLoader().parse(is, EncapsulatedPKIDataType.type, null);
        }
        
        public static EncapsulatedPKIDataType parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (EncapsulatedPKIDataType)getTypeLoader().parse(is, EncapsulatedPKIDataType.type, options);
        }
        
        public static EncapsulatedPKIDataType parse(final Reader r) throws XmlException, IOException {
            return (EncapsulatedPKIDataType)getTypeLoader().parse(r, EncapsulatedPKIDataType.type, null);
        }
        
        public static EncapsulatedPKIDataType parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (EncapsulatedPKIDataType)getTypeLoader().parse(r, EncapsulatedPKIDataType.type, options);
        }
        
        public static EncapsulatedPKIDataType parse(final XMLStreamReader sr) throws XmlException {
            return (EncapsulatedPKIDataType)getTypeLoader().parse(sr, EncapsulatedPKIDataType.type, null);
        }
        
        public static EncapsulatedPKIDataType parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (EncapsulatedPKIDataType)getTypeLoader().parse(sr, EncapsulatedPKIDataType.type, options);
        }
        
        public static EncapsulatedPKIDataType parse(final Node node) throws XmlException {
            return (EncapsulatedPKIDataType)getTypeLoader().parse(node, EncapsulatedPKIDataType.type, null);
        }
        
        public static EncapsulatedPKIDataType parse(final Node node, final XmlOptions options) throws XmlException {
            return (EncapsulatedPKIDataType)getTypeLoader().parse(node, EncapsulatedPKIDataType.type, options);
        }
        
        private Factory() {
        }
    }
}
