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

public interface CTMarkerSize extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctmarkersized8c1type");
    
    short getVal();
    
    STMarkerSize xgetVal();
    
    boolean isSetVal();
    
    void setVal(final short p0);
    
    void xsetVal(final STMarkerSize p0);
    
    void unsetVal();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTMarkerSize newInstance() {
            return (CTMarkerSize)getTypeLoader().newInstance(CTMarkerSize.type, null);
        }
        
        public static CTMarkerSize newInstance(final XmlOptions options) {
            return (CTMarkerSize)getTypeLoader().newInstance(CTMarkerSize.type, options);
        }
        
        public static CTMarkerSize parse(final String xmlAsString) throws XmlException {
            return (CTMarkerSize)getTypeLoader().parse(xmlAsString, CTMarkerSize.type, null);
        }
        
        public static CTMarkerSize parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTMarkerSize)getTypeLoader().parse(xmlAsString, CTMarkerSize.type, options);
        }
        
        public static CTMarkerSize parse(final File file) throws XmlException, IOException {
            return (CTMarkerSize)getTypeLoader().parse(file, CTMarkerSize.type, null);
        }
        
        public static CTMarkerSize parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTMarkerSize)getTypeLoader().parse(file, CTMarkerSize.type, options);
        }
        
        public static CTMarkerSize parse(final URL u) throws XmlException, IOException {
            return (CTMarkerSize)getTypeLoader().parse(u, CTMarkerSize.type, null);
        }
        
        public static CTMarkerSize parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTMarkerSize)getTypeLoader().parse(u, CTMarkerSize.type, options);
        }
        
        public static CTMarkerSize parse(final InputStream is) throws XmlException, IOException {
            return (CTMarkerSize)getTypeLoader().parse(is, CTMarkerSize.type, null);
        }
        
        public static CTMarkerSize parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTMarkerSize)getTypeLoader().parse(is, CTMarkerSize.type, options);
        }
        
        public static CTMarkerSize parse(final Reader r) throws XmlException, IOException {
            return (CTMarkerSize)getTypeLoader().parse(r, CTMarkerSize.type, null);
        }
        
        public static CTMarkerSize parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTMarkerSize)getTypeLoader().parse(r, CTMarkerSize.type, options);
        }
        
        public static CTMarkerSize parse(final XMLStreamReader sr) throws XmlException {
            return (CTMarkerSize)getTypeLoader().parse(sr, CTMarkerSize.type, null);
        }
        
        public static CTMarkerSize parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTMarkerSize)getTypeLoader().parse(sr, CTMarkerSize.type, options);
        }
        
        public static CTMarkerSize parse(final Node node) throws XmlException {
            return (CTMarkerSize)getTypeLoader().parse(node, CTMarkerSize.type, null);
        }
        
        public static CTMarkerSize parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTMarkerSize)getTypeLoader().parse(node, CTMarkerSize.type, options);
        }
        
        private Factory() {
        }
    }
}
