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
import org.apache.xmlbeans.XmlDouble;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTDouble extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctdoublec10btype");
    
    double getVal();
    
    XmlDouble xgetVal();
    
    void setVal(final double p0);
    
    void xsetVal(final XmlDouble p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTDouble newInstance() {
            return (CTDouble)getTypeLoader().newInstance(CTDouble.type, null);
        }
        
        public static CTDouble newInstance(final XmlOptions options) {
            return (CTDouble)getTypeLoader().newInstance(CTDouble.type, options);
        }
        
        public static CTDouble parse(final String xmlAsString) throws XmlException {
            return (CTDouble)getTypeLoader().parse(xmlAsString, CTDouble.type, null);
        }
        
        public static CTDouble parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTDouble)getTypeLoader().parse(xmlAsString, CTDouble.type, options);
        }
        
        public static CTDouble parse(final File file) throws XmlException, IOException {
            return (CTDouble)getTypeLoader().parse(file, CTDouble.type, null);
        }
        
        public static CTDouble parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTDouble)getTypeLoader().parse(file, CTDouble.type, options);
        }
        
        public static CTDouble parse(final URL u) throws XmlException, IOException {
            return (CTDouble)getTypeLoader().parse(u, CTDouble.type, null);
        }
        
        public static CTDouble parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTDouble)getTypeLoader().parse(u, CTDouble.type, options);
        }
        
        public static CTDouble parse(final InputStream is) throws XmlException, IOException {
            return (CTDouble)getTypeLoader().parse(is, CTDouble.type, null);
        }
        
        public static CTDouble parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTDouble)getTypeLoader().parse(is, CTDouble.type, options);
        }
        
        public static CTDouble parse(final Reader r) throws XmlException, IOException {
            return (CTDouble)getTypeLoader().parse(r, CTDouble.type, null);
        }
        
        public static CTDouble parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTDouble)getTypeLoader().parse(r, CTDouble.type, options);
        }
        
        public static CTDouble parse(final XMLStreamReader sr) throws XmlException {
            return (CTDouble)getTypeLoader().parse(sr, CTDouble.type, null);
        }
        
        public static CTDouble parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTDouble)getTypeLoader().parse(sr, CTDouble.type, options);
        }
        
        public static CTDouble parse(final Node node) throws XmlException {
            return (CTDouble)getTypeLoader().parse(node, CTDouble.type, null);
        }
        
        public static CTDouble parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTDouble)getTypeLoader().parse(node, CTDouble.type, options);
        }
        
        private Factory() {
        }
    }
}
