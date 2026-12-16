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

public interface CTPresetGeometry2D extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctpresetgeometry2db1detype");
    
    CTGeomGuideList getAvLst();
    
    boolean isSetAvLst();
    
    void setAvLst(final CTGeomGuideList p0);
    
    CTGeomGuideList addNewAvLst();
    
    void unsetAvLst();
    
    STShapeType.Enum getPrst();
    
    STShapeType xgetPrst();
    
    void setPrst(final STShapeType.Enum p0);
    
    void xsetPrst(final STShapeType p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTPresetGeometry2D newInstance() {
            return (CTPresetGeometry2D)getTypeLoader().newInstance(CTPresetGeometry2D.type, null);
        }
        
        public static CTPresetGeometry2D newInstance(final XmlOptions options) {
            return (CTPresetGeometry2D)getTypeLoader().newInstance(CTPresetGeometry2D.type, options);
        }
        
        public static CTPresetGeometry2D parse(final String xmlAsString) throws XmlException {
            return (CTPresetGeometry2D)getTypeLoader().parse(xmlAsString, CTPresetGeometry2D.type, null);
        }
        
        public static CTPresetGeometry2D parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTPresetGeometry2D)getTypeLoader().parse(xmlAsString, CTPresetGeometry2D.type, options);
        }
        
        public static CTPresetGeometry2D parse(final File file) throws XmlException, IOException {
            return (CTPresetGeometry2D)getTypeLoader().parse(file, CTPresetGeometry2D.type, null);
        }
        
        public static CTPresetGeometry2D parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTPresetGeometry2D)getTypeLoader().parse(file, CTPresetGeometry2D.type, options);
        }
        
        public static CTPresetGeometry2D parse(final URL u) throws XmlException, IOException {
            return (CTPresetGeometry2D)getTypeLoader().parse(u, CTPresetGeometry2D.type, null);
        }
        
        public static CTPresetGeometry2D parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTPresetGeometry2D)getTypeLoader().parse(u, CTPresetGeometry2D.type, options);
        }
        
        public static CTPresetGeometry2D parse(final InputStream is) throws XmlException, IOException {
            return (CTPresetGeometry2D)getTypeLoader().parse(is, CTPresetGeometry2D.type, null);
        }
        
        public static CTPresetGeometry2D parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTPresetGeometry2D)getTypeLoader().parse(is, CTPresetGeometry2D.type, options);
        }
        
        public static CTPresetGeometry2D parse(final Reader r) throws XmlException, IOException {
            return (CTPresetGeometry2D)getTypeLoader().parse(r, CTPresetGeometry2D.type, null);
        }
        
        public static CTPresetGeometry2D parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTPresetGeometry2D)getTypeLoader().parse(r, CTPresetGeometry2D.type, options);
        }
        
        public static CTPresetGeometry2D parse(final XMLStreamReader sr) throws XmlException {
            return (CTPresetGeometry2D)getTypeLoader().parse(sr, CTPresetGeometry2D.type, null);
        }
        
        public static CTPresetGeometry2D parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTPresetGeometry2D)getTypeLoader().parse(sr, CTPresetGeometry2D.type, options);
        }
        
        public static CTPresetGeometry2D parse(final Node node) throws XmlException {
            return (CTPresetGeometry2D)getTypeLoader().parse(node, CTPresetGeometry2D.type, null);
        }
        
        public static CTPresetGeometry2D parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTPresetGeometry2D)getTypeLoader().parse(node, CTPresetGeometry2D.type, options);
        }
        
        private Factory() {
        }
    }
}
