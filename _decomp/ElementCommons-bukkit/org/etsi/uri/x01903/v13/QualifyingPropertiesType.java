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
import org.apache.xmlbeans.XmlAnyURI;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface QualifyingPropertiesType extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("qualifyingpropertiestype9e16type");
    
    SignedPropertiesType getSignedProperties();
    
    boolean isSetSignedProperties();
    
    void setSignedProperties(final SignedPropertiesType p0);
    
    SignedPropertiesType addNewSignedProperties();
    
    void unsetSignedProperties();
    
    UnsignedPropertiesType getUnsignedProperties();
    
    boolean isSetUnsignedProperties();
    
    void setUnsignedProperties(final UnsignedPropertiesType p0);
    
    UnsignedPropertiesType addNewUnsignedProperties();
    
    void unsetUnsignedProperties();
    
    String getTarget();
    
    XmlAnyURI xgetTarget();
    
    void setTarget(final String p0);
    
    void xsetTarget(final XmlAnyURI p0);
    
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
        
        public static QualifyingPropertiesType newInstance() {
            return (QualifyingPropertiesType)getTypeLoader().newInstance(QualifyingPropertiesType.type, null);
        }
        
        public static QualifyingPropertiesType newInstance(final XmlOptions options) {
            return (QualifyingPropertiesType)getTypeLoader().newInstance(QualifyingPropertiesType.type, options);
        }
        
        public static QualifyingPropertiesType parse(final String xmlAsString) throws XmlException {
            return (QualifyingPropertiesType)getTypeLoader().parse(xmlAsString, QualifyingPropertiesType.type, null);
        }
        
        public static QualifyingPropertiesType parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (QualifyingPropertiesType)getTypeLoader().parse(xmlAsString, QualifyingPropertiesType.type, options);
        }
        
        public static QualifyingPropertiesType parse(final File file) throws XmlException, IOException {
            return (QualifyingPropertiesType)getTypeLoader().parse(file, QualifyingPropertiesType.type, null);
        }
        
        public static QualifyingPropertiesType parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (QualifyingPropertiesType)getTypeLoader().parse(file, QualifyingPropertiesType.type, options);
        }
        
        public static QualifyingPropertiesType parse(final URL u) throws XmlException, IOException {
            return (QualifyingPropertiesType)getTypeLoader().parse(u, QualifyingPropertiesType.type, null);
        }
        
        public static QualifyingPropertiesType parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (QualifyingPropertiesType)getTypeLoader().parse(u, QualifyingPropertiesType.type, options);
        }
        
        public static QualifyingPropertiesType parse(final InputStream is) throws XmlException, IOException {
            return (QualifyingPropertiesType)getTypeLoader().parse(is, QualifyingPropertiesType.type, null);
        }
        
        public static QualifyingPropertiesType parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (QualifyingPropertiesType)getTypeLoader().parse(is, QualifyingPropertiesType.type, options);
        }
        
        public static QualifyingPropertiesType parse(final Reader r) throws XmlException, IOException {
            return (QualifyingPropertiesType)getTypeLoader().parse(r, QualifyingPropertiesType.type, null);
        }
        
        public static QualifyingPropertiesType parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (QualifyingPropertiesType)getTypeLoader().parse(r, QualifyingPropertiesType.type, options);
        }
        
        public static QualifyingPropertiesType parse(final XMLStreamReader sr) throws XmlException {
            return (QualifyingPropertiesType)getTypeLoader().parse(sr, QualifyingPropertiesType.type, null);
        }
        
        public static QualifyingPropertiesType parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (QualifyingPropertiesType)getTypeLoader().parse(sr, QualifyingPropertiesType.type, options);
        }
        
        public static QualifyingPropertiesType parse(final Node node) throws XmlException {
            return (QualifyingPropertiesType)getTypeLoader().parse(node, QualifyingPropertiesType.type, null);
        }
        
        public static QualifyingPropertiesType parse(final Node node, final XmlOptions options) throws XmlException {
            return (QualifyingPropertiesType)getTypeLoader().parse(node, QualifyingPropertiesType.type, options);
        }
        
        private Factory() {
        }
    }
}
