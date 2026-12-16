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

public interface CTXYAdjustHandle extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctxyadjusthandlefaf3type");
    
    CTAdjPoint2D getPos();
    
    void setPos(final CTAdjPoint2D p0);
    
    CTAdjPoint2D addNewPos();
    
    String getGdRefX();
    
    STGeomGuideName xgetGdRefX();
    
    boolean isSetGdRefX();
    
    void setGdRefX(final String p0);
    
    void xsetGdRefX(final STGeomGuideName p0);
    
    void unsetGdRefX();
    
    Object getMinX();
    
    STAdjCoordinate xgetMinX();
    
    boolean isSetMinX();
    
    void setMinX(final Object p0);
    
    void xsetMinX(final STAdjCoordinate p0);
    
    void unsetMinX();
    
    Object getMaxX();
    
    STAdjCoordinate xgetMaxX();
    
    boolean isSetMaxX();
    
    void setMaxX(final Object p0);
    
    void xsetMaxX(final STAdjCoordinate p0);
    
    void unsetMaxX();
    
    String getGdRefY();
    
    STGeomGuideName xgetGdRefY();
    
    boolean isSetGdRefY();
    
    void setGdRefY(final String p0);
    
    void xsetGdRefY(final STGeomGuideName p0);
    
    void unsetGdRefY();
    
    Object getMinY();
    
    STAdjCoordinate xgetMinY();
    
    boolean isSetMinY();
    
    void setMinY(final Object p0);
    
    void xsetMinY(final STAdjCoordinate p0);
    
    void unsetMinY();
    
    Object getMaxY();
    
    STAdjCoordinate xgetMaxY();
    
    boolean isSetMaxY();
    
    void setMaxY(final Object p0);
    
    void xsetMaxY(final STAdjCoordinate p0);
    
    void unsetMaxY();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTXYAdjustHandle newInstance() {
            return (CTXYAdjustHandle)getTypeLoader().newInstance(CTXYAdjustHandle.type, null);
        }
        
        public static CTXYAdjustHandle newInstance(final XmlOptions options) {
            return (CTXYAdjustHandle)getTypeLoader().newInstance(CTXYAdjustHandle.type, options);
        }
        
        public static CTXYAdjustHandle parse(final String xmlAsString) throws XmlException {
            return (CTXYAdjustHandle)getTypeLoader().parse(xmlAsString, CTXYAdjustHandle.type, null);
        }
        
        public static CTXYAdjustHandle parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTXYAdjustHandle)getTypeLoader().parse(xmlAsString, CTXYAdjustHandle.type, options);
        }
        
        public static CTXYAdjustHandle parse(final File file) throws XmlException, IOException {
            return (CTXYAdjustHandle)getTypeLoader().parse(file, CTXYAdjustHandle.type, null);
        }
        
        public static CTXYAdjustHandle parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTXYAdjustHandle)getTypeLoader().parse(file, CTXYAdjustHandle.type, options);
        }
        
        public static CTXYAdjustHandle parse(final URL u) throws XmlException, IOException {
            return (CTXYAdjustHandle)getTypeLoader().parse(u, CTXYAdjustHandle.type, null);
        }
        
        public static CTXYAdjustHandle parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTXYAdjustHandle)getTypeLoader().parse(u, CTXYAdjustHandle.type, options);
        }
        
        public static CTXYAdjustHandle parse(final InputStream is) throws XmlException, IOException {
            return (CTXYAdjustHandle)getTypeLoader().parse(is, CTXYAdjustHandle.type, null);
        }
        
        public static CTXYAdjustHandle parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTXYAdjustHandle)getTypeLoader().parse(is, CTXYAdjustHandle.type, options);
        }
        
        public static CTXYAdjustHandle parse(final Reader r) throws XmlException, IOException {
            return (CTXYAdjustHandle)getTypeLoader().parse(r, CTXYAdjustHandle.type, null);
        }
        
        public static CTXYAdjustHandle parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTXYAdjustHandle)getTypeLoader().parse(r, CTXYAdjustHandle.type, options);
        }
        
        public static CTXYAdjustHandle parse(final XMLStreamReader sr) throws XmlException {
            return (CTXYAdjustHandle)getTypeLoader().parse(sr, CTXYAdjustHandle.type, null);
        }
        
        public static CTXYAdjustHandle parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTXYAdjustHandle)getTypeLoader().parse(sr, CTXYAdjustHandle.type, options);
        }
        
        public static CTXYAdjustHandle parse(final Node node) throws XmlException {
            return (CTXYAdjustHandle)getTypeLoader().parse(node, CTXYAdjustHandle.type, null);
        }
        
        public static CTXYAdjustHandle parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTXYAdjustHandle)getTypeLoader().parse(node, CTXYAdjustHandle.type, options);
        }
        
        private Factory() {
        }
    }
}
