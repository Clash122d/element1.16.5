// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.chart;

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
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTOrientation extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctorientationcb16type");
    
    STOrientation.Enum getVal();
    
    STOrientation xgetVal();
    
    boolean isSetVal();
    
    void setVal(final STOrientation.Enum p0);
    
    void xsetVal(final STOrientation p0);
    
    void unsetVal();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTOrientation newInstance() {
            return (CTOrientation)getTypeLoader().newInstance(CTOrientation.type, null);
        }
        
        public static CTOrientation newInstance(final XmlOptions options) {
            return (CTOrientation)getTypeLoader().newInstance(CTOrientation.type, options);
        }
        
        public static CTOrientation parse(final String xmlAsString) throws XmlException {
            return (CTOrientation)getTypeLoader().parse(xmlAsString, CTOrientation.type, null);
        }
        
        public static CTOrientation parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTOrientation)getTypeLoader().parse(xmlAsString, CTOrientation.type, options);
        }
        
        public static CTOrientation parse(final File file) throws XmlException, IOException {
            return (CTOrientation)getTypeLoader().parse(file, CTOrientation.type, null);
        }
        
        public static CTOrientation parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTOrientation)getTypeLoader().parse(file, CTOrientation.type, options);
        }
        
        public static CTOrientation parse(final URL u) throws XmlException, IOException {
            return (CTOrientation)getTypeLoader().parse(u, CTOrientation.type, null);
        }
        
        public static CTOrientation parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTOrientation)getTypeLoader().parse(u, CTOrientation.type, options);
        }
        
        public static CTOrientation parse(final InputStream is) throws XmlException, IOException {
            return (CTOrientation)getTypeLoader().parse(is, CTOrientation.type, null);
        }
        
        public static CTOrientation parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTOrientation)getTypeLoader().parse(is, CTOrientation.type, options);
        }
        
        public static CTOrientation parse(final Reader r) throws XmlException, IOException {
            return (CTOrientation)getTypeLoader().parse(r, CTOrientation.type, null);
        }
        
        public static CTOrientation parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTOrientation)getTypeLoader().parse(r, CTOrientation.type, options);
        }
        
        public static CTOrientation parse(final XMLStreamReader sr) throws XmlException {
            return (CTOrientation)getTypeLoader().parse(sr, CTOrientation.type, null);
        }
        
        public static CTOrientation parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTOrientation)getTypeLoader().parse(sr, CTOrientation.type, options);
        }
        
        public static CTOrientation parse(final Node node) throws XmlException {
            return (CTOrientation)getTypeLoader().parse(node, CTOrientation.type, null);
        }
        
        public static CTOrientation parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTOrientation)getTypeLoader().parse(node, CTOrientation.type, options);
        }
        
        private Factory() {
        }
    }
}
