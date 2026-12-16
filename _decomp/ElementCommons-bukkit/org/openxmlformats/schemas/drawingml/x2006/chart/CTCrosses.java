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

public interface CTCrosses extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctcrossesbcb8type");
    
    STCrosses.Enum getVal();
    
    STCrosses xgetVal();
    
    void setVal(final STCrosses.Enum p0);
    
    void xsetVal(final STCrosses p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTCrosses newInstance() {
            return (CTCrosses)getTypeLoader().newInstance(CTCrosses.type, null);
        }
        
        public static CTCrosses newInstance(final XmlOptions options) {
            return (CTCrosses)getTypeLoader().newInstance(CTCrosses.type, options);
        }
        
        public static CTCrosses parse(final String xmlAsString) throws XmlException {
            return (CTCrosses)getTypeLoader().parse(xmlAsString, CTCrosses.type, null);
        }
        
        public static CTCrosses parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTCrosses)getTypeLoader().parse(xmlAsString, CTCrosses.type, options);
        }
        
        public static CTCrosses parse(final File file) throws XmlException, IOException {
            return (CTCrosses)getTypeLoader().parse(file, CTCrosses.type, null);
        }
        
        public static CTCrosses parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTCrosses)getTypeLoader().parse(file, CTCrosses.type, options);
        }
        
        public static CTCrosses parse(final URL u) throws XmlException, IOException {
            return (CTCrosses)getTypeLoader().parse(u, CTCrosses.type, null);
        }
        
        public static CTCrosses parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTCrosses)getTypeLoader().parse(u, CTCrosses.type, options);
        }
        
        public static CTCrosses parse(final InputStream is) throws XmlException, IOException {
            return (CTCrosses)getTypeLoader().parse(is, CTCrosses.type, null);
        }
        
        public static CTCrosses parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTCrosses)getTypeLoader().parse(is, CTCrosses.type, options);
        }
        
        public static CTCrosses parse(final Reader r) throws XmlException, IOException {
            return (CTCrosses)getTypeLoader().parse(r, CTCrosses.type, null);
        }
        
        public static CTCrosses parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTCrosses)getTypeLoader().parse(r, CTCrosses.type, options);
        }
        
        public static CTCrosses parse(final XMLStreamReader sr) throws XmlException {
            return (CTCrosses)getTypeLoader().parse(sr, CTCrosses.type, null);
        }
        
        public static CTCrosses parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTCrosses)getTypeLoader().parse(sr, CTCrosses.type, options);
        }
        
        public static CTCrosses parse(final Node node) throws XmlException {
            return (CTCrosses)getTypeLoader().parse(node, CTCrosses.type, null);
        }
        
        public static CTCrosses parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTCrosses)getTypeLoader().parse(node, CTCrosses.type, options);
        }
        
        private Factory() {
        }
    }
}
