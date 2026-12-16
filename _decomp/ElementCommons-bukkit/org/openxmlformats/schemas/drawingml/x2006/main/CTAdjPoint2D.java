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

public interface CTAdjPoint2D extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctadjpoint2d1656type");
    
    Object getX();
    
    STAdjCoordinate xgetX();
    
    void setX(final Object p0);
    
    void xsetX(final STAdjCoordinate p0);
    
    Object getY();
    
    STAdjCoordinate xgetY();
    
    void setY(final Object p0);
    
    void xsetY(final STAdjCoordinate p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTAdjPoint2D newInstance() {
            return (CTAdjPoint2D)getTypeLoader().newInstance(CTAdjPoint2D.type, null);
        }
        
        public static CTAdjPoint2D newInstance(final XmlOptions options) {
            return (CTAdjPoint2D)getTypeLoader().newInstance(CTAdjPoint2D.type, options);
        }
        
        public static CTAdjPoint2D parse(final String xmlAsString) throws XmlException {
            return (CTAdjPoint2D)getTypeLoader().parse(xmlAsString, CTAdjPoint2D.type, null);
        }
        
        public static CTAdjPoint2D parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTAdjPoint2D)getTypeLoader().parse(xmlAsString, CTAdjPoint2D.type, options);
        }
        
        public static CTAdjPoint2D parse(final File file) throws XmlException, IOException {
            return (CTAdjPoint2D)getTypeLoader().parse(file, CTAdjPoint2D.type, null);
        }
        
        public static CTAdjPoint2D parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTAdjPoint2D)getTypeLoader().parse(file, CTAdjPoint2D.type, options);
        }
        
        public static CTAdjPoint2D parse(final URL u) throws XmlException, IOException {
            return (CTAdjPoint2D)getTypeLoader().parse(u, CTAdjPoint2D.type, null);
        }
        
        public static CTAdjPoint2D parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTAdjPoint2D)getTypeLoader().parse(u, CTAdjPoint2D.type, options);
        }
        
        public static CTAdjPoint2D parse(final InputStream is) throws XmlException, IOException {
            return (CTAdjPoint2D)getTypeLoader().parse(is, CTAdjPoint2D.type, null);
        }
        
        public static CTAdjPoint2D parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTAdjPoint2D)getTypeLoader().parse(is, CTAdjPoint2D.type, options);
        }
        
        public static CTAdjPoint2D parse(final Reader r) throws XmlException, IOException {
            return (CTAdjPoint2D)getTypeLoader().parse(r, CTAdjPoint2D.type, null);
        }
        
        public static CTAdjPoint2D parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTAdjPoint2D)getTypeLoader().parse(r, CTAdjPoint2D.type, options);
        }
        
        public static CTAdjPoint2D parse(final XMLStreamReader sr) throws XmlException {
            return (CTAdjPoint2D)getTypeLoader().parse(sr, CTAdjPoint2D.type, null);
        }
        
        public static CTAdjPoint2D parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTAdjPoint2D)getTypeLoader().parse(sr, CTAdjPoint2D.type, options);
        }
        
        public static CTAdjPoint2D parse(final Node node) throws XmlException {
            return (CTAdjPoint2D)getTypeLoader().parse(node, CTAdjPoint2D.type, null);
        }
        
        public static CTAdjPoint2D parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTAdjPoint2D)getTypeLoader().parse(node, CTAdjPoint2D.type, options);
        }
        
        private Factory() {
        }
    }
}
