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
import org.apache.xmlbeans.XmlID;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface ReferenceType extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("referencetypef44ctype");
    
    TransformsType getTransforms();
    
    boolean isSetTransforms();
    
    void setTransforms(final TransformsType p0);
    
    TransformsType addNewTransforms();
    
    void unsetTransforms();
    
    DigestMethodType getDigestMethod();
    
    void setDigestMethod(final DigestMethodType p0);
    
    DigestMethodType addNewDigestMethod();
    
    byte[] getDigestValue();
    
    DigestValueType xgetDigestValue();
    
    void setDigestValue(final byte[] p0);
    
    void xsetDigestValue(final DigestValueType p0);
    
    String getId();
    
    XmlID xgetId();
    
    boolean isSetId();
    
    void setId(final String p0);
    
    void xsetId(final XmlID p0);
    
    void unsetId();
    
    String getURI();
    
    XmlAnyURI xgetURI();
    
    boolean isSetURI();
    
    void setURI(final String p0);
    
    void xsetURI(final XmlAnyURI p0);
    
    void unsetURI();
    
    String getType();
    
    XmlAnyURI xgetType();
    
    boolean isSetType();
    
    void setType(final String p0);
    
    void xsetType(final XmlAnyURI p0);
    
    void unsetType();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static ReferenceType newInstance() {
            return (ReferenceType)getTypeLoader().newInstance(ReferenceType.type, null);
        }
        
        public static ReferenceType newInstance(final XmlOptions options) {
            return (ReferenceType)getTypeLoader().newInstance(ReferenceType.type, options);
        }
        
        public static ReferenceType parse(final String xmlAsString) throws XmlException {
            return (ReferenceType)getTypeLoader().parse(xmlAsString, ReferenceType.type, null);
        }
        
        public static ReferenceType parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (ReferenceType)getTypeLoader().parse(xmlAsString, ReferenceType.type, options);
        }
        
        public static ReferenceType parse(final File file) throws XmlException, IOException {
            return (ReferenceType)getTypeLoader().parse(file, ReferenceType.type, null);
        }
        
        public static ReferenceType parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (ReferenceType)getTypeLoader().parse(file, ReferenceType.type, options);
        }
        
        public static ReferenceType parse(final URL u) throws XmlException, IOException {
            return (ReferenceType)getTypeLoader().parse(u, ReferenceType.type, null);
        }
        
        public static ReferenceType parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (ReferenceType)getTypeLoader().parse(u, ReferenceType.type, options);
        }
        
        public static ReferenceType parse(final InputStream is) throws XmlException, IOException {
            return (ReferenceType)getTypeLoader().parse(is, ReferenceType.type, null);
        }
        
        public static ReferenceType parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (ReferenceType)getTypeLoader().parse(is, ReferenceType.type, options);
        }
        
        public static ReferenceType parse(final Reader r) throws XmlException, IOException {
            return (ReferenceType)getTypeLoader().parse(r, ReferenceType.type, null);
        }
        
        public static ReferenceType parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (ReferenceType)getTypeLoader().parse(r, ReferenceType.type, options);
        }
        
        public static ReferenceType parse(final XMLStreamReader sr) throws XmlException {
            return (ReferenceType)getTypeLoader().parse(sr, ReferenceType.type, null);
        }
        
        public static ReferenceType parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (ReferenceType)getTypeLoader().parse(sr, ReferenceType.type, options);
        }
        
        public static ReferenceType parse(final Node node) throws XmlException {
            return (ReferenceType)getTypeLoader().parse(node, ReferenceType.type, null);
        }
        
        public static ReferenceType parse(final Node node, final XmlOptions options) throws XmlException {
            return (ReferenceType)getTypeLoader().parse(node, ReferenceType.type, options);
        }
        
        private Factory() {
        }
    }
}
