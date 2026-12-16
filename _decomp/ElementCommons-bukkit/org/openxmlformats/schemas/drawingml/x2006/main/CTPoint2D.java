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

public interface CTPoint2D extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctpoint2d8193type");
    
    Object getX();
    
    STCoordinate xgetX();
    
    void setX(final Object p0);
    
    void xsetX(final STCoordinate p0);
    
    Object getY();
    
    STCoordinate xgetY();
    
    void setY(final Object p0);
    
    void xsetY(final STCoordinate p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTPoint2D newInstance() {
            return (CTPoint2D)getTypeLoader().newInstance(CTPoint2D.type, null);
        }
        
        public static CTPoint2D newInstance(final XmlOptions options) {
            return (CTPoint2D)getTypeLoader().newInstance(CTPoint2D.type, options);
        }
        
        public static CTPoint2D parse(final String xmlAsString) throws XmlException {
            return (CTPoint2D)getTypeLoader().parse(xmlAsString, CTPoint2D.type, null);
        }
        
        public static CTPoint2D parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTPoint2D)getTypeLoader().parse(xmlAsString, CTPoint2D.type, options);
        }
        
        public static CTPoint2D parse(final File file) throws XmlException, IOException {
            return (CTPoint2D)getTypeLoader().parse(file, CTPoint2D.type, null);
        }
        
        public static CTPoint2D parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTPoint2D)getTypeLoader().parse(file, CTPoint2D.type, options);
        }
        
        public static CTPoint2D parse(final URL u) throws XmlException, IOException {
            return (CTPoint2D)getTypeLoader().parse(u, CTPoint2D.type, null);
        }
        
        public static CTPoint2D parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTPoint2D)getTypeLoader().parse(u, CTPoint2D.type, options);
        }
        
        public static CTPoint2D parse(final InputStream is) throws XmlException, IOException {
            return (CTPoint2D)getTypeLoader().parse(is, CTPoint2D.type, null);
        }
        
        public static CTPoint2D parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTPoint2D)getTypeLoader().parse(is, CTPoint2D.type, options);
        }
        
        public static CTPoint2D parse(final Reader r) throws XmlException, IOException {
            return (CTPoint2D)getTypeLoader().parse(r, CTPoint2D.type, null);
        }
        
        public static CTPoint2D parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTPoint2D)getTypeLoader().parse(r, CTPoint2D.type, options);
        }
        
        public static CTPoint2D parse(final XMLStreamReader sr) throws XmlException {
            return (CTPoint2D)getTypeLoader().parse(sr, CTPoint2D.type, null);
        }
        
        public static CTPoint2D parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTPoint2D)getTypeLoader().parse(sr, CTPoint2D.type, options);
        }
        
        public static CTPoint2D parse(final Node node) throws XmlException {
            return (CTPoint2D)getTypeLoader().parse(node, CTPoint2D.type, null);
        }
        
        public static CTPoint2D parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTPoint2D)getTypeLoader().parse(node, CTPoint2D.type, options);
        }
        
        private Factory() {
        }
    }
}
