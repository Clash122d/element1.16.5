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

public interface CTBarGrouping extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctbargrouping8bf0type");
    
    STBarGrouping.Enum getVal();
    
    STBarGrouping xgetVal();
    
    boolean isSetVal();
    
    void setVal(final STBarGrouping.Enum p0);
    
    void xsetVal(final STBarGrouping p0);
    
    void unsetVal();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTBarGrouping newInstance() {
            return (CTBarGrouping)getTypeLoader().newInstance(CTBarGrouping.type, null);
        }
        
        public static CTBarGrouping newInstance(final XmlOptions options) {
            return (CTBarGrouping)getTypeLoader().newInstance(CTBarGrouping.type, options);
        }
        
        public static CTBarGrouping parse(final String xmlAsString) throws XmlException {
            return (CTBarGrouping)getTypeLoader().parse(xmlAsString, CTBarGrouping.type, null);
        }
        
        public static CTBarGrouping parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTBarGrouping)getTypeLoader().parse(xmlAsString, CTBarGrouping.type, options);
        }
        
        public static CTBarGrouping parse(final File file) throws XmlException, IOException {
            return (CTBarGrouping)getTypeLoader().parse(file, CTBarGrouping.type, null);
        }
        
        public static CTBarGrouping parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTBarGrouping)getTypeLoader().parse(file, CTBarGrouping.type, options);
        }
        
        public static CTBarGrouping parse(final URL u) throws XmlException, IOException {
            return (CTBarGrouping)getTypeLoader().parse(u, CTBarGrouping.type, null);
        }
        
        public static CTBarGrouping parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTBarGrouping)getTypeLoader().parse(u, CTBarGrouping.type, options);
        }
        
        public static CTBarGrouping parse(final InputStream is) throws XmlException, IOException {
            return (CTBarGrouping)getTypeLoader().parse(is, CTBarGrouping.type, null);
        }
        
        public static CTBarGrouping parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTBarGrouping)getTypeLoader().parse(is, CTBarGrouping.type, options);
        }
        
        public static CTBarGrouping parse(final Reader r) throws XmlException, IOException {
            return (CTBarGrouping)getTypeLoader().parse(r, CTBarGrouping.type, null);
        }
        
        public static CTBarGrouping parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTBarGrouping)getTypeLoader().parse(r, CTBarGrouping.type, options);
        }
        
        public static CTBarGrouping parse(final XMLStreamReader sr) throws XmlException {
            return (CTBarGrouping)getTypeLoader().parse(sr, CTBarGrouping.type, null);
        }
        
        public static CTBarGrouping parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTBarGrouping)getTypeLoader().parse(sr, CTBarGrouping.type, options);
        }
        
        public static CTBarGrouping parse(final Node node) throws XmlException {
            return (CTBarGrouping)getTypeLoader().parse(node, CTBarGrouping.type, null);
        }
        
        public static CTBarGrouping parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTBarGrouping)getTypeLoader().parse(node, CTBarGrouping.type, options);
        }
        
        private Factory() {
        }
    }
}
