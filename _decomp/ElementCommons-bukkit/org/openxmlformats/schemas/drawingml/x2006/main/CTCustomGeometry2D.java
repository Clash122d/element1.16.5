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

public interface CTCustomGeometry2D extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctcustomgeometry2dca70type");
    
    CTGeomGuideList getAvLst();
    
    boolean isSetAvLst();
    
    void setAvLst(final CTGeomGuideList p0);
    
    CTGeomGuideList addNewAvLst();
    
    void unsetAvLst();
    
    CTGeomGuideList getGdLst();
    
    boolean isSetGdLst();
    
    void setGdLst(final CTGeomGuideList p0);
    
    CTGeomGuideList addNewGdLst();
    
    void unsetGdLst();
    
    CTAdjustHandleList getAhLst();
    
    boolean isSetAhLst();
    
    void setAhLst(final CTAdjustHandleList p0);
    
    CTAdjustHandleList addNewAhLst();
    
    void unsetAhLst();
    
    CTConnectionSiteList getCxnLst();
    
    boolean isSetCxnLst();
    
    void setCxnLst(final CTConnectionSiteList p0);
    
    CTConnectionSiteList addNewCxnLst();
    
    void unsetCxnLst();
    
    CTGeomRect getRect();
    
    boolean isSetRect();
    
    void setRect(final CTGeomRect p0);
    
    CTGeomRect addNewRect();
    
    void unsetRect();
    
    CTPath2DList getPathLst();
    
    void setPathLst(final CTPath2DList p0);
    
    CTPath2DList addNewPathLst();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTCustomGeometry2D newInstance() {
            return (CTCustomGeometry2D)getTypeLoader().newInstance(CTCustomGeometry2D.type, null);
        }
        
        public static CTCustomGeometry2D newInstance(final XmlOptions options) {
            return (CTCustomGeometry2D)getTypeLoader().newInstance(CTCustomGeometry2D.type, options);
        }
        
        public static CTCustomGeometry2D parse(final String xmlAsString) throws XmlException {
            return (CTCustomGeometry2D)getTypeLoader().parse(xmlAsString, CTCustomGeometry2D.type, null);
        }
        
        public static CTCustomGeometry2D parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTCustomGeometry2D)getTypeLoader().parse(xmlAsString, CTCustomGeometry2D.type, options);
        }
        
        public static CTCustomGeometry2D parse(final File file) throws XmlException, IOException {
            return (CTCustomGeometry2D)getTypeLoader().parse(file, CTCustomGeometry2D.type, null);
        }
        
        public static CTCustomGeometry2D parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTCustomGeometry2D)getTypeLoader().parse(file, CTCustomGeometry2D.type, options);
        }
        
        public static CTCustomGeometry2D parse(final URL u) throws XmlException, IOException {
            return (CTCustomGeometry2D)getTypeLoader().parse(u, CTCustomGeometry2D.type, null);
        }
        
        public static CTCustomGeometry2D parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTCustomGeometry2D)getTypeLoader().parse(u, CTCustomGeometry2D.type, options);
        }
        
        public static CTCustomGeometry2D parse(final InputStream is) throws XmlException, IOException {
            return (CTCustomGeometry2D)getTypeLoader().parse(is, CTCustomGeometry2D.type, null);
        }
        
        public static CTCustomGeometry2D parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTCustomGeometry2D)getTypeLoader().parse(is, CTCustomGeometry2D.type, options);
        }
        
        public static CTCustomGeometry2D parse(final Reader r) throws XmlException, IOException {
            return (CTCustomGeometry2D)getTypeLoader().parse(r, CTCustomGeometry2D.type, null);
        }
        
        public static CTCustomGeometry2D parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTCustomGeometry2D)getTypeLoader().parse(r, CTCustomGeometry2D.type, options);
        }
        
        public static CTCustomGeometry2D parse(final XMLStreamReader sr) throws XmlException {
            return (CTCustomGeometry2D)getTypeLoader().parse(sr, CTCustomGeometry2D.type, null);
        }
        
        public static CTCustomGeometry2D parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTCustomGeometry2D)getTypeLoader().parse(sr, CTCustomGeometry2D.type, options);
        }
        
        public static CTCustomGeometry2D parse(final Node node) throws XmlException {
            return (CTCustomGeometry2D)getTypeLoader().parse(node, CTCustomGeometry2D.type, null);
        }
        
        public static CTCustomGeometry2D parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTCustomGeometry2D)getTypeLoader().parse(node, CTCustomGeometry2D.type, options);
        }
        
        private Factory() {
        }
    }
}
