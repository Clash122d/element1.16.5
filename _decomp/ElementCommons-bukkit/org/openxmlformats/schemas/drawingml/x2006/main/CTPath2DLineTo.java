// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main;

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

public interface CTPath2DLineTo extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctpath2dlineto4f41type");
    
    CTAdjPoint2D getPt();
    
    void setPt(final CTAdjPoint2D p0);
    
    CTAdjPoint2D addNewPt();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTPath2DLineTo newInstance() {
            return (CTPath2DLineTo)getTypeLoader().newInstance(CTPath2DLineTo.type, null);
        }
        
        public static CTPath2DLineTo newInstance(final XmlOptions options) {
            return (CTPath2DLineTo)getTypeLoader().newInstance(CTPath2DLineTo.type, options);
        }
        
        public static CTPath2DLineTo parse(final String xmlAsString) throws XmlException {
            return (CTPath2DLineTo)getTypeLoader().parse(xmlAsString, CTPath2DLineTo.type, null);
        }
        
        public static CTPath2DLineTo parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTPath2DLineTo)getTypeLoader().parse(xmlAsString, CTPath2DLineTo.type, options);
        }
        
        public static CTPath2DLineTo parse(final File file) throws XmlException, IOException {
            return (CTPath2DLineTo)getTypeLoader().parse(file, CTPath2DLineTo.type, null);
        }
        
        public static CTPath2DLineTo parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTPath2DLineTo)getTypeLoader().parse(file, CTPath2DLineTo.type, options);
        }
        
        public static CTPath2DLineTo parse(final URL u) throws XmlException, IOException {
            return (CTPath2DLineTo)getTypeLoader().parse(u, CTPath2DLineTo.type, null);
        }
        
        public static CTPath2DLineTo parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTPath2DLineTo)getTypeLoader().parse(u, CTPath2DLineTo.type, options);
        }
        
        public static CTPath2DLineTo parse(final InputStream is) throws XmlException, IOException {
            return (CTPath2DLineTo)getTypeLoader().parse(is, CTPath2DLineTo.type, null);
        }
        
        public static CTPath2DLineTo parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTPath2DLineTo)getTypeLoader().parse(is, CTPath2DLineTo.type, options);
        }
        
        public static CTPath2DLineTo parse(final Reader r) throws XmlException, IOException {
            return (CTPath2DLineTo)getTypeLoader().parse(r, CTPath2DLineTo.type, null);
        }
        
        public static CTPath2DLineTo parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTPath2DLineTo)getTypeLoader().parse(r, CTPath2DLineTo.type, options);
        }
        
        public static CTPath2DLineTo parse(final XMLStreamReader sr) throws XmlException {
            return (CTPath2DLineTo)getTypeLoader().parse(sr, CTPath2DLineTo.type, null);
        }
        
        public static CTPath2DLineTo parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTPath2DLineTo)getTypeLoader().parse(sr, CTPath2DLineTo.type, options);
        }
        
        public static CTPath2DLineTo parse(final Node node) throws XmlException {
            return (CTPath2DLineTo)getTypeLoader().parse(node, CTPath2DLineTo.type, null);
        }
        
        public static CTPath2DLineTo parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTPath2DLineTo)getTypeLoader().parse(node, CTPath2DLineTo.type, options);
        }
        
        private Factory() {
        }
    }
}
