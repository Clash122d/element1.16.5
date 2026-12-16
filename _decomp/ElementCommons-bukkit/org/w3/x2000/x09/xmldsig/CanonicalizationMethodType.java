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

public interface CanonicalizationMethodType extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("canonicalizationmethodtypeec74type");
    
    String getAlgorithm();
    
    XmlAnyURI xgetAlgorithm();
    
    void setAlgorithm(final String p0);
    
    void xsetAlgorithm(final XmlAnyURI p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CanonicalizationMethodType newInstance() {
            return (CanonicalizationMethodType)getTypeLoader().newInstance(CanonicalizationMethodType.type, null);
        }
        
        public static CanonicalizationMethodType newInstance(final XmlOptions options) {
            return (CanonicalizationMethodType)getTypeLoader().newInstance(CanonicalizationMethodType.type, options);
        }
        
        public static CanonicalizationMethodType parse(final String xmlAsString) throws XmlException {
            return (CanonicalizationMethodType)getTypeLoader().parse(xmlAsString, CanonicalizationMethodType.type, null);
        }
        
        public static CanonicalizationMethodType parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CanonicalizationMethodType)getTypeLoader().parse(xmlAsString, CanonicalizationMethodType.type, options);
        }
        
        public static CanonicalizationMethodType parse(final File file) throws XmlException, IOException {
            return (CanonicalizationMethodType)getTypeLoader().parse(file, CanonicalizationMethodType.type, null);
        }
        
        public static CanonicalizationMethodType parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CanonicalizationMethodType)getTypeLoader().parse(file, CanonicalizationMethodType.type, options);
        }
        
        public static CanonicalizationMethodType parse(final URL u) throws XmlException, IOException {
            return (CanonicalizationMethodType)getTypeLoader().parse(u, CanonicalizationMethodType.type, null);
        }
        
        public static CanonicalizationMethodType parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CanonicalizationMethodType)getTypeLoader().parse(u, CanonicalizationMethodType.type, options);
        }
        
        public static CanonicalizationMethodType parse(final InputStream is) throws XmlException, IOException {
            return (CanonicalizationMethodType)getTypeLoader().parse(is, CanonicalizationMethodType.type, null);
        }
        
        public static CanonicalizationMethodType parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CanonicalizationMethodType)getTypeLoader().parse(is, CanonicalizationMethodType.type, options);
        }
        
        public static CanonicalizationMethodType parse(final Reader r) throws XmlException, IOException {
            return (CanonicalizationMethodType)getTypeLoader().parse(r, CanonicalizationMethodType.type, null);
        }
        
        public static CanonicalizationMethodType parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CanonicalizationMethodType)getTypeLoader().parse(r, CanonicalizationMethodType.type, options);
        }
        
        public static CanonicalizationMethodType parse(final XMLStreamReader sr) throws XmlException {
            return (CanonicalizationMethodType)getTypeLoader().parse(sr, CanonicalizationMethodType.type, null);
        }
        
        public static CanonicalizationMethodType parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CanonicalizationMethodType)getTypeLoader().parse(sr, CanonicalizationMethodType.type, options);
        }
        
        public static CanonicalizationMethodType parse(final Node node) throws XmlException {
            return (CanonicalizationMethodType)getTypeLoader().parse(node, CanonicalizationMethodType.type, null);
        }
        
        public static CanonicalizationMethodType parse(final Node node, final XmlOptions options) throws XmlException {
            return (CanonicalizationMethodType)getTypeLoader().parse(node, CanonicalizationMethodType.type, options);
        }
        
        private Factory() {
        }
    }
}
