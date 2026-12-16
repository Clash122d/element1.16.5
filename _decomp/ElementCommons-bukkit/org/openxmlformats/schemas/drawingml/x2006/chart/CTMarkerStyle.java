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

public interface CTMarkerStyle extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctmarkerstyle1f6ftype");
    
    STMarkerStyle.Enum getVal();
    
    STMarkerStyle xgetVal();
    
    void setVal(final STMarkerStyle.Enum p0);
    
    void xsetVal(final STMarkerStyle p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTMarkerStyle newInstance() {
            return (CTMarkerStyle)getTypeLoader().newInstance(CTMarkerStyle.type, null);
        }
        
        public static CTMarkerStyle newInstance(final XmlOptions options) {
            return (CTMarkerStyle)getTypeLoader().newInstance(CTMarkerStyle.type, options);
        }
        
        public static CTMarkerStyle parse(final String xmlAsString) throws XmlException {
            return (CTMarkerStyle)getTypeLoader().parse(xmlAsString, CTMarkerStyle.type, null);
        }
        
        public static CTMarkerStyle parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTMarkerStyle)getTypeLoader().parse(xmlAsString, CTMarkerStyle.type, options);
        }
        
        public static CTMarkerStyle parse(final File file) throws XmlException, IOException {
            return (CTMarkerStyle)getTypeLoader().parse(file, CTMarkerStyle.type, null);
        }
        
        public static CTMarkerStyle parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTMarkerStyle)getTypeLoader().parse(file, CTMarkerStyle.type, options);
        }
        
        public static CTMarkerStyle parse(final URL u) throws XmlException, IOException {
            return (CTMarkerStyle)getTypeLoader().parse(u, CTMarkerStyle.type, null);
        }
        
        public static CTMarkerStyle parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTMarkerStyle)getTypeLoader().parse(u, CTMarkerStyle.type, options);
        }
        
        public static CTMarkerStyle parse(final InputStream is) throws XmlException, IOException {
            return (CTMarkerStyle)getTypeLoader().parse(is, CTMarkerStyle.type, null);
        }
        
        public static CTMarkerStyle parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTMarkerStyle)getTypeLoader().parse(is, CTMarkerStyle.type, options);
        }
        
        public static CTMarkerStyle parse(final Reader r) throws XmlException, IOException {
            return (CTMarkerStyle)getTypeLoader().parse(r, CTMarkerStyle.type, null);
        }
        
        public static CTMarkerStyle parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTMarkerStyle)getTypeLoader().parse(r, CTMarkerStyle.type, options);
        }
        
        public static CTMarkerStyle parse(final XMLStreamReader sr) throws XmlException {
            return (CTMarkerStyle)getTypeLoader().parse(sr, CTMarkerStyle.type, null);
        }
        
        public static CTMarkerStyle parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTMarkerStyle)getTypeLoader().parse(sr, CTMarkerStyle.type, options);
        }
        
        public static CTMarkerStyle parse(final Node node) throws XmlException {
            return (CTMarkerStyle)getTypeLoader().parse(node, CTMarkerStyle.type, null);
        }
        
        public static CTMarkerStyle parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTMarkerStyle)getTypeLoader().parse(node, CTMarkerStyle.type, options);
        }
        
        private Factory() {
        }
    }
}
