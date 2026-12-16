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

public interface UnsignedPropertiesType extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("unsignedpropertiestype49d6type");
    
    UnsignedSignaturePropertiesType getUnsignedSignatureProperties();
    
    boolean isSetUnsignedSignatureProperties();
    
    void setUnsignedSignatureProperties(final UnsignedSignaturePropertiesType p0);
    
    UnsignedSignaturePropertiesType addNewUnsignedSignatureProperties();
    
    void unsetUnsignedSignatureProperties();
    
    UnsignedDataObjectPropertiesType getUnsignedDataObjectProperties();
    
    boolean isSetUnsignedDataObjectProperties();
    
    void setUnsignedDataObjectProperties(final UnsignedDataObjectPropertiesType p0);
    
    UnsignedDataObjectPropertiesType addNewUnsignedDataObjectProperties();
    
    void unsetUnsignedDataObjectProperties();
    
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
        
        public static UnsignedPropertiesType newInstance() {
            return (UnsignedPropertiesType)getTypeLoader().newInstance(UnsignedPropertiesType.type, null);
        }
        
        public static UnsignedPropertiesType newInstance(final XmlOptions options) {
            return (UnsignedPropertiesType)getTypeLoader().newInstance(UnsignedPropertiesType.type, options);
        }
        
        public static UnsignedPropertiesType parse(final String xmlAsString) throws XmlException {
            return (UnsignedPropertiesType)getTypeLoader().parse(xmlAsString, UnsignedPropertiesType.type, null);
        }
        
        public static UnsignedPropertiesType parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (UnsignedPropertiesType)getTypeLoader().parse(xmlAsString, UnsignedPropertiesType.type, options);
        }
        
        public static UnsignedPropertiesType parse(final File file) throws XmlException, IOException {
            return (UnsignedPropertiesType)getTypeLoader().parse(file, UnsignedPropertiesType.type, null);
        }
        
        public static UnsignedPropertiesType parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (UnsignedPropertiesType)getTypeLoader().parse(file, UnsignedPropertiesType.type, options);
        }
        
        public static UnsignedPropertiesType parse(final URL u) throws XmlException, IOException {
            return (UnsignedPropertiesType)getTypeLoader().parse(u, UnsignedPropertiesType.type, null);
        }
        
        public static UnsignedPropertiesType parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (UnsignedPropertiesType)getTypeLoader().parse(u, UnsignedPropertiesType.type, options);
        }
        
        public static UnsignedPropertiesType parse(final InputStream is) throws XmlException, IOException {
            return (UnsignedPropertiesType)getTypeLoader().parse(is, UnsignedPropertiesType.type, null);
        }
        
        public static UnsignedPropertiesType parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (UnsignedPropertiesType)getTypeLoader().parse(is, UnsignedPropertiesType.type, options);
        }
        
        public static UnsignedPropertiesType parse(final Reader r) throws XmlException, IOException {
            return (UnsignedPropertiesType)getTypeLoader().parse(r, UnsignedPropertiesType.type, null);
        }
        
        public static UnsignedPropertiesType parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (UnsignedPropertiesType)getTypeLoader().parse(r, UnsignedPropertiesType.type, options);
        }
        
        public static UnsignedPropertiesType parse(final XMLStreamReader sr) throws XmlException {
            return (UnsignedPropertiesType)getTypeLoader().parse(sr, UnsignedPropertiesType.type, null);
        }
        
        public static UnsignedPropertiesType parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (UnsignedPropertiesType)getTypeLoader().parse(sr, UnsignedPropertiesType.type, options);
        }
        
        public static UnsignedPropertiesType parse(final Node node) throws XmlException {
            return (UnsignedPropertiesType)getTypeLoader().parse(node, UnsignedPropertiesType.type, null);
        }
        
        public static UnsignedPropertiesType parse(final Node node, final XmlOptions options) throws XmlException {
            return (UnsignedPropertiesType)getTypeLoader().parse(node, UnsignedPropertiesType.type, options);
        }
        
        private Factory() {
        }
    }
}
