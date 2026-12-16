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
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface TransformType extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("transformtype550btype");
    
    List<String> getXPathList();
    
    String[] getXPathArray();
    
    String getXPathArray(final int p0);
    
    List<XmlString> xgetXPathList();
    
    XmlString[] xgetXPathArray();
    
    XmlString xgetXPathArray(final int p0);
    
    int sizeOfXPathArray();
    
    void setXPathArray(final String[] p0);
    
    void setXPathArray(final int p0, final String p1);
    
    void xsetXPathArray(final XmlString[] p0);
    
    void xsetXPathArray(final int p0, final XmlString p1);
    
    void insertXPath(final int p0, final String p1);
    
    void addXPath(final String p0);
    
    XmlString insertNewXPath(final int p0);
    
    XmlString addNewXPath();
    
    void removeXPath(final int p0);
    
    String getAlgorithm();
    
    XmlAnyURI xgetAlgorithm();
    
    void setAlgorithm(final String p0);
    
    void xsetAlgorithm(final XmlAnyURI p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static TransformType newInstance() {
            return (TransformType)getTypeLoader().newInstance(TransformType.type, null);
        }
        
        public static TransformType newInstance(final XmlOptions options) {
            return (TransformType)getTypeLoader().newInstance(TransformType.type, options);
        }
        
        public static TransformType parse(final String xmlAsString) throws XmlException {
            return (TransformType)getTypeLoader().parse(xmlAsString, TransformType.type, null);
        }
        
        public static TransformType parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (TransformType)getTypeLoader().parse(xmlAsString, TransformType.type, options);
        }
        
        public static TransformType parse(final File file) throws XmlException, IOException {
            return (TransformType)getTypeLoader().parse(file, TransformType.type, null);
        }
        
        public static TransformType parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (TransformType)getTypeLoader().parse(file, TransformType.type, options);
        }
        
        public static TransformType parse(final URL u) throws XmlException, IOException {
            return (TransformType)getTypeLoader().parse(u, TransformType.type, null);
        }
        
        public static TransformType parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (TransformType)getTypeLoader().parse(u, TransformType.type, options);
        }
        
        public static TransformType parse(final InputStream is) throws XmlException, IOException {
            return (TransformType)getTypeLoader().parse(is, TransformType.type, null);
        }
        
        public static TransformType parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (TransformType)getTypeLoader().parse(is, TransformType.type, options);
        }
        
        public static TransformType parse(final Reader r) throws XmlException, IOException {
            return (TransformType)getTypeLoader().parse(r, TransformType.type, null);
        }
        
        public static TransformType parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (TransformType)getTypeLoader().parse(r, TransformType.type, options);
        }
        
        public static TransformType parse(final XMLStreamReader sr) throws XmlException {
            return (TransformType)getTypeLoader().parse(sr, TransformType.type, null);
        }
        
        public static TransformType parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (TransformType)getTypeLoader().parse(sr, TransformType.type, options);
        }
        
        public static TransformType parse(final Node node) throws XmlException {
            return (TransformType)getTypeLoader().parse(node, TransformType.type, null);
        }
        
        public static TransformType parse(final Node node, final XmlOptions options) throws XmlException {
            return (TransformType)getTypeLoader().parse(node, TransformType.type, options);
        }
        
        private Factory() {
        }
    }
}
