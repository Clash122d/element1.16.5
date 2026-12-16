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

public interface CTGeomRect extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctgeomrect53dbtype");
    
    Object getL();
    
    STAdjCoordinate xgetL();
    
    void setL(final Object p0);
    
    void xsetL(final STAdjCoordinate p0);
    
    Object getT();
    
    STAdjCoordinate xgetT();
    
    void setT(final Object p0);
    
    void xsetT(final STAdjCoordinate p0);
    
    Object getR();
    
    STAdjCoordinate xgetR();
    
    void setR(final Object p0);
    
    void xsetR(final STAdjCoordinate p0);
    
    Object getB();
    
    STAdjCoordinate xgetB();
    
    void setB(final Object p0);
    
    void xsetB(final STAdjCoordinate p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTGeomRect newInstance() {
            return (CTGeomRect)getTypeLoader().newInstance(CTGeomRect.type, null);
        }
        
        public static CTGeomRect newInstance(final XmlOptions options) {
            return (CTGeomRect)getTypeLoader().newInstance(CTGeomRect.type, options);
        }
        
        public static CTGeomRect parse(final String xmlAsString) throws XmlException {
            return (CTGeomRect)getTypeLoader().parse(xmlAsString, CTGeomRect.type, null);
        }
        
        public static CTGeomRect parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTGeomRect)getTypeLoader().parse(xmlAsString, CTGeomRect.type, options);
        }
        
        public static CTGeomRect parse(final File file) throws XmlException, IOException {
            return (CTGeomRect)getTypeLoader().parse(file, CTGeomRect.type, null);
        }
        
        public static CTGeomRect parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTGeomRect)getTypeLoader().parse(file, CTGeomRect.type, options);
        }
        
        public static CTGeomRect parse(final URL u) throws XmlException, IOException {
            return (CTGeomRect)getTypeLoader().parse(u, CTGeomRect.type, null);
        }
        
        public static CTGeomRect parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTGeomRect)getTypeLoader().parse(u, CTGeomRect.type, options);
        }
        
        public static CTGeomRect parse(final InputStream is) throws XmlException, IOException {
            return (CTGeomRect)getTypeLoader().parse(is, CTGeomRect.type, null);
        }
        
        public static CTGeomRect parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTGeomRect)getTypeLoader().parse(is, CTGeomRect.type, options);
        }
        
        public static CTGeomRect parse(final Reader r) throws XmlException, IOException {
            return (CTGeomRect)getTypeLoader().parse(r, CTGeomRect.type, null);
        }
        
        public static CTGeomRect parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTGeomRect)getTypeLoader().parse(r, CTGeomRect.type, options);
        }
        
        public static CTGeomRect parse(final XMLStreamReader sr) throws XmlException {
            return (CTGeomRect)getTypeLoader().parse(sr, CTGeomRect.type, null);
        }
        
        public static CTGeomRect parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTGeomRect)getTypeLoader().parse(sr, CTGeomRect.type, options);
        }
        
        public static CTGeomRect parse(final Node node) throws XmlException {
            return (CTGeomRect)getTypeLoader().parse(node, CTGeomRect.type, null);
        }
        
        public static CTGeomRect parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTGeomRect)getTypeLoader().parse(node, CTGeomRect.type, options);
        }
        
        private Factory() {
        }
    }
}
