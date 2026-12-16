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
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface DigestMethodType extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("digestmethodtype5ce0type");
    
    String getAlgorithm();
    
    XmlAnyURI xgetAlgorithm();
    
    void setAlgorithm(final String p0);
    
    void xsetAlgorithm(final XmlAnyURI p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static DigestMethodType newInstance() {
            return (DigestMethodType)getTypeLoader().newInstance(DigestMethodType.type, null);
        }
        
        public static DigestMethodType newInstance(final XmlOptions options) {
            return (DigestMethodType)getTypeLoader().newInstance(DigestMethodType.type, options);
        }
        
        public static DigestMethodType parse(final String xmlAsString) throws XmlException {
            return (DigestMethodType)getTypeLoader().parse(xmlAsString, DigestMethodType.type, null);
        }
        
        public static DigestMethodType parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (DigestMethodType)getTypeLoader().parse(xmlAsString, DigestMethodType.type, options);
        }
        
        public static DigestMethodType parse(final File file) throws XmlException, IOException {
            return (DigestMethodType)getTypeLoader().parse(file, DigestMethodType.type, null);
        }
        
        public static DigestMethodType parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (DigestMethodType)getTypeLoader().parse(file, DigestMethodType.type, options);
        }
        
        public static DigestMethodType parse(final URL u) throws XmlException, IOException {
            return (DigestMethodType)getTypeLoader().parse(u, DigestMethodType.type, null);
        }
        
        public static DigestMethodType parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (DigestMethodType)getTypeLoader().parse(u, DigestMethodType.type, options);
        }
        
        public static DigestMethodType parse(final InputStream is) throws XmlException, IOException {
            return (DigestMethodType)getTypeLoader().parse(is, DigestMethodType.type, null);
        }
        
        public static DigestMethodType parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (DigestMethodType)getTypeLoader().parse(is, DigestMethodType.type, options);
        }
        
        public static DigestMethodType parse(final Reader r) throws XmlException, IOException {
            return (DigestMethodType)getTypeLoader().parse(r, DigestMethodType.type, null);
        }
        
        public static DigestMethodType parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (DigestMethodType)getTypeLoader().parse(r, DigestMethodType.type, options);
        }
        
        public static DigestMethodType parse(final XMLStreamReader sr) throws XmlException {
            return (DigestMethodType)getTypeLoader().parse(sr, DigestMethodType.type, null);
        }
        
        public static DigestMethodType parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (DigestMethodType)getTypeLoader().parse(sr, DigestMethodType.type, options);
        }
        
        public static DigestMethodType parse(final Node node) throws XmlException {
            return (DigestMethodType)getTypeLoader().parse(node, DigestMethodType.type, null);
        }
        
        public static DigestMethodType parse(final Node node, final XmlOptions options) throws XmlException {
            return (DigestMethodType)getTypeLoader().parse(node, DigestMethodType.type, options);
        }
        
        private Factory() {
        }
    }
}
