// 
// Decompiled by Procyon v0.6.0
// 

package org.w3.x2000.x09.xmldsig;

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
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.XmlID;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface ObjectType extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("objecttypec966type");
    
    String getId();
    
    XmlID xgetId();
    
    boolean isSetId();
    
    void setId(final String p0);
    
    void xsetId(final XmlID p0);
    
    void unsetId();
    
    String getMimeType();
    
    XmlString xgetMimeType();
    
    boolean isSetMimeType();
    
    void setMimeType(final String p0);
    
    void xsetMimeType(final XmlString p0);
    
    void unsetMimeType();
    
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
        
        public static ObjectType newInstance() {
            return (ObjectType)getTypeLoader().newInstance(ObjectType.type, null);
        }
        
        public static ObjectType newInstance(final XmlOptions options) {
            return (ObjectType)getTypeLoader().newInstance(ObjectType.type, options);
        }
        
        public static ObjectType parse(final String xmlAsString) throws XmlException {
            return (ObjectType)getTypeLoader().parse(xmlAsString, ObjectType.type, null);
        }
        
        public static ObjectType parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (ObjectType)getTypeLoader().parse(xmlAsString, ObjectType.type, options);
        }
        
        public static ObjectType parse(final File file) throws XmlException, IOException {
            return (ObjectType)getTypeLoader().parse(file, ObjectType.type, null);
        }
        
        public static ObjectType parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (ObjectType)getTypeLoader().parse(file, ObjectType.type, options);
        }
        
        public static ObjectType parse(final URL u) throws XmlException, IOException {
            return (ObjectType)getTypeLoader().parse(u, ObjectType.type, null);
        }
        
        public static ObjectType parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (ObjectType)getTypeLoader().parse(u, ObjectType.type, options);
        }
        
        public static ObjectType parse(final InputStream is) throws XmlException, IOException {
            return (ObjectType)getTypeLoader().parse(is, ObjectType.type, null);
        }
        
        public static ObjectType parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (ObjectType)getTypeLoader().parse(is, ObjectType.type, options);
        }
        
        public static ObjectType parse(final Reader r) throws XmlException, IOException {
            return (ObjectType)getTypeLoader().parse(r, ObjectType.type, null);
        }
        
        public static ObjectType parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (ObjectType)getTypeLoader().parse(r, ObjectType.type, options);
        }
        
        public static ObjectType parse(final XMLStreamReader sr) throws XmlException {
            return (ObjectType)getTypeLoader().parse(sr, ObjectType.type, null);
        }
        
        public static ObjectType parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (ObjectType)getTypeLoader().parse(sr, ObjectType.type, options);
        }
        
        public static ObjectType parse(final Node node) throws XmlException {
            return (ObjectType)getTypeLoader().parse(node, ObjectType.type, null);
        }
        
        public static ObjectType parse(final Node node, final XmlOptions options) throws XmlException {
            return (ObjectType)getTypeLoader().parse(node, ObjectType.type, options);
        }
        
        private Factory() {
        }
    }
}
